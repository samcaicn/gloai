package com.yunke.helper.util;
public final class PrivateSendMessageTwoUtil {
    public static final com.yunke.helper.util.PrivateSendMessageTwoUtil a;

    static PrivateSendMessageTwoUtil()
    {
        com.yunke.helper.util.PrivateSendMessageTwoUtil.a = new com.yunke.helper.util.PrivateSendMessageTwoUtil();
        return;
    }

    private PrivateSendMessageTwoUtil()
    {
        return;
    }

    public final com.yunke.repository.db.table.AggregateChatModel a(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        com.yunke.repository.db.dao.AggregateChatDao v1_3 = com.yunke.helper.a0.n().p().a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getInstance().taskListener.provideContext()");
        int v9_1 = com.yunke.repository.db.dao.AggregateChatDao$DefaultImpls.selectPrivateSendMessageInteractionOnlyAllModel$default(com.yunke.repository.db.AppDB.Companion.get(v1_3).getAggregateChatDao(), p9, 0, kotlin.collections.CollectionsKt.mutableListOf(new String[] {"message_reply_tiktok"})), Integer.valueOf(1), 2, 0);
        if (v9_1 == 0) {
            return 0;
        } else {
            return v9_1;
        }
    }

    public final void b()
    {
        this.c(0);
        return;
    }

    public final void c(boolean p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.service.PrivateSendMessageTaskQueueService");
        v0_1.putExtra("type", "startTask");
        v0_1.putExtra("isOpenAutoTask", p4);
        com.yunke.helper.a0.n().p().a().startService(v0_1);
        return;
    }
}
