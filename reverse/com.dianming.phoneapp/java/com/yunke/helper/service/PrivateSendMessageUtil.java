package com.yunke.helper.service;
public final class PrivateSendMessageUtil {
    public static final com.yunke.helper.service.PrivateSendMessageUtil a;
    public static final int b;

    static PrivateSendMessageUtil()
    {
        com.yunke.helper.service.PrivateSendMessageUtil.a = new com.yunke.helper.service.PrivateSendMessageUtil();
        return;
    }

    private PrivateSendMessageUtil()
    {
        return;
    }

    private final com.yunke.repository.db.table.AggregateChatModel c(android.content.Context p8, String p9, java.util.List p10, Integer p11)
    {
        int v8_1 = com.yunke.repository.db.dao.AggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionOnlyAllModel$default(com.yunke.repository.db.AppDB.Companion.get(p8).getAggregateChatDao(), p9, 0, p10, p11, 2, 0);
        if (v8_1 == 0) {
            return 0;
        } else {
            return v8_1;
        }
    }

    static synthetic com.yunke.repository.db.table.AggregateChatModel d(com.yunke.helper.service.PrivateSendMessageUtil p0, android.content.Context p1, String p2, java.util.List p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Integer.valueOf(-1);
        }
        return p0.c(p1, p2, p3, p4);
    }

    public final void a(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.repository.db.AppDB.Companion.get(p2).getAggregateChatDao().deleteTask(p3);
        return;
    }

    public final void b(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        com.yunke.repository.db.AppDB.Companion.get(p2).getAggregateChatDao().deleteTask(p3, p4);
        return;
    }

    public final java.util.ArrayList e(com.yunke.repository.db.table.AggregateChatModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        StringBuilder v1_5 = p10.getMsgContentList();
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("----");
            v1_1.append(p10);
            v1_1.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v1_1.toString());
            try {
                StringBuilder v1_3 = p10.getMsgContentList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                StringBuilder v1_4 = v1_3.iterator();
            } catch (Exception) {
                String v10_1 = p10.getMsgContentList();
                StringBuilder v1_7 = new StringBuilder();
                v1_7.append("----");
                v1_7.append(v10_1);
                v1_7.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v1_7.toString());
                return v0_2;
            }
            while (v1_4.hasNext()) {
                String v5_2 = ((com.yunke.repository.db.model.MsgContent) v1_4.next());
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getAnswerType(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getAnswerType(), "5"))) {
                    String v6_4 = "image";
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getAnswerType(), "3")) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_2.getAnswerType(), "4")) {
                            v6_4 = "file";
                        }
                    } else {
                        v6_4 = "video";
                    }
                    String v5_3;
                    if (!android.text.TextUtils.isEmpty(v5_2.getFile_url())) {
                        v5_3 = v5_2.getFile_url();
                    } else {
                        v5_3 = v5_2.getAnswer();
                    }
                    v0_2.add(new com.yunke.common.net.entity.DownloadModel(v5_3, v6_4));
                }
            }
            return v0_2;
        } else {
            return 0;
        }
    }

    public final com.yunke.repository.db.table.AggregateChatModel f(android.content.Context p8, String p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        int v8_1 = com.yunke.repository.db.dao.AggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionOnlyModel$default(com.yunke.repository.db.AppDB.Companion.get(p8).getAggregateChatDao(), p9, 0, p10, Integer.valueOf(-1), 2, 0);
        if (v8_1 == 0) {
            return 0;
        } else {
            return v8_1;
        }
    }

    public final java.util.List g(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        int v2_1 = com.yunke.repository.db.AppDB.Companion.get(p2).getAggregateChatDao().selectPrivateSendMessageInteractionModel(p3);
        if (v2_1 == 0) {
            return 0;
        } else {
            return v2_1;
        }
    }

    public final java.util.List h(com.yunke.repository.db.table.AggregateChatModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        boolean v0_1 = p2.getMsgContentList();
        if ((v0_1) && (!v0_1.isEmpty())) {
            return p2.getMsgContentList();
        } else {
            return 0;
        }
    }

    public final void i()
    {
        String v0_1 = com.yunke.login.l0.C().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----openService12121---");
        int v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        if (this.c(v1_2, v0_1, kotlin.collections.CollectionsKt.mutableListOf(new String[] {"message_reply_tiktok"})), Integer.valueOf(1)) != null) {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----openService333---");
            com.yunke.helper.service.PrivateSendMessageUtil.a.j(0);
        }
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----openService444---");
        return;
    }

    public final void j(boolean p2)
    {
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----startService555---");
        return;
    }

    public final void k(android.content.Context p2, com.yunke.repository.db.table.AggregateChatModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.repository.db.AppDB.Companion.get(p2).getAggregateChatDao().updateModel(p3);
        return;
    }
}
