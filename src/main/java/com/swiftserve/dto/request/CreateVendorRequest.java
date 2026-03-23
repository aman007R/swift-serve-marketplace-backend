package com.swiftserve.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.swiftserve.constant.CommonConstant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateVendorRequest {

    @NotNull(message = "firstName can not be empty")
    @NotBlank(message = "firstName can not be empty")
    @JsonProperty("firsName")
    private String firstName;

    @NotNull(message = "lastName can not be empty")
    @NotBlank(message = "lastName can not be empty")
    @JsonProperty("lastName")
    private String lastName;

    @NotNull(message = "email can not be empty")
    @NotBlank(message = "email can not be empty")
    @Pattern(regexp = CommonConstant.validationConstants.emailValidationRegEX, message = "please enter valid email")
    @JsonProperty("email")
    private String email;

    @NotNull(message = "mobileNo can not be empty")
    @NotBlank(message = "mobileNo can not be empty")
    @Pattern(regexp = CommonConstant.validationConstants.mobileValidationRegEX, message = "please enter valid mobileNo")
    @JsonProperty("mobileNo")
    private String mobileNo;


    @NotNull(message = "businessName can not be empty")
    @NotBlank(message = "businessName can not be empty")
    @JsonProperty("businessName")
    private String businessName;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }
}
