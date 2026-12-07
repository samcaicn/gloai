package com.yunke.module_api.bean;
public final class CallRecordActionType {
    public static final String ADD_WECHAT = "ADD_WECHAT";
    public static final int ADD_WECHAT_STATUS_ERROR = 2;
    public static final int ADD_WECHAT_STATUS_OK = 1;
    public static final String CALL = "CALL";
    public static final com.yunke.module_api.bean.CallRecordActionType INSTANCE = None;
    public static final String SEND_MESSAGE = "SEND_MESSAGE";

    static CallRecordActionType()
    {
        com.yunke.module_api.bean.CallRecordActionType.INSTANCE = new com.yunke.module_api.bean.CallRecordActionType();
        return;
    }

    private CallRecordActionType()
    {
        return;
    }
}
