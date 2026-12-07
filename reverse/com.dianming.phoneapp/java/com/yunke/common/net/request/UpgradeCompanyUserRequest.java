package com.yunke.common.net.request;
public class UpgradeCompanyUserRequest implements com.yunke.common.net.request.Body {
    String companyCode;
    String companyName;
    String companyScale;
    String isSyncCustomer;
    String operationMethod;
    String phone;
    String userId;
    String yCode;

    public UpgradeCompanyUserRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.isSyncCustomer = "1";
        this.userId = p2;
        this.phone = p3;
        this.yCode = p4;
        this.companyCode = p5;
        this.companyName = p6;
        this.companyScale = p7;
        this.operationMethod = p8;
        return;
    }
}
