package com.yunke.helper.assistreply;
final class AssistReplyManager$b$a implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlinx.coroutines.CoroutineScope a;

    AssistReplyManager$b$a(kotlinx.coroutines.CoroutineScope p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.accessibility.screenstate.ScreenStateEvent p2, kotlin.coroutines.Continuation p3)
    {
        try {
            com.yunke.helper.assistreply.AssistReplyManager.y(com.yunke.helper.assistreply.AssistReplyManager.a, p2);
            kotlin.Unit v2_1 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (kotlin.Unit v2_7) {
            v2_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
        }
        kotlin.Unit v2_2 = kotlin.Result.exceptionOrNull-impl(v2_1);
        if (v2_2 != null) {
            kotlin.Unit v2_3 = v2_2.getMessage();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("AssistReply [WARN] screenstate 事件处理异常（丢弃该事件，订阅永续）: ");
            v3_2.append(v2_3);
            com.yunke.util.j.d(v3_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.accessibility.screenstate.ScreenStateEvent) p1), p2);
    }
}
