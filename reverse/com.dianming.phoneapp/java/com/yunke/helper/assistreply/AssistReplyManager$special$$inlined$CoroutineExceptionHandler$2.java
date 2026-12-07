package com.yunke.helper.assistreply;
public final class AssistReplyManager$special$$inlined$CoroutineExceptionHandler$2 extends kotlin.coroutines.AbstractCoroutineContextElement implements kotlinx.coroutines.CoroutineExceptionHandler {

    public AssistReplyManager$special$$inlined$CoroutineExceptionHandler$2(kotlinx.coroutines.CoroutineExceptionHandler$Key p1)
    {
        super(p1);
        return;
    }

    public void handleException(kotlin.coroutines.CoroutineContext p3, Throwable p4)
    {
        String v3_4 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(p4.getClass()).getSimpleName();
        String v4_1 = p4.getMessage();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("AssistReply [GESTURE-ERROR] ");
        v0_1.append(v3_4);
        v0_1.append(": ");
        v0_1.append(v4_1);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }
}
