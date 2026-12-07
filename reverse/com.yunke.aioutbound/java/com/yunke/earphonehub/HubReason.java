package com.yunke.earphonehub;
public final class HubReason {
    public static final int BLUETOOTH_OFF = 203;
    public static final int BUSY_AI_CALL = 101;
    public static final int BUSY_AI_COOLDOWN = 102;
    public static final int BUSY_AI_TASK = 104;
    public static final int BUSY_OTHER_CLIENT = 103;
    public static final int BUSY_OTHER_RECORD_TYPE = 105;
    public static final int CALL_AUDIO_NOT_ON_EARPHONE = 209;
    public static final int CALL_BT_NOT_CONNECTED = 204;
    public static final int CALL_ENDED = 302;
    public static final int CALL_STARTED = 304;
    public static final int CATEGORY_BUSY = 1;
    public static final int CATEGORY_DEVICE = 5;
    public static final int CATEGORY_NONE = 0;
    public static final int CATEGORY_PERMISSION = 4;
    public static final int CATEGORY_REVOKED = 3;
    public static final int CATEGORY_UNAVAILABLE = 2;
    public static final int CHANNEL_NOT_APPLICABLE = 210;
    public static final int CLIENT_API_TOO_OLD = 404;
    public static final int CLIENT_NOT_ALLOWED = 403;
    public static final int DEVICE_REJECTED = 501;
    public static final int DEVICE_TIMEOUT = 502;
    public static final int EARPHONE_DISCONNECTED = 201;
    public static final int EARPHONE_LOST = 303;
    public static final int EARPHONE_MODE_INACTIVE = 206;
    public static final int EARPHONE_NOT_AUTHED = 202;
    public static final int HOST_NOT_CONNECTED = 406;
    public static final com.yunke.earphonehub.HubReason INSTANCE = None;
    public static final int INTERNAL_ERROR = 599;
    public static final int INVALID_ARGUMENT = 405;
    public static final int INVALID_SESSION = 402;
    public static final int IN_CALL = 208;
    private static final java.util.Map MESSAGES = None;
    private static final java.util.Map NAMES = None;
    public static final int NONE = 0;
    public static final int NOT_IN_CALL = 205;
    public static final int PREEMPTED_BY_AI_CALL = 301;
    public static final int SCOPE_DENIED = 401;
    public static final int UNSUPPORTED = 207;

