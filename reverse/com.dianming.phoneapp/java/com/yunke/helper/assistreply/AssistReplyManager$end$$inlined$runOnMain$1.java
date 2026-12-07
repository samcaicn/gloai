package com.yunke.helper.assistreply;
public final class AssistReplyManager$end$$inlined$runOnMain$1 implements java.lang.Runnable {

    public AssistReplyManager$end$$inlined$runOnMain$1()
    {
        return;
    }

    public final void run()
    {
        Object v0_0 = com.yunke.helper.assistreply.AssistReplyManager.i();
        if (v0_0 != null) {
            try {
                com.yunke.common.util.a.c(v0_0, "辅助已结束");
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v0_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
            }
        }
        return;
    }
}
