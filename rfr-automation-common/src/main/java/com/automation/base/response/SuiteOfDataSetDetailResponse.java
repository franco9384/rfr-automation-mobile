package com.automation.base.response;

import java.io.Serializable;
import java.util.Collection;


public class SuiteOfDataSetDetailResponse implements Serializable {
    private Integer id;
    private String nameDataSuite;
    private Collection<DataSetResponse> dataSets;
    private String user;
    private String vertical;
    private Boolean visibility;


    public Integer getId() {
        return this.id;
    }


    public String getNameDataSuite() {
        return this.nameDataSuite;
    }


    public Collection<DataSetResponse> getDataSets() {
        return this.dataSets;
    }


    public String getUser() {
        return this.user;
    }


    public String getVertical() {
        return this.vertical;
    }


    public Boolean getVisibility() {
        return this.visibility;
    }


    public void setId(final Integer id) {
        this.id = id;
    }


    public void setNameDataSuite(final String nameDataSuite) {
        this.nameDataSuite = nameDataSuite;
    }


    public void setDataSets(final Collection<DataSetResponse> dataSets) {
        this.dataSets = dataSets;
    }


    public void setUser(final String user) {
        this.user = user;
    }


    public void setVertical(final String vertical) {
        this.vertical = vertical;
    }


    public void setVisibility(final Boolean visibility) {
        this.visibility = visibility;
    }


    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof SuiteOfDataSetDetailResponse)) {
            return false;
        } else {
            SuiteOfDataSetDetailResponse other = (SuiteOfDataSetDetailResponse)o;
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


                Object this$visibility = this.getVisibility();
                Object other$visibility = other.getVisibility();
                if (this$visibility == null) {
                    if (other$visibility != null) {
                        return false;
                    }
                } else if (!this$visibility.equals(other$visibility)) {
                    return false;
                }


                Object this$nameDataSuite = this.getNameDataSuite();
                Object other$nameDataSuite = other.getNameDataSuite();
                if (this$nameDataSuite == null) {
                    if (other$nameDataSuite != null) {
                        return false;
                    }
                } else if (!this$nameDataSuite.equals(other$nameDataSuite)) {
                    return false;
                }


                Object this$dataSets = this.getDataSets();
                Object other$dataSets = other.getDataSets();
                if (this$dataSets == null) {
                    if (other$dataSets != null) {
                        return false;
                    }
                } else if (!this$dataSets.equals(other$dataSets)) {
                    return false;
                }


                Object this$user = this.getUser();
                Object other$user = other.getUser();
                if (this$user == null) {
                    if (other$user != null) {
                        return false;
                    }
                } else if (!this$user.equals(other$user)) {
                    return false;
                }


                Object this$vertical = this.getVertical();
                Object other$vertical = other.getVertical();
                if (this$vertical == null) {
                    if (other$vertical != null) {
                        return false;
                    }
                } else if (!this$vertical.equals(other$vertical)) {
                    return false;
                }


                return true;
            }
        }
    }


    protected boolean canEqual(final Object other) {
        return other instanceof SuiteOfDataSetDetailResponse;
    }


    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $visibility = this.getVisibility();
        result = result * 59 + ($visibility == null ? 43 : $visibility.hashCode());
        Object $nameDataSuite = this.getNameDataSuite();
        result = result * 59 + ($nameDataSuite == null ? 43 : $nameDataSuite.hashCode());
        Object $dataSets = this.getDataSets();
        result = result * 59 + ($dataSets == null ? 43 : $dataSets.hashCode());
        Object $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        Object $vertical = this.getVertical();
        result = result * 59 + ($vertical == null ? 43 : $vertical.hashCode());
        return result;
    }


    public String toString() {
        Integer var10000 = this.getId();
        return "SuiteOfDataSetDetailResponse(id=" + var10000 + ", nameDataSuite=" + this.getNameDataSuite() + ", dataSets=" + this.getDataSets() + ", user=" + this.getUser() + ", vertical=" + this.getVertical() + ", visibility=" + this.getVisibility() + ")";
    }


    public SuiteOfDataSetDetailResponse() {
    }
}


