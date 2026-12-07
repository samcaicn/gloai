package com.yunke.module_api.bean;
public final class DoudouConfigBean$Companion {

    private DoudouConfigBean$Companion()
    {
        return;
    }

    public synthetic DoudouConfigBean$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.module_api.bean.DoudouConfigBean fromJson(org.json.JSONObject p4)
    {
        if (p4 != null) {
            com.yunke.module_api.bean.DoudouConfigBean v3_0 = new com.yunke.module_api.bean.DoudouConfigBean;
            String v2_2 = "doudou";
            if (p4.has("workModel")) {
                v2_2 = p4.optString("workModel", "doudou");
            }
            v2_2.getClass();
            v3_0(v2_2);
            if (p4.has("outboundGreeting")) {
                String v0_1 = p4.optString("outboundGreeting", "");
                v0_1.getClass();
                v3_0.setOutboundGreeting(v0_1);
            }
            if (p4.has("inboundGreeting")) {
                String v0_4 = p4.optString("inboundGreeting", "");
                v0_4.getClass();
                v3_0.setInboundGreeting(v0_4);
            }
            if (p4.has("isdoudouKnowledgeBaseEnabled")) {
                String v0_6 = p4.optString("isdoudouKnowledgeBaseEnabled", "false");
                v0_6.getClass();
                v3_0.setIsdoudouKnowledgeBaseEnabled(v0_6);
            }
            if (p4.has("isVolcWebSearchEnabled")) {
                String v0_8 = p4.optString("isVolcWebSearchEnabled", "false");
                v0_8.getClass();
                v3_0.setVolcWebSearchEnabled(v0_8);
            }
            if (p4.has("askWaitingTime")) {
                String v0_10 = p4.optString("askWaitingTime", "5");
                v0_10.getClass();
                v3_0.setAskWaitingTime(v0_10);
            }
            if (p4.has("isOpenCallHistoryMemory")) {
                String v0_12 = p4.optString("isOpenCallHistoryMemory", "false");
                v0_12.getClass();
                v3_0.setOpenCallHistoryMemory(v0_12);
            }
            if (p4.has("isEnableDelayedWaiting")) {
                String v0_14 = p4.optString("isEnableDelayedWaiting", "true");
                v0_14.getClass();
                v3_0.setEnableDelayedWaiting(v0_14);
            }
            if (p4.has("answeringHungUp")) {
                String v0_16 = p4.optString("answeringHungUp", "12");
                v0_16.getClass();
                v3_0.setAnsweringHungUp(v0_16);
            }
            if (p4.has("aiSoundSensitivityMs")) {
                String v0_18 = p4.optString("aiSoundSensitivityMs", "1000");
                v0_18.getClass();
                v3_0.setAiSoundSensitivityMs(v0_18);
            }
            if (p4.has("delayedInterruption")) {
                String v4_1 = p4.optString("delayedInterruption", "0");
                v4_1.getClass();
                v3_0.setDelayedInterruption(v4_1);
            }
            return v3_0;
        } else {
            return 0;
        }
    }
}
