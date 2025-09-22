package com.automation.base.proxies;

import com.automation.base.enums.Http;
import com.automation.base.os.OSUtils;
import com.automation.base.process.OSProcess;
import com.google.gson.Gson;
import io.netty.handler.codec.http.HttpResponse;
import net.lightbody.bmp.BrowserMobProxyServer;
import net.lightbody.bmp.filters.ResponseFilter;
import net.lightbody.bmp.filters.ResponseFilterAdapter;
import net.lightbody.bmp.proxy.CaptureType;
import net.lightbody.bmp.util.HttpMessageContents;
import net.lightbody.bmp.util.HttpMessageInfo;
import net.lightbody.bmp.core.har.Har;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Reporter;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Predicate;
import java.io.IOException;
import java.util.*;

public class ProxyHelper {
    private static final Logger log = LoggerFactory.getLogger(ProxyHelper.class);
    private static final int MAXIMUM_RESPONSE_BUFFER_SIZE = 20097152;
    private static final Gson GSON = new Gson();
    private static volatile ProxyHelper instance;
    private static final Object mutex = new Object();
    private static String interceptedOriginalUrl = "";
    private static ThreadLocal<BrowserMobProxyServer> proxyThread = new InheritableThreadLocal<>();
    private static ThreadLocal<Hashtable<String, HttpMessageContents>> interceptedResponses = new InheritableThreadLocal<>();
    private static ThreadLocal<Hashtable<String, Object>> interceptedRequest = new InheritableThreadLocal<>();
    private static ThreadLocal<Hashtable<String, List<Map.Entry<String, String>>>> interceptedRequestHeaders = new InheritableThreadLocal<>();
    private static ThreadLocal<Hashtable<String, Collection<String>>> interceptedRequestList = new InheritableThreadLocal<>();
    private static ThreadLocal<Hashtable<String, Collection<HttpMessageContents>>> interceptedResponseList = new InheritableThreadLocal<>();

    private ProxyHelper() {
        interceptedResponses.set(new Hashtable<>());
        interceptedRequest.set(new Hashtable<>());
        interceptedRequestList.set(new Hashtable<>());
        interceptedResponseList.set(new Hashtable<>());
        interceptedRequestHeaders.set(new Hashtable<>());
        freeProxyPort();
        checkProxyServer();
    }

    public static Hashtable<String, HttpMessageContents> getInterceptedResponses() {
        return interceptedResponses.get();
    }

    public static Hashtable<String, Object> getInterceptedRequest() {
        return interceptedRequest.get();
    }

    public static Hashtable<String, List<Map.Entry<String, String>>> getInterceptedRequestHeaders() {
        return interceptedRequestHeaders.get();
    }

    public static Hashtable<String, Collection<String>> getInterceptedRequestList() {
        return interceptedRequestList.get();
    }

    public static Hashtable<String, Collection<HttpMessageContents>> getInterceptedResponseList() {
        return interceptedResponseList.get();
    }

    public static String getLastOriginalUrl() {
        return interceptedOriginalUrl;
    }

    public static ProxyHelper getInstance() {
        ProxyHelper result = instance;
        if (result == null) {
            synchronized(mutex) {
                result = instance;
                if (result == null) {
                    instance = result = new ProxyHelper();
                }
            }
        }
        return result;
    }

