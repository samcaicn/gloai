package com.yunke.lib_call.remote;
public final enum class CommandType extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.remote.CommandType[] $VALUES;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_PAUSE_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_PHONE_MODEL_CHANGE;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_RECHARGE_PAY_SUCCESS;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_RESUME_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_SCRIPT_CHANGE;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_SEND_PC_CANCEL_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_SEND_PC_CREATE_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_SEND_PC_EDIT_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_UNIFIED_SWITCH_CHANGE;
    public static final enum com.yunke.lib_call.remote.CommandType AI_CALL_OUT_VOICE_RETRAIN;
    public static final enum com.yunke.lib_call.remote.CommandType AI_TASK_CALL;
    public static final enum com.yunke.lib_call.remote.CommandType ANSWER;
    public static final enum com.yunke.lib_call.remote.CommandType APP_CONFIG_UPDATE;
    public static final enum com.yunke.lib_call.remote.CommandType APP_SETTING_UPDATE;
    public static final enum com.yunke.lib_call.remote.CommandType CANCEL_LOG;
    public static final ti0 Companion;
    public static final enum com.yunke.lib_call.remote.CommandType DIAL;
    public static final enum com.yunke.lib_call.remote.CommandType END_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType GET_APP_CONFIG;
    public static final enum com.yunke.lib_call.remote.CommandType GET_LOG;
    public static final enum com.yunke.lib_call.remote.CommandType GET_STATUS;
    public static final enum com.yunke.lib_call.remote.CommandType HANGUP;
    public static final enum com.yunke.lib_call.remote.CommandType HEARTBEAT;
    public static final enum com.yunke.lib_call.remote.CommandType HEARTBEAT_ECHO;
    public static final enum com.yunke.lib_call.remote.CommandType LISTEN_START;
    public static final enum com.yunke.lib_call.remote.CommandType LISTEN_STOP;
    public static final enum com.yunke.lib_call.remote.CommandType PAUSE_TASK;
    public static final enum com.yunke.lib_call.remote.CommandType RELEASE;
    public static final enum com.yunke.lib_call.remote.CommandType SIMPLE_CALL;
    public static final enum com.yunke.lib_call.remote.CommandType STATUS;
    public static final enum com.yunke.lib_call.remote.CommandType TAKEOVER;
    public static final enum com.yunke.lib_call.remote.CommandType UNKNOWN;
    private final String value;

    private static final synthetic com.yunke.lib_call.remote.CommandType[] $values()
    {
        com.yunke.lib_call.remote.CommandType v3 = com.yunke.lib_call.remote.CommandType.ANSWER;
        com.yunke.lib_call.remote.CommandType v5 = com.yunke.lib_call.remote.CommandType.RELEASE;
        com.yunke.lib_call.remote.CommandType v7 = com.yunke.lib_call.remote.CommandType.LISTEN_STOP;
        com.yunke.lib_call.remote.CommandType v9 = com.yunke.lib_call.remote.CommandType.STATUS;
        com.yunke.lib_call.remote.CommandType v11 = com.yunke.lib_call.remote.CommandType.HEARTBEAT_ECHO;
        com.yunke.lib_call.remote.CommandType v13 = com.yunke.lib_call.remote.CommandType.CANCEL_LOG;
        com.yunke.lib_call.remote.CommandType v15 = com.yunke.lib_call.remote.CommandType.PAUSE_TASK;
        com.yunke.lib_call.remote.CommandType v17 = com.yunke.lib_call.remote.CommandType.SIMPLE_CALL;
        com.yunke.lib_call.remote.CommandType v19 = com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_SEND_PC_CANCEL_TASK;
        com.yunke.lib_call.remote.CommandType v21 = com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_RESUME_TASK;
        com.yunke.lib_call.remote.CommandType v23 = com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_PHONE_MODEL_CHANGE;
        com.yunke.lib_call.remote.CommandType v25 = com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_UNIFIED_SWITCH_CHANGE;
        com.yunke.lib_call.remote.CommandType v27 = com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_VOICE_RETRAIN;
        com.yunke.lib_call.remote.CommandType v29 = com.yunke.lib_call.remote.CommandType.GET_APP_CONFIG;
        return new com.yunke.lib_call.remote.CommandType[] {com.yunke.lib_call.remote.CommandType.DIAL, com.yunke.lib_call.remote.CommandType.UNKNOWN});
    }

    static CommandType()
    {
        com.yunke.lib_call.remote.CommandType.DIAL = new com.yunke.lib_call.remote.CommandType("DIAL", 0, "dial");
        com.yunke.lib_call.remote.CommandType.HANGUP = new com.yunke.lib_call.remote.CommandType("HANGUP", 1, "hangup");
        com.yunke.lib_call.remote.CommandType.ANSWER = new com.yunke.lib_call.remote.CommandType("ANSWER", 2, "answer");
        com.yunke.lib_call.remote.CommandType.TAKEOVER = new com.yunke.lib_call.remote.CommandType("TAKEOVER", 3, "takeover");
        com.yunke.lib_call.remote.CommandType.RELEASE = new com.yunke.lib_call.remote.CommandType("RELEASE", 4, "release");
        com.yunke.lib_call.remote.CommandType.LISTEN_START = new com.yunke.lib_call.remote.CommandType("LISTEN_START", 5, "listen_start");
        com.yunke.lib_call.remote.CommandType.LISTEN_STOP = new com.yunke.lib_call.remote.CommandType("LISTEN_STOP", 6, "listen_stop");
        com.yunke.lib_call.remote.CommandType.GET_STATUS = new com.yunke.lib_call.remote.CommandType("GET_STATUS", 7, "get_status");
        com.yunke.lib_call.remote.CommandType.STATUS = new com.yunke.lib_call.remote.CommandType("STATUS", 8, "status");
        com.yunke.lib_call.remote.CommandType.HEARTBEAT = new com.yunke.lib_call.remote.CommandType("HEARTBEAT", 9, "heartbeat");
        com.yunke.lib_call.remote.CommandType.HEARTBEAT_ECHO = new com.yunke.lib_call.remote.CommandType("HEARTBEAT_ECHO", 10, "heartbeat_echo");
        com.yunke.lib_call.remote.CommandType.GET_LOG = new com.yunke.lib_call.remote.CommandType("GET_LOG", 11, "get_log");
        com.yunke.lib_call.remote.CommandType.CANCEL_LOG = new com.yunke.lib_call.remote.CommandType("CANCEL_LOG", 12, "cancel_log");
        com.yunke.lib_call.remote.CommandType.AI_TASK_CALL = new com.yunke.lib_call.remote.CommandType("AI_TASK_CALL", 13, "ai_task_call");
        com.yunke.lib_call.remote.CommandType.PAUSE_TASK = new com.yunke.lib_call.remote.CommandType("PAUSE_TASK", 14, "pause_task");
        com.yunke.lib_call.remote.CommandType.END_TASK = new com.yunke.lib_call.remote.CommandType("END_TASK", 15, "end_task");
        com.yunke.lib_call.remote.CommandType.SIMPLE_CALL = new com.yunke.lib_call.remote.CommandType("SIMPLE_CALL", 16, "simple_call");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_SEND_PC_CREATE_TASK = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_SEND_PC_CREATE_TASK", 17, "ai_call_out_send_pc_create_task");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_SEND_PC_CANCEL_TASK = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_SEND_PC_CANCEL_TASK", 18, "ai_call_out_send_pc_cancel_task");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_PAUSE_TASK = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_PAUSE_TASK", 19, "ai_call_out_pause_task");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_RESUME_TASK = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_RESUME_TASK", 20, "ai_call_out_resume_task");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_SEND_PC_EDIT_TASK = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_SEND_PC_EDIT_TASK", 21, "ai_call_out_send_pc_edit_task");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_PHONE_MODEL_CHANGE = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_PHONE_MODEL_CHANGE", 22, "ai_call_out_phone_model_change");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_SCRIPT_CHANGE = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_SCRIPT_CHANGE", 23, "ai_call_out_script_change");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_UNIFIED_SWITCH_CHANGE = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_UNIFIED_SWITCH_CHANGE", 24, "ai_call_out_unified_switch_change");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_RECHARGE_PAY_SUCCESS = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_RECHARGE_PAY_SUCCESS", 25, "ai_call_out_recharge_pay_success");
        com.yunke.lib_call.remote.CommandType.AI_CALL_OUT_VOICE_RETRAIN = new com.yunke.lib_call.remote.CommandType("AI_CALL_OUT_VOICE_RETRAIN", 26, "ai_call_out_voice_retrain");
        com.yunke.lib_call.remote.CommandType.APP_SETTING_UPDATE = new com.yunke.lib_call.remote.CommandType("APP_SETTING_UPDATE", 27, "app_setting_update");
        com.yunke.lib_call.remote.CommandType.GET_APP_CONFIG = new com.yunke.lib_call.remote.CommandType("GET_APP_CONFIG", 28, "get_app_config");
        com.yunke.lib_call.remote.CommandType.APP_CONFIG_UPDATE = new com.yunke.lib_call.remote.CommandType("APP_CONFIG_UPDATE", 29, "app_config_update");
        com.yunke.lib_call.remote.CommandType.UNKNOWN = new com.yunke.lib_call.remote.CommandType("UNKNOWN", 30, "unknown");
        ti0 v0_34 = com.yunke.lib_call.remote.CommandType.$values();
        com.yunke.lib_call.remote.CommandType.$VALUES = v0_34;
        com.yunke.lib_call.remote.CommandType.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_34);
        com.yunke.lib_call.remote.CommandType.Companion = new ti0();
        return;
    }

    private CommandType(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.remote.CommandType.$ENTRIES;
    }

    public static com.yunke.lib_call.remote.CommandType valueOf(String p1)
    {
        return ((com.yunke.lib_call.remote.CommandType) Enum.valueOf(com.yunke.lib_call.remote.CommandType, p1));
    }

    public static com.yunke.lib_call.remote.CommandType[] values()
    {
        return ((com.yunke.lib_call.remote.CommandType[]) com.yunke.lib_call.remote.CommandType.$VALUES.clone());
    }

    public final String getValue()
    {
        return this.value;
    }
}
