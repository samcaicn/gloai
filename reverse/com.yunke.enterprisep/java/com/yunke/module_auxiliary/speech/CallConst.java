package com.yunke.module_auxiliary.speech;
public final class CallConst {
    public static final String ACTION_ASR_PAUSE = "action_asr_pause";
    public static final String ACTION_ASR_RESUME = "action_asr_resume";
    public static final String ACTION_CALL_CONNECTED = "action_call_connected";
    public static final String ACTION_CALL_DISCONNECTED = "action_call_disconnected";
    public static final String ACTION_CALL_END = "action_call_end";
    public static final String ACTION_CALL_REJECT = "action_call_reject";
    public static final String ACTION_HEART = "action_heart";
    public static final String ACTION_INCOMING_CALL = "action_incoming_call";
    public static final String ACTION_INIT = "action_init";
    public static final String ACTION_OUTGOING_CALL = "action_outgoing_call";
    public static final String ACTION_TEST = "action_test";
    public static final com.yunke.module_auxiliary.speech.CallConst INSTANCE = None;
    public static final String INTENT_NUMBER = "intent_number";

    public static CallConst()
    {
        com.yunke.module_auxiliary.speech.CallConst.INSTANCE = new com.yunke.module_auxiliary.speech.CallConst();
        return;
    }

    private CallConst()
    {
        return;
    }
}
