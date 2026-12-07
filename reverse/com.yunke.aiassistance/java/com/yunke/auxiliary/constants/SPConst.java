package com.yunke.auxiliary.constants;
public final class SPConst {
    public static final com.yunke.auxiliary.constants.SPConst INSTANCE = None;
    public static final String KEY_AI_AGENT_ID = "ai_agent_id";
    public static final String KEY_AUTO_SUMMARY_SP = "auto_summary_enabled";
    public static final String KEY_EXIT_CONSUME_POINTS_SP = "exit_consume_points";
    public static final String KEY_KEYWORD_HIGHLIGHT_SP = "keyword_highlight_enabled";
    public static final String KEY_REPLY_REFINE_LEVEL_SP = "reply_refine_level";
    public static final String KEY_USER_SWITCH = "user_ai_aux_switch";

    static SPConst()
    {
        com.yunke.auxiliary.constants.SPConst.INSTANCE = new com.yunke.auxiliary.constants.SPConst();
        return;
    }

    private SPConst()
    {
        return;
    }
}
