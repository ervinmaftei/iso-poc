
package com.endava.xelerator.canonical;

import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "responseCode",
    "authorizationIdResponse"
})
@Generated("jsonschema2pojo")
public class ResponseData {

    /**
     * Response Code (ISO field 39)
     * 
     */
    @JsonProperty("responseCode")
    @JsonPropertyDescription("Response Code (ISO field 39)")
    private String responseCode;
    /**
     * Authorization ID Response (ISO field 38)
     * 
     */
    @JsonProperty("authorizationIdResponse")
    @JsonPropertyDescription("Authorization ID Response (ISO field 38)")
    private String authorizationIdResponse;

    /**
     * Response Code (ISO field 39)
     * 
     */
    @JsonProperty("responseCode")
    public String getResponseCode() {
        return responseCode;
    }

    /**
     * Response Code (ISO field 39)
     * 
     */
    @JsonProperty("responseCode")
    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    /**
     * Authorization ID Response (ISO field 38)
     * 
     */
    @JsonProperty("authorizationIdResponse")
    public String getAuthorizationIdResponse() {
        return authorizationIdResponse;
    }

    /**
     * Authorization ID Response (ISO field 38)
     * 
     */
    @JsonProperty("authorizationIdResponse")
    public void setAuthorizationIdResponse(String authorizationIdResponse) {
        this.authorizationIdResponse = authorizationIdResponse;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ResponseData.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("responseCode");
        sb.append('=');
        sb.append(((this.responseCode == null)?"<null>":this.responseCode));
        sb.append(',');
        sb.append("authorizationIdResponse");
        sb.append('=');
        sb.append(((this.authorizationIdResponse == null)?"<null>":this.authorizationIdResponse));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.authorizationIdResponse == null)? 0 :this.authorizationIdResponse.hashCode()));
        result = ((result* 31)+((this.responseCode == null)? 0 :this.responseCode.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof ResponseData) == false) {
            return false;
        }
        ResponseData rhs = ((ResponseData) other);
        return (((this.authorizationIdResponse == rhs.authorizationIdResponse)||((this.authorizationIdResponse!= null)&&this.authorizationIdResponse.equals(rhs.authorizationIdResponse)))&&((this.responseCode == rhs.responseCode)||((this.responseCode!= null)&&this.responseCode.equals(rhs.responseCode))));
    }

}
