package com.yunke.auxiliary;
public final class AuxiliaryUtil {
    private static final String AI_AUX_POLL_TASK_ID = "AI_AUX_POLL_TASK_ID";
    private static final java.util.Set AI_AUX_VALID_MODELS = None;
    private static final String PHONE_CONFIG_POLL_TASK_ID = "PHONE_CONFIG_POLL_TASK_ID";
    private static final String TAG = "AuxiliaryUtil";
    private static android.content.Context context;
    private static boolean isOpenAI;
    private static boolean isPhoneSupport;

    static bridge synthetic String -$$Nest$sfgetTAG()
    {
        return com.yunke.auxiliary.AuxiliaryUtil.TAG;
    }

    static bridge synthetic boolean -$$Nest$smisPhoneConfigReady()
    {
        return com.yunke.auxiliary.AuxiliaryUtil.isPhoneConfigReady();
    }

    static bridge synthetic void -$$Nest$smsaveAiAgentId(String p0)
    {
        com.yunke.auxiliary.AuxiliaryUtil.saveAiAgentId(p0);
        return;
    }

    static bridge synthetic void -$$Nest$smscheduleConfigAINextPoll()
    {
        com.yunke.auxiliary.AuxiliaryUtil.scheduleConfigAINextPoll();
        return;
    }

    static bridge synthetic void -$$Nest$smscheduleNextPoll()
    {
        com.yunke.auxiliary.AuxiliaryUtil.scheduleNextPoll();
        return;
    }

    static bridge synthetic void -$$Nest$smstartAIAuxiliaryPolling()
    {
        com.yunke.auxiliary.AuxiliaryUtil.startAIAuxiliaryPolling();
        return;
    }

    static bridge synthetic void -$$Nest$smstopAIAuxiliaryPolling(boolean p0)
    {
        com.yunke.auxiliary.AuxiliaryUtil.stopAIAuxiliaryPolling(p0);
        return;
    }

    static AuxiliaryUtil()
    {
        java.util.List v1_1 = new String[23];
        v1_1[0] = "PKD130";
        v1_1[1] = "PKA110";
        v1_1[2] = "PLN110";
        v1_1[3] = "PLE110";
        v1_1[4] = "PKD110";
        v1_1[5] = "PJY110";
        v1_1[6] = "PKB110";
        v1_1[7] = "PKQ110";
        v1_1[8] = "PKP110";
        v1_1[9] = "PKV110";
        v1_1[10] = "TLR-AL00";
        v1_1[11] = "TYR-AL00";
        v1_1[12] = "PMT110";
        v1_1[13] = "PLT140";
        v1_1[14] = "PLT120";
        v1_1[15] = "PKW110";
        v1_1[16] = "V2531A";
        v1_1[17] = "V2561A";
        v1_1[18] = "BRE-AL80";
        v1_1[19] = "BRE-AL80a";
        v1_1[20] = "CHZ-AL00";
        v1_1[21] = "2312DRAABC";
        v1_1[22] = "24094RAD4C";
        com.yunke.auxiliary.AuxiliaryUtil.AI_AUX_VALID_MODELS = new java.util.HashSet(java.util.Arrays.asList(v1_1));
        com.yunke.auxiliary.AuxiliaryUtil.isOpenAI = 0;
        com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport = 0;
        return;
    }

    private AuxiliaryUtil()
    {
        return;
    }

