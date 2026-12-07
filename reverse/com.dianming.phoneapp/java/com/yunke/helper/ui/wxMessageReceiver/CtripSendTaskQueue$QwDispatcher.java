package com.yunke.helper.ui.wxMessageReceiver;
public final class CtripSendTaskQueue$QwDispatcher implements com.yunke.helper.ui.wxMessageReceiver.CtripSendTaskQueue$TypeDispatcher {
    public static final int b;
    private final String a;

    static CtripSendTaskQueue$QwDispatcher()
    {
        return;
    }

    public CtripSendTaskQueue$QwDispatcher()
    {
        this.a = "message_reply_qw";
        return;
    }

    public Object a(com.yunke.repository.db.table.AggregateChatModel p3, java.util.ArrayList p4, kotlin.coroutines.Continuation p5)
    {
        long v0_1;
        long v0_2 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.i();
        if (v0_2 == 0) {
            v0_1 = 100;
        } else {
            long v0_3 = v0_2.getSendInterval();
            if (v0_3 == 0) {
            } else {
                long v0_4 = kotlin.text.StringsKt.toLongOrNull(v0_3);
                if (v0_4 == 0) {
                } else {
                    v0_1 = v0_4.longValue();
                }
            }
        }
        kotlin.Unit v3_1 = com.yunke.helper.script.aggregateChat.WeworkAggregateChat.a.l(p3, v0_1, p5);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }

    public String b()
    {
        return this.a;
    }
}
