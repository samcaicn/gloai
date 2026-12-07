package com.yunke.module_api.bean;
public final class GeneralConfigBean$Companion {

    private GeneralConfigBean$Companion()
    {
        return;
    }

    public synthetic GeneralConfigBean$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final String readDatePeriod(org.json.JSONObject p2, String p3)
    {
        String v0 = "[]";
        if ((p2.has(p3)) && (!p2.isNull(p3))) {
            Object v1_9 = p2.optJSONArray(p3);
            if (v1_9 == null) {
                Object v1_2 = p2.optString(p3, "");
                v1_2.getClass();
                if (v1_2.length() != 0) {
                    try {
                        Object v1_4 = kotlin.Result.constructor-impl(new org.json.JSONArray(v1_2).toString());
                    } catch (Object v1_5) {
                        v1_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_5));
                    }
                    if (!kotlin.Result.isFailure-impl(v1_4)) {
                        v0 = v1_4;
                    }
                    v0 = ((String) v0);
                } else {
                    return "[]";
                }
            } else {
                Object v1_7 = v1_9.toString();
                v1_7.getClass();
                return v1_7;
            }
        }
        return v0;
    }

    public final com.yunke.module_api.bean.GeneralConfigBean fromJson(org.json.JSONObject p7)
    {
        if (p7 != null) {
            String v1_14;
            if (!p7.has("callOutAI")) {
                v1_14 = "true";
            } else {
                v1_14 = p7.optString("callOutAI", "true");
            }
            String v2_1;
            v1_14.getClass();
            if (!p7.has("callInAI")) {
                v2_1 = "false";
            } else {
                v2_1 = p7.optString("callInAI", "false");
            }
            v2_1.getClass();
            com.yunke.module_api.bean.GeneralConfigBean v0_1 = new com.yunke.module_api.bean.GeneralConfigBean(v1_14, v2_1);
            v0_1.setInDatePeriod(this.readDatePeriod(p7, "inDatePeriod"));
            v0_1.setOutDatePeriod(this.readDatePeriod(p7, "outDatePeriod"));
            if (p7.has("isOpenInHolidays")) {
                String v6_9 = p7.optString("isOpenInHolidays", "false");
                v6_9.getClass();
                v0_1.setOpenInHolidays(v6_9);
            }
            if (p7.has("isOpenOutHolidays")) {
                String v6_11 = p7.optString("isOpenOutHolidays", "false");
                v6_11.getClass();
                v0_1.setOpenOutHolidays(v6_11);
            }
            if (p7.has("isOpenOutTakeOver")) {
                String v6_13 = p7.optString("isOpenOutTakeOver", "true");
                v6_13.getClass();
                v0_1.setOpenOutTakeOver(v6_13);
            }
            if (p7.has("isOpenInTakeOver")) {
                String v6_15 = p7.optString("isOpenInTakeOver", "false");
                v6_15.getClass();
                v0_1.setOpenInTakeOver(v6_15);
            }
            if (p7.has("dialTime")) {
                String v6_17 = p7.optString("dialTime", "5");
                v6_17.getClass();
                v0_1.setDialTime(v6_17);
            }
            if (p7.has("outgoingNoAnswerTimeout")) {
                String v6_19 = p7.optString("outgoingNoAnswerTimeout", "0");
                v6_19.getClass();
                v0_1.setOutgoingNoAnswerTimeout(v6_19);
            }
            if (p7.has("aiStartDelaySec")) {
                String v6_21 = p7.optString("aiStartDelaySec", "0");
                v6_21.getClass();
                v0_1.setAiStartDelaySec(v6_21);
            }
            if (p7.has("isRecordExternalSound")) {
                String v6_23 = p7.optString("isRecordExternalSound", "false");
                v6_23.getClass();
                v0_1.setRecordExternalSound(v6_23);
            }
            if (p7.has("enableAiAmbientSound")) {
                String v6_1 = p7.optString("enableAiAmbientSound", "true");
                v6_1.getClass();
                v0_1.setEnableAiAmbientSound(v6_1);
            }
            if (p7.has("aiAmbientSoundType")) {
                String v6_3 = p7.optString("aiAmbientSoundType", "office");
                v6_3.getClass();
                v0_1.setAiAmbientSoundType(v6_3);
            }
            if (p7.has("noiseReductionLevel")) {
                String v6_5 = p7.optString("noiseReductionLevel", "8");
                v6_5.getClass();
                v0_1.setNoiseReductionLevel(v6_5);
            }
            return v0_1;
        } else {
            return 0;
        }
    }
}
