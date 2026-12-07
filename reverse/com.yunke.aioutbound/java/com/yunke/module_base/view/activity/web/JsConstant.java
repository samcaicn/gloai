package com.yunke.module_base.view.activity.web;
public final class JsConstant {
    public static final com.yunke.module_base.view.activity.web.JsConstant INSTANCE = None;
    public static final String INTERFACE_NAME = "androidJs";
    public static final String ON_BACK = "onBack";
    public static final String OPEN_AI_ANSWER_COUNT = "openAiAnswerCount";
    public static final String OPEN_CONNECTED_COUNT = "openConnectedCount";
    public static final String OPEN_INTENTION_COUNT = "openIntentionCount";
    public static final String OPEN_NOT_CONNECTED_COUNT = "openNotConnectedCount";
    public static final String OPEN_OUTBOUND_COUNT = "openOutboundCount";
    public static final String OPEN_TRANSFER_MANUAL_COUNT = "openTransferManualCount";

    static JsConstant()
    {
        com.yunke.module_base.view.activity.web.JsConstant.INSTANCE = new com.yunke.module_base.view.activity.web.JsConstant();
        return;
    }

    private JsConstant()
    {
        return;
    }
}