    private static synchronized void interceptResponseForUrl(final String urlToIntercept) {
        ResponseFilter responseFilter = new ResponseFilter() {
            public void filterResponse(HttpResponse response, HttpMessageContents contents, HttpMessageInfo messageInfo) {
                try {
                    if (ProxyHelper.log.isDebugEnabled()) {
                        ProxyHelper.log.debug("message info {}", messageInfo.getOriginalUrl());
                    }
                    if (messageInfo.getOriginalUrl().contains(urlToIntercept)) {
                        contents.getTextContents();
                        contents.getBinaryContents();
                        interceptedResponses.get().put(urlToIntercept, contents);
                        interceptedOriginalUrl = messageInfo.getOriginalUrl();
                        if (interceptedResponseList.get().get(urlToIntercept) == null) {
                            Collection<HttpMessageContents> singleList = new ArrayList<>();
                            singleList.add(contents);
                            interceptedResponseList.get().put(urlToIntercept, singleList);
                        } else {
                            interceptedResponseList.get().get(urlToIntercept).add(contents);
                        }
                    }
                } catch (Exception e) {
                    ProxyHelper.log.error("interceptResponseForUrl -> Error to intercept response for URL {} \n error: {} ", urlToIntercept, e.getMessage());
                }
            }
        };
        proxyThread.get().addFirstHttpFilterFactory(new ResponseFilterAdapter.FilterSource(responseFilter, MAXIMUM_RESPONSE_BUFFER_SIZE));
        proxyThread.get().addResponseFilter(responseFilter);
    }

    private static synchronized void checkProxyServer() {
        if (proxyThread.get() != null) {
            if (proxyThread.get().isStopped()) {
                BrowserMobProxyServer proxy = proxyThread.get();
                if (Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getAllParameters().get("proxyPort") != null) {
                    int proxyPort = Integer.parseInt((String) Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getAllParameters().get("proxyPort"));
                    proxy.start(proxyPort);
                    proxy.setHarCaptureTypes(CaptureType.getAllContentCaptureTypes());
                    proxy.newHar();
                }
            }
        } else if (Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getAllParameters().get("proxyPort") != null) {
            int proxyPort = Integer.parseInt((String) Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getAllParameters().get("proxyPort"));
            BrowserMobProxyServer proxy = new BrowserMobProxyServer();
            proxy.start(proxyPort);
            proxy.setHarCaptureTypes(CaptureType.getAllContentCaptureTypes());
            proxy.newHar();
            proxyThread.set(proxy);
        }
    }