    static HubReason()
    {
        com.yunke.earphonehub.HubReason.INSTANCE = new com.yunke.earphonehub.HubReason();
        Integer v2_42 = kotlin.TuplesKt.to(Integer.valueOf(0), "NONE");
        java.util.Map v0_2 = Integer.valueOf(101);
        kotlin.TuplesKt.to(v0_2, "BUSY_AI_CALL");
        Integer v1_11 = Integer.valueOf(102);
        kotlin.TuplesKt.to(v1_11, "BUSY_AI_COOLDOWN");
        kotlin.Pair v5_1 = Integer.valueOf(103);
        kotlin.TuplesKt.to(v5_1, "BUSY_OTHER_CLIENT");
        kotlin.Pair v7_1 = Integer.valueOf(104);
        kotlin.Pair v8_1 = kotlin.TuplesKt.to(v7_1, "BUSY_AI_TASK");
        kotlin.Pair v9_1 = Integer.valueOf(105);
        kotlin.TuplesKt.to(v9_1, "BUSY_OTHER_RECORD_TYPE");
        kotlin.Pair v11_1 = Integer.valueOf(201);
        kotlin.Pair v12_1 = kotlin.TuplesKt.to(v11_1, "EARPHONE_DISCONNECTED");
        kotlin.Pair v13_1 = Integer.valueOf(202);
        kotlin.TuplesKt.to(v13_1, "EARPHONE_NOT_AUTHED");
        kotlin.Pair v15_1 = Integer.valueOf(203);
        kotlin.Pair v16 = v2_42;
        Integer v2_36 = kotlin.TuplesKt.to(v15_1, "BLUETOOTH_OFF");
        Integer v31 = v1_11;
        Integer v1_45 = Integer.valueOf(204);
        kotlin.Pair v17_1 = v2_36;
        kotlin.TuplesKt.to(v1_45, "CALL_BT_NOT_CONNECTED");
        Integer v32 = v1_45;
        Integer v1_46 = Integer.valueOf(205);
        Integer v2_40 = kotlin.TuplesKt.to(v1_46, "NOT_IN_CALL");
        Integer v33 = v1_46;
        Integer v1_47 = Integer.valueOf(206);
        kotlin.Pair v19_1 = v2_40;
        Integer v2_43 = kotlin.TuplesKt.to(v1_47, "EARPHONE_MODE_INACTIVE");
        Integer v34 = v1_47;
        Integer v1_48 = Integer.valueOf(207);
        kotlin.Pair v20_1 = v2_43;
        Integer v2_45 = kotlin.TuplesKt.to(v1_48, "UNSUPPORTED");
        Integer v35 = v1_48;
        Integer v1_49 = Integer.valueOf(208);
        kotlin.Pair v21_1 = v2_45;
        kotlin.TuplesKt.to(v1_49, "IN_CALL");
        Integer v36 = v1_49;
        Integer v1_0 = Integer.valueOf(209);
        kotlin.TuplesKt.to(v1_0, "CALL_AUDIO_NOT_ON_EARPHONE");
        Integer v37 = v1_0;
        Integer v1_1 = Integer.valueOf(210);
        Integer v2_3 = kotlin.TuplesKt.to(v1_1, "CHANNEL_NOT_APPLICABLE");
        Integer v38 = v1_1;
        Integer v1_2 = Integer.valueOf(301);
        kotlin.Pair v24_1 = v2_3;
        Integer v2_5 = kotlin.TuplesKt.to(v1_2, "PREEMPTED_BY_AI_CALL");
        Integer v39 = v1_2;
        Integer v1_4 = Integer.valueOf(302);
        kotlin.Pair v25_1 = v2_5;
        Integer v2_7 = kotlin.TuplesKt.to(v1_4, "CALL_ENDED");
        Integer v40 = v1_4;
        Integer v1_5 = Integer.valueOf(303);
        kotlin.Pair v26_1 = v2_7;
        kotlin.TuplesKt.to(v1_5, "EARPHONE_LOST");
        Integer v41 = v1_5;
        Integer v1_6 = Integer.valueOf(304);
        Integer v2_11 = kotlin.TuplesKt.to(v1_6, "CALL_STARTED");
        Integer v42 = v1_6;
        Integer v1_7 = Integer.valueOf(401);
        kotlin.Pair v28_1 = v2_11;
        Integer v2_13 = kotlin.TuplesKt.to(v1_7, "SCOPE_DENIED");
        Integer v43 = v1_7;
        Integer v1_9 = Integer.valueOf(402);
        kotlin.Pair v29_1 = v2_13;
        Integer v2_15 = kotlin.TuplesKt.to(v1_9, "INVALID_SESSION");
        Integer v44 = v1_9;
        Integer v1_10 = Integer.valueOf(403);
        kotlin.Pair v30_1 = v2_15;
        Integer v2_17 = kotlin.TuplesKt.to(v1_10, "CLIENT_NOT_ALLOWED");
        Integer v46 = v1_10;
        Integer v1_12 = Integer.valueOf(404);
        kotlin.Pair v45_1 = v2_17;
        kotlin.TuplesKt.to(v1_12, "CLIENT_API_TOO_OLD");
        Integer v48 = v1_12;
        Integer v1_13 = Integer.valueOf(405);
        Integer v2_21 = kotlin.TuplesKt.to(v1_13, "INVALID_ARGUMENT");
        Integer v50 = v1_13;
        Integer v1_14 = Integer.valueOf(406);
        kotlin.Pair v49_1 = v2_21;
        Integer v2_23 = kotlin.TuplesKt.to(v1_14, "HOST_NOT_CONNECTED");
        Integer v52 = v1_14;
        Integer v1_15 = Integer.valueOf(501);
        kotlin.Pair v51_1 = v2_23;
        Integer v2_25 = kotlin.TuplesKt.to(v1_15, "DEVICE_REJECTED");
        Integer v54 = v1_15;
        Integer v1_16 = Integer.valueOf(502);
        kotlin.Pair v53_1 = v2_25;
        kotlin.TuplesKt.to(v1_16, "DEVICE_TIMEOUT");
        Integer v56 = v1_16;
        Integer v1_17 = Integer.valueOf(599);
        kotlin.Pair v23 = v30_1;
        Integer v57_1 = v1_17;
        Integer v1_18 = v5_1;
        Integer v58 = v7_1;
        kotlin.Pair v6 = v8_1;
        Integer v59 = v9_1;
        Integer v60 = v11_1;
        kotlin.Pair v8 = v12_1;
        Integer v61 = v13_1;
        Integer v62 = v15_1;
        kotlin.Pair v10 = v17_1;
        kotlin.Pair v12 = v19_1;
        kotlin.Pair v13 = v20_1;
        kotlin.Pair v14 = v21_1;
        kotlin.Pair v17 = v24_1;
        kotlin.Pair v18 = v25_1;
        kotlin.Pair v19 = v26_1;
        kotlin.Pair v21 = v28_1;
        kotlin.Pair v22 = v29_1;
        kotlin.Pair v24 = v45_1;
        kotlin.Pair v26 = v49_1;
        kotlin.Pair v27 = v51_1;
        kotlin.Pair v28 = v53_1;
        com.yunke.earphonehub.HubReason.NAMES = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v16, kotlin.TuplesKt.to(v1_17, "INTERNAL_ERROR")}));
        kotlin.Pair v3 = kotlin.TuplesKt.to(v0_2, "AI外呼正在处理通话，耳机暂不可用");
        kotlin.TuplesKt.to(v31, "AI外呼通话刚结束，耳机正在收尾");
        kotlin.TuplesKt.to(v1_18, "按键焦点被其他应用持有");
        kotlin.TuplesKt.to(v58, "AI外呼批量任务进行中");
        kotlin.TuplesKt.to(v59, "耳机正在进行另一种录音");
        kotlin.TuplesKt.to(v60, "AI耳机未连接");
        kotlin.TuplesKt.to(v61, "AI耳机鉴权未完成");
        kotlin.TuplesKt.to(v62, "手机蓝牙未开启");
        kotlin.TuplesKt.to(v32, "AI耳机未连接手机通话蓝牙");
        kotlin.TuplesKt.to(v33, "当前没有通话，无法通话录音");
        kotlin.TuplesKt.to(v34, "AI外呼APP 未切换到 AI耳机模式");
        kotlin.TuplesKt.to(v35, "当前固件或版本不支持");
        kotlin.TuplesKt.to(v36, "通话中不能环境录音");
        kotlin.TuplesKt.to(v37, "通话声音不在耳机上");
        kotlin.TuplesKt.to(v38, "该录音类型没有所申请的声道");
        kotlin.TuplesKt.to(v39, "AI外呼接管了通话，已停止你的录音");
        kotlin.TuplesKt.to(v40, "通话已结束");
        kotlin.TuplesKt.to(v41, "AI耳机连接断开");
        kotlin.TuplesKt.to(v42, "来电或拨号，环境录音已停止");
        kotlin.TuplesKt.to(v43, "未授予该能力");
        kotlin.TuplesKt.to(v44, "会话无效或已过期");
        kotlin.TuplesKt.to(v46, "调用方不在白名单");
        kotlin.TuplesKt.to(v48, "SDK 版本过低");
        kotlin.TuplesKt.to(v50, "参数不合法");
        kotlin.TuplesKt.to(v52, "未连接到 AI外呼APP");
        kotlin.TuplesKt.to(v54, "耳机拒绝开启录音");
        kotlin.TuplesKt.to(v56, "耳机无应答");
        com.yunke.earphonehub.HubReason.MESSAGES = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v3, kotlin.TuplesKt.to(v57_1, "服务内部错误")}));
        return;
    }

    private HubReason()
    {
        return;
    }

    public final int category(int p1)
    {
        int v1_1 = (p1 / 100);
        this = 1;
        if (v1_1 != 1) {
            this = 2;
            if (v1_1 != 2) {
                this = 3;
                if (v1_1 != 3) {
                    this = 4;
                    if (v1_1 != 4) {
                        this = 5;
                        if (v1_1 != 5) {
                            this = 0;
                        }
                    }
                }
            }
        }
        return this;
    }

    public final String defaultMessage(int p3)
    {
        String v0_2 = ((String) com.yunke.earphonehub.HubReason.MESSAGES.get(Integer.valueOf(p3)));
        if (v0_2 != null) {
            return v0_2;
        } else {
            String v2_7 = this.category(p3);
            if (v2_7 == 1) {
                return "耳机正忙，请稍后再试";
            } else {
                if (v2_7 == 2) {
                    return "当前条件下不可用";
                } else {
                    if (v2_7 == 3) {
                        return "资源已被收回";
                    } else {
                        if (v2_7 == 4) {
                            return "无权限或会话无效";
                        } else {
                            if (v2_7 == 5) {
                                return "耳机执行失败";
                            } else {
                                return "";
                            }
                        }
                    }
                }
            }
        }
    }

    public final String name(int p2)
    {
        String v1_2 = ((String) com.yunke.earphonehub.HubReason.NAMES.get(Integer.valueOf(p2)));
        if (v1_2 == null) {
            v1_2 = ee.f(p2, "UNKNOWN_");
        }
        return v1_2;
    }
}
