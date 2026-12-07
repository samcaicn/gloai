package com.yunke.yunxiaozhi.data;
public final class ApiPaths {
    public static final String APP_LOGIN = "/usercenter/login/appLogin";
    public static final String APP_SEND = "/usercenter/ycode/appSend";
    public static String BASE_IP = "https://ykphone.yunkecn.com";
    public static final String CHECK_CODE = "/usercenter/ycode/checkCode";
    public static final String CHECK_PHONE = "/usercenter/login/checkPhone";
    public static final String CODE_OK = "10000";
    public static final String DEBUG_BASE_IP = "https://test.yunkecn.com";
    public static final String DEBUG_TTS_WSS_URL = "wss://middleware-test.yunke.ai/api/v1/audio/streaming-tts";
    public static final String GET_CONTACTS_LIST = "/yunkeCellPhone/customer/getContactsList";
    public static final String GET_USER_INFO = "/usercenter/user/userInfo";
    public static final String LIST_USER_BY_PHONE = "/newuc/login/checkAndGetUsers";
    public static final String LIST_USER_BY_PHONE_LEGACY = "/usercenter/login/listUserByPhone";
    public static final String MANAGE_CUSTOMER_LIST = "/yunkeCellPhone/customer/manageCustomerList";
    public static final String PASSWORD_FORGOT = "/usercenter/login/passwordForgot";
    public static final String PROD_BASE_IP = "https://ykphone.yunkecn.com";
    public static final String PROD_TTS_WSS_URL = "wss://middleware.yunke.ai/api/v1/audio/streaming-tts";
    public static final String SWITCH_USER_SUBJECT = "/usercenter/user/switchUserSubject";
    private static final String TAG = "接口";

    static ApiPaths()
    {
        return;
    }

    private ApiPaths()
    {
        return;
    }
}