    private static void freeProxyPort() {
        try {
            int proxyPort = Integer.parseInt((String) Reporter.getCurrentTestResult().getTestContext().getCurrentXmlTest().getAllParameters().get("proxyPort"));
            String processId = OSProcess.executeCommandWithOutput(OSUtils.getOsType(), new String[]{String.format("lsof -t -i:%s -sTCP:LISTEN", proxyPort)}).replaceAll("\\s", "");
            if (!processId.isEmpty()) {
                System.out.println(String.format("Proceed to kill PID : %s of ProxyPort : %s", processId, proxyPort));
            }
            OSProcess.executeCommandWithOutput(OSUtils.getOsType(), new String[]{String.format("kill -9 %s", processId)});
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static synchronized void interceptRequestForUrl(final String urlToIntercept, HashMap<String, String> headers) {
        log.debug("Initiating execution of the interceptRequestForUrl method");
        log.debug("Value of the parameters method:");
        log.debug("urlToIntercept: {} ", urlToIntercept);
        log.debug("size headers: {} ", (headers != null) ? headers.size() : 0);
        proxyThread.get().addRequestFilter((request, contents, messageInfo) -> {
            log.debug("values captured by the proxy request filter:");
            try {
                log.debug("request: {}", request);
                log.debug("contents: {}", contents.toString());
                log.debug("messageInfo: {}", messageInfo.toString());
                log.debug("others values ");
                log.debug("messageInfo.getOriginalUrl():  {}", messageInfo.getOriginalUrl());
                if (messageInfo.getOriginalUrl().contains(urlToIntercept)) {
                    log.debug("The IF \"messageInfo.getOriginalUrl().contains(urlToIntercept)\" was entered.");
                    log.debug("Value of contents.getTextContents() {} ", contents.getTextContents());
                    log.debug("adding contents.getTextContents() to the HashMap interceptedRequest");
                    interceptedRequest.get().put(urlToIntercept, contents.getTextContents());
                    log.debug("Finishing adding contents.getTextContents() to the HashMap interceptedRequest -> interceptedRequest.get().put(urlToIntercept, contents.getTextContents());");
                    log.debug("Size of request.headers().entries() {} ", request.headers().entries().size());
                    log.debug("Adding header to the interceptedRequestHeaders HashMap: Size {} ", request.headers().entries().size());
                    interceptedRequestHeaders.get().put(urlToIntercept, request.headers().entries());
                    log.debug(" Finishing adding headers to the HashMap interceptedRequestHeaders ->   interceptedRequestHeaders.get().put(urlToIntercept, request.headers().entries());");
                    if (interceptedRequestList.get().get(urlToIntercept) == null) {
                        log.debug("No {} key exists in the interceptedRequestList HashMap", urlToIntercept);
                        Collection<String> singleList = new ArrayList<>();
                        singleList.add(contents.getTextContents());
                        interceptedRequestList.get().put(urlToIntercept, singleList);
                        log.debug("Finished adding key {} and content {} in interceptedRequestList HashMap ", urlToIntercept, contents.getTextContents());
                    } else {
                        log.debug("There is a key {} in interceptedRequestList HashMap", urlToIntercept);
                        interceptedRequestList.get().get(urlToIntercept).add(contents.getTextContents());
                        log.debug("Finished adding key {} and content {} in interceptedRequestList HashMap ", urlToIntercept, contents.getTextContents());
                    }
                    if (headers != null) {
                        log.debug("Start adding headers to the request");
                        headers.forEach((k, v) -> {
                            request.headers().add(k, v);
                            log.debug("k:{} , v:{}", k, v);
                        });
                        log.debug("The addition of headers to the request is finished.");
                    }
                }
            } catch (Exception e) {
                log.error("interceptRequestForUrl -> Error to intercept response for URL {} \n error: {} ", urlToIntercept, e.getMessage());
            }
            log.debug("Finalizing the execution of the interceptRequestForUrl method");
            return null;
        });
    }

    public static String getAttributeHeaders(final String attributeHeader, final String url, final Integer millisecondsToWaitForResponse) {
        String resultValueHeader = "";
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            List<Map.Entry<String, String>> headers = interceptedRequestHeaders.get().get(url);
            if (headers != null) {
                Optional<Map.Entry<String, String>> header = headers.stream()
                        .filter(h -> h.getKey().equalsIgnoreCase(attributeHeader))
                        .findFirst();
                if (header.isPresent()) {
                    resultValueHeader = header.get().getValue();
                }
            }
        } catch (Exception e) {
            log.error("Error for url {}, error {}", url, e);
            e.printStackTrace();
        }
        return resultValueHeader;
    }

    public static String getBodyAsTextFrom(final Http httpCall, final String url, final Integer millisecondsToWaitForResponse) {
        String contentBody = null;
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            if (Http.RESPONSE == httpCall) {
                try {
                    HttpMessageContents contents = interceptedResponses.get().get(url);
                    if (contents != null) {
                        contentBody = String.valueOf(contents.getTextContents());
                    }
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            } else {
                try {
                    contentBody = String.valueOf(interceptedRequest.get().get(url));
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return contentBody;
    }

    public static String getAttributeFrom(final String attributeName, final Http httpCall, final String url, final Integer millisecondsToWaitForResponse) {
        String attribute = null;
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            if (Http.RESPONSE == httpCall) {
                try {
                    HttpMessageContents contents = interceptedResponses.get().get(url);
                    if (contents != null) {
                        String json = String.valueOf(contents.getTextContents());
                        Properties properties = GSON.fromJson(json, Properties.class);
                        attribute = properties.getProperty(attributeName);
                    }
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            } else {
                try {
                    String json = String.valueOf(interceptedRequest.get().get(url));
                    Properties properties = GSON.fromJson(json, Properties.class);
                    attribute = properties.getProperty(attributeName);
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return attribute;
    }

    public static Object getAttributeWithJsonPath(final String jsonPath, final Http httpCall, final String url, final Integer millisecondsToWaitForResponse) {
        Object resultData = null;
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            if (Http.RESPONSE == httpCall) {
                try {
                    HttpMessageContents contents = interceptedResponses.get().get(url);
                    if (contents != null) {
                        String json = String.valueOf(contents.getTextContents());
                        resultData = JsonPath.parse(json).read(jsonPath, new Predicate[0]);
                    }
                } catch (Exception e) {
                    log.error("Error to get {} for url {}, error {}", new Object[]{httpCall.name(), url, e});
                }
            } else {
                try {
                    String json = String.valueOf(interceptedRequest.get().get(url));
                    resultData = JsonPath.parse(json).read(jsonPath, new Predicate[0]);
                } catch (Exception e) {
                    log.error("Error to get {} for url {}, error {}", new Object[]{httpCall.name(), url, e});
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return resultData;
    }

    public static void interceptRequest(HashMap<String, String> headers, String... serviceUrls) {
        checkProxyServer();
        for(String url : serviceUrls) {
            interceptRequestForUrl(url, headers);
        }
    }

    public static void interceptRequest(String... serviceUrls) {
        checkProxyServer();
        for(String url : serviceUrls) {
            interceptRequestForUrl(url, null);
        }
    }

    public static void interceptResponse(String... serviceUrls) {
        checkProxyServer();
        for(String url : serviceUrls) {
            interceptResponseForUrl(url);
        }
    }

    public static Collection<String> getBodyListAsString(final Http httpCall, final String url, final Integer millisecondsToWaitForResponse) {
        Collection<String> contentBody = new ArrayList<>();
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            if (Http.RESPONSE == httpCall) {
                try {
                    Collection<HttpMessageContents> responses = interceptedResponseList.get().get(url);
                    if (responses != null) {
                        for (HttpMessageContents currentBody : responses) {
                            contentBody.add(String.valueOf(currentBody.getTextContents()));
                        }
                    }
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            } else {
                try {
                    Collection<String> requests = interceptedRequestList.get().get(url);
                    if (requests != null) {
                        contentBody.addAll(requests);
                    }
                } catch (Exception e) {
                    log.error("Error ro get {} for url {}, error{}", new Object[]{httpCall.name(), url, e});
                }
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return contentBody;
    }

    public static byte[] getBinaryResponse(final String url, final Integer millisecondsToWaitForResponse) {
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            HttpMessageContents contents = interceptedResponses.get().get(url);
            if (contents != null) {
                return contents.getBinaryContents();
            }
            return null;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Collection<byte[]> getResponseBinaryCollection(final String url, final Integer millisecondsToWaitForResponse) {
        Collection<byte[]> contentBodyAsBinary = new ArrayList<>();
        try {
            Thread.sleep(millisecondsToWaitForResponse);
            Collection<HttpMessageContents> responses = interceptedResponseList.get().get(url);
            if (responses != null) {
                for (HttpMessageContents response : responses) {
                    contentBodyAsBinary.add(response.getBinaryContents());
                }
            }
            return contentBodyAsBinary;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Har stopProxy() {
        Har harFile = null;
        try {
            if (proxyThread.get() != null) {
                if (proxyThread.get().getHar() != null) {
                    harFile = proxyThread.get().endHar();
                }
                proxyThread.get().stop();
                interceptedResponses.get().clear();
                interceptedRequest.get().clear();
                interceptedRequestList.get().clear();
                interceptedResponseList.get().clear();
                proxyThread = new InheritableThreadLocal<>();
                log.info("=== Proxy is stopped ===");
            }
        } catch (Exception e) {
            log.error("=== Error to stop proxy ===");
            e.printStackTrace();
        }
        return harFile;
    }
}
