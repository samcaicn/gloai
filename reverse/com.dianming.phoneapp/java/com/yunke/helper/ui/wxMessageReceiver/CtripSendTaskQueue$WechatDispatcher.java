package com.yunke.helper.ui.wxMessageReceiver;
public final class CtripSendTaskQueue$WechatDispatcher implements com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher {
    public static final int b;
    private final String a;

    static CtripSendTaskQueue$WechatDispatcher()
    {
        return;
    }

    public CtripSendTaskQueue$WechatDispatcher()
    {
        this.a = "message_reply_wechat";
        return;
    }

    public Object a(com.yunke.repository.db.table.AggregateChatModel p7, java.util.ArrayList p8, kotlin.coroutines.Continuation p9)
    {
        long v1_1;
        long v1_3 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.p();
        if (v1_3 == 0) {
            v1_1 = 100;
        } else {
            long v1_4 = v1_3.getSendInterval();
            if (v1_4 == 0) {
            } else {
                long v1_5 = kotlin.text.StringsKt.toLongOrNull(v1_4);
                if (v1_5 == 0) {
                } else {
                    v1_1 = v1_5.longValue();
                }
            }
        }
        kotlin.Unit v7_1 = com.yunke.helper.script.aggregateChat.WechatAggregateChat.a.k(p7, p8, v1_1, p9);
        if (v7_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v7_1;
        }
    }

    public String b()
    {
        return this.a;
    }
}
