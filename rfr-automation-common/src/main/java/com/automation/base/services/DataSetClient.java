package com.automation.base.services;

import com.automation.base.response.DataSetResponse;
import com.automation.base.response.SuiteOfDataSetDetailResponse;
import com.automation.base.properties.PropertiesLoader;
import org.springframework.http.ResponseEntity;
import org.testng.ITestContext;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Hashtable;
import java.util.List;
import java.util.stream.Collectors;

public class DataSetClient extends SingleClient {
    public DataSetClient() {
    }

    public static List<Hashtable<String, Object>> getDataSetBySuiteId(final String dataSuiteId, final String clazzName) {
        String baseUrlDataSuite = PropertiesLoader.getInstance().getProperties().getProperty("service.auto.payloads.suite.dataset.url");
        ResponseEntity<SuiteOfDataSetDetailResponse> response = REST_TEMPLATE.getForEntity(baseUrlDataSuite + dataSuiteId, SuiteOfDataSetDetailResponse.class, new Object[0]);
        List<Hashtable<String, Object>> dataSet = new ArrayList();
        ((SuiteOfDataSetDetailResponse)response.getBody()).getDataSets().stream().filter((dto) -> dto.getPayload().getTestCaseName().equals(clazzName.trim())).forEach((dataSetResponse) -> dataSet.addAll(dataSetResponse.getAttributes()));
        return dataSet;
    }


    public static List<Hashtable<String, Object>> getDataSetBySetId(final String dataSetId) {
        String baseUrlDataSet = PropertiesLoader.getInstance().getProperties().getProperty("service.auto.payloads.dataset.url");
        ResponseEntity<DataSetResponse> response = REST_TEMPLATE.getForEntity(baseUrlDataSet + dataSetId, DataSetResponse.class, new Object[0]);
        return (List)((DataSetResponse)response.getBody()).getAttributes().stream().collect(Collectors.toList());
    }


    public static Collection<DataSetResponse> getDataSetBySuiteId(final String dataSuiteId) {
        String baseUrlDataSuite = PropertiesLoader.getInstance().getProperties().getProperty("service.auto.payloads.suite.dataset.url");
        ResponseEntity<SuiteOfDataSetDetailResponse> response = REST_TEMPLATE.getForEntity(baseUrlDataSuite + dataSuiteId, SuiteOfDataSetDetailResponse.class, new Object[0]);
        return ((SuiteOfDataSetDetailResponse)response.getBody()).getDataSets();
    }


    public static List<Hashtable<String, Object>> getDataSetBySuiteId(final String dataSuiteId, final String clazzName, final ITestContext iTestContext) {
        Collection<DataSetResponse> listDatasets = (Collection)iTestContext.getAttribute("listDatasets");
        List<Hashtable<String, Object>> dataSet = new ArrayList();
        listDatasets.stream().filter((dto) -> dto.getPayload().getTestCaseName().equals(clazzName.trim())).forEach((dataSetResponse) -> {
            System.out.println("dataSetResponse " + dataSetResponse);
            dataSet.addAll(dataSetResponse.getAttributes());
        });
        return dataSet;
    }



}
 