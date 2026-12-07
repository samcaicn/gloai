package com.yunke.helper.autoTask;
public final class AiTaskAutoUtil {
    public static final com.yunke.helper.autoTask.AiTaskAutoUtil a = None;
    private static long b = 0;
    private static final java.util.concurrent.atomic.AtomicBoolean c = None;
    private static kotlinx.coroutines.Job d = None;
    private static int e = 0;
    private static int f = 0;
    private static long g = 0;
    private static java.util.List h = None;
    private static final long i = 3000;
    private static final long j = 1000;
    private static final long k = 1500;
    public static final int l;

    static AiTaskAutoUtil()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.a = new com.yunke.helper.autoTask.AiTaskAutoUtil();
        com.yunke.helper.autoTask.AiTaskAutoUtil.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.autoTask.AiTaskAutoUtil.e = 300;
        com.yunke.helper.autoTask.AiTaskAutoUtil.h = new java.util.ArrayList();
        com.yunke.helper.autoTask.AiTaskAutoUtil.l = 8;
        return;
    }

    private AiTaskAutoUtil()
    {
        return;
    }

    private final com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel A(java.util.List p5)
    {
        String v0 = this.A0();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v2_3;
            com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v1_2 = v5_1.next();
            int v2_2 = ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2).getUpdateTime();
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.f1(v2_2, v0);
            }
            if (v2_3 != 0) {
            }
            return ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2);
        }
        v1_2 = 0;
        return ((com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel) v1_2);
    }

    private final String A0()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "dateFormat.format(Date())");
        return v0_2;
    }

    private final com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel B()
    {
        com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        Integer v2_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
        return com.yunke.repository.db.AppDB.Companion.get(v2_2).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
    }

    private final void B0()
    {
        com.yunke.helper.task.TaskId v0_0 = com.yunke.helper.task.TaskId.get();
        String v2 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "randomUUID().toString()");
        v0_0.taskCreateUUID = kotlin.text.StringsKt.replace$default(v2, "-", "", 0, 4, 0);
        com.yunke.helper.task.TaskId.get().taskCreateTime = (System.currentTimeMillis() / ((long) 1000));
        return;
    }

    public static synthetic com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel D(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        return p0.C(p1, p2, p3);
    }

    private final com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel E()
    {
        com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        Integer v2_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
        return com.yunke.repository.db.AppDB.Companion.get(v2_2).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
    }

    private final Object E0(android.content.Intent p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil$o v0_2;
        if (!(p11 instanceof com.yunke.helper.autoTask.AiTaskAutoUtil$o)) {
            v0_2 = new com.yunke.helper.autoTask.AiTaskAutoUtil$o(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.AiTaskAutoUtil$o) p11);
            Object v1_2 = ((com.yunke.helper.autoTask.AiTaskAutoUtil$o) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.AiTaskAutoUtil$o) p11).d = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.MainCoroutineDispatcher v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.autoTask.AiTaskAutoUtil$p v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            kotlinx.coroutines.MainCoroutineDispatcher v11_2 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.autoTask.AiTaskAutoUtil$p v2_2 = new com.yunke.helper.autoTask.AiTaskAutoUtil$q(0);
            v0_2.a = p10;
            v0_2.d = 1;
            v11_1 = kotlinx.coroutines.BuildersKt.withContext(v11_2, v2_2, v0_2);
            if (v11_1 != v1_1) {
                if (!((Boolean) v11_1).booleanValue()) {
                    com.yunke.util.j.c("AutoTaskQueueService", "---globalRecentsStartActivity打开失败--");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "---globalRecentsStartActivity打开成功--准备启动界面");
                    v0_2.a = p10;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                        kotlinx.coroutines.MainCoroutineDispatcher v11_7 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.autoTask.AiTaskAutoUtil$p v2_6 = new com.yunke.helper.autoTask.AiTaskAutoUtil$p(p10, 0);
                        v0_2.a = 0;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.BuildersKt.withContext(v11_7, v2_6, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = ((android.content.Intent) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    p10 = ((android.content.Intent) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final String F0(com.yunke.repository.model.GetEnterpriseHostingListModel p9)
    {
        boolean v0_0 = p9.getTaskType();
        String v1_2 = v0_0.hashCode();
        if (v1_2 == 1572) {
            if (v0_0.equals("15")) {
                int v9_1 = p9.isCondition();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_1, "1")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_1, "2")) {
                        return "wechat";
                    } else {
                        return "tiktok";
                    }
                } else {
                    return "xhs";
                }
            }
        } else {
            if (v1_2 == 1573) {
                if (v0_0.equals("16")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "5")) {
                        return "tiktok";
                    } else {
                        return "xhs";
                    }
                }
            } else {
                if (v1_2 == 1634) {
                    if (v0_0.equals("35")) {
                        return "xhs";
                    }
                } else {
                    switch (v1_2) {
                        case 48879:
                            if (v0_0.equals("186")) {
                                return "wechat";
                            }
                        case 48880:
                            if (v0_0.equals("187")) {
                                return "tiktok";
                            }
                        case 48881:
                            if (v0_0.equals("188")) {
                                return "xhs";
                            }
                        default:
                    }
                }
            }
        }
        int v9_5 = p9.getTaskTypeQ();
        switch (v9_5.hashCode()) {
            case 50:
                if (v9_5.equals("2")) {
                    return "qw";
                } else {
                }
            case 51:
            default:
                break;
            case 52:
                if (v9_5.equals("4")) {
                    return "tiktok";
                } else {
                }
            case 53:
                if (v9_5.equals("5")) {
                    return "xhs";
                } else {
                }
            case 54:
                if (v9_5.equals("6")) {
                    return 0;
                } else {
                }
        }
        return "wechat";
    }

    public static synthetic com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel G(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        return p0.F(p1, p2, p3);
    }

    private final boolean G0(com.yunke.repository.db.table.OpenMoreHostingSettingModel p5, String p6)
    {
        if (!kotlin.text.StringsKt.contains$default(p6, "auto_add_dy_individual_works", 0, 2, 0)) {
            if (!kotlin.text.StringsKt.contains$default(p6, "auto_add_xhs_individual_works", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(p6, "auto_add_wechat_add_friend", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p6, "auto_add_send_message", 0, 2, 0)) {
                        if ((!kotlin.text.StringsKt.contains$default(p6, "ai_sns_analysis", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p6, "ai_sns", 0, 2, 0))) {
                            if (!kotlin.text.StringsKt.contains$default(p6, "get_private_msg_details", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(p6, "auto_get_wechat_video_comment", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt.contains$default(p6, "auto_get_tiktok_video_comment", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.contains$default(p6, "auto_get_xhs_video_comment", 0, 2, 0)) {
                                            return this.d1(p5);
                                        } else {
                                            return this.o1(p5);
                                        }
                                    } else {
                                        return this.j1(p5);
                                    }
                                } else {
                                    return this.m1(p5);
                                }
                            } else {
                                return this.e1(p5);
                            }
                        } else {
                            return this.g1(p5);
                        }
                    } else {
                        return this.I0(p5);
                    }
                } else {
                    return this.H0(p5);
                }
            } else {
                return this.T0(p5);
            }
        } else {
            return this.T0(p5);
        }
    }

    private final boolean H0(com.yunke.repository.db.table.OpenMoreHostingSettingModel p11)
    {
        int v0 = this.T();
        long v2_2 = this.x0(0);
        java.util.Date v3_5 = com.yunke.util.GsonUtils.a.d(p11);
        String v4_2 = new StringBuilder();
        v4_2.append("isAddFriendIndividualWorks条件判断---");
        v4_2.append(v0);
        v4_2.append("---");
        v4_2.append(v2_2);
        v4_2.append("----");
        v4_2.append(v3_5);
        com.yunke.util.j.a("AutoTaskQueueService", v4_2.toString());
        if (p11.getUpdateTime() != null) {
            long v6_0 = this.e0();
            java.util.Date v3_2 = p11.getUpdateTime();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2);
            if ((v6_0 - v3_2.longValue()) <= ((long) v2_2)) {
                com.yunke.util.j.a("AutoTaskQueueService", "false");
                return 0;
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getNowDate(), this.i0())) {
                    long v2_6 = (((long) v0) - p11.getTotalExecutionsTodayNumber());
                    com.yunke.util.j.a("AutoTaskQueueService", String.valueOf(v2_6));
                    if (v2_6 <= 0) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
        } else {
            return 1;
        }
    }

    public static synthetic com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel I(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        return p0.H(p1, p2, p3);
    }

    private final boolean I0(com.yunke.repository.db.table.OpenMoreHostingSettingModel p9)
    {
        if (com.yunke.helper.autoTask.NotifyFriendRequestSession.a.c() != com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.b) {
            long v0_3;
            long v0_1 = com.yunke.common.utils.b0.h("KEY_AUTO_ADD_FRIEND_TIME_SIGNAL", "");
            if ((android.text.TextUtils.isEmpty(v0_1)) || (!kotlin.jvm.internal.Intrinsics.areEqual("Tkq_s987%im-add_friend_time_qwqewsdjfasjfijasidjfs", v0_1))) {
                v0_3 = 900;
            } else {
                com.yunke.util.j.a("AutoTaskQueueService", "2分钟串码");
                v0_3 = 120;
            }
            Long v1_3 = com.yunke.util.GsonUtils.a.d(p9);
            long v4 = this.e0();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("isAddFriendIndividualWorks条件判断isAutoFriendTYpe");
            v6_1.append(v1_3);
            v6_1.append("---");
            v6_1.append(v4);
            com.yunke.util.j.a("AutoTaskQueueService", v6_1.toString());
            if (p9.getUpdateTime() != null) {
                long v3_0 = this.e0();
                int v9_1 = p9.getUpdateTime();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
                if ((v3_0 - v9_1.longValue()) <= ((long) v0_3)) {
                    return 0;
                }
            }
            return 1;
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "通知启动轮：isAutoFriendTYpe 时间间隔放行");
            return 1;
        }
    }

    public static synthetic void I1(com.yunke.helper.autoTask.AiTaskAutoUtil p7, android.content.Context p8, String p9, String p10, String p11, Integer p12, String p13, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = Integer.valueOf(0);
        }
        if ((p14 & 32) != 0) {
            p13 = "";
        }
        p7.H1(p8, p9, p10, p11, p12, p13);
        return;
    }

    private final com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel J()
    {
        com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        Integer v2_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
        return com.yunke.repository.db.AppDB.Companion.get(v2_2).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
    }

    private final com.yunke.repository.db.table.OpenMoreHostingSettingModel K(String p39, android.content.Context p40, java.util.List p41, String p42, com.yunke.common.net.entity.TaskEntity p43)
    {
        java.util.Date v5 = this.i0();
        long v6 = this.e0();
        StringBuilder v8_0 = new java.util.ArrayList();
        com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_0 = p41.size();
        int v11_0 = 0;
        while (v11_0 < v9_0) {
            if (this.l(((com.yunke.repository.db.table.AppInstanceModel) p41.get(v11_0)).getAccount(), p39, p43, p42)) {
                v8_0.add(new kotlin.Pair(Integer.valueOf(v11_0), com.yunke.repository.db.AppDB.Companion.get(p40).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnly(this.j0(p42, ((com.yunke.repository.db.table.AppInstanceModel) p41.get(v11_0)).getAccount()), p39, v5)));
            }
            v11_0++;
        }
        if (v8_0.size() > 1) {
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_2 = v8_0.size();
            int v13_2 = new StringBuilder();
            v13_2.append("existingModels数量>1，开始排序，size=");
            v13_2.append(v9_2);
            com.yunke.util.j.a("AutoTaskQueueService", v13_2.toString());
            v8_0 = kotlin.collections.CollectionsKt.sortedWith(v8_0, new com.yunke.helper.autoTask.a(new com.yunke.helper.autoTask.AiTaskAutoUtil$b(v6)));
        } else {
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_6 = v8_0.size();
            int v13_6 = new StringBuilder();
            v13_6.append("existingModels数量<=1，无需排序，size=");
            v13_6.append(v9_6);
            com.yunke.util.j.a("AutoTaskQueueService", v13_6.toString());
        }
        com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_9 = com.yunke.util.GsonUtils.a.d(v8_0);
        int v13_8 = new StringBuilder();
        v13_8.append("sortedModels===");
        v13_8.append(v9_9);
        com.yunke.util.j.a("AutoTaskQueueService", v13_8.toString());
        StringBuilder v8_6 = v8_0.iterator();
        while (v8_6.hasNext()) {
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_13 = ((kotlin.Pair) v8_6.next());
            int v14_10 = ((Number) v9_13.component1()).intValue();
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v9_15 = ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) v9_13.component2());
            if (v9_15 != null) {
                if (this.G0(v9_15, p42)) {
                    int v1_24 = com.yunke.util.GsonUtils.a.d(v9_15);
                    StringBuilder v8_8 = new StringBuilder();
                    v8_8.append("符合条件");
                    v8_8.append(v1_24);
                    com.yunke.util.j.a("AutoTaskQueueService", v8_8.toString());
                    v9_15.setUpdateTime(Long.valueOf(v6));
                    v9_15.setChooseAppIndex(v14_10);
                    v9_15.setAppId(((com.yunke.repository.db.table.AppInstanceModel) p41.get(v14_10)).getAccount());
                    if (!kotlin.text.StringsKt.contains$default(p42, "auto_add_wechat_add_friend", 0, 2, 0)) {
                        if ((kotlin.text.StringsKt.contains$default(p42, "ai_sns_analysis", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p42, "ai_sns", 0, 2, 0))) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v9_15.getNowDate(), v5)) {
                                v9_15.setToDayStartNumber((v9_15.getToDayStartNumber() + 1));
                            } else {
                                v9_15.setNowDate(v5);
                                v9_15.setToDayStartNumber(1);
                            }
                        }
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_15.getNowDate(), v5)) {
                            v9_15.setNowDate(v5);
                            v9_15.setTotalExecutionsTodayNumber(0);
                        }
                    }
                    com.yunke.repository.db.AppDB.Companion.get(p40).getOpenMoreHostingSettingDao().updatePendingTask(v9_15);
                    return v9_15;
                }
            } else {
                com.yunke.util.j.a("AutoTaskQueueService", "新增数据库");
                StringBuilder v8_5 = this.j0(p42, ((com.yunke.repository.db.table.AppInstanceModel) p41.get(v14_10)).getAccount());
                String v15_1 = new com.yunke.repository.db.table.OpenMoreHostingSettingModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
                v15_1.setUserId(p39);
                v15_1.setChooseAppIndex(v14_10);
                v15_1.setAppId(((com.yunke.repository.db.table.AppInstanceModel) p41.get(v14_10)).getAccount());
                v15_1.setKey(v8_5);
                v15_1.setTaskKey(p42);
                v15_1.setNowDate(v5);
                v15_1.setUpdateTime(Long.valueOf(v6));
                v15_1.setTaskExpirationTime(v5);
                com.yunke.repository.db.AppDB.Companion.get(p40).getOpenMoreHostingSettingDao().pendingTasksInsert(v15_1);
                return v15_1;
            }
        }
        return 0;
    }

    static synthetic com.yunke.repository.db.table.OpenMoreHostingSettingModel L(com.yunke.helper.autoTask.AiTaskAutoUtil p6, String p7, android.content.Context p8, java.util.List p9, String p10, com.yunke.common.net.entity.TaskEntity p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.K(p7, p8, p9, p10, p11);
    }

    public static synthetic void L1(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Context p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.K1(p1, p2, p3);
        return;
    }

    private static final int M(kotlin.jvm.functions.Function2 p1, Object p2, Object p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        return ((Number) p1.invoke(p2, p3)).intValue();
    }

    private final com.yunke.repository.db.table.OpenMoreHostingSettingModel N(String p34, android.content.Context p35, String p36)
    {
        String v8_0;
        StringBuilder v3_0 = this.i0();
        com.yunke.repository.db.AppDB$Companion v4 = com.yunke.repository.db.AppDB.Companion;
        long v5_1 = v4.get(p35).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnly(p36, p34, v3_0);
        if (v5_1 != 0) {
            v8_0 = 0;
        } else {
            v8_0 = 1;
        }
        String v9_1 = new StringBuilder();
        v9_1.append("查到内容type---");
        v9_1.append(p36);
        v9_1.append("---");
        v9_1.append(v8_0);
        com.yunke.util.j.a("AutoTaskQueueService", v9_1.toString());
        if (v5_1 != 0) {
            if (!this.G0(v5_1, p36)) {
                return 0;
            } else {
                String v8_3 = v5_1.getUpdateTime();
                long v12_2 = new StringBuilder();
                v12_2.append("查到内容openMoreHostingSettingModel");
                v12_2.append(v8_3);
                v12_2.append("---");
                v12_2.append(p36);
                com.yunke.util.j.a("AutoTaskQueueService", v12_2.toString());
                v5_1.setUpdateTime(Long.valueOf(this.e0()));
                if (!kotlin.text.StringsKt.contains$default(p36, "auto_add_wechat_add_friend", 0, 2, 0)) {
                    if ((kotlin.text.StringsKt.contains$default(p36, "ai_sns_analysis", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p36, "ai_sns", 0, 2, 0))) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getNowDate(), v3_0)) {
                            v5_1.setToDayStartNumber((v5_1.getToDayStartNumber() + 1));
                        } else {
                            v5_1.setNowDate(v3_0);
                            v5_1.setToDayStartNumber(1);
                        }
                    }
                } else {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1.getNowDate(), v3_0)) {
                        v5_1.setNowDate(v3_0);
                        v5_1.setTotalExecutionsTodayNumber(0);
                    }
                }
                int v2_9 = v5_1.getUpdateTime();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("更新内容openMoreHostingSettingModel");
                v3_2.append(v2_9);
                com.yunke.util.j.a("AutoTaskQueueService", v3_2.toString());
                v4.get(p35).getOpenMoreHostingSettingDao().updatePendingTask(v5_1);
                return v5_1;
            }
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "没有查到内容openMoreHostingSettingModel");
            int v10_1 = new com.yunke.repository.db.table.OpenMoreHostingSettingModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
            v10_1.setUserId(p34);
            v10_1.setKey(p36);
            v10_1.setNowDate(v3_0);
            v10_1.setUpdateTime(Long.valueOf(com.yunke.helper.autoTask.AiTaskAutoUtil.a.e0()));
            v10_1.setTaskExpirationTime(v3_0);
            v4.get(p35).getOpenMoreHostingSettingDao().pendingTasksInsert(v10_1);
            return v10_1;
        }
    }

    private final int O()
    {
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        return com.yunke.util.FunctionalFrequencyUtil.a.u(v1, com.yunke.helper.autoTask.AiTaskAutoUtil$c.a);
    }

    private final boolean P(String p4)
    {
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        if (com.yunke.util.FunctionalFrequencyUtil.a.f(v1, p4) <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic String R(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        return p0.Q(p1, p2);
    }

    private final boolean T0(com.yunke.repository.db.table.OpenMoreHostingSettingModel p7)
    {
        Long v0_0 = p7.getUpdateTime();
        int v1_2 = p7.getAppId();
        long v2_2 = p7.getKey();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("条件判断");
        v3_1.append(v0_0);
        v3_1.append("---");
        v3_1.append(v1_2);
        v3_1.append("--");
        v3_1.append(v2_2);
        com.yunke.util.j.a("AutoTaskQueueService", v3_1.toString());
        if (p7.getUpdateTime() != null) {
            long v2_0 = this.e0();
            int v7_1 = p7.getUpdateTime();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
            if ((v2_0 - v7_1.longValue()) <= ((long) 3600)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final void W1(java.util.List p16, com.yunke.repository.db.table.AppInstanceModel p17, boolean p18)
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        String v3_5 = com.yunke.common.utils.b0.h("key_ai_customer_profile_setting", "");
        com.yunke.helper.task.TaskId.get().autoSnsAnalysis = "";
        if ((v3_5 != null) && (v3_5.length() != 0)) {
            String v0_3 = ((com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity) new com.google.gson.Gson().fromJson(com.yunke.common.utils.b0.h("key_ai_customer_profile_setting", ""), com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity));
            if (v0_3 != null) {
                int v2_1 = v0_3.a();
                if ((v2_1 != 0) && (v2_1.length() != 0)) {
                    v1_1.addAll(kotlin.text.StringsKt.split$default(v0_3.a(), new String[] {","}), 0, 0, 6, 0));
                    com.yunke.helper.task.TaskId.get().autoSnsAnalysis = v0_3.a();
                    int v2_8 = new StringBuilder();
                    v2_8.append("开始执行客户画像分析标签");
                    v2_8.append(v0_3);
                    v2_8.append(".labels");
                    com.yunke.util.j.c("AutoTaskQueueService", v2_8.toString());
                }
            }
        }
        String v3_6;
        String v0_7 = new StringBuilder();
        v0_7.append("开始执行客户画像分析数量");
        v0_7.append(30);
        com.yunke.util.j.c("AutoTaskQueueService", v0_7.toString());
        int v2_10 = 1;
        if (!v1_1.isEmpty()) {
            v3_6 = 2;
        } else {
            v3_6 = 1;
        }
        if (p17 != null) {
            v2_10 = 0;
        }
        if (com.yunke.helper.task.m4.u2(0, v1_1, 1, v3_6, 30, p16, v2_10, p18)) {
            com.yunke.util.j.c("AutoTaskQueueService", "开始执行客户画像分析成功");
        }
        return;
    }

    private final java.util.List X()
    {
        String v0_0 = this.Y();
        if (android.text.TextUtils.isEmpty(v0_0)) {
            v0_0 = this.m0();
        }
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            if (((kotlin.text.StringsKt.contains$default(v0_0, "wechat", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "微信", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("wechat"))) {
                v1_2.add("com.tencent.mm");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_0, "tiktok", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "抖音", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("tiktok"))) {
                v1_2.add("com.ss.android.ugc.aweme");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_0, "tki", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "TikTok", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("tki"))) {
                v1_2.add("com.zhiliaoapp.musically");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_0, "xhs", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "小红书", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("xhs"))) {
                v1_2.add("com.xingin.xhs");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_0, "ks", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "快手", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("ks"))) {
                v1_2.add("com.smile.gifmaker");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_0, "qw", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_0, "企业微信", 0, 2, 0))) && (com.yunke.helper.autoTask.AiTaskAutoUtil.h.contains("qw"))) {
                v1_2.add("com.tencent.wework");
            }
        }
        return v1_2;
    }

    static synthetic void X1(com.yunke.helper.autoTask.AiTaskAutoUtil p0, java.util.List p1, com.yunke.repository.db.table.AppInstanceModel p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.W1(p1, p2, p3);
        return;
    }

    private final void Y0(android.content.Context p10, android.content.Intent p11)
    {
        kotlin.jvm.internal.Ref$IntRef v0_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.c.get();
        kotlinx.coroutines.CoroutineDispatcher v1_4 = new StringBuilder();
        v1_4.append("---准备启动定时--");
        v1_4.append(v0_3);
        com.yunke.util.j.c("AutoTaskQueueService", v1_4.toString());
        kotlin.jvm.internal.Ref$IntRef v0_2 = new kotlin.jvm.internal.Ref$IntRef();
        kotlinx.coroutines.CoroutineDispatcher v1_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.d;
        if (v1_1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_1, 0, 1, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.d = kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$r(v0_2, p11, p10, 0), 3, 0);
        return;
    }

    public static synthetic int a(kotlin.jvm.functions.Function2 p0, Object p1, Object p2)
    {
        return com.yunke.helper.autoTask.AiTaskAutoUtil.M(p0, p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.autoTask.AiTaskAutoUtil p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Intent p1, kotlin.coroutines.Continuation p2)
    {
        return p0.E0(p1, p2);
    }

    public static synthetic void c2(com.yunke.helper.autoTask.AiTaskAutoUtil p1, android.content.Context p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.b2(p2, p3, p4);
        return;
    }

    public static final synthetic void d(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Context p1, android.content.Intent p2)
    {
        p0.Y0(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.AutoMaticFriendVerificationModel d0(com.yunke.helper.autoTask.AiTaskAutoUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        return p0.c0(p1);
    }

    private final boolean d1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p1)
    {
        return (p1.getTaskStartType() ^ 1);
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean e()
    {
        return com.yunke.helper.autoTask.AiTaskAutoUtil.c;
    }

    private final boolean e1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p8)
    {
        int v0_3;
        int v0_0 = this.v1();
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("----margin---");
        v1_4.append(v0_0);
        com.yunke.util.j.a("AutoTaskQueueService", v1_4.toString());
        if (p8.getUpdateTime() == null) {
            v0_3 = 1;
        } else {
            String v3_0 = this.e0();
            StringBuilder v1_1 = p8.getUpdateTime();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if ((v3_0 - v1_1.longValue()) <= ((long) v0_0)) {
                v0_3 = 0;
            }
        }
        String v8_1 = com.yunke.util.GsonUtils.a.d(p8);
        StringBuilder v1_6 = new StringBuilder();
        v1_6.append("isAddFriendIndividualWorks条件判断--isPrivateMsgDetailsType----");
        v1_6.append(v0_3);
        v1_6.append("----");
        v1_6.append(v8_1);
        com.yunke.util.j.a("AutoTaskQueueService", v1_6.toString());
        return v0_3;
    }

    public static final synthetic void f(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Context p1, android.content.Intent p2)
    {
        p0.l2(p1, p2);
        return;
    }

    private final java.util.List f0(com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity p3)
    {
        if ((p3 != null) && (p3.f() != null)) {
            boolean v1_2 = p3.f();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            if (!v1_2.getHostingFuncs().isEmpty()) {
                java.util.List v3_1 = p3.f();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                return this.k(v3_1.getHostingFuncs());
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean f1(java.util.Date p4, String p5)
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(p4), p5);
    }

    public static final synthetic void g(com.yunke.helper.autoTask.AiTaskAutoUtil p0)
    {
        p0.n2();
        return;
    }

    private final boolean g1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p5)
    {
        long v0_3 = com.yunke.util.GsonUtils.a.d(p5);
        int v1_3 = new StringBuilder();
        v1_3.append("isAddFriendIndividualWorks条件判断");
        v1_3.append(v0_3);
        com.yunke.util.j.a("AutoTaskQueueService", v1_3.toString());
        if (p5.getToDayStartNumber() < 2) {
            if (p5.getUpdateTime() != null) {
                long v0_4 = this.e0();
                int v5_1 = p5.getUpdateTime();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_1);
                if ((v0_4 - v5_1.longValue()) <= ((long) 1200)) {
                    return 0;
                }
            }
            return 1;
        }
        return 0;
    }

    private final boolean i(boolean p9)
    {
        long v0 = this.e0();
        long v2_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.g;
        if ((v2_1 != 0) && ((v0 - v2_1) < ((long) this.x0(0)))) {
            com.yunke.util.j.a("AutoTaskQueueService", "addFriendMarginTime---不符合");
            return 0;
        } else {
            if (p9 != 0) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.g = v0;
            }
            com.yunke.util.j.a("AutoTaskQueueService", "addFriendMarginTime---符合");
            this.B1();
            return 1;
        }
    }

    public static synthetic void i2(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Context p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.h2(p1, p2);
        return;
    }

    private final boolean j1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p13)
    {
        String v0_0 = this.z0();
        int v1 = 0;
        if (v0_0 != null) {
            String v2_8 = v0_0.getFrequencyType();
            if (v2_8 != 3) {
                String v0_7;
                if (v2_8 != 2) {
                    v0_7 = (v0_0.getFrequencyInterval() * 60);
                } else {
                    v0_7 = (v0_0.getFrequencyInterval() * 3600);
                }
                String v2_1 = new StringBuilder();
                v2_1.append("----margin---");
                v2_1.append(v0_7);
                com.yunke.util.j.a("AutoTaskQueueService", v2_1.toString());
                if (p13.getUpdateTime() == null) {
                    v1 = 1;
                } else {
                    String v2_4 = this.e0();
                    long v6_0 = p13.getUpdateTime();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_0);
                    if ((v2_4 - v6_0.longValue()) > ((long) v0_7)) {
                    }
                }
                int v13_8 = com.yunke.util.GsonUtils.a.d(p13);
                String v0_12 = new StringBuilder();
                v0_12.append("isTiktokVideoCommentType条件判断--isTiktokVideoCommentType----");
                v0_12.append(v1);
                v0_12.append("----");
                v0_12.append(v13_8);
                com.yunke.util.j.a("AutoTaskQueueService", v0_12.toString());
                return v1;
            } else {
                int v13_10 = v0_0.getFrequencyDailyTime();
                if (v13_10 == 0) {
                    v13_10 = "09:00";
                }
                long v6_3 = v13_10;
                int v13_11 = java.util.Calendar.getInstance();
                String v0_14 = v13_11.get(11);
                int v13_12 = v13_11.get(12);
                String v2_11 = kotlin.text.StringsKt.split$default(v6_3, new String[] {":"}), 0, 0, 6, 0);
                int v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_11, 10));
                String v2_12 = v2_11.iterator();
                while (v2_12.hasNext()) {
                    Integer v7_3;
                    Integer v7_2 = kotlin.text.StringsKt.toIntOrNull(((String) v2_12.next()));
                    if (v7_2 == null) {
                        v7_3 = 0;
                    } else {
                        v7_3 = v7_2.intValue();
                    }
                    v3_4.add(Integer.valueOf(v7_3));
                }
                String v2_15 = ((Number) v3_4.get(0)).intValue();
                int vtmp23 = ((Number) v3_4.get(1)).intValue();
                if ((v0_14 >= v2_15) && ((v0_14 != v2_15) || (v13_12 >= vtmp23))) {
                    int v13_2 = com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_time", "");
                    if (!android.text.TextUtils.isEmpty(v13_2)) {
                        return (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.utils.DateTimeFormatterUtil.a.n(), v13_2) ^ 1);
                    } else {
                        return 1;
                    }
                } else {
                    int v13_6 = new StringBuilder();
                    v13_6.append("isWechatVideoCommentType---按天执行，时间没到");
                    v13_6.append(v6_3);
                    com.yunke.util.j.a("AutoTaskQueueService", v13_6.toString());
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final boolean k1(java.util.Date p4)
    {
        if (p4) {
            java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
            return kotlin.jvm.internal.Intrinsics.areEqual(v0_1.format(p4), v0_1.format(new java.util.Date()));
        } else {
            return 0;
        }
    }

    private final boolean l(String p12, String p13, com.yunke.common.net.entity.TaskEntity p14, String p15)
    {
        kotlin.Unit v3 = 0;
        if ((kotlin.text.StringsKt.contains$default(p15, "auto_add_send_message", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "auto_add_wechat_add_friend", 0, 2, 0))) {
            if ((com.yunke.helper.autoTask.NotifyFriendRequestSession.a.c() != com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.b) || ((!kotlin.text.StringsKt.contains$default(p15, "auto_add_send_message", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(p15, "auto_add_wechat_add_friend", 0, 2, 0)))) {
                String v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            if (kotlin.text.StringsKt.contains$default(p15, "auto_add_wechat_add_friend", 0, 2, 0)) {
                this.i(0);
            }
            if (v0_3 != null) {
                com.yunke.util.j.a("AutoTaskQueueService", "通知启动轮：跳过批次/每日数量限制");
            } else {
                if (this.P(p12)) {
                    String v2_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                    String v0_6 = com.yunke.util.FunctionalFrequencyUtil.a.h(v2_1, p12);
                    if (v0_6 > null) {
                        StringBuilder v13_2 = new StringBuilder();
                        v13_2.append("---");
                        v13_2.append(v0_6);
                        v13_2.append("---");
                        v13_2.append(p12);
                        com.yunke.util.j.a("AutoTaskQueueService", v13_2.toString());
                    } else {
                        if (p14 != null) {
                            String v0_7 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "mContext");
                            String v12_5 = com.yunke.repository.db.AppDB.Companion.get(v0_7).getPendingTasksDao();
                            String v0_8 = p14.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "task.taskKey");
                            if (v12_5.getPendingTasks(p13, v0_8) != null) {
                                v3 = kotlin.Unit.INSTANCE;
                            }
                            if (v3 == null) {
                                android.app.Application v6_1 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "mContext");
                                String v8 = p14.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "task.taskKey");
                                com.yunke.util.TaskAutoManager.a.c(v6_1, p13, v8, "", 1);
                            }
                        }
                        com.yunke.util.j.a("AutoTaskQueueService", "1212---数量不对");
                        return 0;
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "-----微信号没有剩余批次了---直接返回false---");
                    return 0;
                }
            }
        }
        return 1;
    }

    private final android.content.pm.PackageInfo l0(android.content.Context p2, String p3)
    {
        try {
            return p2.getPackageManager().getPackageInfo(p3, 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    private final void l2(android.content.Context p5, android.content.Intent p6)
    {
        long v0_0 = System.currentTimeMillis();
        com.yunke.helper.autoTask.AiTaskAutoUtil.b = v0_0;
        String v6_2 = android.app.PendingIntent.getActivity(p5, 888, p6, 201326592);
        String v5_3 = p5.getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3, "null cannot be cast to non-null type android.app.AlarmManager");
        ((android.app.AlarmManager) v5_3).set(0, (v0_0 + ((long) 2000)), v6_2);
        com.yunke.util.j.c("AutoTaskQueueService", "---appModel != null---scheduleAutoStartActivity1111--");
        return;
    }

    static synthetic boolean m(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, com.yunke.common.net.entity.TaskEntity p3, String p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.l(p1, p2, p3, p4);
    }

    private final boolean m1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p13)
    {
        String v0_0 = this.C0();
        int v1 = 0;
        if (v0_0 != null) {
            String v2_8 = v0_0.getFrequencyType();
            if (v2_8 != 3) {
                String v0_7;
                if (v2_8 != 2) {
                    v0_7 = (v0_0.getFrequencyInterval() * 60);
                } else {
                    v0_7 = (v0_0.getFrequencyInterval() * 3600);
                }
                String v2_1 = new StringBuilder();
                v2_1.append("----margin---");
                v2_1.append(v0_7);
                com.yunke.util.j.a("AutoTaskQueueService", v2_1.toString());
                if (p13.getUpdateTime() == null) {
                    v1 = 1;
                } else {
                    String v2_4 = this.e0();
                    long v6_0 = p13.getUpdateTime();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_0);
                    if ((v2_4 - v6_0.longValue()) > ((long) v0_7)) {
                    }
                }
                int v13_8 = com.yunke.util.GsonUtils.a.d(p13);
                String v0_12 = new StringBuilder();
                v0_12.append("isWechatVideoCommentType条件判断--isWechatVideoCommentType----");
                v0_12.append(v1);
                v0_12.append("----");
                v0_12.append(v13_8);
                com.yunke.util.j.a("AutoTaskQueueService", v0_12.toString());
                return v1;
            } else {
                int v13_10 = v0_0.getFrequencyDailyTime();
                if (v13_10 == 0) {
                    v13_10 = "09:00";
                }
                long v6_3 = v13_10;
                int v13_11 = java.util.Calendar.getInstance();
                String v0_14 = v13_11.get(11);
                int v13_12 = v13_11.get(12);
                String v2_11 = kotlin.text.StringsKt.split$default(v6_3, new String[] {":"}), 0, 0, 6, 0);
                int v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_11, 10));
                String v2_12 = v2_11.iterator();
                while (v2_12.hasNext()) {
                    Integer v7_3;
                    Integer v7_2 = kotlin.text.StringsKt.toIntOrNull(((String) v2_12.next()));
                    if (v7_2 == null) {
                        v7_3 = 0;
                    } else {
                        v7_3 = v7_2.intValue();
                    }
                    v3_4.add(Integer.valueOf(v7_3));
                }
                String v2_15 = ((Number) v3_4.get(0)).intValue();
                int vtmp23 = ((Number) v3_4.get(1)).intValue();
                if ((v0_14 >= v2_15) && ((v0_14 != v2_15) || (v13_12 >= vtmp23))) {
                    int v13_2 = com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_time", "");
                    if (!android.text.TextUtils.isEmpty(v13_2)) {
                        return (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.utils.DateTimeFormatterUtil.a.n(), v13_2) ^ 1);
                    } else {
                        return 1;
                    }
                } else {
                    int v13_6 = new StringBuilder();
                    v13_6.append("isWechatVideoCommentType---按天执行，时间没到");
                    v13_6.append(v6_3);
                    com.yunke.util.j.a("AutoTaskQueueService", v13_6.toString());
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final void n2()
    {
        String v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.d;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.yunke.util.j.c("AutoTaskQueueService", "---appModel != null---关闭job--");
        return;
    }

    public static synthetic kotlin.Triple o(com.yunke.helper.autoTask.AiTaskAutoUtil p6, android.content.Context p7, String p8, int p9, String p10, com.yunke.common.net.entity.TaskEntity p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.n(p7, p8, p9, p10, p11);
    }

    private final boolean o1(com.yunke.repository.db.table.OpenMoreHostingSettingModel p13)
    {
        String v0_0 = this.D0();
        int v1 = 0;
        if (v0_0 != null) {
            String v2_8 = v0_0.getFrequencyType();
            if (v2_8 != 3) {
                String v0_7;
                if (v2_8 != 2) {
                    v0_7 = (v0_0.getFrequencyInterval() * 60);
                } else {
                    v0_7 = (v0_0.getFrequencyInterval() * 3600);
                }
                String v2_1 = new StringBuilder();
                v2_1.append("----margin---");
                v2_1.append(v0_7);
                com.yunke.util.j.a("AutoTaskQueueService", v2_1.toString());
                if (p13.getUpdateTime() == null) {
                    v1 = 1;
                } else {
                    String v2_4 = this.e0();
                    long v6_0 = p13.getUpdateTime();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_0);
                    if ((v2_4 - v6_0.longValue()) > ((long) v0_7)) {
                    }
                }
                int v13_8 = com.yunke.util.GsonUtils.a.d(p13);
                String v0_12 = new StringBuilder();
                v0_12.append("isXHSVideoCommentType条件判断--isXHSVideoCommentType----");
                v0_12.append(v1);
                v0_12.append("----");
                v0_12.append(v13_8);
                com.yunke.util.j.a("AutoTaskQueueService", v0_12.toString());
                return v1;
            } else {
                int v13_10 = v0_0.getFrequencyDailyTime();
                if (v13_10 == 0) {
                    v13_10 = "09:00";
                }
                long v6_3 = v13_10;
                int v13_11 = java.util.Calendar.getInstance();
                String v0_14 = v13_11.get(11);
                int v13_12 = v13_11.get(12);
                String v2_11 = kotlin.text.StringsKt.split$default(v6_3, new String[] {":"}), 0, 0, 6, 0);
                int v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_11, 10));
                String v2_12 = v2_11.iterator();
                while (v2_12.hasNext()) {
                    Integer v7_3;
                    Integer v7_2 = kotlin.text.StringsKt.toIntOrNull(((String) v2_12.next()));
                    if (v7_2 == null) {
                        v7_3 = 0;
                    } else {
                        v7_3 = v7_2.intValue();
                    }
                    v3_4.add(Integer.valueOf(v7_3));
                }
                String v2_15 = ((Number) v3_4.get(0)).intValue();
                int vtmp23 = ((Number) v3_4.get(1)).intValue();
                if ((v0_14 >= v2_15) && ((v0_14 != v2_15) || (v13_12 >= vtmp23))) {
                    int v13_2 = com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_time", "");
                    if (!android.text.TextUtils.isEmpty(v13_2)) {
                        return (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.utils.DateTimeFormatterUtil.a.n(), v13_2) ^ 1);
                    } else {
                        return 1;
                    }
                } else {
                    int v13_6 = new StringBuilder();
                    v13_6.append("isWechatVideoCommentType---按天执行，时间没到");
                    v13_6.append(v6_3);
                    com.yunke.util.j.a("AutoTaskQueueService", v13_6.toString());
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public static synthetic void q2(com.yunke.helper.autoTask.AiTaskAutoUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        p0.p2(p1, p2);
        return;
    }

    public static synthetic boolean r0(com.yunke.helper.autoTask.AiTaskAutoUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.q0(p1);
    }

    private final Object s(com.yunke.common.net.AutoMaticFriendVerificationModel p11, kotlin.coroutines.Continuation p12)
    {
        if (!p11.getContents().isEmpty()) {
            Object v11_7 = p11.getContents();
            java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_7, 10));
            Object v11_4 = v11_7.iterator();
            while (v11_4.hasNext()) {
                String v1_5 = ((com.yunke.common.net.entity.ContentModel) v11_4.next());
                com.yunke.repository.db.model.MsgContent v2_1 = new com.yunke.repository.db.model.MsgContent(0, 0, 0, 0, 0, 31, 0);
                v2_1.setAnswerType(v1_5.getType());
                v2_1.setRemark(v1_5.getDesc());
                boolean v3_3 = v1_5.getType();
                switch (v3_3.hashCode()) {
                    case 49:
                        if (v3_3.equals("1")) {
                            v2_1.setAnswer(v1_5.getContent());
                        } else {
                            v2_1.setAnswer(v1_5.getContent());
                        }
                        break;
                    case 50:
                        if (v3_3.equals("2")) {
                            if ((!kotlin.text.StringsKt.startsWith$default(v1_5.getContent(), "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v1_5.getContent(), "https://", 0, 2, 0))) {
                                v2_1.setFile_url(v1_5.getContent());
                            } else {
                                v2_1.setAnswer(v1_5.getContent());
                            }
                        }
                        break;
                    case 51:
                        if (v3_3.equals("3")) {
                        }
                        break;
                    case 52:
                        if (v3_3.equals("4")) {
                            if ((!kotlin.text.StringsKt.startsWith$default(v1_5.getContent(), "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v1_5.getContent(), "https://", 0, 2, 0))) {
                                v2_1.setFile_url(v1_5.getContent());
                            } else {
                                v2_1.setAnswer(v1_5.getContent());
                            }
                        }
                        break;
                    case 53:
                        if (v3_3.equals("5")) {
                        }
                        break;
                    default:
                }
                v0_1.add(v2_1);
            }
            return com.yunke.helper.script.aggregateChat.AggregateChatScript.a.d(v0_1, p12);
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "素材列表为空，直接返回成功");
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1), new java.util.ArrayList());
        }
    }

    public static synthetic boolean t0(com.yunke.helper.autoTask.AiTaskAutoUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.s0(p1);
    }

    public static synthetic void t1(com.yunke.helper.autoTask.AiTaskAutoUtil p0, boolean p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.s1(p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.helper.autoTask.AiTaskAutoUtil p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.u(p1);
        return;
    }

    public static synthetic boolean v0(com.yunke.helper.autoTask.AiTaskAutoUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.u0(p1);
    }

    public static synthetic void x(com.yunke.helper.autoTask.AiTaskAutoUtil p0, android.content.Context p1, com.yunke.repository.db.table.AppInstanceModel p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.w(p1, p2, p3);
        return;
    }

    private final com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel y(java.util.List p5)
    {
        String v0 = this.A0();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v2_3;
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v1_2 = v5_1.next();
            int v2_2 = ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2).getUpdateTime();
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.f1(v2_2, v0);
            }
            if (v2_3 != 0) {
            }
            return ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2);
        }
        v1_2 = 0;
        return ((com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel) v1_2);
    }

    private final com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel z(java.util.List p5)
    {
        String v0 = this.A0();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v2_3;
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v1_2 = v5_1.next();
            int v2_2 = ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_2).getUpdateTime();
            if (v2_2 == 0) {
                v2_3 = 0;
            } else {
                v2_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.f1(v2_2, v0);
            }
            if (v2_3 != 0) {
            }
            return ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_2);
        }
        v1_2 = 0;
        return ((com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel) v1_2);
    }

    public static synthetic boolean z1(com.yunke.helper.autoTask.AiTaskAutoUtil p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.OpenMoreHostingSettingModel p2, android.content.Context p3, String p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = "";
        }
        return p0.y1(p1, p2, p3, p4);
    }

    public final void A1(boolean p2)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.c.set(p2);
        return;
    }

    public final void B1()
    {
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        com.yunke.util.FunctionalFrequencyUtil.a.z(v1, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
        return;
    }

    public final com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel C(String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v2 = v0_1;
        if (!android.text.TextUtils.isEmpty(p10)) {
            com.yunke.repository.db.table.TiktokVideoCommentAggregateChatModel v4_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v4_0).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionByTaskKey(v2, Integer.valueOf(1), p8, p9, p10);
        } else {
            com.yunke.repository.db.dao.TiktokVideoCommentAggregateChatDao v0_7 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v0_7).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v2, Integer.valueOf(1), p8, p9);
        }
    }

    public final com.yunke.repository.model.WechatVideoCommentTaskModel C0()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "");
        if ((!android.text.TextUtils.isEmpty(v0_4)) || (!android.text.TextUtils.isEmpty(v0_4))) {
            int v0_1 = new com.google.gson.Gson().fromJson(v0_4, com.yunke.repository.model.WechatVideoCommentTaskModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, We…entTaskModel::class.java)");
            return ((com.yunke.repository.model.WechatVideoCommentTaskModel) v0_1);
        } else {
            return 0;
        }
    }

    public final void C1(com.yunke.repository.db.table.AppInstanceModel p3)
    {
        if (p3 != null) {
            com.yunke.helper.task.TaskId.get().autoTerraceId = p3.getAccount();
            com.yunke.helper.task.TaskId.get().autoTerraceName = p3.getName();
            return;
        } else {
            com.yunke.helper.task.TaskId.get().autoTerraceId = "";
            com.yunke.helper.task.TaskId.get().autoTerraceName = "";
            return;
        }
    }

    public final com.yunke.repository.model.WechatVideoCommentTaskModel D0()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_setting", "");
        if ((!android.text.TextUtils.isEmpty(v0_4)) || (!android.text.TextUtils.isEmpty(v0_4))) {
            int v0_1 = new com.google.gson.Gson().fromJson(v0_4, com.yunke.repository.model.WechatVideoCommentTaskModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, We…entTaskModel::class.java)");
            return ((com.yunke.repository.model.WechatVideoCommentTaskModel) v0_1);
        } else {
            return 0;
        }
    }

    public final void D1(boolean p6, String p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "type");
        StringBuilder v0_4 = com.yunke.login.l0.C().userId;
        if (v0_4 == null) {
            v0_4 = "";
        }
        long v1_3 = new StringBuilder();
        v1_3.append(p7);
        v1_3.append("get_private_msg_details");
        String v7_2 = v1_3.toString();
        if (p8 != 0) {
            v7_2 = this.j0(v7_2, p8.getAccount());
        }
        long v1_0 = this.e0();
        if (p6 != null) {
            v1_0 = (this.e0() - ((long) 900));
        }
        android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
        int v8_6 = com.yunke.repository.db.AppDB.Companion.get(v3_1).getOpenMoreHostingSettingDao().updateAggregateChatSend(v0_4, v7_2, v1_0);
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append(v7_2);
        v0_3.append("----");
        v0_3.append(v8_6);
        v0_3.append("--");
        v0_3.append(p6);
        com.yunke.util.j.a("获取私信", v0_3.toString());
        return;
    }

    public final boolean E1(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "pushType");
        String v0_4 = new StringBuilder();
        v0_4.append("----");
        v0_4.append(p6);
        com.yunke.util.j.a("获取私信", v0_4.toString());
        String v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        android.app.Application v3 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "mContext");
        if (com.yunke.helper.service.PrivateSendMessageUtil.a.f(v3, v0_2, kotlin.collections.CollectionsKt.mutableListOf(new String[] {p6}))) == null) {
            com.yunke.util.j.a("获取私信", "----没有发送内容");
            return 0;
        } else {
            com.yunke.util.j.a("获取私信", "----有发送内容");
            return 1;
        }
    }

    public final com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel F(String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v2 = v0_1;
        if (!android.text.TextUtils.isEmpty(p10)) {
            com.yunke.repository.db.table.WechatVideoCommentAggregateChatModel v4_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v4_0).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionByTaskKey(v2, Integer.valueOf(1), p8, p9, p10);
        } else {
            com.yunke.repository.db.dao.WechatVideoCommentAggregateChatDao v0_7 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v0_7).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v2, Integer.valueOf(1), p8, p9);
        }
    }

    public final void F1(android.content.Context p7, String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        String v0_5 = new StringBuilder();
        v0_5.append(p8);
        v0_5.append("auto_add_wechat_add_friend");
        com.yunke.repository.db.table.OpenMoreHostingSettingModel v8_1 = v0_5.toString();
        String v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        com.yunke.repository.db.AppDB$Companion v1 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.table.OpenMoreHostingSettingModel v8_2 = v1.get(p7).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnlyOne(v8_1, v0_2, this.i0());
        if (v8_2 != null) {
            v8_2.setTotalExecutionsTodayNumber((v8_2.getTotalExecutionsTodayNumber() + ((long) p9)));
            v1.get(p7).getOpenMoreHostingSettingDao().updatePendingTask(v8_2);
        }
        return;
    }

    public final void G1(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "task");
        com.yunke.common.utils.b0.s("key_old_send_wx_friend", com.yunke.util.GsonUtils.a.d(p2));
        return;
    }

    public final com.yunke.repository.db.table.XHSVideoCommentAggregateChatModel H(String p8, String p9, String p10)
    {
        String v2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskKey");
        com.yunke.repository.db.dao.XhsVideoCommentAggregateChatDao v9_10 = com.yunke.login.l0.C().userId;
        if (v9_10 != null) {
            v2 = v9_10;
        } else {
            v2 = "";
        }
        if (!android.text.TextUtils.isEmpty(p10)) {
            android.app.Application v0_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v0_1).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionByTaskKey(v2, Integer.valueOf(1), p8, "", p10);
        } else {
            Integer v10_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "mContext");
            return com.yunke.repository.db.AppDB.Companion.get(v10_1).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v2, Integer.valueOf(1), p8, "");
        }
    }

    public final void H1(android.content.Context p5, String p6, String p7, String p8, Integer p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskData");
        android.content.Intent v2_4 = new StringBuilder();
        v2_4.append("---appModel != null---scheduleAutoStartActivity--");
        v2_4.append(p7);
        com.yunke.util.j.c("AutoTaskQueueService", v2_4.toString());
        android.content.Intent v2_2 = new android.content.Intent(p5, com.yunke.helper.autoTask.AiTaskStartActivity);
        v2_2.addFlags(335544320);
        v2_2.putExtra("model", p6);
        v2_2.putExtra("taskData", p7);
        if (!android.text.TextUtils.isEmpty(p8)) {
            v2_2.putExtra("aggregateChatModel", p8);
        }
        if (!android.text.TextUtils.isEmpty(p10)) {
            v2_2.putExtra("videoCommentNetType", p10);
        }
        if ((p9 != null) && (p9.intValue() != 0)) {
            v2_2.putExtra("wechatVideoComment", p9.intValue());
        }
        this.j2(p5, v2_2);
        return;
    }

    public final boolean J0()
    {
        int v0_0 = com.yunke.helper.script.Script.a;
        if (!v0_0.t().get()) {
            return 0;
        } else {
            v0_0.x(0);
            com.yunke.util.j.a("AutoTaskQueueService", "主动取消托管");
            return 1;
        }
    }

    public final void J1(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.util.j.c("AutoTaskQueueService", "---scheduleAutoStartMoreAppActivity--");
        android.content.Intent v0_3 = new android.content.Intent(p4, com.yunke.helper.autoTask.AiMoreAppInfoActivity);
        v0_3.addFlags(335544320);
        v0_3.putExtra("ids", com.yunke.helper.autoTask.AiTaskAutoUtil.a.Y());
        this.j2(p4, v0_3);
        return;
    }

    public final boolean K0(String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskKey");
        com.yunke.util.j.c("AutoTaskQueueService", "--isDeleteTask---");
        com.yunke.repository.db.dao.PendingTasksDao v0_5 = com.yunke.repository.db.AppDB.Companion;
        String v2_12 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "mContext");
        String v2_11 = v0_5.get(v2_12).getPendingTasksDao().getPendingTasks(p14, p15);
        if (v2_11 != null) {
            com.yunke.util.j.c("AutoTaskQueueService", "--isDeleteTask111---");
            boolean v5_4 = v2_11.getTaskType();
            int v6_7 = v5_4.hashCode();
            String v8_3 = "企业微信";
            String v9 = "微信";
            if (v6_7 == 50) {
                if (v5_4.equals("2")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_11.getTaskTypeQ(), "2")) {
                        v8_3 = "微信";
                        v9 = v8_3;
                    }
                }
            } else {
                if (v6_7 == 51) {
                    if (v5_4.equals("3")) {
                        boolean v5_7 = v2_11.getTaskTypeQ();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_7, "6")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_7, "2")) {
                            }
                        } else {
                            v8_3 = "whatsApp";
                        }
                    }
                } else {
                    if (v6_7 == 53) {
                        if (v5_4.equals("5")) {
                        }
                    } else {
                        v8_3 = "小红书";
                        if (v6_7 == 1634) {
                            if (v5_4.equals("35")) {
                            }
                        } else {
                            if (v6_7 == 1572) {
                                if (v5_4.equals("15")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_11.isCondition(), "1")) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_11.isCondition(), "2")) {
                                            boolean v5_21 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_21, "mContext");
                                            boolean v5_2 = v0_5.get(v5_21).getAppInstanceDao().getAccountsByCategorySelect(v9);
                                            if ((v5_2) && (!v5_2.isEmpty())) {
                                                com.yunke.util.j.c("AutoTaskQueueService", "--isDeleteTask222---");
                                                int v6_2 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "mContext");
                                                StringBuilder v7_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                String v15_1 = v0_5.get(v6_2).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnlyOne(p15, p14, v7_0.i0());
                                                if (v15_1 != null) {
                                                    int v6_6 = (v15_1.getChooseAppIndex() + 1);
                                                    if (!v7_0.l1(v2_11.getTaskType())) {
                                                        v15_1.setTaskStartType(1);
                                                    }
                                                    String v2_3 = com.yunke.helper.UiApp.mContext;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "mContext");
                                                    v0_5.get(v2_3).getOpenMoreHostingSettingDao().pendingTasksInsert(v15_1);
                                                    String v2_7 = v15_1.getTaskKey();
                                                    StringBuilder v7_2 = new StringBuilder();
                                                    v7_2.append("--isDeleteTask--count--");
                                                    v7_2.append(v6_6);
                                                    v7_2.append("-");
                                                    v7_2.append(v2_7);
                                                    com.yunke.util.j.c("AutoTaskQueueService", v7_2.toString());
                                                    if (v6_6 < v5_2.size()) {
                                                        com.yunke.util.j.c("AutoTaskQueueService", "--当前还能执行，接着去执行-");
                                                        android.app.Application v1_0 = com.yunke.helper.UiApp.mContext;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                                                        v0_5.get(v1_0).getPendingTasksDao().updateExecuteCount(p14, v15_1.getTaskKey(), v6_6);
                                                        return 0;
                                                    }
                                                }
                                            }
                                            return 1;
                                        }
                                    }
                                }
                            } else {
                                if ((v6_7 == 1573) && (v5_4.equals("16"))) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_11.getTaskTypeQ(), "5")) {
                                    }
                                }
                            }
                            v9 = "抖音";
                        }
                    }
                }
            }
        }
        return 1;
    }

    public final void K1(android.content.Context p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        com.yunke.util.j.c("AutoTaskQueueService", "---appModel != null---scheduleAutoStartActivity--");
        android.content.Intent v1_2 = new android.content.Intent(p4, com.yunke.helper.autoTask.AiTaskStartActivity);
        v1_2.addFlags(335544320);
        if (!android.text.TextUtils.isEmpty(p5)) {
            v1_2.putExtra("model", p5);
        }
        String v0_2 = new com.yunke.common.net.entity.TaskEntity();
        v0_2.setTaskKey("message_reply_aggregate");
        v1_2.putExtra("taskData", com.yunke.util.GsonUtils.a.d(v0_2));
        v1_2.putExtra("aggregateChatModel", p6);
        this.j2(p4, v1_2);
        return;
    }

    public final boolean L0()
    {
        boolean v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (android.text.TextUtils.isEmpty(v0_5)) {
            return 1;
        } else {
            boolean v0_1 = com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            boolean v0_3 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1).f();
            if ((!v0_3) || (v0_3.isModify() != 1)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final boolean M0(int p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        if ((com.yunke.helper.UiApp.mContext != null) && (p8 != 0)) {
            int v0_6 = this.Z();
            if ((v0_6 != 0) && (!v0_6.isEmpty())) {
                int v0_1 = this.L0();
                if (v0_1 == 0) {
                    com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 0);
                }
                int v2_1 = com.yunke.common.utils.b0.b("KEY_GET_MORE_APP_INFO", 0);
                if ((v0_1 == 0) || (v2_1 == 0)) {
                    int v2_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
                    int v8_2 = com.yunke.repository.db.AppDB.Companion.get(v2_2).getAppInstanceDao().getAccountsByCategory(p8.getCategoryName());
                    if (v8_2 == 0) {
                        com.yunke.util.j.a("AutoTaskQueueService---1", "没有平台数据");
                        return 1;
                    } else {
                        String v3_1 = v8_2.size();
                        StringBuilder v4_1 = new StringBuilder();
                        v4_1.append("有平台数据");
                        v4_1.append(v3_1);
                        v4_1.append("--");
                        v4_1.append(p7);
                        com.yunke.util.j.a("AutoTaskQueueService---1", v4_1.toString());
                        if ((p7 != null) || (v8_2.size() != 1)) {
                            if ((p7 == null) || (p7 != v8_2.size())) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    public final void M1(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$u(p3, p4), "快手发私信");
        return;
    }

    public final boolean N0(boolean p10)
    {
        if (com.yunke.helper.UiApp.mContext != null) {
            int v0_1 = this.X();
            String v2_8 = com.yunke.util.GsonUtils.a.d(v0_1);
            int v3_12 = new StringBuilder();
            v3_12.append("idList-====");
            v3_12.append(v2_8);
            com.yunke.util.j.a("AutoTaskQueueService", v3_12.toString());
            if ((v0_1 != 0) && (!v0_1.isEmpty())) {
                if (p10 == 0) {
                    com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 0);
                }
                int v4_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                int v3_7 = com.yunke.repository.db.AppDB.Companion.get(v4_1).getAppInstanceDao().getAccountsAll();
                if (v3_7 == 0) {
                    com.yunke.util.j.a("AutoTaskQueueService---", "没有平台数据");
                    return 1;
                } else {
                    StringBuilder v6_1 = v3_7.size();
                    String v7_1 = new StringBuilder();
                    v7_1.append("有平台数据");
                    v7_1.append(v6_1);
                    com.yunke.util.j.a("AutoTaskQueueService---", v7_1.toString());
                    if (!v3_7.isEmpty()) {
                        String v2_4 = com.yunke.common.utils.b0.b("KEY_GET_MORE_APP_INFO", 0);
                        if ((p10 == 0) || (v2_4 == null)) {
                            int v10_4 = new java.util.ArrayList();
                            String v2_5 = v3_7.iterator();
                            while (v2_5.hasNext()) {
                                int v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v2_5.next()).getCategoryName();
                                if (v3_2 != 0) {
                                    v10_4.add(v3_2);
                                }
                            }
                            String v2_7 = new java.util.ArrayList();
                            int v10_5 = v10_4.iterator();
                            while (v10_5.hasNext()) {
                                int v3_13 = v10_5.next();
                                if (!kotlin.text.StringsKt.isBlank(((String) v3_13))) {
                                    v2_7.add(v3_13);
                                }
                            }
                            int v10_6 = kotlin.collections.CollectionsKt.distinct(v2_7);
                            String v2_9 = v10_6.size();
                            int v3_10 = v0_1.size();
                            StringBuilder v6_5 = new StringBuilder();
                            v6_5.append("有平台数据---");
                            v6_5.append(v2_9);
                            v6_5.append("---");
                            v6_5.append(v3_10);
                            v6_5.append("---");
                            com.yunke.util.j.a("AutoTaskQueueService---", v6_5.toString());
                            if (v0_1.size() <= v10_6.size()) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                            com.yunke.util.j.a("AutoTaskQueueService---", "不用获取，是自己修改的");
                            return 0;
                        }
                    } else {
                        com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 0);
                        return 1;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void N1(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$v(p3, p4), "Tiktok发私信");
        return;
    }

    public final Object O0(int p6, com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        int v0 = 0;
        if ((com.yunke.helper.UiApp.mContext != null) && (p7 != 0)) {
            int v8_6 = this.Z();
            if ((v8_6 != 0) && (!v8_6.isEmpty())) {
                int v8_1 = this.L0();
                if (v8_1 == 0) {
                    com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 0);
                }
                int v1_1 = com.yunke.common.utils.b0.b("KEY_GET_MORE_APP_INFO", 0);
                if ((v8_1 == 0) || (v1_1 == 0)) {
                    int v1_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
                    int v7_2 = com.yunke.repository.db.AppDB.Companion.get(v1_2).getAppInstanceDao().getAccountsByCategory(p7.getCategoryName());
                    if (v7_2 == 0) {
                        com.yunke.util.j.a("AutoTaskQueueService---1", "没有平台数据");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        String v2_1 = v7_2.size();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("有平台数据");
                        v3_1.append(v2_1);
                        v3_1.append("--");
                        v3_1.append(p6);
                        com.yunke.util.j.a("AutoTaskQueueService---1", v3_1.toString());
                        if ((p6 != null) || (v7_2.size() != 1)) {
                            if ((p6 == null) || (p6 != v7_2.size())) {
                                v0 = 1;
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final void O1(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$w(p3, p4), "抖音发私信");
        return;
    }

    public final boolean P0(java.util.List p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "installedPackages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        int v3_4 = p3.iterator();
        while (v3_4.hasNext()) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p4, ((android.content.pm.PackageInfo) v3_4.next()).packageName)) {
                return 1;
            }
        }
        int v3_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
        if (this.l0(v3_1, p4) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void P1(com.yunke.repository.db.table.AggregateChatModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$x(p3, p4), "小红书发私信");
        return;
    }

    public final String Q(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        boolean v0_3 = new StringBuilder();
        v0_3.append(p2);
        v0_3.append("auto_add_wechat_add_friend");
        String v2_1 = v0_3.toString();
        if ((p3 != null) && (!android.text.TextUtils.isEmpty(p3))) {
            v2_1 = this.j0(v2_1, p3);
        }
        return v2_1;
    }

    public final boolean Q0()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "")) ^ 1);
    }

    public final void Q1(android.content.Context p10, boolean p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        if ((com.yunke.helper.script.Script.a.u().get()) && ((this.r1()) && ((this.n1()) && (com.yunke.helper.UiApp.mContext != null)))) {
            int v0_7;
            com.yunke.util.j.a("AutoTaskQueueService", "加好友启动托管");
            int v0_6 = p10.getSystemService("alarm");
            if (!(v0_6 instanceof android.app.AlarmManager)) {
                v0_7 = 0;
            } else {
                v0_7 = ((android.app.AlarmManager) v0_6);
            }
            String v2_5 = new android.content.Intent();
            v2_5.putExtra("type", "startTask");
            v2_5.putExtra("isFromMqtt", 1);
            v2_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
            android.app.PendingIntent v10_1 = android.app.PendingIntent.getService(p10, 0, v2_5, 134217728);
            String v2_6 = this.e0();
            int v4_0 = this.w0();
            int v5_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.g;
            if ((v5_0 <= 0) || ((v2_6 - v5_0) >= ((long) this.w0()))) {
                this.B1();
            } else {
                int v5_6 = ((int) (((long) (v4_0 + 10)) - (v2_6 - com.yunke.helper.autoTask.AiTaskAutoUtil.g)));
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("setAddFriendAlarmManager1111---");
                v6_1.append(v5_6);
                com.yunke.util.j.a("AutoTaskQueueService", v6_1.toString());
            }
            int v5_8 = this.v1();
            StringBuilder v6_3 = new StringBuilder();
            v6_3.append("setAddFriendAlarmManager2222----time===");
            v6_3.append(v4_0);
            v6_3.append("----");
            v6_3.append(v2_6);
            com.yunke.util.j.a("AutoTaskQueueService", v6_3.toString());
            String v2_9 = new StringBuilder();
            v2_9.append("setAddFriendAlarmManager3333----time===");
            v2_9.append(v4_0);
            v2_9.append("-----isOpenSendAlarmType==");
            v2_9.append(p11);
            v2_9.append("---privateMsgDetailTime==");
            v2_9.append(v5_8);
            com.yunke.util.j.a("AutoTaskQueueService", v2_9.toString());
            if ((p11 != 0) && (v4_0 > v5_8)) {
                int v11_1 = new StringBuilder();
                v11_1.append("setAddFriendAlarmManager4444----改成sendTime---");
                v11_1.append(v5_8);
                com.yunke.util.j.a("AutoTaskQueueService", v11_1.toString());
                v4_0 = v5_8;
            }
            String v2_2 = (android.os.SystemClock.elapsedRealtime() + ((long) (v4_0 * 1000)));
            int v11_4 = new StringBuilder();
            v11_4.append("setAddFriendAlarmManager----");
            v11_4.append(v2_2);
            com.yunke.util.j.a("AutoTaskQueueService", v11_4.toString());
            if (v0_7 != 0) {
                v0_7.setExactAndAllowWhileIdle(2, v2_2, v10_1);
            }
        }
        return;
    }

    public final boolean R0()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "")) ^ 1);
    }

    public final void R1(long p1)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.g = p1;
        return;
    }

    public final long S()
    {
        return com.yunke.helper.autoTask.AiTaskAutoUtil.g;
    }

    public final boolean S0()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_setting", "")) ^ 1);
    }

    public final void S1()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.g = this.e0();
        return;
    }

    public final int T()
    {
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        return com.yunke.util.FunctionalFrequencyUtil.a.u(v1, com.yunke.helper.autoTask.AiTaskAutoUtil$d.a);
    }

    public final void T1(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        if ((com.yunke.helper.script.Script.a.u().get()) && ((this.r1()) && ((this.n1()) && (com.yunke.helper.UiApp.mContext != null)))) {
            int v0_7;
            com.yunke.util.j.a("启动定时任务", "启动托管");
            int v0_6 = p7.getSystemService("alarm");
            if (!(v0_6 instanceof android.app.AlarmManager)) {
                v0_7 = 0;
            } else {
                v0_7 = ((android.app.AlarmManager) v0_6);
            }
            int v1_3 = new android.content.Intent();
            v1_3.putExtra("type", "startTask");
            v1_3.putExtra("isFromMqtt", 1);
            v1_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
            android.app.PendingIntent v7_1 = android.app.PendingIntent.getService(p7, 0, v1_3, 134217728);
            int v1_4 = this.v1();
            long v2_5 = new StringBuilder();
            v2_5.append("---sendTime===");
            v2_5.append(v1_4);
            com.yunke.util.j.a("AutoTaskQueueService", v2_5.toString());
            long v2_7 = android.os.SystemClock.elapsedRealtime();
            if (v0_7 != 0) {
                v0_7.setExactAndAllowWhileIdle(2, (v2_7 + ((long) (v1_4 * 1000))), v7_1);
            }
        }
        return;
    }

    public final int U(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskKey");
        com.yunke.helper.autoTask.AiTaskAutoUtil v0_6 = new StringBuilder();
        v0_6.append(p7);
        v0_6.append("auto_add_wechat_add_friend");
        int v7_1 = v0_6.toString();
        com.yunke.helper.autoTask.AiTaskAutoUtil v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == null) {
            v0_2 = "";
        }
        int v6_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnlyOne(v7_1, v0_2, this.i0());
        if (v6_3 != 0) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v0_4 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            long v1_4 = (((long) v0_4.T()) - v6_3.getTotalExecutionsTodayNumber());
            if (v1_4 > 0) {
                com.yunke.util.j.c("AutoTaskQueueService", "--当前没有设置多开，直接启动111---");
                if (v1_4 > ((long) v0_4.O())) {
                    return v0_4.O();
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public final boolean U0()
    {
        int v0_0 = this.p0();
        if ((v0_0 == 0) || (!v0_0.contains("ajk"))) {
            com.yunke.util.j.c("AutoTaskQueueService", "没有ajk");
            return 0;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "有ajk");
            return 1;
        }
    }

    public final void U1(long p1)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil.b = p1;
        return;
    }

    public final java.util.List V()
    {
        java.util.List v0_0 = this.a0();
        if (!v0_0.isEmpty()) {
            String v2_10 = com.yunke.util.GsonUtils.a.d(v0_0);
            boolean v3_0 = new StringBuilder();
            v3_0.append("_--sss---");
            v3_0.append(v2_10);
            com.yunke.util.LogUtils.a.c(v3_0.toString());
            java.util.Iterator v1_1 = new java.util.ArrayList();
            java.util.List v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                String v2_8 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v2_8).getTaskType(), "3")) {
                    v1_1.add(v2_8);
                }
            }
            java.util.List v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_1, 10));
            java.util.Iterator v1_3 = v1_1.iterator();
            while (v1_3.hasNext()) {
                String v2_7 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v1_3.next()).getTaskTypeQ();
                if (kotlin.text.StringsKt.isBlank(v2_7)) {
                    v2_7 = 0;
                }
                if (v2_7 == null) {
                    v2_7 = "1";
                }
                v0_3.add(v2_7);
            }
            return kotlin.collections.CollectionsKt.distinct(v0_3);
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final boolean V0()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "103")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void V1(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        if ((this.Z0()) && ((this.R0()) && ((com.yunke.helper.script.Script.a.u().get()) && ((this.r1()) && ((this.n1()) && (com.yunke.helper.UiApp.mContext != null)))))) {
            long v0_6 = this.C0();
            if (v0_6 != 0) {
                String v1_0 = v0_6.getFrequencyType();
                if (v1_0 != 3) {
                    int v2_4;
                    com.yunke.util.j.a("启动视频号定时任务", "启动托管");
                    int v2_3 = p7.getSystemService("alarm");
                    if (!(v2_3 instanceof android.app.AlarmManager)) {
                        v2_4 = 0;
                    } else {
                        v2_4 = ((android.app.AlarmManager) v2_3);
                    }
                    long v0_9;
                    int v3_3 = new android.content.Intent();
                    v3_3.putExtra("type", "startTask");
                    v3_3.putExtra("isFromMqtt", 1);
                    v3_3.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                    android.app.PendingIntent v7_1 = android.app.PendingIntent.getService(p7, 0, v3_3, 134217728);
                    if (v1_0 != 2) {
                        v0_9 = (v0_6.getFrequencyInterval() * 60);
                    } else {
                        v0_9 = (v0_6.getFrequencyInterval() * 3600);
                    }
                    String v1_2 = new StringBuilder();
                    v1_2.append("---sendTime===");
                    v1_2.append(v0_9);
                    com.yunke.util.j.a("AutoTaskQueueService", v1_2.toString());
                    long v4_6 = android.os.SystemClock.elapsedRealtime();
                    if (v2_4 != 0) {
                        v2_4.setExactAndAllowWhileIdle(2, (v4_6 + ((long) (v0_9 * 1000))), v7_1);
                    }
                } else {
                    com.yunke.util.j.a("启动视频号定时任务", "按天，不需要起定时");
                    return;
                }
            }
        }
        return;
    }

    public final String W(com.yunke.common.net.entity.TaskEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskModel");
        boolean v0_3 = p9.getTaskType();
        if (v0_3) {
            String v2_2 = v0_3.hashCode();
            if (v2_2 == 50) {
                if (!v0_3.equals("2")) {
                    return "微信";
                }
            } else {
                if (v2_2 == 53) {
                    if (!v0_3.equals("5")) {
                        return "微信";
                    }
                } else {
                    if (v2_2 == 1634) {
                        if (v0_3.equals("35")) {
                            return "小红书";
                        }
                    } else {
                        if (v2_2 == 1572) {
                            if ((v0_3.equals("15")) && (!android.text.TextUtils.isEmpty(p9.getIsCondition()))) {
                                boolean v9_6 = p9.getIsCondition();
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_6, "1")) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v9_6, "2")) {
                                        return "抖音";
                                    }
                                } else {
                                    return "小红书";
                                }
                            }
                        } else {
                            if ((v2_2 == 1573) && (v0_3.equals("16"))) {
                                if (!android.text.TextUtils.equals(p9.getTaskTypeQ(), "5")) {
                                    return "抖音";
                                } else {
                                    return "小红书";
                                }
                            }
                        }
                    }
                    return "微信";
                }
            }
            if (android.text.TextUtils.equals(p9.getTaskTypeQ(), "2")) {
                return "企业微信";
            }
        }
        return "微信";
    }

    public final boolean W0()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "101")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean X0()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "187")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final String Y()
    {
        String v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            String v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                if (v0_2.f() != null) {
                    boolean v2_1 = v0_2.f();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    if (!android.text.TextUtils.isEmpty(v2_1.getPlatform())) {
                        String v0_3 = v0_2.f();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                        return v0_3.getPlatform();
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final void Y1(android.content.Context p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "data");
        if (p5.getWaterArmyConfig() != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getWaterArmyConfig().getPlatform(), "tiktok")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getWaterArmyConfig().getPlatform(), "xhs")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getWaterArmyConfig().getPlatform(), "bilibili")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getWaterArmyConfig().getPlatform(), "dazhong")) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(p5.getWaterArmyConfig().getPlatform(), "gongzhonghao")) {
                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$e0(p5, p4, 0), "公众号社媒互动");
                            }
                        } else {
                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$d0(p5, p4, 0), "大众点评社媒互动");
                            return;
                        }
                    } else {
                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$c0(p5, p4, 0), "哔哩哔哩社媒互动");
                        return;
                    }
                } else {
                    com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.autoTask.AiTaskAutoUtil$a0(p5, p4, 0), "小红书社媒互动", com.yunke.helper.autoTask.AiTaskAutoUtil$b0.a);
                    return;
                }
            } else {
                com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.autoTask.AiTaskAutoUtil$y(p5, p4, 0), "抖音社媒互动", com.yunke.helper.autoTask.AiTaskAutoUtil$z.a);
                return;
            }
        }
        return;
    }

    public final java.util.List Z()
    {
        java.util.Iterator v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v1_6)) {
            java.util.ArrayList v1_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v1_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if ((v1_1 != null) && (v1_1.f() != null)) {
                Object v2_1 = v1_1.f();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                if (!android.text.TextUtils.isEmpty(v2_1.getPlatform())) {
                    java.util.Iterator v0_2 = v1_1.f();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                    java.util.Iterator v0_4 = kotlin.text.StringsKt.split$default(v0_2.getPlatform(), new String[] {","}), 0, 0, 6, 0);
                    java.util.ArrayList v1_5 = new java.util.ArrayList();
                    java.util.Iterator v0_5 = v0_4.iterator();
                    while (v0_5.hasNext()) {
                        Object v2_7 = v0_5.next();
                        if (((String) v2_7).length() > 0) {
                            v1_5.add(v2_7);
                        }
                    }
                    return v1_5;
                }
            }
        }
        return v0_1;
    }

    public final boolean Z0()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "186")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void Z1(android.content.Context p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$f0(p4, p3), "抖音评论互动");
        return;
    }

    public final java.util.List a0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.List v1_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v1_4)) {
            java.util.List v1_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v1_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if ((v1_1 != null) && (v1_1.f() != null)) {
                boolean v2_1 = v1_1.f();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                if (!android.text.TextUtils.isEmpty(v2_1.getHostingFuncIds())) {
                    java.util.List v1_3 = this.f0(v1_1);
                    if ((v1_3 != null) && (!v1_3.isEmpty())) {
                        return v1_3;
                    } else {
                        return v0_1;
                    }
                }
            }
        }
        return v0_1;
    }

    public final boolean a1()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "188")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void a2(android.content.Context p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        String v7_3 = this.B();
        if (v7_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$g0(v7_3, p8, 0), 3, 0);
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有查询到抖音评论互动回复实体");
            return;
        }
    }

    public final java.util.List b0()
    {
        java.util.List v0_1 = new java.util.ArrayList();
        String v1_4 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v1_4)) {
            String v1_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v1_4, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v1_1 != null) {
                java.util.List v0_2 = this.f0(v1_1);
                if ((v0_2 != null) && (!v0_2.isEmpty())) {
                    java.util.ArrayList v2_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
                    java.util.List v0_3 = v0_2.iterator();
                    while (v0_3.hasNext()) {
                        Object v3_8;
                        Object v3_7 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_3.next());
                        boolean v4_3 = v3_7.getTaskType();
                        switch (v4_3.hashCode()) {
                            case 48879:
                                if (!v4_3.equals("186")) {
                                    v3_8 = v3_7.getTaskType();
                                } else {
                                    v3_8 = "22";
                                }
                                break;
                            case 48880:
                                if (v4_3.equals("187")) {
                                    v3_8 = "23";
                                }
                                break;
                            case 48881:
                                if (v4_3.equals("188")) {
                                    v3_8 = "24";
                                }
                                break;
                            case 50549:
                                if (v4_3.equals("302")) {
                                    v3_8 = "2";
                                }
                                break;
                            case 50550:
                                if (v4_3.equals("303")) {
                                    v3_8 = "5";
                                }
                                break;
                            default:
                        }
                        v2_2.add(v3_8);
                    }
                    java.util.List v0_4 = kotlin.collections.CollectionsKt.distinct(v2_2);
                    java.util.ArrayList v2_5 = new java.util.ArrayList();
                    java.util.List v0_5 = v0_4.iterator();
                    while (v0_5.hasNext()) {
                        Object v3_5 = v0_5.next();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_5), "36")) {
                            v2_5.add(v3_5);
                        }
                    }
                    return kotlin.collections.CollectionsKt.plus(v2_5, "36");
                } else {
                    return kotlin.collections.CollectionsKt.listOf("36");
                }
            }
        }
        return v0_1;
    }

    public final boolean b1()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "102")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void b2(android.content.Context p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$h0(p4, p3), "微信视频号互动");
        return;
    }

    public final com.yunke.common.net.AutoMaticFriendVerificationModel c0(boolean p24)
    {
        java.util.List v0_1 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it");
        com.yunke.common.net.AutoMaticFriendVerificationModel v2_2 = 0;
        if (v0_1.length() <= 0) {
            v0_1 = 0;
        }
        if (v0_1 != null) {
            v2_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v0_1, com.yunke.common.net.AutoMaticFriendVerificationModel));
        }
        if (v2_2 != null) {
            return v2_2;
        } else {
            com.yunke.common.net.AutoMaticFriendVerificationModel v3_1 = new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
            if (p24) {
                com.yunke.common.net.entity.ContentModel v4_2 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                v4_2.setType("1");
                v4_2.setContent("你好");
                v3_1.setContents(kotlin.collections.CollectionsKt.listOf(v4_2));
            }
            return v3_1;
        }
    }

    public final boolean c1()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != 0) {
                int v0_3 = this.f0(v0_2);
                if ((v0_3 != 0) && (!v0_3.isEmpty())) {
                    if ((v0_3 == 0) || (!v0_3.isEmpty())) {
                        int v0_4 = v0_3.iterator();
                        while (v0_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_4.next()).getTaskType(), "104")) {
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void d2(android.content.Context p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        String v7_3 = this.E();
        if (v7_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$i0(v7_3, p8, 0), 3, 0);
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有查询到视频号互动回复实体");
            return;
        }
    }

    public final long e0()
    {
        return (System.currentTimeMillis() / ((long) 1000));
    }

    public final void e2(android.content.Context p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$j0(p4, p3), "小红书评论互动");
        return;
    }

    public final void f2(android.content.Context p7, com.yunke.repository.db.table.AppInstanceModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        String v7_3 = this.J();
        if (v7_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$k0(v7_3, p8, 0), 3, 0);
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有查询到小红书评论互动回复实体");
            return;
        }
    }

    public final void g0()
    {
        if (com.yunke.helper.UiApp.mContext != null) {
            java.util.List v0_6 = this.Y();
            com.yunke.helper.autoTask.AiTaskAutoUtil.h.clear();
            if (android.text.TextUtils.isEmpty(v0_6)) {
                v0_6 = "wechat,tiktok,tki,xhs,ks,qw";
            }
            String v1_6 = com.yunke.helper.UiApp.mContext.getPackageManager().getInstalledPackages(128);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "mContext.packageManager.…_META_DATA,\n            )");
            if (((kotlin.text.StringsKt.contains$default(v0_6, "wechat", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "微信", 0, 2, 0))) && (this.P0(v1_6, "com.tencent.mm"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("wechat");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_6, "tiktok", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "抖音", 0, 2, 0))) && (this.P0(v1_6, "com.ss.android.ugc.aweme"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("tiktok");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_6, "tki", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "TikTok", 0, 2, 0))) && (this.P0(v1_6, "com.zhiliaoapp.musically"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("tki");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_6, "xhs", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "小红书", 0, 2, 0))) && (this.P0(v1_6, "com.xingin.xhs"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("xhs");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_6, "ks", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "快手", 0, 2, 0))) && (this.P0(v1_6, "com.smile.gifmaker"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("ks");
            }
            if (((kotlin.text.StringsKt.contains$default(v0_6, "qw", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v0_6, "企业微信", 0, 2, 0))) && (this.P0(v1_6, "com.tencent.wework"))) {
                com.yunke.helper.autoTask.AiTaskAutoUtil.h.add("qw");
            }
            java.util.List v0_4 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.autoTask.AiTaskAutoUtil.h);
            String v1_3 = new StringBuilder();
            v1_3.append("appList-====");
            v1_3.append(v0_4);
            com.yunke.util.j.a("AutoTaskQueueService", v1_3.toString());
            return;
        } else {
            return;
        }
    }

    public final void g2(android.content.Context p7, com.yunke.repository.db.table.AppInstanceModel p8, com.yunke.common.net.entity.TaskEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "data");
        if (p9.getFarmConfig() != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "4")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "5")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "1")) {
                        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$n0(p9, 0), 3, 0);
                    }
                } else {
                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$m0(p9, 0), 3, 0);
                    return;
                }
            } else {
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$l0(p9, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void h(String p22, String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "userids");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "taskKey");
        com.yunke.repository.db.table.PendingTasksModel v3_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "mContext");
        com.yunke.repository.db.dao.PendingTasksDao v2_1 = com.yunke.repository.db.AppDB.Companion.get(v3_2).getPendingTasksDao();
        com.yunke.repository.db.table.PendingTasksModel v3_1 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v3_1.setTaskKey(p23);
        v3_1.setUserId(p22);
        v3_1.setTaskStatus("1");
        v3_1.setUpdateTime(new java.util.Date());
        v2_1.pendingTasksInsert(v3_1);
        return;
    }

    public final int h0()
    {
        return 10;
    }

    public final boolean h1(String p2, android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        if (this.N(p2, p3, p4) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void h2(android.content.Context p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        com.yunke.util.TaskAutoManager.a.u(1);
        com.yunke.util.j.c("AutoTaskQueueService", "----startAutomaticFriendVerification---");
        com.yunke.common.net.AutoMaticFriendVerificationModel v5 = com.yunke.helper.autoTask.AiTaskAutoUtil.d0(this, 0, 1, 0);
        if (!v5.getContents().isEmpty()) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$o0(v5, p14, p13, 0), 3, 0);
            return;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "----startAutomaticFriendVerification---11111");
            com.yunke.helper.ui.task.TaskDataUtils.K(com.yunke.helper.ui.task.TaskDataUtils.a, v5, p14, 0, 4, 0);
            return;
        }
    }

    public final java.util.Date i0()
    {
        java.util.Date v0_0 = java.util.Calendar.getInstance();
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        java.util.Date v0_1 = v0_0.getTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "calendar.time");
        return v0_1;
    }

    public final com.yunke.repository.db.table.OpenMoreHostingSettingModel i1(String p2, android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        return this.N(p2, p3, p4);
    }

    public final void j(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        if (com.yunke.helper.UiApp.mContext != null) {
            int v0_1;
            com.yunke.util.j.a("定时任务", "取消托管");
            int v0_5 = p5.getSystemService("alarm");
            if (!(v0_5 instanceof android.app.AlarmManager)) {
                v0_1 = 0;
            } else {
                v0_1 = ((android.app.AlarmManager) v0_5);
            }
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putExtra("type", "startTask");
            v1_2.putExtra("isFromMqtt", 1);
            v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
            android.app.PendingIntent vtmp5 = android.app.PendingIntent.getService(p5, 0, v1_2, 134217728);
            if (v0_1 != 0) {
                v0_1.cancel(vtmp5);
            }
        }
        return;
    }

    public final String j0(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "account");
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append(p2);
        v0_3.append(p3);
        return v0_3.toString();
    }

    public final void j2(android.content.Context p8, android.content.Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "启动账号检测中");
        this.A1(0);
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$p0(p8, p9, 0), 3, 0);
        return;
    }

    public final java.util.List k(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "list");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.List v7_4 = p7.iterator();
        while (v7_4.hasNext()) {
            Object v1_0 = v7_4.next();
            boolean v2_1 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v1_0);
            boolean v2_3 = com.yunke.helper.utils.FunctionConfigHelper.a.h(v2_1.getTaskType(), v2_1.getTaskTypeQ(), v2_1.isCondition());
            if ((!v2_3) || (com.yunke.helper.utils.j.b(v2_3.intValue()))) {
                v0_2.add(v1_0);
            }
        }
        if (!v0_2.isEmpty()) {
            return kotlin.collections.CollectionsKt.toMutableList(v0_2);
        } else {
            return 0;
        }
    }

    public final java.util.List k0()
    {
        java.util.ArrayList v0_10 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            java.util.ArrayList v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_10, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                java.util.ArrayList v0_3 = this.f0(v0_2);
                if ((v0_3 != null) && (!v0_3.isEmpty())) {
                    return v0_3;
                } else {
                    return new java.util.ArrayList();
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    public final void k2(android.content.Context p7, android.content.Intent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "intent");
        this.A1(0);
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$q0(p8, 0), 3, 0);
        return;
    }

    public final boolean l1(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskType");
        return kotlin.jvm.internal.Intrinsics.areEqual(p2, "3");
    }

    public final String m0()
    {
        String v0_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            String v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_2 != null) {
                if (v0_2.f() != null) {
                    String v0_3 = v0_2.f();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                    String v0_4 = v0_3.getHostingFuncs();
                    if (!v0_4.isEmpty()) {
                        java.util.ArrayList v1_2 = new java.util.ArrayList();
                        String v0_5 = v0_4.iterator();
                        while (v0_5.hasNext()) {
                            String v2_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.F0(((com.yunke.repository.model.GetEnterpriseHostingListModel) v0_5.next()));
                            if (v2_5 != null) {
                                v1_2.add(v2_5);
                            }
                        }
                        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.distinct(v1_2), ",", 0, 0, 0, 0, 0, 62, 0);
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final void m2(android.content.Context p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "wakeupInfo");
        android.content.Intent v2_1 = new android.content.Intent(p5, com.yunke.helper.autoTask.AiTaskStartActivity);
        v2_1.addFlags(335544320);
        v2_1.putExtra("wakeupInfo", p7);
        v2_1.putExtra("taskData", p6);
        this.j2(p5, v2_1);
        return;
    }

    public final kotlin.Triple n(android.content.Context p8, String p9, int p10, String p11, com.yunke.common.net.entity.TaskEntity p12)
    {
        Integer v10_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        switch (p10) {
            case 1:
                v10_1 = "抖音";
                break;
            case 2:
                v10_1 = "小红书";
                break;
            case 3:
                v10_1 = "抖音国际版";
                break;
            case 4:
                v10_1 = "快手";
                break;
            case 5:
                v10_1 = "企业微信";
                break;
            case 6:
                v10_1 = "WhatsApp";
                break;
            case 7:
                v10_1 = "安居客";
                break;
            default:
                v10_1 = "微信";
        }
        java.util.List v4 = com.yunke.repository.db.AppDB.Companion.get(p8).getAppInstanceDao().getAccountsByCategorySelect(v10_1);
        if ((v4 != null) && (!v4.isEmpty())) {
            kotlin.Triple v8_1 = this.K(p9, p8, v4, p11, p12);
            com.yunke.util.j.a("AutoTaskQueueService----backModel==21212", com.yunke.util.GsonUtils.a.d(v8_1));
            if (v8_1 != null) {
                if (v8_1.getChooseAppIndex() < v4.size()) {
                    this.C1(((com.yunke.repository.db.table.AppInstanceModel) v4.get(v8_1.getChooseAppIndex())));
                    return new kotlin.Triple(Integer.valueOf(2), v4.get(v8_1.getChooseAppIndex()), v8_1);
                } else {
                    this.C1(0);
                    return new kotlin.Triple(Integer.valueOf(1), 0, 0);
                }
            } else {
                this.C1(0);
                return new kotlin.Triple(Integer.valueOf(1), 0, 0);
            }
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "No accounts found for checkOpenWorkInformationTask");
            this.C1(0);
            return new kotlin.Triple(Integer.valueOf(0), 0, 0);
        }
    }

    public final void n0(String p5, com.yunke.repository.db.table.AppInstanceModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        String v0_16 = new StringBuilder();
        v0_16.append("----当前数据正常，去启动--data-");
        v0_16.append(p5);
        com.yunke.util.j.c("AutoTaskQueueService", v0_16.toString());
        com.yunke.helper.task.TaskId.get().mTaskKey = p5;
        if (!kotlin.text.StringsKt.contains$default(p5, "tiktok", 0, 2, 0)) {
            if (!kotlin.text.StringsKt.contains$default(p5, "wechatv", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(p5, "wechat", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p5, "xhs", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.contains$default(p5, "tki", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(p5, "ks", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(p5, "qw", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt.contains$default(p5, "whatsapp", 0, 2, 0)) {
                                        if (kotlin.text.StringsKt.contains$default(p5, "ajk", 0, 2, 0)) {
                                            if (!com.yunke.common.utils.b0.b("key_ydjjr_flag", 0)) {
                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$e(0), "移动经纪人获取私信");
                                            } else {
                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$n(0), "检测移动经纪人");
                                                return;
                                            }
                                        }
                                        return;
                                    } else {
                                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.autoTask.AiTaskAutoUtil$m(p6, 0), "WhatsApp获取私信");
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$l(p6), "企业微信获取私信");
                                    return;
                                }
                            } else {
                                com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$k(p6), "快手获取私信");
                                return;
                            }
                        } else {
                            com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$j(p6), "Tiktok获取私信");
                            return;
                        }
                    } else {
                        com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$i(p6), "小红书获取私信");
                        return;
                    }
                } else {
                    com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$h(p6), "微信获取私信");
                    return;
                }
            } else {
                com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$g(p6), "微信视频号获取私信");
                return;
            }
        } else {
            com.yunke.helper.script.Script.a.A(new com.yunke.helper.autoTask.AiTaskAutoUtil$f(p6), "抖音获取私信");
            return;
        }
    }

    public final boolean n1()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v1_2 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_1 = com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v1_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        int v0_2 = v1_2.h();
        Boolean v2_1 = v1_2.g();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("isWorking--");
        v3_1.append(v0_2);
        v3_1.append("-----entity.start-");
        v3_1.append(v2_1);
        com.yunke.util.j.d(v3_1.toString());
        Boolean v2_2 = Boolean.TRUE;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.h(), v2_2)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.g(), v2_2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.repository.db.table.AggregateChatModel o0(String p11, java.util.List p12, android.content.Context p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        if ((p12 != null) && (!p12.isEmpty())) {
            String v0_11;
            if (!this.U0()) {
                String v2_0 = kotlin.TuplesKt.to("wechat", "message_reply_wechat");
                kotlin.TuplesKt.to("wechatv", "message_reply_wechat_video");
                kotlin.TuplesKt.to("tiktok", "message_reply_tiktok");
                kotlin.TuplesKt.to("xhs", "message_reply_xhs");
                kotlin.TuplesKt.to("tki", "message_reply_tiktok_international");
                kotlin.TuplesKt.to("ks", "message_reply_kuaishou");
                kotlin.TuplesKt.to("qw", "message_reply_qw");
                v0_11 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v2_0, kotlin.TuplesKt.to("whatsapp", "message_reply_whatsapp")}));
            } else {
                v0_11 = kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("ajk", "message_reply_ajkm"));
            }
            java.util.ArrayList v1_10 = new java.util.ArrayList();
            com.yunke.helper.service.PrivateSendMessageUtil v12_1 = p12.iterator();
            while (v12_1.hasNext()) {
                String v2_5 = ((String) v0_11.get(((String) v12_1.next())));
                if (v2_5 != null) {
                    v1_10.add(v2_5);
                }
            }
            com.yunke.util.j.a("AutoTaskQueueService--getList", String.valueOf(v1_10));
            return com.yunke.helper.service.PrivateSendMessageUtil.a.f(p13, p11, v1_10);
        } else {
            return 0;
        }
    }

    public final void o2(String p25, String p26, boolean p27, String p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "taskType");
        String v4_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
        com.yunke.repository.db.dao.PendingTasksDao v3_1 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getPendingTasksDao();
        String v4_1 = v3_1.getPendingTasks(p25, p26);
        if ((!p27) || (v4_1 != null)) {
            if ((!p27) && (v4_1 != null)) {
                String v2_2 = new StringBuilder();
                v2_2.append("syncLocalTask: 移除本地任务 ");
                v2_2.append(p26);
                com.yunke.util.j.a("AutoTaskQueueService", v2_2.toString());
                v3_1.pendingTasksDeleteTask(p25, p26);
            }
            return;
        } else {
            String v4_4 = new StringBuilder();
            v4_4.append("syncLocalTask: 添加本地任务 ");
            v4_4.append(p26);
            com.yunke.util.j.a("AutoTaskQueueService", v4_4.toString());
            com.yunke.repository.db.table.PendingTasksModel v6_2 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
            v6_2.setTaskKey(p26);
            v6_2.setTaskType(p28);
            v6_2.setUserId(p25);
            v6_2.setTaskStatus("1");
            v6_2.setUpdateTime(new java.util.Date());
            v3_1.pendingTasksInsert(v6_2);
            return;
        }
    }

    public final void p()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "---关闭所有任务---");
        try {
            String v0_7 = com.yunke.helper.task.TaskId.get();
            v0_7.mTaskToggle = 0;
            v0_7.mTaskKey = 0;
            v0_7.mCancel = 0;
            v0_7.mInputCancel = 0;
            v0_7.mCurrentId = -1;
            this.q();
            com.yhao.floatwindow.d.e();
            com.yunke.util.j.c("AutoTaskQueueService", "---closeWindow1--");
            com.hjq.window.n.k();
            String v0_2 = com.yunke.helper.script.Script.a;
            v0_2.z();
            v0_2.b0();
            com.yunke.util.j.c("AutoTaskQueueService", "---closeWindow3--");
            return;
        } catch (String v0_4) {
            String v0_5 = v0_4.getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("---closeWindow失败错误----");
            v2_2.append(v0_5);
            com.yunke.util.j.c("AutoTaskQueueService", v2_2.toString());
            return;
        }
    }

    public final java.util.List p0()
    {
        if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(0) > 0) {
            return com.yunke.helper.autoTask.AiTaskAutoUtil.a.Z();
        } else {
            return 0;
        }
    }

    public final String p1(String p3)
    {
        if ((p3 != null) && ((p3.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "1")))) {
            return p3;
        } else {
            return "1";
        }
    }

    public final void p2(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskKey");
        com.yunke.helper.task.TaskId.get().openIndex = p10;
        com.yunke.helper.autoTask.AiTaskAutoUtil.g = this.e0();
        String v0_7 = new StringBuilder();
        v0_7.append("updateAddFriendDBKey---");
        v0_7.append(p9);
        v0_7.append("----");
        v0_7.append(p10);
        com.yunke.util.j.a("AutoTaskQueueService", v0_7.toString());
        String v9_1 = this.Q(p9, p10);
        StringBuilder v10_1 = this.i0();
        String v0_3 = com.yunke.login.l0.C().userId;
        if (v0_3 == null) {
            v0_3 = "";
        }
        com.yunke.repository.db.AppDB$Companion v3 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.dao.OpenMoreHostingSettingDao v4_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
        String v9_2 = v3.get(v4_0).getOpenMoreHostingSettingDao().getOpenMoreHostingSettingNowDateOnly(v9_1, v0_3, v10_1);
        if (v9_2 != null) {
            v9_2.setUpdateTime(Long.valueOf(com.yunke.helper.autoTask.AiTaskAutoUtil.a.e0()));
            StringBuilder v10_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "mContext");
            v3.get(v10_4).getOpenMoreHostingSettingDao().updatePendingTask(v9_2);
            String v9_3 = com.yunke.util.GsonUtils.a.d(v9_2);
            StringBuilder v10_9 = new StringBuilder();
            v10_9.append("updateAddFriendDBKey---");
            v10_9.append(v9_3);
            com.yunke.util.j.a("AutoTaskQueueService", v10_9.toString());
        }
        return;
    }

    public final void q()
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().W("fl_bottom_progress");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
        com.yunke.helper.ui.FloatWindowUtil.Q().W("fl_toast");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_toast");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_new_task_notify");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_latest_task");
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_menu_home_move");
        return;
    }

    public final boolean q0(boolean p5)
    {
        int v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == 0) {
            v0_2 = "";
        }
        int v0_1;
        if (p5 == 0) {
            String v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            v0_1 = com.yunke.repository.db.AppDB.Companion.get(v3_3).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
        } else {
            String v3_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
            int v5_6 = com.yunke.repository.db.AppDB.Companion.get(v3_0).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModelByToday(v0_2, Integer.valueOf(100));
            v0_1 = 0;
            if (v5_6 != 0) {
                if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.k1(v5_6.getUpdateTime())) {
                    v5_6 = 0;
                }
                v0_1 = v5_6;
            }
        }
        int v5_8 = com.yunke.util.GsonUtils.a.d(v0_1);
        String v2_6 = new StringBuilder();
        v2_6.append("model=");
        v2_6.append(v5_8);
        com.yunke.util.j.a("视频号互动实体1", v2_6.toString());
        if (v0_1 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void q1(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        com.yunke.helper.utils.AudioManagerUtil v0_4 = com.yunke.login.l0.C().companyCode;
        if ((!android.text.TextUtils.isEmpty(v0_4)) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "z769u2"))) {
            com.yunke.helper.utils.AudioManagerUtil.a.d(p4, 1, 0);
        }
        return;
    }

    public final void r()
    {
        try {
            com.hjq.window.n.m("msg_deposit_ai");
            com.hjq.window.n.J("msg_deposit_ai");
        } catch (Exception) {
        }
        return;
    }

    public final boolean r1()
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            String v0_1 = com.yunke.common.utils.b0.h("key_custody_time", "");
            if (!android.text.TextUtils.isEmpty(v0_1)) {
                String v0_4 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_1, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                if ((v0_4 != null) && ((v0_4.g() != null) && (com.yunke.helper.UiApp.mContext != null))) {
                    String v2_5 = v0_4.g();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
                    if (v2_5.booleanValue()) {
                        String v0_5 = v0_4.f();
                        if ((v0_5 == null) || (com.yunke.common.utils.e.u(v0_5.getWorkStart(), v0_5.getWorkEnd()))) {
                            return 1;
                        } else {
                            com.yunke.util.j.a("MqttHelper", "超出执行时间范围");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    public final boolean s0(boolean p7)
    {
        int v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == 0) {
            v0_2 = "";
        }
        int v0_1;
        if (p7 == 0) {
            String v4_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
            v0_1 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
        } else {
            String v4_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
            int v7_6 = com.yunke.repository.db.AppDB.Companion.get(v4_1).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModelByToday(v0_2, Integer.valueOf(100));
            v0_1 = 0;
            if (v7_6 != 0) {
                StringBuilder v3_4 = com.yunke.util.GsonUtils.a.d(v7_6);
                String v4_3 = new StringBuilder();
                v4_3.append("model11=");
                v4_3.append(v3_4);
                com.yunke.util.j.a("视频号互动实体", v4_3.toString());
                if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.k1(v7_6.getUpdateTime())) {
                    v7_6 = 0;
                }
                v0_1 = v7_6;
            }
        }
        int v7_8 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v3_9 = new StringBuilder();
        v3_9.append("model=");
        v3_9.append(v7_8);
        com.yunke.util.j.a("视频号互动实体", v3_9.toString());
        if (v0_1 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void s1(boolean p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        if (p2 == null) {
            com.yunke.helper.task.TaskId.get().mTaskKey = "auto_add_xhs_individual_works";
            com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$t(p3), "小红书获取作品信息");
            return;
        } else {
            com.yunke.helper.task.TaskId.get().mTaskKey = "auto_add_dy_individual_works";
            com.yunke.helper.script.Script.a.D(new com.yunke.helper.autoTask.AiTaskAutoUtil$s(p3), "抖音获取作品信息");
            return;
        }
    }

    public final void t(android.content.Context p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "context");
        if ((p12 != null) && (!p12.isEmpty())) {
            Thread v0_1 = com.yunke.common.utils.b0.b("key_motorola", 0);
            StringBuilder v2_3 = new java.util.ArrayList();
            if ((v0_1 != null) && ((p12.contains("wechat")) && (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.D()))) {
                v2_3.add(kotlin.TuplesKt.to("com.tencent.mm", "微信"));
            }
            if ((v0_1 != null) && ((p12.contains("qw")) && (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.B()))) {
                v2_3.add(kotlin.TuplesKt.to("com.tencent.wework", "企微"));
            }
            com.yunke.util.j.a("AutoTaskQueueService", String.valueOf(v2_3.size()));
            if (!v2_3.isEmpty()) {
                java.util.Iterator v12_11 = new java.util.ArrayList();
                Thread v0_19 = v2_3.iterator();
                while (v0_19.hasNext()) {
                    StringBuilder v2_7 = ((kotlin.Pair) v0_19.next());
                    kotlinx.coroutines.CoroutineScope v4_4 = ((String) v2_7.component1());
                    StringBuilder v2_9 = ((String) v2_7.component2());
                    int v5_3 = com.yunke.helper.autoTask.EnterpriseAppChecker.a.c(p11, v4_4);
                    int v6_2 = new StringBuilder();
                    v6_2.append(v2_9);
                    v6_2.append(" 保活检查: packageName=");
                    v6_2.append(v4_4);
                    v6_2.append(", 进程存活=");
                    v6_2.append(v5_3);
                    com.yunke.util.j.a("AutoTaskQueueService", v6_2.toString());
                    if (v5_3 == 0) {
                        v12_11.add(kotlin.TuplesKt.to(v4_4, v2_9));
                    }
                }
                if (!v12_11.isEmpty()) {
                    Thread v0_21 = v12_11.size();
                    StringBuilder v2_13 = new StringBuilder();
                    v2_13.append("保活需拉起 ");
                    v2_13.append(v0_21);
                    v2_13.append(" 个 App，先唤醒并解锁屏幕");
                    com.yunke.util.j.a("AutoTaskQueueService", v2_13.toString());
                    try {
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(p11);
                        try {
                            Thread.sleep(1000);
                            try {
                                com.yunke.helper.autoTask.AiOpenUtil.a.n(p11);
                                try {
                                    Thread.sleep(1500);
                                } catch (InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                java.util.Iterator v12_1 = v12_11.iterator();
                                while (v12_1.hasNext()) {
                                    Thread v0_8 = ((kotlin.Pair) v12_1.next());
                                    String v1_2 = ((String) v0_8.component1());
                                    Thread v0_10 = ((String) v0_8.component2());
                                    StringBuilder v2_5 = new StringBuilder();
                                    v2_5.append(v0_10);
                                    v2_5.append(" 进程不存活，拉起 ");
                                    v2_5.append(v1_2);
                                    com.yunke.util.j.c("AutoTaskQueueService", v2_5.toString());
                                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.autoTask.AiTaskAutoUtil$a(v1_2, p11, 0), 3, 0);
                                    try {
                                        Thread.sleep(3000);
                                    } catch (InterruptedException) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            } catch (Thread v0_31) {
                                StringBuilder v2_1 = v0_31.getClass().getSimpleName();
                                Thread v0_2 = v0_31.getMessage();
                                kotlinx.coroutines.CoroutineScope v4_1 = new StringBuilder();
                                v4_1.append("保活解锁失败: ");
                                v4_1.append(v2_1);
                                v4_1.append(": ");
                                v4_1.append(v0_2);
                                com.yunke.util.j.c("AutoTaskQueueService", v4_1.toString());
                            }
                        } catch (InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Thread v0_26) {
                        StringBuilder v2_15 = v0_26.getClass().getSimpleName();
                        Thread v0_27 = v0_26.getMessage();
                        kotlinx.coroutines.CoroutineScope v4_8 = new StringBuilder();
                        v4_8.append("保活唤醒屏幕失败: ");
                        v4_8.append(v2_15);
                        v4_8.append(": ");
                        v4_8.append(v0_27);
                        com.yunke.util.j.c("AutoTaskQueueService", v4_8.toString());
                    }
                }
            }
        }
        return;
    }

    public final void u(com.yunke.repository.db.table.AppInstanceModel p5)
    {
        String v5_1;
        this.B0();
        com.yunke.util.j.c("AutoTaskQueueService", "执行AI朋友圈互动");
        com.yunke.helper.task.TaskId.get().mTaskKey = "ai_sns";
        if (p5 != null) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        if (com.yunke.helper.task.m4.u3(0, 30, v5_1, 1)) {
            com.yunke.util.j.c("AutoTaskQueueService", "执行AI朋友圈互动成功");
        }
        return;
    }

    public final boolean u0(boolean p5)
    {
        int v0_2 = com.yunke.login.l0.C().userId;
        if (v0_2 == 0) {
            v0_2 = "";
        }
        int v0_1;
        if (p5 == 0) {
            String v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            v0_1 = com.yunke.repository.db.AppDB.Companion.get(v3_3).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(v0_2, Integer.valueOf(1));
        } else {
            String v3_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
            int v5_6 = com.yunke.repository.db.AppDB.Companion.get(v3_0).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModelByToday(v0_2, Integer.valueOf(100));
            v0_1 = 0;
            if (v5_6 != 0) {
                if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.k1(v5_6.getUpdateTime())) {
                    v5_6 = 0;
                }
                v0_1 = v5_6;
            }
        }
        int v5_8 = com.yunke.util.GsonUtils.a.d(v0_1);
        String v2_6 = new StringBuilder();
        v2_6.append("model=");
        v2_6.append(v5_8);
        com.yunke.util.j.a("视频号互动实体2", v2_6.toString());
        if (v0_1 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final com.yunke.common.net.entity.TaskEntity u1(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskKey");
        if (!android.text.TextUtils.isEmpty(p5)) {
            com.yunke.common.net.entity.TaskEntity v0_5 = com.yunke.common.utils.b0.h("key_old_send_wx_friend", "");
            if (!android.text.TextUtils.isEmpty(v0_5)) {
                com.yunke.common.net.entity.TaskEntity v0_2 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.common.net.entity.TaskEntity));
                if ((v0_2 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p5, v0_2.getTaskKey()))) {
                    return 0;
                } else {
                    return v0_2;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final int v1()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_custody_time", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if ((v0_2 != 0) && (v0_2.f() != null)) {
                int v1_2 = v0_2.f();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                if (v1_2.getIntervalTime() > 0) {
                    int v1_4 = v0_2.f();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                    if (v1_4.getIntervalTime() != 9999) {
                        int v0_4 = v0_2.f();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                        return (v0_4.getIntervalTime() * 60);
                    } else {
                        return 20;
                    }
                }
            }
        }
        return 300;
    }

    public final void w(android.content.Context p4, com.yunke.repository.db.table.AppInstanceModel p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        this.B0();
        com.yunke.util.j.c("AutoTaskQueueService", "执行客户画像分析");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        com.yunke.repository.db.dao.PendingTasksDao vtmp2 = com.yunke.repository.db.AppDB.Companion.get(p4).getPendingTasksDao();
        boolean v1_1 = com.yunke.login.l0.C().userId;
        if (!v1_1) {
            v1_1 = "";
        }
        com.yunke.helper.task.TaskId v4_3 = vtmp2.getAiSnsContentList(v1_1, "ai_sns_analysis");
        if ((v4_3 != null) && (!v4_3.isEmpty())) {
            v0_3.addAll(v4_3);
        }
        com.yunke.helper.task.TaskId.get().mTaskKey = "ai_sns_analysis";
        this.W1(v0_3, p5, p6);
        return;
    }

    public final int w0()
    {
        com.yunke.util.j.a("AutoTaskQueueService", "startAddFriendTime----1111");
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.f == 0) {
            StringBuilder v2_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
            int v0_1 = com.yunke.util.FunctionalFrequencyUtil.a.t(v2_2);
            if (v0_1 != 0) {
                int v0_3 = (v0_1.getAddFriendBatchIntervalRight() * 60);
                com.yunke.helper.autoTask.AiTaskAutoUtil.f = v0_3;
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("startAddFriendEndTime----");
                v2_1.append(v0_3);
                com.yunke.util.j.a("AutoTaskQueueService", v2_1.toString());
            }
        }
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.f == 0) {
            com.yunke.helper.autoTask.AiTaskAutoUtil.f = this.x0(0);
        }
        return com.yunke.helper.autoTask.AiTaskAutoUtil.f;
    }

    public final Object w1(android.content.Context p4, java.util.ArrayList p5, kotlin.coroutines.Continuation p6)
    {
        kotlinx.coroutines.CancellableContinuationImpl v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p6), 1);
        v0_1.initCancellability();
        com.yunke.service.FilesCopyService.e.d(p4, p5, new com.yunke.helper.autoTask.AiTaskAutoUtil$processLocalFiles$2$1(v0_1));
        Object v4_1 = v0_1.getResult();
        if (v4_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p6);
        }
        return v4_1;
    }

    public final int x0(boolean p7)
    {
        com.yunke.util.j.a("AutoTaskQueueService", "startAddFriendTime----1111");
        if (p7 != null) {
            int v0_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "mContext");
            String v7_14 = com.yunke.util.FunctionalFrequencyUtil.a.t(v0_3);
            if (v7_14 != null) {
                int v0_1 = v7_14.getAddFriendBatchIntervalLeft();
                String v7_1 = v7_14.getAddFriendBatchIntervalRight();
                String v2_1 = new StringBuilder();
                v2_1.append("原始配置值 left=");
                v2_1.append(v0_1);
                v2_1.append(", right=");
                v2_1.append(v7_1);
                com.yunke.util.j.a("AutoTaskQueueService", v2_1.toString());
                if ((v0_1 <= 0) || (v7_1 <= null)) {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.e = 300;
                    String v2_5 = new StringBuilder();
                    v2_5.append("加好友批次间隔配置无效(left=");
                    v2_5.append(v0_1);
                    v2_5.append(", right=");
                    v2_5.append(v7_1);
                    v2_5.append(")，使用默认值5分钟");
                    com.yunke.util.j.c("AutoTaskQueueService", v2_5.toString());
                } else {
                    String v2_6 = Math.min(v0_1, v7_1);
                    String v7_5 = Math.max(v0_1, v7_1);
                    if (v2_6 != v7_5) {
                        int v0_4 = kotlin.random.Random.Default.nextInt(v2_6, (v7_5 + 1));
                        String v3_3 = (v0_4 * 60);
                        com.yunke.helper.autoTask.AiTaskAutoUtil.e = v3_3;
                        StringBuilder v4_2 = new StringBuilder();
                        v4_2.append("startAddFriendTime----");
                        v4_2.append(v3_3);
                        v4_2.append(" 秒 (随机范围: ");
                        v4_2.append(v2_6);
                        v4_2.append("..");
                        v4_2.append(v7_5);
                        v4_2.append(" 分钟, 随机值: ");
                        v4_2.append(v0_4);
                        v4_2.append(" 分钟)");
                        com.yunke.util.j.a("AutoTaskQueueService", v4_2.toString());
                    } else {
                        com.yunke.helper.autoTask.AiTaskAutoUtil.e = (v2_6 * 60);
                        String v7_11 = new StringBuilder();
                        v7_11.append("左右边界相同,使用固定值: ");
                        v7_11.append(v2_6);
                        v7_11.append("分钟");
                        com.yunke.util.j.a("AutoTaskQueueService", v7_11.toString());
                    }
                }
            }
        }
        int v0_8 = new StringBuilder();
        v0_8.append("getStartAddFriendTime---");
        v0_8.append(com.yunke.helper.autoTask.AiTaskAutoUtil.e);
        com.yunke.util.j.a("AutoTaskQueueService", v0_8.toString());
        String v7_16 = com.yunke.helper.autoTask.AiTaskAutoUtil.e;
        if (v7_16 <= null) {
            v7_16 = 3600;
        }
        return v7_16;
    }

    public final Object x1(android.content.Context p4, java.util.ArrayList p5, kotlin.coroutines.Continuation p6)
    {
        kotlinx.coroutines.CancellableContinuationImpl v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p6), 1);
        v0_1.initCancellability();
        com.yunke.service.DownloadResourcesService.e.e(p4, p5, new com.yunke.helper.autoTask.AiTaskAutoUtil$processNetworkFiles$2$1(v0_1));
        Object v4_1 = v0_1.getResult();
        if (v4_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p6);
        }
        return v4_1;
    }

    public final long y0()
    {
        return com.yunke.helper.autoTask.AiTaskAutoUtil.b;
    }

    public final boolean y1(com.yunke.common.net.entity.TaskEntity p6, com.yunke.repository.db.table.OpenMoreHostingSettingModel p7, android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "it");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        int v0_1 = 1;
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getTaskTypeQ(), "1")) && (!this.i(1))) {
            v0_1 = 0;
            if ((android.text.TextUtils.isEmpty(p9)) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.task.TaskId.get().openIndex, p9))) {
                long v3_1 = new StringBuilder();
                v3_1.append("refreshAddFriends-222---");
                v3_1.append(com.yunke.helper.task.TaskId.get().openIndex);
                v3_1.append("----");
                v3_1.append(p9);
                com.yunke.util.j.a("AutoTaskQueueService", v3_1.toString());
                if (p7 != null) {
                    StringBuilder v9_2 = new StringBuilder();
                    v9_2.append("----refreshAddFriends----");
                    v9_2.append(com.yunke.helper.task.TaskId.get().openIndex);
                    com.yunke.util.j.a("AutoTaskQueueService", v9_2.toString());
                    com.yunke.repository.db.dao.OpenMoreHostingSettingDao v6_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                    p7.setUpdateTime(Long.valueOf((v6_13.e0() - ((long) v6_13.w0()))));
                    com.yunke.repository.db.AppDB.Companion.get(p8).getOpenMoreHostingSettingDao().pendingTasksInsert(p7);
                }
            } else {
                com.yunke.repository.db.dao.OpenMoreHostingSettingDao v6_20 = new StringBuilder();
                v6_20.append("refreshAddFriends----");
                v6_20.append(p9);
                v6_20.append("----");
                com.yunke.util.j.a("AutoTaskQueueService", v6_20.toString());
                return 0;
            }
        }
        return v0_1;
    }

    public final com.yunke.repository.model.WechatVideoCommentTaskModel z0()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "");
        if ((!android.text.TextUtils.isEmpty(v0_4)) || (!android.text.TextUtils.isEmpty(v0_4))) {
            int v0_1 = new com.google.gson.Gson().fromJson(v0_4, com.yunke.repository.model.WechatVideoCommentTaskModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(json, We…entTaskModel::class.java)");
            return ((com.yunke.repository.model.WechatVideoCommentTaskModel) v0_1);
        } else {
            return 0;
        }
    }
}
