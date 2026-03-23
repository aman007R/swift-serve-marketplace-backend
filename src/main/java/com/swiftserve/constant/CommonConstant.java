package com.swiftserve.constant;

public interface CommonConstant {

    interface validationConstants{

        String mobileValidationRegEX = "^[+]{0,1}(91)?[5-9][0-9]{9}$";

        String emailValidationRegEX = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    }
}
