package com.automation.base.response;

import java.io.Serializable;

public class AutoPayloadsResponse implements Serializable {
    private Integer id;
    private String testCaseName;


    public Integer getId() {
        return this.id;
    }


    public String getTestCaseName() {
        return this.testCaseName;
    }


    public void setId(final Integer id) {
        this.id = id;
    }


    public void setTestCaseName(final String testCaseName) {
        this.testCaseName = testCaseName;
    }


    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof AutoPayloadsResponse)) {
            return false;
        } else {
            AutoPayloadsResponse other = (AutoPayloadsResponse)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                Object this$id = this.getId();
                Object other$id = other.getId();
                if (this$id == null) {
                    if (other$id != null) {
                        return false;
                    }
                } else if (!this$id.equals(other$id)) {
                    return false;
                }


                Object this$testCaseName = this.getTestCaseName();
                Object other$testCaseName = other.getTestCaseName();
                if (this$testCaseName == null) {
                    if (other$testCaseName != null) {
                        return false;
                    }
                } else if (!this$testCaseName.equals(other$testCaseName)) {
                    return false;
                }


                return true;
            }
        }
    }


    protected boolean canEqual(final Object other) {
        return other instanceof AutoPayloadsResponse;
    }


    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $testCaseName = this.getTestCaseName();
        result = result * 59 + ($testCaseName == null ? 43 : $testCaseName.hashCode());
        return result;
    }


    public String toString() {
        Integer var10000 = this.getId();
        return "AutoPayloadsResponse(id=" + var10000 + ", testCaseName=" + this.getTestCaseName() + ")";
    }


    public AutoPayloadsResponse() {
    }
}


