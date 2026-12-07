package com.yunke.helper.umeng;
public class a {
    private static int a;

    static a()
    {
        return;
    }

    public a()
    {
        return;
    }

    private static void a(String p1, android.content.Context p2)
    {
        com.yunke.common.net.d.with().k0(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.umeng.a$b(p1));
        return;
    }

    private static String b(String p3)
    {
        try {
            String v3_5 = new org.json.JSONObject(p3).getJSONObject("body").toString();
        } catch (org.json.JSONException) {
            com.yunke.util.LogUtils.a.c("body====fffff");
            return "";
        }
        if (android.text.TextUtils.isEmpty(v3_5)) {
            return "";
        } else {
            String v1_1 = new StringBuilder();
            v1_1.append("--解析出来的BODY： ");
            v1_1.append(v3_5);
            com.yunke.util.LogUtils.a.c(v1_1.toString());
            return v3_5;
        }
    }

    private static com.yunke.common.net.entity.MqttTaskEntity c(String p2, com.umeng.message.entity.UMessage p3)
    {
        String v2_6;
        com.yunke.common.net.entity.MqttTaskEntity v0_1 = new com.yunke.common.net.entity.MqttTaskEntity();
        v0_1.setPushType(p2);
        v0_1.setTaskType(com.yunke.helper.umeng.a.g(p3, "taskType", ""));
        v0_1.setTaskKey(com.yunke.helper.umeng.a.g(p3, "taskKey", ""));
        v0_1.setCondition(com.yunke.helper.umeng.a.g(p3, "isCondition", ""));
        if (!android.text.TextUtils.isEmpty(p3.text)) {
            v2_6 = p3.text;
        } else {
            v2_6 = "";
        }
        String v2_9;
        v0_1.setText(v2_6);
        if (!android.text.TextUtils.isEmpty(p3.title)) {
            v2_9 = p3.title;
        } else {
            v2_9 = "";
        }
        v0_1.setTitle(v2_9);
        v0_1.setTaskTypeQ(com.yunke.helper.umeng.a.g(p3, "taskTypeQ", ""));
        return v0_1;
    }

