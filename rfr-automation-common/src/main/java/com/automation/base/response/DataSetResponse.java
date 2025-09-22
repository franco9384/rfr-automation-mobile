package com.automation.base.response;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Hashtable;


public class DataSetResponse implements Serializable {
    private Integer id;
    private Collection<Hashtable<String, Object>> attributes = Collections.emptyList();
    private String user;
    private String nameDTO;
    private String nameDataSet;
    private Boolean visibility;
    private AutoPayloadsResponse payload;


    public Integer getId() {
        return this.id;
    }


    public Collection<Hashtable<String, Object>> getAttributes() {
        return this.attributes;
    }


    public String getUser() {
        return this.user;
    }


    public String getNameDTO() {
        return this.nameDTO;
    }


    public String getNameDataSet() {
        return this.nameDataSet;
    }


    public Boolean getVisibility() {
        return this.visibility;
    }


    public AutoPayloadsResponse getPayload() {
        return this.payload;
    }


    public void setId(final Integer id) {
        this.id = id;
    }


    public void setAttributes(final Collection<Hashtable<String, Object>> attributes) {
        this.attributes = attributes;
    }


    public void setUser(final String user) {
        this.user = user;
    }


    public void setNameDTO(final String nameDTO) {
        this.nameDTO = nameDTO;
    }


    public void setNameDataSet(final String nameDataSet) {
        this.nameDataSet = nameDataSet;
    }


    public void setVisibility(final Boolean visibility) {
        this.visibility = visibility;
    }


    public void setPayload(final AutoPayloadsResponse payload) {
        this.payload = payload;
    }


    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof DataSetResponse)) {
            return false;
        } else {
            DataSetResponse other = (DataSetResponse)o;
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


                Object this$attributes = this.getAttributes();
                Object other$attributes = other.getAttributes();
                if (this$attributes == null) {
                    if (other$attributes != null) {
                        return false;
                    }
                } else if (!this$attributes.equals(other$attributes)) {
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


                Object this$nameDTO = this.getNameDTO();
                Object other$nameDTO = other.getNameDTO();
                if (this$nameDTO == null) {
                    if (other$nameDTO != null) {
                        return false;
                    }
                } else if (!this$nameDTO.equals(other$nameDTO)) {
                    return false;
                }


                Object this$nameDataSet = this.getNameDataSet();
                Object other$nameDataSet = other.getNameDataSet();
                if (this$nameDataSet == null) {
                    if (other$nameDataSet != null) {
                        return false;
                    }
                } else if (!this$nameDataSet.equals(other$nameDataSet)) {
                    return false;
                }


                Object this$payload = this.getPayload();
                Object other$payload = other.getPayload();
                if (this$payload == null) {
                    if (other$payload != null) {
                        return false;
                    }
                } else if (!this$payload.equals(other$payload)) {
                    return false;
                }


                return true;
            }
        }
    }


    protected boolean canEqual(final Object other) {
        return other instanceof DataSetResponse;
    }


    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Object $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Object $visibility = this.getVisibility();
        result = result * 59 + ($visibility == null ? 43 : $visibility.hashCode());
        Object $attributes = this.getAttributes();
        result = result * 59 + ($attributes == null ? 43 : $attributes.hashCode());
        Object $user = this.getUser();
        result = result * 59 + ($user == null ? 43 : $user.hashCode());
        Object $nameDTO = this.getNameDTO();
        result = result * 59 + ($nameDTO == null ? 43 : $nameDTO.hashCode());
        Object $nameDataSet = this.getNameDataSet();
        result = result * 59 + ($nameDataSet == null ? 43 : $nameDataSet.hashCode());
        Object $payload = this.getPayload();
        result = result * 59 + ($payload == null ? 43 : $payload.hashCode());
        return result;
    }


    public String toString() {
        Integer var10000 = this.getId();
        return "DataSetResponse(id=" + var10000 + ", attributes=" + this.getAttributes() + ", user=" + this.getUser() + ", nameDTO=" + this.getNameDTO() + ", nameDataSet=" + this.getNameDataSet() + ", visibility=" + this.getVisibility() + ", payload=" + this.getPayload() + ")";
    }


    public DataSetResponse() {
    }
}




