package com.yunke.module_db;
public final class DbConstant$Table {
    public static final String CALL_CONFIG = "call_config";
    public static final String CALL_RECORD = "call_record";
    public static final String CALL_TASK_CUSTOMER = "call_task_customer";
    public static final String CUSTOMER = "customer";
    public static final com.yunke.module_db.DbConstant$Table INSTANCE = None;
    public static final String NO_AI_CALL = "no_ai_call";
    public static final String PENDING_TASK_SUB_STATUS = "pending_task_sub_status";
    public static final String PROMPT = "prompt";
    public static final String REPORT_STEP_RETRY = "report_step_retry";
    public static final String SCRIPT = "script";
    public static final String SCRIPT_GROUP = "script_group";
    public static final String SCRIPT_LIST = "script_list";
    public static final String SCRIPT_RECORD = "script_record";
    public static final String SCRIPT_TAG = "script_tag";
    public static final String WX_QUEUE_ITEM = "wx_queue_item";
    public static final String YUNKE_PUSH_EXECUTED_MSG = "yunke_push_executed_msg";

    static DbConstant$Table()
    {
        com.yunke.module_db.DbConstant$Table.INSTANCE = new com.yunke.module_db.DbConstant$Table();
        return;
    }

    private DbConstant$Table()
    {
        return;
    }
}