    private static void d()
    {
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("2")).enqueue(new com.yunke.helper.umeng.a$d());
        return;
    }

    private static void e()
    {
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("1")).enqueue(new com.yunke.helper.umeng.a$c());
        return;
    }

    public static void f(android.content.Context p16, String p17)
    {
        try {
            String v2_1 = new android.content.Intent();
            int v3_9 = new android.os.Bundle();
            int v4_0 = new com.umeng.message.entity.UMessage(new org.json.JSONObject(p17));
            android.content.Intent v5_0 = "";
            android.content.Intent v6_7 = v4_0.extra;
        } catch (android.app.Notification v0_11) {
            String v1_46 = new StringBuilder();
            v1_46.append("--------------received umeng message in PushService ");
            v1_46.append(v0_11.getMessage());
            com.yunke.util.j.d(v1_46.toString());
            v0_11.getMessage();
            return;
        }
        if (v6_7 != null) {
            v5_0 = ((String) v6_7.get("PushType"));
        }
        String v1_24;
        v2_1.setFlags(268435456);
        int v8 = 0;
        if (android.text.TextUtils.isEmpty(v5_0)) {
            v1_24 = 0;
            v8 = 1;
        } else {
            android.content.Intent v6_1;
            switch (v5_0.hashCode()) {
                case -1730159227:
                    if (!v5_0.equals("qr_material")) {
                        v6_1 = -1;
                    } else {
                        v6_1 = 2;
                    }
                case -1514934801:
                    if (!v5_0.equals("wx_task_del")) {
                    } else {
                        v6_1 = 10;
                    }
                    break;
                case -1476961789:
                    if (!v5_0.equals("wxz_wx_moment_reply")) {
                    } else {
                        v6_1 = 14;
                    }
                    break;
                case -1358624275:
                    if (!v5_0.equals("wxz_remote_push")) {
                    } else {
                        v6_1 = 13;
                    }
                    break;
                case -1084094216:
                    if (!v5_0.equals("wxPopMsgReplay")) {
                    } else {
                        v6_1 = 11;
                    }
                    break;
                case -873346747:
                    if (!v5_0.equals("messageList")) {
                    } else {
                        v6_1 = 6;
                    }
                    break;
                case -549275206:
                    if (!v5_0.equals("WLL_VOICE_TASK")) {
                    } else {
                        v6_1 = 17;
                    }
                    break;
                case 107332:
                    if (!v5_0.equals("log")) {
                    } else {
                        v6_1 = 9;
                    }
                    break;
                case 282034614:
                    if (!v5_0.equals("wx_task_push")) {
                    } else {
                        v6_1 = 1;
                    }
                    break;
                case 437715764:
                    if (!v5_0.equals("wxz_wechat_message")) {
                    } else {
                        v6_1 = 12;
                    }
                    break;
                case 492063641:
                    if (!v5_0.equals("wxzPhrasery")) {
                    } else {
                        v6_1 = 16;
                    }
                    break;
                case 572860164:
                    if (!v5_0.equals("taskExpire")) {
                    } else {
                        v6_1 = 8;
                    }
                    break;
                case 927693076:
                    if (!v5_0.equals("taskReward")) {
                    } else {
                        v6_1 = 5;
                    }
                    break;
                case 1137249204:
                    if (!v5_0.equals("wx_task_push_do")) {
                    } else {
                        v6_1 = 4;
                    }
                    break;
                case 1546571490:
                    if (!v5_0.equals("deleteWxPhone")) {
                    } else {
                        v6_1 = 7;
                    }
                    break;
                case 1596574166:
                    if (!v5_0.equals("transmit_material")) {
                    } else {
                        v6_1 = 0;
                    }
                    break;
                case 1741620160:
                    if (!v5_0.equals("sensitive_words")) {
                    } else {
                        v6_1 = 3;
                    }
                    break;
                case 1890940216:
                    if (!v5_0.equals("wxzKeywordsAutoReply")) {
                    } else {
                        v6_1 = 15;
                    }
                    break;
                default:
            }
            switch (v6_1) {
                case 1:
                    com.yunke.helper.mqtt.MqttPushReceiver.a.D("wx_task_push", com.yunke.util.GsonUtils.a.d(com.yunke.helper.umeng.a.c("wx_task_push", v4_0)), 0);
                    v1_24 = 0;
                    break;
                case 4:
                    com.yunke.helper.umeng.a.a(v5_0, p16);
                    return;
                case 5:
                    v2_1.setClass(p16, com.yunke.helper.ui.newMain.NewMainActivity);
                    v2_1.putExtra("pushType", 2);
                    v2_1.putExtra("messageType", 1);
                    break;
                case 6:
                    v2_1.setClass(p16, com.yunke.helper.ui.newMain.NewMainActivity);
                    v2_1.putExtra("pushType", 2);
                    v2_1.putExtra("messageType", 2);
                    break;
                case 7:
                    String v1_31 = ((java.util.List) new com.google.gson.Gson().fromJson(((String) v4_0.extra.get("phones")), new com.yunke.helper.umeng.a$a().getType()));
                    new com.google.gson.Gson().toJson(v1_31);
                    if ((v1_31 == null) || (v1_31.size() <= 0)) {
                    } else {
                        com.yunke.common.utils.b0.s("delete_wx_phone", new com.google.gson.Gson().toJson(v1_31));
                    }
                    break;
                case 8:
                    com.yunke.helper.mqtt.MqttPushReceiver.a.D("taskExpire", com.yunke.util.GsonUtils.a.d(com.yunke.helper.umeng.a.c("taskExpire", v4_0)), 0);
                    break;
                case 9:
                    android.content.Intent v5_27 = ((String) v4_0.extra.get("logType"));
                    android.content.Intent v6_26 = new android.content.Intent(p16, com.yunke.helper.service.PushYunkeLogService);
                    v6_26.putExtra("logType", v5_27);
                    p16.startService(v6_26);
                    break;
                case 10:
                    com.yunke.helper.mqtt.MqttPushReceiver.a.D("wx_task_del", com.yunke.util.GsonUtils.a.d(com.yunke.helper.umeng.a.c("wx_task_del", v4_0)), 0);
                    break;
                case 11:
                    String v1_21 = com.yunke.util.LogUtils.a;
                    v1_21.c("这个也当作删除走，不去刷新接口了");
                    android.content.Intent v5_20 = new org.json.JSONObject(String.valueOf(v4_0.getRaw())).getJSONObject("body").toString();
                    if (android.text.TextUtils.isEmpty(v5_20)) {
                        v1_21.c("body====null");
                        v1_24 = 1;
                    } else {
                        v1_21.c("body去发送---");
                        com.yunke.helper.ui.notificationAuto.NotificationHelper.a.e(p16, v5_20);
                    }
                    break;
                case 12:
                    com.yunke.util.j.d("企业微信自动回复消息");
                    com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.j(p16, com.yunke.login.l0.C().getUserId(), 0);
                    break;
                case 13:
                    com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.k();
                    break;
                case 14:
                    android.content.Intent v5_6 = new StringBuilder();
                    v5_6.append("---msg.custom---");
                    v5_6.append(v4_0.custom);
                    com.yunke.util.LogUtils.a.c(v5_6.toString());
                    if (android.text.TextUtils.isEmpty(v4_0.custom)) {
                    } else {
                        String v1_16 = ((com.yunke.common.net.entity.BatchIdEntity) new com.google.gson.Gson().fromJson(v4_0.custom, com.yunke.common.net.entity.BatchIdEntity));
                        if (v1_16 == null) {
                        } else {
                            String v1_17 = v1_16.getBatchId();
                            if (android.text.TextUtils.isEmpty(v1_17)) {
                            } else {
                                android.content.Intent v5_12 = new android.content.Intent(p16, com.yunke.helper.service.PushSnsContentService);
                                v5_12.putExtra("type", "1");
                                v5_12.putExtra("batchId", v1_17);
                                p16.startService(v5_12);
                            }
                        }
                    }
                    break;
                case 15:
                    p16.startService(new android.content.Intent(p16, com.yunke.helper.service.BackgroundRefreshKeyWordService));
                    break;
                case 16:
                    if (!android.text.TextUtils.isEmpty(v4_0.custom)) {
                        String v1_6 = ((com.yunke.common.net.entity.ScriptLibraryYmEntity) new com.google.gson.Gson().fromJson(v4_0.custom, com.yunke.common.net.entity.ScriptLibraryYmEntity));
                        if (v1_6 != null) {
                            android.content.Intent v5_2 = v1_6.getId();
                            if (!android.text.TextUtils.isEmpty(v5_2)) {
                                android.content.Intent v6_11 = new android.content.Intent(p16, com.yunke.helper.service.ScriptLibrarySyncService);
                                v6_11.putExtra("id", v5_2);
                                v6_11.putExtra("type", v1_6.getSubType());
                                p16.startService(v6_11);
                            }
                        }
                    }
                default:
            }
            return;
        }
        if (v8 != 0) {
            if (v1_24 == null) {
                String v1_36 = new android.content.Intent(p16, com.yunke.helper.service.BackgroundRefreshService);
                v1_36.putExtra("configType", 1);
                p16.startService(v1_36);
            }
            if ((android.text.TextUtils.isEmpty(v4_0.text)) || (android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId()))) {
                return;
            } else {
                v2_1.putExtras(v3_9);
                String v1_44 = ((android.app.NotificationManager) p16.getSystemService("notification"));
                android.app.Notification v0_9 = new androidx.core.app.NotificationCompat$Builder(p16, "notify").setAutoCancel(1).setTicker(v4_0.ticker).setContentTitle(v4_0.title).setSmallIcon(2131232379).setContentText(v4_0.text).setContentIntent(android.app.PendingIntent.getActivity(p16, com.yunke.helper.umeng.a.a, v2_1, 134217728)).setDefaults(1).setWhen(System.currentTimeMillis()).build();
                if (v1_44 == null) {
                    return;
                } else {
                    String v2_4 = com.blankj.utilcode.util.h.l();
                    int v3_7 = com.yunke.helper.umeng.a.a;
                    com.yunke.helper.umeng.a.a = (v3_7 + 1);
                    v1_44.notify(v2_4, v3_7, v0_9);
                    return;
                }
            }
        } else {
            com.yunke.util.j.d("当前不需要展示，直接退出");
            return;
        }
    }

    private static String g(com.umeng.message.entity.UMessage p0, String p1, String p2)
    {
        String v0_1 = p0.extra;
        if (v0_1 != null) {
            String v0_3 = ((String) v0_1.get(p1));
            if (!android.text.TextUtils.isEmpty(v0_3)) {
                return v0_3;
            }
        }
        return p2;
    }
}