    private static void cancelAIAuxiliaryPoll()
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTask(com.yunke.auxiliary.AuxiliaryUtil.getContext(), "AI_AUX_POLL_TASK_ID");
                return;
            } else {
            }
        } catch (android.content.Context v0_5) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("cancelAIAuxiliaryPoll caught: ").append(v0_5.getMessage()).toString());
        }
        return;
    }

    private static void cancelPhoneConfigPoll()
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.cancelTask(com.yunke.auxiliary.AuxiliaryUtil.getContext(), "PHONE_CONFIG_POLL_TASK_ID");
                return;
            } else {
            }
        } catch (android.content.Context v0_5) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("cancelAIAuxiliaryPoll caught: ").append(v0_5.getMessage()).toString());
        }
        return;
    }

    private static void checkAiRealtimeAssist(com.yunke.auxiliary.AuxiliaryUtil$AiRealtimeAssistCallback p4)
    {
        try {
            com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE.checkAiRealtimeAssist().enqueue(new com.yunke.auxiliary.AuxiliaryUtil$4(p4));
            return;
        } catch (Throwable v0_2) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("checkAiRealtimeAssist caught: ").append(v0_2.getMessage()).toString());
            if (p4 != null) {
                p4.onError(v0_2);
            }
            return;
        }
    }

    public static String getAiAgentId()
    {
        String v0 = 0;
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                String v1_6 = ((String) com.yunke.auxiliary.util.SPUtils.get("ai_agent_id", ""));
                if (!android.text.TextUtils.isEmpty(v1_6)) {
                    v0 = v1_6.trim();
                }
                return v0;
            } else {
                return 0;
            }
        } catch (String v1_0) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("getAiAgentId caught:").append(v1_0).toString());
            return v0;
        }
    }

    public static android.content.Context getContext()
    {
        IllegalStateException v0_0 = com.yunke.auxiliary.AuxiliaryUtil.context;
        if (v0_0 == null) {
            throw new IllegalStateException("AuxiliaryUtil 未初始化，请先调用 init(Context) 方法");
        } else {
            return v0_0;
        }
    }

    public static android.content.Context getContextNullable()
    {
        return com.yunke.auxiliary.AuxiliaryUtil.context;
    }

    public static int getReplyRefineLevel()
    {
        return ((Integer) com.yunke.auxiliary.util.SPUtils.get("reply_refine_level", Integer.valueOf(1))).intValue();
    }

    public static String getReplyRefineLevelString()
    {
        String v0_0 = com.yunke.auxiliary.AuxiliaryUtil.getReplyRefineLevel();
        if (v0_0 == 1) {
            return "standard";
        } else {
            if (v0_0 == 2) {
                return "rich";
            } else {
                return "concise";
            }
        }
    }

    public static void init(android.content.Context p1)
    {
        if (p1 == null) {
            com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, "init: context 不能为空");
            return;
        } else {
            com.yunke.auxiliary.AuxiliaryUtil.context = p1.getApplicationContext();
            return;
        }
    }

    public static void initAIAuxiliary(android.content.Context p4)
    {
        com.yunke.auxiliary.AuxiliaryUtil.init(p4);
        int v4_1 = com.yunke.auxiliary.AuxiliaryUtil.isSupportedModel();
        com.yunke.auxiliary.AuxiliaryUtil.setPhoneSupport(v4_1);
        if (v4_1 != 0) {
            if (com.yunke.auxiliary.AuxiliaryUtil.isPhoneConfigReady()) {
                boolean v0_0 = com.yunke.auxiliary.util.YunkeUtil.INSTANCE.isEnableAIAuxiliary();
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("isAIAuxiliary enable form config, isEnable：").append(v0_0).toString());
                if ((v4_1 == 0) || (!v0_0)) {
                    com.yunke.auxiliary.AuxiliaryUtil.stopAIAuxiliaryPolling(0);
                    return;
                } else {
                    com.yunke.auxiliary.AuxiliaryUtil.startAIAuxiliaryPolling();
                    return;
                }
            } else {
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, "PhoneConfig not ready, start config polling.");
                com.yunke.auxiliary.AuxiliaryUtil.stopAIAuxiliaryPolling(1);
                return;
            }
        } else {
            return;
        }
    }

    public static boolean isAIAuxiliaryActive()
    {
        if ((!com.yunke.auxiliary.AuxiliaryUtil.isOpenAI()) || (!com.yunke.auxiliary.AuxiliaryUtil.isUserSwitchEnabled())) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isAutoSummaryEnabled()
    {
        return ((Boolean) com.yunke.auxiliary.util.SPUtils.get("auto_summary_enabled", Boolean.valueOf(0))).booleanValue();
    }

    public static boolean isExitConsumePoints()
    {
        return ((Boolean) com.yunke.auxiliary.util.SPUtils.get("exit_consume_points", Boolean.valueOf(0))).booleanValue();
    }

    public static boolean isInitialized()
    {
        if (com.yunke.auxiliary.AuxiliaryUtil.context == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isKeywordHighlightEnabled()
    {
        return ((Boolean) com.yunke.auxiliary.util.SPUtils.get("keyword_highlight_enabled", Boolean.valueOf(1))).booleanValue();
    }

    public static boolean isOpenAI()
    {
        return com.yunke.auxiliary.AuxiliaryUtil.isOpenAI;
    }

    private static boolean isPhoneConfigReady()
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                return (android.text.TextUtils.isEmpty(com.yunke.auxiliary.util.YunkeUtil.INSTANCE.getPhoneConfig(com.yunke.auxiliary.AuxiliaryUtil.getContext())) ^ 1);
            } else {
                return 0;
            }
        } catch (String v1_0) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("isAIAuxiliaryConfigReady caught: ").append(v1_0.getMessage()).toString());
            return 0;
        }
    }

    public static boolean isPhoneSupport()
    {
        return com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport;
    }

    public static boolean isSupportedModel()
    {
        try {
            return com.yunke.auxiliary.AuxiliaryUtil.AI_AUX_VALID_MODELS.contains(android.os.Build.MODEL);
        } catch (int v0_6) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("isSupportedModel caught: ").append(v0_6.getMessage()).toString());
            return 0;
        }
    }

    public static boolean isUserSwitchEnabled()
    {
        boolean v0 = 1;
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                v0 = ((Boolean) com.yunke.auxiliary.util.SPUtils.get("user_ai_aux_switch", Boolean.valueOf(1))).booleanValue();
                return v0;
            } else {
                return 1;
            }
        } catch (Throwable) {
            return v0;
        }
    }

    public static void refreshAIAuxiliaryFromServer()
    {
        if (com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport()) {
            com.yunke.auxiliary.AuxiliaryUtil.checkAiRealtimeAssist(new com.yunke.auxiliary.AuxiliaryUtil$2());
            return;
        } else {
            com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(0);
            return;
        }
    }

    private static void saveAiAgentId(String p3)
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                com.yunke.auxiliary.util.SPUtils.put("ai_agent_id", p3);
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("saveAiAgentId AiAgentId= ").append(p3).toString());
                return;
            } else {
            }
        } catch (String v3_3) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("saveAiAgentId caught:").append(v3_3).toString());
        }
        return;
    }

    private static void scheduleConfigAINextPoll()
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(com.yunke.auxiliary.AuxiliaryUtil.getContext(), "PHONE_CONFIG_POLL_TASK_ID", java.util.concurrent.TimeUnit.MINUTES.toMillis(5), new com.yunke.auxiliary.AuxiliaryUtil$1());
                return;
            } else {
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, "scheduleConfigAINextPoll skipped: not initialized");
                return;
            }
        } catch (android.content.Context v0_2) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("scheduleConfigAINextPoll caught: ").append(v0_2.getMessage()).toString());
            return;
        }
    }

    private static void scheduleNextPoll()
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                com.yunke.enterprise.service.common.scheduler.AlarmScheduler.scheduleOneTime(com.yunke.auxiliary.AuxiliaryUtil.getContext(), "AI_AUX_POLL_TASK_ID", java.util.concurrent.TimeUnit.MINUTES.toMillis(15), new com.yunke.auxiliary.AuxiliaryUtil$3());
                return;
            } else {
                com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, "scheduleNextPoll skipped: not initialized");
                return;
            }
        } catch (android.content.Context v0_2) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("scheduleNextPoll caught: ").append(v0_2.getMessage()).toString());
            return;
        }
    }

    public static void setOpenAI(boolean p4)
    {
        com.yunke.auxiliary.AuxiliaryUtil.isOpenAI = p4;
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("开启AI实时辅助   isOpenAI=").append(p4).toString());
        if (com.yunke.auxiliary.AuxiliaryUtil.isOpenAI != p4) {
            com.yunke.auxiliary.AIAuxiliaryState.INSTANCE.updateTotalSwitch(p4);
        }
        return;
    }

    private static void setPhoneSupport(boolean p3)
    {
        com.yunke.auxiliary.AuxiliaryUtil.isPhoneSupport = p3;
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("机型是否支持AI实时辅助   isPhoneSupport=").append(p3).toString());
        return;
    }

    public static void setUserSwitchEnabled(boolean p3)
    {
        try {
            if (com.yunke.auxiliary.AuxiliaryUtil.isInitialized()) {
                if (com.yunke.auxiliary.AuxiliaryUtil.isOpenAI()) {
                    com.yunke.auxiliary.util.SPUtils.put("user_ai_aux_switch", Boolean.valueOf(p3));
                    com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("setUserSwitchEnabled: ").append(p3).toString());
                    return;
                } else {
                }
            }
        } catch (String v3_3) {
            com.yunke.auxiliary.util.LogUtil.e(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("setUserSwitchEnabled error: ").append(v3_3.getMessage()).toString());
        }
        return;
    }

    private static void startAIAuxiliaryPolling()
    {
        com.yunke.auxiliary.AuxiliaryUtil.cancelPhoneConfigPoll();
        com.yunke.auxiliary.AuxiliaryUtil.refreshAIAuxiliaryFromServer();
        com.yunke.auxiliary.AuxiliaryUtil.scheduleNextPoll();
        return;
    }

    private static void startCallingService()
    {
        Exception v0_0 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
        try {
            String v1_2 = new android.content.Intent();
            v1_2.setAction("action_init");
            v1_2.setClass(v0_0, com.yunke.auxiliary.service.CallingService);
            v0_0.startForegroundService(v1_2);
            return;
        } catch (Exception v0_1) {
            com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.AuxiliaryUtil.TAG, new StringBuilder("启动通话服务失败: ").append(v0_1.getMessage()).toString());
            v0_1.printStackTrace();
            return;
        }
    }

    private static void stopAIAuxiliaryPolling(boolean p1)
    {
        com.yunke.auxiliary.AuxiliaryUtil.setOpenAI(0);
        com.yunke.auxiliary.AuxiliaryUtil.cancelAIAuxiliaryPoll();
        if (!p1) {
            com.yunke.auxiliary.AuxiliaryUtil.cancelPhoneConfigPoll();
            return;
        } else {
            com.yunke.auxiliary.AuxiliaryUtil.scheduleConfigAINextPoll();
            return;
        }
    }
}
