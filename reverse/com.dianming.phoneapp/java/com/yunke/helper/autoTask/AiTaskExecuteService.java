package com.yunke.helper.autoTask;
public final class AiTaskExecuteService extends android.app.IntentService {
    public static final com.yunke.helper.autoTask.AiTaskExecuteService$Companion a = None;
    public static final int b = 0;
    private static final String c = "AiTaskExecuteService";
    private static final String d = "aiTaskEntity";
    private static final String e = "isFromMqtt";

    static AiTaskExecuteService()
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.a = new com.yunke.helper.autoTask.AiTaskExecuteService$Companion(0);
        return;
    }

    public AiTaskExecuteService()
    {
        super(com.yunke.helper.autoTask.AiTaskExecuteService.getSimpleName());
        return;
    }

    private final void A(com.yunke.repository.model.PublishScriptPayload p4, boolean p5)
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            com.yunke.helper.task.TaskId.get().mTaskKey = p4.getTaskKey();
            com.yunke.helper.a0.n().J(0, new com.yunke.helper.autoTask.c(p5, p4), 0, 1);
            return;
        } else {
            int v4_2 = p4.getTaskKey();
            int v5_3 = new StringBuilder();
            v5_3.append("当前有脚本在执行，跳过抖音/小红书发布 taskKey=");
            v5_3.append(v4_2);
            com.yunke.util.j.c("AiTaskExecuteService", v5_3.toString());
            return;
        }
    }

    private static final void B(boolean p2, com.yunke.repository.model.PublishScriptPayload p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$payload");
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        if (p2 == null) {
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_SEND");
            com.yunke.helper.script.Script.a.M(new com.yunke.helper.autoTask.AiTaskExecuteService$c(p3), "笔记发布");
            return;
        } else {
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_SEND");
            com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskExecuteService$b(p3), "发短视频");
            return;
        }
    }

    public static synthetic void a(com.yunke.helper.autoTask.AiTaskExecuteService p0, String p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.p(p0, p1, p2);
        return;
    }

    public static synthetic void b(String p0, int p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.n(p0, p1, p2);
        return;
    }

    public static synthetic void c(boolean p0, com.yunke.repository.model.PublishScriptPayload p1)
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.B(p0, p1);
        return;
    }

    public static final synthetic void d(com.yunke.helper.autoTask.AiTaskExecuteService p0, String p1, int p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        p0.m(p1, p2, p3);
        return;
    }

    public static final synthetic void e(com.yunke.helper.autoTask.AiTaskExecuteService p0, String p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        p0.o(p1, p2);
        return;
    }

    public static final synthetic void f(com.yunke.helper.autoTask.AiTaskExecuteService p0, com.yunke.repository.model.PublishScriptPayload p1, boolean p2)
    {
        p0.A(p1, p2);
        return;
    }

    private final com.yunke.repository.model.PublishScriptPayload g(com.yunke.helper.mqtt.AiTaskEntity p17, boolean p18)
    {
        String v4_0;
        String v4_2 = p17.n();
        if (v4_2 == null) {
            v4_0 = "";
        } else {
            v4_0 = kotlin.text.StringsKt.trim(v4_2).toString();
            if (v4_0 == null) {
            }
        }
        if (!kotlin.text.StringsKt.startsWith$default(v4_0, "{", 0, 2, 0)) {
            if (p17.s().length() != 0) {
                String v9_1;
                Exception v0_8 = this.i(p17, p18);
                String v7_2 = p17.v();
                String v8_1 = com.yunke.util.GsonUtils.a.d(v0_8);
                Exception v0_9 = p17.n();
                if (v0_9 != null) {
                    v9_1 = v0_9;
                } else {
                    v9_1 = "";
                }
                return new com.yunke.repository.model.PublishScriptPayload(v7_2, v8_1, v9_1, 1, p17.s());
            } else {
                Exception v0_10 = p17.v();
                String v2_6 = new StringBuilder();
                v2_6.append("抖音/小红书发布 remark(媒体URL) 为空且 content 非脚本 JSON，无法执行 taskKey=");
                v2_6.append(v0_10);
                com.yunke.util.j.c("AiTaskExecuteService", v2_6.toString());
                return 0;
            }
        } else {
            String v4_4 = com.google.gson.JsonParser.parseString(v4_0).getAsJsonObject();
            if ((!v4_4.has("taskKey")) || (v4_4.get("taskKey").isJsonNull())) {
                v4_4.addProperty("taskKey", p17.v());
            } else {
                String v5_5 = v4_4.get("taskKey").getAsString();
                if (v5_5 == null) {
                } else {
                    if (v5_5.length() == 0) {
                    }
                }
            }
            if (p18) {
                if (!v4_4.has("type")) {
                    v4_4.addProperty("type", "3");
                }
                if (!v4_4.has("condition")) {
                    v4_4.addProperty("condition", "{\"location\":\"\",\"cover\":\"\"}");
                }
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "root");
            String v15 = this.u(v4_4);
            String v11_0 = v4_4.get("taskKey").getAsString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_0, "root.get(\"taskKey\").asString");
            String v2_0 = p17;
            try {
                return new com.yunke.repository.model.PublishScriptPayload(v11_0, com.yunke.util.GsonUtils.a.d(v4_4), this.j(v4_4, p17), this.h(v4_4), v15);
            } catch (Exception v0_3) {
                String v2_1 = v2_0.v();
                Exception v0_4 = v0_3.getMessage();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("content 按脚本 JSON 解析失败 taskKey=");
                v3_1.append(v2_1);
                v3_1.append(" ");
                v3_1.append(v0_4);
                com.yunke.util.j.c("AiTaskExecuteService", v3_1.toString());
                return 0;
            }
        }
    }

    private final int h(com.google.gson.JsonObject p3)
    {
        int v3_2 = p3.getAsJsonArray("pics");
        if (v3_2 != 0) {
            if (v3_2.size() <= 0) {
                return 1;
            } else {
                return v3_2.size();
            }
        } else {
            return 1;
        }
    }

    private final com.google.gson.JsonObject i(com.yunke.helper.mqtt.AiTaskEntity p5, boolean p6)
    {
        if (p6 == null) {
            com.google.gson.JsonObject v6_4 = new com.google.gson.JsonObject();
            v6_4.addProperty("taskKey", p5.v());
            v6_4.addProperty("remark", "");
            v6_4.addProperty("title", "");
            v6_4.addProperty("topic", "");
            v6_4.addProperty("location", "");
            return v6_4;
        } else {
            com.google.gson.JsonObject v6_2 = new com.google.gson.JsonObject();
            v6_2.addProperty("taskKey", p5.v());
            v6_2.addProperty("remark", "");
            v6_2.addProperty("topic", "");
            v6_2.addProperty("type", "3");
            v6_2.addProperty("condition", "{\"location\":\"\",\"cover\":\"\"}");
            return v6_2;
        }
    }

    private final String j(com.google.gson.JsonObject p4, com.yunke.helper.mqtt.AiTaskEntity p5)
    {
        String v0_1;
        String v0_2 = p4.get("remark");
        String v1 = 0;
        if (v0_2 == null) {
            v0_1 = 0;
        } else {
            if (!v0_2.isJsonPrimitive()) {
                v0_2 = 0;
            }
            if (v0_2 == null) {
            } else {
                v0_1 = v0_2.getAsString();
            }
        }
        String v4_1 = p4.get("content");
        if (v4_1 != null) {
            if (!v4_1.isJsonPrimitive()) {
                v4_1 = 0;
            }
            if (v4_1 != null) {
                v1 = v4_1.getAsString();
            }
        }
        if ((v0_1 == null) || ((v0_1.length() == 0) || (this.v(v0_1)))) {
            if ((v1 == null) || ((v1.length() == 0) || (this.v(v1)))) {
                String v4_6 = p5.n();
                if (v4_6 == null) {
                    v4_6 = "";
                }
                return v4_6;
            } else {
                return v1;
            }
        } else {
            return v0_1;
        }
    }

    private final String k(String p5)
    {
        String v5_1 = p5.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if ((!kotlin.text.StringsKt.endsWith$default(v5_1, ".png", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v5_1, ".jpg", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v5_1, ".jpeg", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v5_1, ".gif", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(v5_1, ".webp", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(v5_1, ".bmp", 0, 2, 0))))))) {
            return "video";
        } else {
            return "image";
        }
    }

    private final void l(com.yunke.helper.mqtt.AiTaskEntity p3)
    {
        com.yunke.repository.model.PublishScriptPayload v3_1 = this.g(p3, 1);
        if (v3_1 != null) {
            this.x();
            com.yunke.common.util.a.b(this, "准备进行抖音发布，请稍等");
            this.y(v3_1, 1);
            return;
        } else {
            return;
        }
    }

    private final void m(String p3, int p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            com.yunke.helper.a0.n().J(0, new com.yunke.helper.autoTask.b(p3, p4, p5), 0, 1);
            return;
        } else {
            com.yunke.util.j.c("AiTaskExecuteService", "当前有脚本在执行，跳过本次执行---");
            return;
        }
    }

    private static final void n(String p13, int p14, com.yunke.common.net.entity.TaskEntity p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "$taskEntity");
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        com.yunke.helper.task.m4.d2(0, p13, p14, 1, "", 1, 0, 0, 0, p15, 1);
        return;
    }

    private final void o(String p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            com.yunke.helper.task.TaskId.get().mTaskKey = p5.getTaskKey();
            com.yunke.helper.a0.n().J(0, new com.yunke.helper.autoTask.d(this, p4, p5), 0, 1);
            return;
        } else {
            com.yunke.util.j.c("AiTaskExecuteService", "当前有脚本在执行，跳过本次执行---");
            return;
        }
    }

    private static final void p(com.yunke.helper.autoTask.AiTaskExecuteService p12, String p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$taskEntity");
        com.yunke.helper.task.TaskId.get().mTaskToggle = 1;
        com.yunke.helper.task.m4.Z1(p12.getApplicationContext(), p13, 1, 1, "", 1, 0, 0, p14, 1);
        return;
    }

    private final void q(com.yunke.helper.mqtt.AiTaskEntity p7)
    {
        com.yunke.repository.model.TiktokTaskConfigModel v1 = this.w(p7);
        if (v1 != null) {
            this.x();
            com.yunke.helper.autoTask.AiNetUtil.a.a(v1, p7.v(), "1", 0, new com.yunke.helper.autoTask.AiTaskExecuteService$executeTokerTiktokVideo$1());
            return;
        } else {
            return;
        }
    }

    private final void r(com.yunke.helper.mqtt.AiTaskEntity p7)
    {
        String v0 = p7.n();
        java.util.ArrayList v1_0 = "";
        if (v0 == null) {
            v0 = "";
        }
        com.yunke.common.net.entity.TaskEntity v2_2 = p7.s();
        if (v2_2 != null) {
            v1_0 = v2_2;
        }
        int v7_1 = p7.v();
        com.yunke.common.net.entity.TaskEntity v2_1 = new com.yunke.common.net.entity.TaskEntity();
        v2_1.setTaskKey(v7_1);
        if (v1_0.length() > 0) {
            v2_1.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType());
            v2_1.setContent(v1_0);
        }
        this.x();
        com.yunke.common.util.a.b(this, "准备进行朋友圈发送，请稍等");
        kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.autoTask.AiTaskExecuteService$a(0), 1, 0);
        if (v1_0.length() != 0) {
            java.util.ArrayList v1_2 = kotlin.collections.CollectionsKt.arrayListOf(new com.yunke.common.net.entity.DownloadModel[] {new com.yunke.common.net.entity.DownloadModel(v1_0, "image")}));
            android.content.Context v4_2 = this.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "applicationContext");
            com.yunke.service.DownloadResourcesService.e.f(v4_2, 0, v1_2, new com.yunke.helper.autoTask.AiTaskExecuteService$executeWechatMoments$2(v7_1, v2_1, this, v0));
            return;
        } else {
            this.o(v0, v2_1);
            return;
        }
    }

    private final void s(com.yunke.helper.mqtt.AiTaskEntity p7)
    {
        com.yunke.repository.model.TiktokTaskConfigModel v1 = this.w(p7);
        if (v1 != null) {
            this.x();
            com.yunke.helper.autoTask.AiNetUtil.a.a(v1, p7.v(), "5", 0, new com.yunke.helper.autoTask.AiTaskExecuteService$executeXhsExtensionGuest$1());
            return;
        } else {
            return;
        }
    }

    private final void t(com.yunke.helper.mqtt.AiTaskEntity p3)
    {
        com.yunke.repository.model.PublishScriptPayload v3_1 = this.g(p3, 0);
        if (v3_1 != null) {
            this.x();
            com.yunke.common.util.a.b(this, "准备进行小红书发布，请稍等");
            this.y(v3_1, 0);
            return;
        } else {
            return;
        }
    }

    private final String u(com.google.gson.JsonObject p5)
    {
        String v0_5 = kotlin.collections.CollectionsKt.listOf(new String[] {"content", "remark", "urlContent", "videoUrl"})).iterator();
        while (v0_5.hasNext()) {
            boolean v1_8 = p5.get(((String) v0_5.next()));
            if ((v1_8) && (v1_8.isJsonPrimitive())) {
                boolean v1_9 = v1_8.getAsString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "s");
                if ((v1_9.length() > 0) && (this.v(v1_9))) {
                    return v1_9;
                }
            }
        }
        String v5_1 = p5.getAsJsonArray("pics");
        if (v5_1 != null) {
            if ((v5_1.size() > 0) && (v5_1.get(0).isJsonPrimitive())) {
                String v5_3 = v5_1.get(0).getAsString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "s");
                if ((v5_3.length() > 0) && (this.v(v5_3))) {
                    return v5_3;
                }
            }
            return "";
        } else {
            return "";
        }
    }

    private final boolean v(String p5)
    {
        int v5_3 = p5.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if ((!kotlin.text.StringsKt.startsWith$default(v5_3, "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v5_3, "https://", 0, 2, 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final com.yunke.repository.model.TiktokTaskConfigModel w(com.yunke.helper.mqtt.AiTaskEntity p6)
    {
        String v0_0 = p6.n();
        if (v0_0 == null) {
            v0_0 = "";
        }
        if (v0_0.length() != 0) {
            try {
                return ((com.yunke.repository.model.TiktokTaskConfigModel) com.yunke.util.GsonUtils.a.a(v0_0, com.yunke.repository.model.TiktokTaskConfigModel));
            } catch (String v0_3) {
                String v6_1 = p6.v();
                String v0_4 = v0_3.getMessage();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("解析 TiktokTaskConfigModel 失败 taskKey=");
                v1_1.append(v6_1);
                v1_1.append(" ");
                v1_1.append(v0_4);
                com.yunke.util.j.c("AiTaskExecuteService", v1_1.toString());
                return 0;
            }
        } else {
            String v6_4 = p6.v();
            String v0_6 = new StringBuilder();
            v0_6.append("拓客任务 content 为空，无法解析 TiktokTaskConfigModel taskKey=");
            v0_6.append(v6_4);
            com.yunke.util.j.c("AiTaskExecuteService", v0_6.toString());
            return 0;
        }
    }

    private final void x()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script v0_2 = com.yunke.helper.script.Script.a;
        v0_2.y(0);
        v0_2.x(0);
        return;
    }

    private final void y(com.yunke.repository.model.PublishScriptPayload p5, boolean p6)
    {
        java.util.ArrayList v0_0 = p5.getMediaUrlToDownload();
        if ((v0_0.length() != 0) && (this.v(v0_0))) {
            java.util.ArrayList v0_2 = kotlin.collections.CollectionsKt.arrayListOf(new com.yunke.common.net.entity.DownloadModel[] {new com.yunke.common.net.entity.DownloadModel(v0_0, this.k(v0_0))}));
            android.content.Context v2_1 = this.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "applicationContext");
            com.yunke.service.DownloadResourcesService.e.f(v2_1, 0, v0_2, new com.yunke.helper.autoTask.AiTaskExecuteService$runPublishWithDownload$1(p5, this, p6));
            return;
        } else {
            this.A(p5, p6);
            return;
        }
    }

    public static final void z(com.yunke.helper.mqtt.AiTaskEntity p1, boolean p2)
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.a.a(p1, p2);
        return;
    }

    protected void onHandleIntent(android.content.Intent p11)
    {
        if (p11 != null) {
            if (com.yunke.util.TaskGlobalTimesManager.p(com.yunke.util.TaskGlobalTimesManager.a, "key_ai_task_execute_start_time", 10, 0, 4, 0)) {
                com.yunke.util.j.a("AiTaskExecuteService", "时间正常，正常进入执行");
                String v11_7 = p11.getStringExtra("aiTaskEntity");
                if (!android.text.TextUtils.isEmpty(v11_7)) {
                    try {
                        String v11_9 = ((com.yunke.helper.mqtt.AiTaskEntity) com.yunke.util.GsonUtils.a.a(v11_7, com.yunke.helper.mqtt.AiTaskEntity));
                    } catch (StringBuilder v0_6) {
                        String v11_11 = v0_6.getMessage();
                        StringBuilder v0_8 = new StringBuilder();
                        v0_8.append("解析 AiTaskEntity 失败: ");
                        v0_8.append(v11_11);
                        com.yunke.util.j.c("AiTaskExecuteService", v0_8.toString());
                        return;
                    }
                    if ((v11_9 != null) && (v11_9.z())) {
                        StringBuilder v0_10 = v11_9.v();
                        String v2_4 = v11_9.r();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("开始执行 AI 任务 taskKey=");
                        v3_1.append(v0_10);
                        v3_1.append(" pushType=");
                        v3_1.append(v2_4);
                        com.yunke.util.j.a("AiTaskExecuteService", v3_1.toString());
                        StringBuilder v0_13 = v11_9.r();
                        switch (v0_13.hashCode()) {
                            case -2118993920:
                                if (v0_13.equals("ai_task_wx_circle_of_friends_config")) {
                                    this.r(v11_9);
                                    return;
                                } else {
                                }
                            case -829306181:
                                if (v0_13.equals("ai_task_douyin_customer_config")) {
                                    this.q(v11_9);
                                    return;
                                } else {
                                }
                            case -253846396:
                                if (v0_13.equals("ai_task_xhs_customer_config")) {
                                    this.s(v11_9);
                                    return;
                                } else {
                                }
                            case 1172194682:
                                if (v0_13.equals("ai_task_douyin_publish_config")) {
                                    this.l(v11_9);
                                    return;
                                } else {
                                }
                            case 1329305233:
                                if (v0_13.equals("ai_task_xhs_publish_config")) {
                                    this.t(v11_9);
                                    return;
                                } else {
                                }
                            default:
                        }
                        String v11_13 = v11_9.r();
                        StringBuilder v0_21 = new StringBuilder();
                        v0_21.append("未知的 pushType=");
                        v0_21.append(v11_13);
                        v0_21.append("，暂不支持");
                        com.yunke.util.j.c("AiTaskExecuteService", v0_21.toString());
                        return;
                    } else {
                        String v11_2;
                        if (v11_9 == null) {
                            v11_2 = 0;
                        } else {
                            v11_2 = v11_9.v();
                        }
                        StringBuilder v0_1 = new StringBuilder();
                        v0_1.append("AiTaskEntity 无效，忽略 taskKey=");
                        v0_1.append(v11_2);
                        com.yunke.util.j.c("AiTaskExecuteService", v0_1.toString());
                        return;
                    }
                } else {
                    com.yunke.util.j.c("AiTaskExecuteService", "aiTaskEntity 为空，忽略");
                    return;
                }
            } else {
                com.yunke.util.j.c("AiTaskExecuteService", "时间戳未超过 10 秒，不重新进入，忽略本次执行");
                return;
            }
        } else {
            com.yunke.util.j.c("AiTaskExecuteService", "Intent 为空，忽略");
            return;
        }
    }
}
