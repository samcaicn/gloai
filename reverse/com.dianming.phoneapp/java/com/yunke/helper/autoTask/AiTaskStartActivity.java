package com.yunke.helper.autoTask;
public final class AiTaskStartActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.helper.autoTask.AiTaskStartActivity$Companion d;
    public static final int e;
    private static com.yunke.helper.autoTask.AiTaskStartActivity f;
    private com.yunke.helper.ui.databinding.ActivityAiTaskStartBinding a;
    private kotlinx.coroutines.Job b;
    private String c;

    static AiTaskStartActivity()
    {
        com.yunke.helper.autoTask.AiTaskStartActivity.d = new com.yunke.helper.autoTask.AiTaskStartActivity$Companion(0);
        com.yunke.helper.autoTask.AiTaskStartActivity.e = 8;
        return;
    }

    public AiTaskStartActivity()
    {
        this.c = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.autoTask.AiTaskStartActivity p0, com.yunke.common.net.entity.TaskEntity p1, java.util.List p2)
    {
        com.yunke.helper.autoTask.AiTaskStartActivity.a0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.autoTask.AiTaskStartActivity K()
    {
        return com.yunke.helper.autoTask.AiTaskStartActivity.f;
    }

    public static final synthetic kotlinx.coroutines.Job L(com.yunke.helper.autoTask.AiTaskStartActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void M(com.yunke.helper.autoTask.AiTaskStartActivity p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void N(com.yunke.helper.autoTask.AiTaskStartActivity p0, com.yunke.common.net.entity.TaskEntity p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.db.table.AggregateChatModel p4)
    {
        p0.d0(p1, p2, p3, p4);
        return;
    }

    private final boolean O(com.yunke.repository.db.table.AppInstanceModel p7)
    {
        if (p7.getIndex() == 0) {
            int v3_0;
            int v0_1 = com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao().getAccountsByCategorySelect(p7.getCategoryName());
            boolean v2_1 = p7.getCategoryName();
            if (v0_1 == 0) {
                v3_0 = 0;
            } else {
                v3_0 = Integer.valueOf(v0_1.size());
            }
            int v7_1 = p7.getIndex();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("size=");
            v4_1.append(v2_1);
            v4_1.append("==");
            v4_1.append(v3_0);
            v4_1.append("=====");
            v4_1.append(v7_1);
            com.yunke.util.j.a("AutoTaskQueueService", v4_1.toString());
            if ((v0_1 != 0) && ((!v0_1.isEmpty()) && (v0_1.size() != 1))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void S(String p11, com.yunke.common.net.entity.TaskEntity p12, com.yunke.repository.db.table.AppInstanceModel p13, com.yunke.repository.db.table.AggregateChatModel p14)
    {
        com.yunke.helper.autoTask.AiTaskStartActivity$handleResult$1 v4_0;
        if (p11 != null) {
            v4_0 = p11;
        } else {
            v4_0 = "";
        }
        p13.setResult(v4_0);
        if ((android.text.TextUtils.isEmpty(p11)) || (kotlin.jvm.internal.Intrinsics.areEqual(p11, "未登录"))) {
            com.yunke.util.j.c("AutoTaskQueueService", "----当前数据异常，去查看还有没有执行次数---");
            com.yunke.repository.db.table.AppInstanceModel v3_0 = com.yunke.helper.ui.task.MultipleAppTaskDataUtil.a.b(p12, p13);
            if (v3_0 == null) {
                com.yunke.util.j.c("AutoTaskQueueService", "----去启动Service执行");
                this.W();
                return;
            } else {
                com.yunke.helper.autoTask.AiTaskStartActivity.Y(this, p12, v3_0, p14, 0, 8, 0);
                return;
            }
        } else {
            com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_44 = this.c;
            com.yunke.helper.autoTask.AiTaskStartActivity$handleResult$1 v4_10 = new StringBuilder();
            v4_10.append("----当前数据正常，去下载启动videoCommentNetType==");
            v4_10.append(v1_44);
            com.yunke.util.j.c("AutoTaskQueueService", v4_10.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前数据正常，去下载启动");
            com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_48 = p12.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_48, "data.taskKey");
            if (!kotlin.text.StringsKt.contains$default(v1_48, "auto_add_send_message", 0, 2, 0)) {
                com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_50 = p12.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_50, "data.taskKey");
                if (!kotlin.text.StringsKt.contains$default(v1_50, "auto_add_xhs_individual_works", 0, 2, 0)) {
                    com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_52 = p12.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_52, "data.taskKey");
                    if (!kotlin.text.StringsKt.contains$default(v1_52, "auto_add_dy_individual_works", 0, 2, 0)) {
                        com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_54 = p12.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_54, "data.taskKey");
                        if (!kotlin.text.StringsKt.contains$default(v1_54, "ai_sns_analysis", 0, 2, 0)) {
                            com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_56 = p12.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_56, "data.taskKey");
                            if (!kotlin.text.StringsKt.contains$default(v1_56, "ai_sns", 0, 2, 0)) {
                                com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_58 = p12.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_58, "data.taskKey");
                                if (!kotlin.text.StringsKt.contains$default(v1_58, "ai_sns", 0, 2, 0)) {
                                    com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_60 = p12.getTaskKey();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_60, "data.taskKey");
                                    if (!kotlin.text.StringsKt.contains$default(v1_60, "get_private_msg_details", 0, 2, 0)) {
                                        com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_62 = p12.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_62, "data.taskKey");
                                        if (!kotlin.text.StringsKt.contains$default(v1_62, "message_reply_aggregate", 0, 2, 0)) {
                                            com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_2 = p12.getTaskKey();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "data.taskKey");
                                            if ((!kotlin.text.StringsKt.contains$default(v1_2, "auto_get_wechat_video_comment", 0, 2, 0)) && ((android.text.TextUtils.isEmpty(this.c)) || (!kotlin.jvm.internal.Intrinsics.areEqual("auto_get_wechat_video_comment", this.c)))) {
                                                com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_8 = p12.getTaskKey();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "data.taskKey");
                                                if ((!kotlin.text.StringsKt.contains$default(v1_8, "auto_get_tiktok_video_comment", 0, 2, 0)) && ((android.text.TextUtils.isEmpty(this.c)) || (!kotlin.jvm.internal.Intrinsics.areEqual("auto_get_tiktok_video_comment", this.c)))) {
                                                    com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_14 = p12.getTaskKey();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "data.taskKey");
                                                    if ((!kotlin.text.StringsKt.contains$default(v1_14, "auto_get_xhs_video_comment", 0, 2, 0)) && ((android.text.TextUtils.isEmpty(this.c)) || (!kotlin.jvm.internal.Intrinsics.areEqual("auto_get_xhs_video_comment", this.c)))) {
                                                        com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_20 = p12.getTaskKey();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "data.taskKey");
                                                        if (!kotlin.text.StringsKt.contains$default(v1_20, "auto_send_wechat_video_comment", 0, 2, 0)) {
                                                            com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_22 = p12.getTaskKey();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "data.taskKey");
                                                            if (!kotlin.text.StringsKt.contains$default(v1_22, "auto_send_tiktok_video_comment", 0, 2, 0)) {
                                                                com.yunke.helper.ui.task.MultipleAppTaskDataUtil v1_24 = p12.getTaskKey();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "data.taskKey");
                                                                if (!kotlin.text.StringsKt.contains$default(v1_24, "auto_send_xhs_video_comment", 0, 2, 0)) {
                                                                    com.yunke.helper.ui.task.MultipleAppTaskDataUtil.a.a(p12, p13, new com.yunke.helper.autoTask.AiTaskStartActivity$handleResult$1(this));
                                                                    return;
                                                                } else {
                                                                    com.yunke.util.j.a("AutoTaskQueueService", "启动小红书评论互动回复");
                                                                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.f2(this, p13);
                                                                    return;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a("AutoTaskQueueService", "启动抖音评论互动回复");
                                                                com.yunke.helper.autoTask.AiTaskAutoUtil.a.a2(this, p13);
                                                                return;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a("AutoTaskQueueService", "启动视频号互动回复");
                                                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.d2(this, p13);
                                                            return;
                                                        }
                                                    } else {
                                                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.e2(this, p13, p12);
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.Z1(this, p13, p12);
                                                    return;
                                                }
                                            } else {
                                                com.yunke.helper.autoTask.AiTaskAutoUtil.a.b2(this, p13, p12);
                                                return;
                                            }
                                        } else {
                                            this.c0(p14, p13);
                                            return;
                                        }
                                    } else {
                                        String v2_0 = p12.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "data.taskKey");
                                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.n0(v2_0, p13);
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.u(p13);
                                    return;
                                }
                            } else {
                                com.yunke.helper.autoTask.AiTaskAutoUtil.a.u(p13);
                                return;
                            }
                        } else {
                            String v2_1 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                            com.yunke.helper.autoTask.AiTaskAutoUtil.x(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v2_1, p13, 0, 4, 0);
                            return;
                        }
                    } else {
                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.s1(1, p13);
                        return;
                    }
                } else {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.s1(0, p13);
                    return;
                }
            } else {
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.h2(this, 0);
                return;
            }
        }
    }

    private final void U(com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.AggregateChatModel p4, android.content.Intent p5, Integer p6)
    {
        java.util.List v2_5;
        String v0 = 0;
        if (p2 == null) {
            v2_5 = 0;
        } else {
            if (p3 == null) {
                com.yunke.util.j.c("AutoTaskQueueService", "----taskData---taskData没有数据");
                v2_5 = kotlin.Unit.INSTANCE;
            } else {
                this.X(p3, p2, p4, p6);
                return;
            }
        }
        if (v2_5 == null) {
            if (p3 != null) {
                v0 = p3.getTaskType();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0, "17")) {
                java.util.List v2_4 = p5.getStringExtra("wakeupInfo");
                if (v2_4 != null) {
                    java.util.List v2_6 = new com.google.gson.Gson().fromJson(v2_4, new com.yunke.helper.autoTask.AiTaskStartActivity$start$2$1$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "Gson().fromJson<List<Wak…                        )");
                    this.Z(p3, ((java.util.List) v2_6));
                }
            }
        }
        return;
    }

    static synthetic void V(com.yunke.helper.autoTask.AiTaskStartActivity p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AggregateChatModel p9, android.content.Intent p10, Integer p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = Integer.valueOf(0);
        }
        p6.U(p7, p8, p9, p10, p11);
        return;
    }

    private final void W()
    {
        com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.putExtra("type", "startTask");
        v0_2.setClass(this, com.yunke.helper.autoTask.AutoTaskQueueService);
        this.startService(v0_2);
        this.finish();
        return;
    }

    public static synthetic void Y(com.yunke.helper.autoTask.AiTaskStartActivity p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.db.table.AggregateChatModel p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Integer.valueOf(0);
        }
        p0.X(p1, p2, p3, p4);
        return;
    }

    private static final void a0(com.yunke.helper.autoTask.AiTaskStartActivity p2, com.yunke.common.net.entity.TaskEntity p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$wakeupList");
        com.yunke.helper.utils.AppUtils.a.z(p2);
        com.yunke.helper.ui.task.TaskDataUtils.a.X(p2, p3, p4, 1);
        return;
    }

    private final void c0(com.yunke.repository.db.table.AggregateChatModel p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        String v0_0;
        if (p4 != null) {
            v0_0 = 0;
        } else {
            v0_0 = 1;
        }
        String v1_8 = new StringBuilder();
        v1_8.append("toAggregateChat");
        v1_8.append(v0_0);
        com.yunke.util.j.c("AutoTaskQueueService", v1_8.toString());
        if (p4 != null) {
            String v0_4 = p4.getPushType();
            String v1_2 = new StringBuilder();
            v1_2.append("当前类型是");
            v1_2.append(v0_4);
            com.yunke.util.j.c("AutoTaskQueueService--", v1_2.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_tiktok")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_xhs")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_wechat")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_tiktok_international")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_kuaishou")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_qw")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_whatsapp")) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_ajkm")) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(p4.getPushType(), "message_reply_wechat_video")) {
                                                com.yunke.helper.mqtt.AggregateChatManager.d.b(this).k(p4);
                                            }
                                            return;
                                        } else {
                                            com.yunke.helper.mqtt.AggregateChatManager.d.b(this).k(p4);
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.mqtt.AggregateChatManager.d.b(this).k(p4);
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.mqtt.AggregateChatManager.d.b(this).k(p4);
                                    return;
                                }
                            } else {
                                com.yunke.helper.autoTask.AiTaskAutoUtil.a.M1(p4, p5);
                                return;
                            }
                        } else {
                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.N1(p4, p5);
                            return;
                        }
                    } else {
                        com.yunke.helper.mqtt.AggregateChatManager.d.b(this).k(p4);
                        return;
                    }
                } else {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.P1(p4, p5);
                    return;
                }
            } else {
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.O1(p4, p5);
                return;
            }
        } else {
            this.W();
            return;
        }
    }

    private final void d0(com.yunke.common.net.entity.TaskEntity p9, String p10, com.yunke.repository.db.table.AppInstanceModel p11, com.yunke.repository.db.table.AggregateChatModel p12)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskType(), "17")) {
            this.S(p10, p9, p11, p12);
            return;
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p10, "1")) {
                int v12_2 = new com.yunke.common.net.entity.WakeupInfoEntity();
                v12_2.setUserWxAlias(p11.getAccount());
                com.yunke.helper.ui.task.TaskDataUtils.a.X(this, p9, kotlin.collections.CollectionsKt.listOf(v12_2), 1);
                return;
            } else {
                com.yunke.helper.ui.task.TaskDataUtils v2;
                com.yunke.util.j.a("", "当前登录信息不一致，重新获取下账号信息");
                com.yunke.helper.ui.task.TaskDataUtils v10_5 = com.yunke.login.l0.C().userId;
                if (v10_5 != null) {
                    v2 = v10_5;
                } else {
                    v2 = "";
                }
                String v3 = p9.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "data.taskKey");
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this, v2, v3, "AiTaskStartActivity", 0, 16, 0);
                this.W();
                return;
            }
        }
    }

    public final void P()
    {
        com.hjq.window.n.m("task_execute_log");
        com.hjq.window.n.J("task_execute_log");
        com.hjq.window.n.m("task_execute_suspend");
        com.hjq.window.n.J("task_execute_suspend");
        com.hjq.window.n.m("script_task_cancel");
        com.hjq.window.n.J("script_task_cancel");
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script v0_1 = com.yunke.helper.script.Script.a;
        v0_1.y(0);
        v0_1.x(0);
        return;
    }

    public final void Q(android.content.Intent p15)
    {
        int v5;
        void v1_0 = 0;
        com.yunke.util.TaskAutoManager.a.w(0);
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.A1(1);
        com.yunke.helper.ui.windows.Windows.a.w("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script.a.x(0);
        if (p15 == null) {
            v5 = 0;
        } else {
            v5 = Integer.valueOf(p15.getIntExtra("wechatVideoComment", 0));
        }
        void v0_10;
        if (p15 == null) {
            v0_10 = 0;
        } else {
            void v0_9 = p15.getStringExtra("model");
            if (v0_9 == 0) {
            } else {
                com.yunke.repository.db.table.AggregateChatModel v3_9 = new StringBuilder();
                v3_9.append("----model---");
                v3_9.append(v0_9);
                com.yunke.util.j.c("AutoTaskQueueService", v3_9.toString());
                v0_10 = ((com.yunke.repository.db.table.AppInstanceModel) com.yunke.util.GsonUtils.a.a(v0_9, com.yunke.repository.db.table.AppInstanceModel));
            }
        }
        kotlinx.coroutines.CoroutineScope v8_5;
        if (p15 == null) {
            v8_5 = 0;
        } else {
            kotlinx.coroutines.CoroutineScope v8_4 = p15.getStringExtra("taskData");
            if (v8_4 == null) {
            } else {
                int v9_2 = new StringBuilder();
                v9_2.append("----taskData---");
                v9_2.append(v8_4);
                com.yunke.util.j.c("AutoTaskQueueService", v9_2.toString());
                v8_5 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v8_4, com.yunke.common.net.entity.TaskEntity));
            }
        }
        int v9_5;
        if (p15 == null) {
            v9_5 = 0;
        } else {
            v9_5 = p15.getStringExtra("videoCommentNetType");
        }
        int v9_9;
        this.c = v9_5;
        if (p15 == null) {
            v9_9 = 0;
        } else {
            int v9_8 = p15.getStringExtra("aggregateChatModel");
            if (v9_8 == 0) {
            } else {
                int v10_5 = new StringBuilder();
                v10_5.append("----aggregateChatModel---");
                v10_5.append(v9_8);
                com.yunke.util.j.c("AutoTaskQueueService", v10_5.toString());
                v9_9 = ((com.yunke.repository.db.table.AggregateChatModel) com.yunke.util.GsonUtils.a.a(v9_8, com.yunke.repository.db.table.AggregateChatModel));
            }
        }
        int v10_8;
        if (v8_5 != null) {
            v10_8 = 0;
        } else {
            v10_8 = 1;
        }
        com.yunke.helper.autoTask.AiTaskStartActivity$a v11_5;
        if (v0_10 != 0) {
            v11_5 = 0;
        } else {
            v11_5 = 1;
        }
        if (v9_9 == 0) {
            v1_0 = 1;
        }
        com.yunke.repository.db.table.AggregateChatModel v3_0;
        com.yunke.common.net.entity.TaskEntity v2_0;
        void v1_2;
        com.yunke.common.net.entity.TaskEntity v2_8 = new StringBuilder();
        v2_8.append("----taskData---");
        v2_8.append(v10_8);
        v2_8.append(v11_5);
        v2_8.append(v1_0);
        com.yunke.util.j.c("AutoTaskQueueService", v2_8.toString());
        if (v9_9 == 0) {
            v1_2 = v0_10;
            v2_0 = v8_5;
            v3_0 = 0;
        } else {
            void v1_3 = v9_9.getPushType();
            com.yunke.common.net.entity.TaskEntity v2_2 = kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_wechat");
            int v10_1 = kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_whatsapp");
            int v12_1 = new StringBuilder();
            v12_1.append("toAggregateChat");
            v12_1.append(v1_3);
            v12_1.append("---");
            v12_1.append(v2_2);
            v12_1.append(v10_1);
            com.yunke.util.j.c("AutoTaskQueueService", v12_1.toString());
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_wechat")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_qw")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_whatsapp")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_wechat_video")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_9.getPushType(), "message_reply_ajkm")))))) {
                com.yunke.repository.db.table.AggregateChatModel v3_2;
                int v4_0;
                if (v0_10 == 0) {
                    v1_2 = v0_10;
                    v2_0 = v8_5;
                    v3_2 = v9_9;
                    v4_0 = 0;
                } else {
                    v1_2 = v0_10;
                    v2_0 = v8_5;
                    v3_2 = v9_9;
                    this.U(v1_2, v2_0, v3_2, p15, v5);
                    v4_0 = kotlin.Unit.INSTANCE;
                }
                if (v4_0 == 0) {
                    this.c0(v3_2, 0);
                }
            } else {
                v1_2 = v0_10;
                v2_0 = v8_5;
                this.c0(v9_9, v1_2);
            }
            v3_0 = kotlin.Unit.INSTANCE;
        }
        if ((v3_0 == null) && (p15 != null)) {
            if ((v2_0 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_0.getTaskType(), "15")) || (v2_0.getTui() == null))) {
                this.U(v1_2, v2_0, 0, p15, v5);
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskStartActivity$a(this, v2_0, v1_2, 0), 3, 0);
                return;
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "----AiTaskStartActivity---finish---");
        this.finish();
        return;
    }

    public final Object R(String p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.autoTask.AiTaskStartActivity$getXhsSmart$2(p4, 0), p5);
    }

    public final void T(com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getCategoryName(), "小红书")) {
            com.yunke.helper.script.util.MultipleAccountSelectionUtil v0_8 = p4.getCategoryName();
            String v2 = "com.tencent.mm";
            switch (v0_8.hashCode()) {
                case -1789876998:
                    if (v0_8.equals("TikTok")) {
                        v2 = "com.zhiliaoapp.musically";
                    } else {
                    }
                    break;
                case 779763:
                    v0_8.equals("微信");
                    break;
                case 786368:
                    if (v0_8.equals("快手")) {
                        v2 = "com.smile.gifmaker";
                    } else {
                    }
                    break;
                case 821277:
                    if (v0_8.equals("抖音")) {
                        v2 = "com.ss.android.ugc.aweme";
                    } else {
                    }
                    break;
                case 622516972:
                    if (v0_8.equals("企业微信")) {
                        v2 = "com.tencent.wework";
                    } else {
                    }
                    break;
                default:
            }
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.i(v2, p4.getCategoryName(), p4.getIndex());
            return;
        } else {
            com.yunke.helper.script.util.XhsScriptUtil.a.j(this);
            return;
        }
    }

    public final void X(com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AppInstanceModel p9, com.yunke.repository.db.table.AggregateChatModel p10, Integer p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "appModel");
        com.yunke.util.j.c("AutoTaskQueueService", "----AiTaskStartActivity---startTask---");
        com.yunke.util.TaskAutoManager.a.s();
        if ((p11 == null) || (p11.intValue() == 0)) {
            this.T(p9);
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.autoTask.AiTaskStartActivity$c(p9, this, p8, p10, 0), 3, 0);
            return;
        } else {
            if (p11.intValue() != 1) {
                if (p11.intValue() != 2) {
                    if (p11.intValue() == 3) {
                        com.yunke.util.j.c("AutoTaskQueueService", "----小红书评论互动回复---");
                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.f2(this, p9);
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "----抖音评论互动回复---");
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.a2(this, p9);
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----视频号互动回复---");
                com.yunke.helper.autoTask.AiTaskAutoUtil.a.d2(this, p9);
            }
            this.finish();
            return;
        }
    }

    public final void Z(com.yunke.common.net.entity.TaskEntity p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wakeupList");
        com.yunke.util.TaskAutoManager.a.s();
        new Thread(new com.yunke.helper.autoTask.e(this, p3, p4)).start();
        return;
    }

    public final void b0(com.yunke.common.net.entity.TaskEntity p16, com.yunke.repository.db.table.AppInstanceModel p17)
    {
        if (p16 != null) {
            if (p17 != null) {
                com.yunke.util.j.c("AutoTaskQueueService", "----xhsAI----startTask----");
                com.yunke.helper.autoTask.AiTaskStartActivity.Y(this, p16, p17, 0, 0, 8, 0);
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----model == null，直接启动----");
                this.P();
                com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, this, p16, 0, 4, 0);
            }
            this.finish();
            return;
        } else {
            return;
        }
    }

    public final Object e0(com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.autoTask.AiTaskStartActivity v0_2;
        if (!(p13 instanceof com.yunke.helper.autoTask.AiTaskStartActivity$d)) {
            v0_2 = new com.yunke.helper.autoTask.AiTaskStartActivity$d(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiTaskStartActivity$d) p13);
            Object v1_2 = ((com.yunke.helper.autoTask.AiTaskStartActivity$d) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiTaskStartActivity$d) p13).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.autoTask.AiTaskStartActivity v0_3;
        String v13_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            String v13_2 = p11.getTui();
            if ((v13_2 == null) || (v13_2.getAiGenerateStatus() != 0)) {
                String v13_4 = p11.getTui();
                if ((v13_4 == null) || (v13_4.getAiGenerateStatus() != 3)) {
                    v0_3 = this;
                    com.yunke.util.j.c("AutoTaskQueueService", "----已经生成过，直接去执行任务----");
                    v0_3.b0(p11, p12);
                    return kotlin.Unit.INSTANCE;
                }
            }
            String v13_6 = p11.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_6, "taskEntity.taskKey");
            v0_2.a = this;
            v0_2.b = p11;
            v0_2.c = p12;
            v0_2.f = 1;
            v13_1 = this.R(v13_6, v0_2);
            if (v13_1 != v1_1) {
                v0_3 = this;
                if (((Number) v13_1).intValue() <= 1) {
                    v0_3.b = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_3), 0, 0, new com.yunke.helper.autoTask.AiTaskStartActivity$e(v0_3, 0), 3, 0);
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "----生成有问题，下一个---");
                    v0_3.W();
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p11 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v0_3 = ((com.yunke.helper.autoTask.AiTaskStartActivity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            }
        }
        com.yunke.util.j.c("AutoTaskQueueService", "----已经生成过，直接去执行任务----");
        v0_3.b0(p11, p12);
        return kotlin.Unit.INSTANCE;
    }

    protected void initView()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "----AiTaskStartActivity---initView");
        this.Q(this.getIntent());
        com.jeremyliao.liveeventbus.LiveEventBus.get("task_details_ai_result").observe(this, new com.yunke.helper.autoTask.AiTaskStartActivity$b(this));
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.A1(1);
        com.yunke.util.TaskAutoManager.a.w(0);
        com.yunke.util.j.c("AutoTaskQueueService", "----AiTaskStartActivity---onDestroy");
        return;
    }

    protected void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        com.yunke.util.j.c("AutoTaskQueueService", "----AiTaskStartActivity---onNewIntent");
        this.Q(p3);
        return;
    }

    protected void onStart()
    {
        super.onStart();
        com.yunke.helper.autoTask.AiTaskStartActivity.f = this;
        return;
    }

    protected void onStop()
    {
        super.onStop();
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.autoTask.AiTaskStartActivity.f, this)) {
            com.yunke.helper.autoTask.AiTaskStartActivity.f = 0;
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiTaskStartBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…his@AiTaskStartActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
