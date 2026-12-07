package com.yunke.helper.autoTask;
public final class AiSendMsgUtil {
    public static final com.yunke.helper.autoTask.AiSendMsgUtil a;
    public static final int b;

    static AiSendMsgUtil()
    {
        com.yunke.helper.autoTask.AiSendMsgUtil.a = new com.yunke.helper.autoTask.AiSendMsgUtil();
        return;
    }

    private AiSendMsgUtil()
    {
        return;
    }

    public final Object a(com.yunke.repository.db.table.AggregateChatModel p6, String p7, kotlin.coroutines.Continuation p8)
    {
        String v0_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "mContext");
        String v7_5 = com.yunke.repository.db.AppDB.Companion.get(v0_0).getAppInstanceDao().getAccountsByCategorySelect(p7);
        if (v7_5 != null) {
            com.yunke.repository.db.table.AppInstanceModel v8_2 = com.yunke.util.GsonUtils.a.d(v7_5);
            String v0_2 = new StringBuilder();
            v0_2.append("message_reply_wechat查询");
            v0_2.append(v8_2);
            com.yunke.util.j.a("getChooseIndex", v0_2.toString());
            String v7_1 = v7_5.iterator();
            while (v7_1.hasNext()) {
                com.yunke.repository.db.table.AppInstanceModel v8_5 = v7_1.next();
                boolean v2_1 = ((com.yunke.repository.db.table.AppInstanceModel) v8_5);
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getAccount(), p6.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getName(), p6.getUserWxName()))) {
                }
                com.yunke.repository.db.table.AppInstanceModel v8_6 = ((com.yunke.repository.db.table.AppInstanceModel) v8_5);
                if (v8_6 != null) {
                    String v7_3 = kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getAccount(), p6.getUserWxId());
                    boolean v2_6 = kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getName(), p6.getUserWxName());
                    int v3_4 = p6.getIndex();
                    Integer v6_4 = kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getAccount(), p6.getUserWxAlias());
                    StringBuilder v4_3 = new StringBuilder();
                    v4_3.append("message_reply_wechat查询");
                    v4_3.append(v7_3);
                    v4_3.append("----");
                    v4_3.append(v2_6);
                    v4_3.append("---");
                    v4_3.append(v3_4);
                    v4_3.append("----");
                    v4_3.append(v6_4);
                    com.yunke.util.j.a("getChooseIndex", v4_3.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_6.getIndex());
                }
            }
            v8_5 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
    }

    public final boolean b(com.yunke.repository.db.table.AggregateChatModel p10, String p11, boolean p12, android.content.Context p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        if (com.yunke.helper.UiApp.mContext != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_whatsapp")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_ajkm")) {
                    kotlin.Unit v7_0 = 0;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_wechat_video")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_wechat")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_qw")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_tiktok")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_tiktok_international")) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_kuaishou")) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getPushType(), "message_reply_xhs")) {
                                                return 0;
                                            } else {
                                                String v12_52 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_52, "mContext");
                                                String v11_83 = com.yunke.repository.db.AppDB.Companion.get(v12_52).getAppInstanceDao().getAccountsByCategorySelect("小红书");
                                                if (v11_83 != null) {
                                                    String v11_84 = v11_83.iterator();
                                                    while (v11_84.hasNext()) {
                                                        String v1_26 = v11_84.next();
                                                        com.yunke.helper.autoTask.AiTaskAutoUtil v2_53 = ((com.yunke.repository.db.table.AppInstanceModel) v1_26);
                                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_53.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_53.getName(), p10.getUserWxName()))) {
                                                        }
                                                        String v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v1_26);
                                                        if (v1_0 != null) {
                                                            String v11_2 = com.yunke.util.GsonUtils.a;
                                                            com.yunke.helper.autoTask.AiTaskAutoUtil v2_2 = v11_2.d(v1_0);
                                                            android.app.Application v3_3 = new StringBuilder();
                                                            v3_3.append("message_reply_xhs查询");
                                                            v3_3.append(v2_2);
                                                            com.yunke.util.j.a("AutoTaskQueueService", v3_3.toString());
                                                            com.yunke.helper.autoTask.AiTaskAutoUtil v2_4 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                            v2_4.p();
                                                            android.app.Application v3_4 = com.yunke.helper.UiApp.mContext;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "mContext");
                                                            v2_4.K1(v3_4, v11_2.d(v1_0), v11_2.d(p10));
                                                            v7_0 = kotlin.Unit.INSTANCE;
                                                        }
                                                    }
                                                    v1_26 = 0;
                                                }
                                                if (v7_0 == null) {
                                                    com.yunke.util.j.a("AutoTaskQueueService", "message_reply_xhs查询");
                                                    String v11_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                    v11_5.p();
                                                    String v12_1 = com.yunke.helper.UiApp.mContext;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "mContext");
                                                    v11_5.K1(v12_1, "", com.yunke.util.GsonUtils.a.d(p10));
                                                }
                                            }
                                        } else {
                                            String v12_2 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "mContext");
                                            String v11_9 = com.yunke.repository.db.AppDB.Companion.get(v12_2).getAppInstanceDao().getAccountsByCategorySelect("快手");
                                            if (v11_9 != null) {
                                                String v11_10 = v11_9.iterator();
                                                while (v11_10.hasNext()) {
                                                    String v1_3 = v11_10.next();
                                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_6 = ((com.yunke.repository.db.table.AppInstanceModel) v1_3);
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_6.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_6.getName(), p10.getUserWxName()))) {
                                                    }
                                                    String v1_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_3);
                                                    if (v1_4 != null) {
                                                        String v11_12 = com.yunke.util.GsonUtils.a;
                                                        com.yunke.helper.autoTask.AiTaskAutoUtil v2_9 = v11_12.d(v1_4);
                                                        android.app.Application v3_9 = new StringBuilder();
                                                        v3_9.append("message_reply_ks查询");
                                                        v3_9.append(v2_9);
                                                        com.yunke.util.j.a("AutoTaskQueueService", v3_9.toString());
                                                        com.yunke.helper.autoTask.AiTaskAutoUtil v2_11 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                        v2_11.p();
                                                        android.app.Application v3_10 = com.yunke.helper.UiApp.mContext;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "mContext");
                                                        v2_11.K1(v3_10, v11_12.d(v1_4), v11_12.d(p10));
                                                        v7_0 = kotlin.Unit.INSTANCE;
                                                    }
                                                }
                                                v1_3 = 0;
                                            }
                                            if (v7_0 == null) {
                                                com.yunke.util.j.a("AutoTaskQueueService", "message_reply_ks查询");
                                                String v11_14 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                v11_14.p();
                                                String v12_6 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "mContext");
                                                v11_14.K1(v12_6, "", com.yunke.util.GsonUtils.a.d(p10));
                                            }
                                        }
                                    } else {
                                        String v12_7 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_7, "mContext");
                                        String v11_19 = com.yunke.repository.db.AppDB.Companion.get(v12_7).getAppInstanceDao().getAccountsByCategorySelect("抖音国际版");
                                        if (v11_19 != null) {
                                            String v11_20 = v11_19.iterator();
                                            while (v11_20.hasNext()) {
                                                String v12_10 = v11_20.next();
                                                com.yunke.helper.autoTask.AiTaskAutoUtil v2_13 = ((com.yunke.repository.db.table.AppInstanceModel) v12_10);
                                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_13.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_13.getName(), p10.getUserWxName()))) {
                                                }
                                                String v12_11 = ((com.yunke.repository.db.table.AppInstanceModel) v12_10);
                                                if (v12_11 != null) {
                                                    String v11_22 = com.yunke.util.GsonUtils.a;
                                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_16 = v11_22.d(v12_11);
                                                    android.app.Application v3_15 = new StringBuilder();
                                                    v3_15.append("message_reply_tiktok查询");
                                                    v3_15.append(v2_16);
                                                    com.yunke.util.j.a("AutoTaskQueueService", v3_15.toString());
                                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_18 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                    v2_18.p();
                                                    android.app.Application v3_16 = com.yunke.helper.UiApp.mContext;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "mContext");
                                                    v2_18.K1(v3_16, v11_22.d(v12_11), v11_22.d(p10));
                                                    v7_0 = kotlin.Unit.INSTANCE;
                                                }
                                            }
                                            v12_10 = 0;
                                        }
                                        if (v7_0 == null) {
                                            com.yunke.util.j.a("AutoTaskQueueService", "message_reply_tiktok查询");
                                            String v11_24 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                            v11_24.p();
                                            String v12_13 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_13, "mContext");
                                            v11_24.K1(v12_13, "", com.yunke.util.GsonUtils.a.d(p10));
                                        }
                                    }
                                } else {
                                    String v12_14 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_14, "mContext");
                                    String v11_29 = com.yunke.repository.db.AppDB.Companion.get(v12_14).getAppInstanceDao().getAccountsByCategorySelect("抖音");
                                    if (v11_29 != null) {
                                        String v11_30 = v11_29.iterator();
                                        while (v11_30.hasNext()) {
                                            String v12_17 = v11_30.next();
                                            com.yunke.helper.autoTask.AiTaskAutoUtil v2_21 = ((com.yunke.repository.db.table.AppInstanceModel) v12_17);
                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_21.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_21.getName(), p10.getUserWxName()))) {
                                            }
                                            String v12_18 = ((com.yunke.repository.db.table.AppInstanceModel) v12_17);
                                            if (v12_18 != null) {
                                                String v11_31 = com.yunke.util.GsonUtils.a;
                                                com.yunke.helper.autoTask.AiTaskAutoUtil v2_24 = v11_31.d(v12_18);
                                                android.app.Application v3_22 = new StringBuilder();
                                                v3_22.append("message_reply_tiktok查询");
                                                v3_22.append(v2_24);
                                                com.yunke.util.j.a("AutoTaskQueueService", v3_22.toString());
                                                com.yunke.helper.autoTask.AiTaskAutoUtil v2_26 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                                v2_26.p();
                                                android.app.Application v3_23 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "mContext");
                                                v2_26.K1(v3_23, v11_31.d(v12_18), v11_31.d(p10));
                                                v7_0 = kotlin.Unit.INSTANCE;
                                            }
                                        }
                                        v12_17 = 0;
                                    }
                                    if (v7_0 == null) {
                                        com.yunke.util.j.a("AutoTaskQueueService", "message_reply_tiktok查询");
                                        String v11_33 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                        v11_33.p();
                                        String v12_20 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_20, "mContext");
                                        v11_33.K1(v12_20, "", com.yunke.util.GsonUtils.a.d(p10));
                                    }
                                }
                            } else {
                                String v12_21 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_21, "mContext");
                                String v11_37 = com.yunke.repository.db.AppDB.Companion.get(v12_21).getAppInstanceDao().getAccountsByCategorySelect("企业微信");
                                if (v11_37 != null) {
                                    String v12_23 = com.yunke.util.GsonUtils.a;
                                    String v1_9 = v12_23.d(v11_37);
                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_28 = new StringBuilder();
                                    v2_28.append("message_reply_qw查询1");
                                    v2_28.append(v1_9);
                                    com.yunke.util.j.a("AutoTaskQueueService", v2_28.toString());
                                    String v12_24 = v12_23.d(p10);
                                    String v1_12 = new StringBuilder();
                                    v1_12.append("message_reply_qw查询2");
                                    v1_12.append(v12_24);
                                    com.yunke.util.j.a("AutoTaskQueueService", v1_12.toString());
                                    String v11_39 = v11_37.iterator();
                                    while (v11_39.hasNext()) {
                                        String v12_27 = v11_39.next();
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.AppInstanceModel) v12_27).getName(), p10.getUserWxName())) {
                                        }
                                        String v12_28 = ((com.yunke.repository.db.table.AppInstanceModel) v12_27);
                                        if (v12_28 != null) {
                                            p10.setIndex(v12_28.getIndex());
                                            String v11_41 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                            v11_41.p();
                                            String v1_17 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "mContext");
                                            com.yunke.helper.autoTask.AiTaskAutoUtil v2_31 = com.yunke.util.GsonUtils.a;
                                            v11_41.K1(v1_17, v2_31.d(v12_28), v2_31.d(p10));
                                            v7_0 = kotlin.Unit.INSTANCE;
                                        }
                                    }
                                    v12_27 = 0;
                                }
                                if (v7_0 == null) {
                                    String v11_44 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                    v11_44.p();
                                    String v12_30 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_30, "mContext");
                                    v11_44.K1(v12_30, "", com.yunke.util.GsonUtils.a.d(p10));
                                }
                            }
                        } else {
                            String v12_31 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_31, "mContext");
                            String v11_48 = com.yunke.repository.db.AppDB.Companion.get(v12_31).getAppInstanceDao().getAccountsByCategorySelect("微信");
                            if (v11_48 != null) {
                                String v12_32 = com.yunke.util.GsonUtils.a;
                                android.app.Application v3_25 = v12_32.d(v11_48);
                                StringBuilder v8_2 = new StringBuilder();
                                v8_2.append("message_reply_wechat查询");
                                v8_2.append(v3_25);
                                com.yunke.util.j.a("AutoTaskQueueService", v8_2.toString());
                                String v12_33 = v12_32.d(p10);
                                android.app.Application v3_28 = new StringBuilder();
                                v3_28.append("message_reply_wechat查询11");
                                v3_28.append(v12_33);
                                com.yunke.util.j.a("AutoTaskQueueService", v3_28.toString());
                                String v11_50 = v11_48.iterator();
                                while (v11_50.hasNext()) {
                                    String v12_36 = v11_50.next();
                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_34 = ((com.yunke.repository.db.table.AppInstanceModel) v12_36);
                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_34.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_34.getName(), p10.getUserWxName()))) {
                                    }
                                    String v12_37 = ((com.yunke.repository.db.table.AppInstanceModel) v12_36);
                                    if (v12_37 != null) {
                                        p10.setIndex(v12_37.getIndex());
                                        String v11_54 = kotlin.jvm.internal.Intrinsics.areEqual(v12_37.getAccount(), p10.getUserWxId());
                                        com.yunke.helper.autoTask.AiTaskAutoUtil v2_39 = kotlin.jvm.internal.Intrinsics.areEqual(v12_37.getName(), p10.getUserWxName());
                                        android.app.Application v3_33 = p10.getIndex();
                                        kotlin.Unit v7_2 = kotlin.jvm.internal.Intrinsics.areEqual(v12_37.getAccount(), p10.getUserWxAlias());
                                        StringBuilder v8_6 = new StringBuilder();
                                        v8_6.append("message_reply_wechat查询");
                                        v8_6.append(v11_54);
                                        v8_6.append("----");
                                        v8_6.append(v2_39);
                                        v8_6.append("---");
                                        v8_6.append(v3_33);
                                        v8_6.append("----");
                                        v8_6.append(v7_2);
                                        com.yunke.util.j.a("AutoTaskQueueService", v8_6.toString());
                                        String v11_57 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                        v11_57.p();
                                        String v1_20 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "mContext");
                                        com.yunke.helper.autoTask.AiTaskAutoUtil v2_40 = com.yunke.util.GsonUtils.a;
                                        v11_57.K1(v1_20, v2_40.d(v12_37), v2_40.d(p10));
                                        v7_0 = kotlin.Unit.INSTANCE;
                                    }
                                }
                                v12_36 = 0;
                            }
                            if (v7_0 == null) {
                                String v11_59 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                v11_59.p();
                                String v12_39 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_39, "mContext");
                                v11_59.K1(v12_39, "", com.yunke.util.GsonUtils.a.d(p10));
                            }
                        }
                    } else {
                        String v12_40 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_40, "mContext");
                        String v11_63 = com.yunke.repository.db.AppDB.Companion.get(v12_40).getAppInstanceDao().getAccountsByCategorySelect("微信");
                        if (v11_63 != null) {
                            String v12_41 = com.yunke.util.GsonUtils.a;
                            android.app.Application v3_34 = v12_41.d(v11_63);
                            StringBuilder v8_8 = new StringBuilder();
                            v8_8.append("message_reply_wechat查询");
                            v8_8.append(v3_34);
                            com.yunke.util.j.a("AutoTaskQueueService", v8_8.toString());
                            String v12_42 = v12_41.d(p10);
                            android.app.Application v3_37 = new StringBuilder();
                            v3_37.append("message_reply_wechat查询11");
                            v3_37.append(v12_42);
                            com.yunke.util.j.a("AutoTaskQueueService", v3_37.toString());
                            String v11_64 = v11_63.iterator();
                            while (v11_64.hasNext()) {
                                String v12_45 = v11_64.next();
                                com.yunke.helper.autoTask.AiTaskAutoUtil v2_43 = ((com.yunke.repository.db.table.AppInstanceModel) v12_45);
                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_43.getAccount(), p10.getUserWxId())) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_43.getName(), p10.getUserWxName()))) {
                                }
                                String v12_46 = ((com.yunke.repository.db.table.AppInstanceModel) v12_45);
                                if (v12_46 != null) {
                                    p10.setIndex(v12_46.getIndex());
                                    String v11_69 = kotlin.jvm.internal.Intrinsics.areEqual(v12_46.getAccount(), p10.getUserWxId());
                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_49 = kotlin.jvm.internal.Intrinsics.areEqual(v12_46.getName(), p10.getUserWxName());
                                    android.app.Application v3_42 = p10.getIndex();
                                    kotlin.Unit v7_4 = kotlin.jvm.internal.Intrinsics.areEqual(v12_46.getAccount(), p10.getUserWxAlias());
                                    StringBuilder v8_12 = new StringBuilder();
                                    v8_12.append("message_reply_wechat查询");
                                    v8_12.append(v11_69);
                                    v8_12.append("----");
                                    v8_12.append(v2_49);
                                    v8_12.append("---");
                                    v8_12.append(v3_42);
                                    v8_12.append("----");
                                    v8_12.append(v7_4);
                                    com.yunke.util.j.a("AutoTaskQueueService", v8_12.toString());
                                    String v11_73 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                    v11_73.p();
                                    String v1_22 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "mContext");
                                    com.yunke.helper.autoTask.AiTaskAutoUtil v2_50 = com.yunke.util.GsonUtils.a;
                                    v11_73.K1(v1_22, v2_50.d(v12_46), v2_50.d(p10));
                                    v7_0 = kotlin.Unit.INSTANCE;
                                }
                            }
                            v12_45 = 0;
                        }
                        if (v7_0 == null) {
                            String v11_74 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                            v11_74.p();
                            String v12_48 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_48, "mContext");
                            v11_74.K1(v12_48, "", com.yunke.util.GsonUtils.a.d(p10));
                        }
                    }
                } else {
                    String v11_75 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                    v11_75.p();
                    String v12_49 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_49, "mContext");
                    v11_75.K1(v12_49, "", com.yunke.util.GsonUtils.a.d(p10));
                }
            } else {
                String v11_76 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                v11_76.p();
                String v12_50 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_50, "mContext");
                v11_76.K1(v12_50, "", com.yunke.util.GsonUtils.a.d(p10));
            }
            return 1;
        } else {
            return 0;
        }
    }
}
