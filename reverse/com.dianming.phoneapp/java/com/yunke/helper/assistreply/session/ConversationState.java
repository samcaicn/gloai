package com.yunke.helper.assistreply.session;
public final class ConversationState {
    private final String a;
    private final com.yunke.helper.assistreply.context.SessionContext b;
    private final com.yunke.helper.assistreply.aggregate.MessageAggregator c;
    private String d;
    private final java.util.LinkedHashMap e;
    private kotlinx.coroutines.Job f;
    private com.yunke.helper.assistreply.session.AssistSessionState g;

    public ConversationState(String p2, kotlinx.coroutines.CoroutineScope p3, kotlin.jvm.functions.Function1 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scope");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onTrigger");
        this.a = p2;
        this.b = new com.yunke.helper.assistreply.context.SessionContext();
        this.c = new com.yunke.helper.assistreply.aggregate.MessageAggregator(p3, p4);
        this.e = new java.util.LinkedHashMap();
        this.g = com.yunke.helper.assistreply.session.AssistSessionState.f;
        return;
    }

    public final com.yunke.helper.assistreply.aggregate.MessageAggregator a()
    {
        return this.c;
    }

    public final com.yunke.helper.assistreply.session.AssistSessionState b()
    {
        return this.g;
    }

    public final String c()
    {
        return this.d;
    }

    public final java.util.LinkedHashMap d()
    {
        return this.e;
    }

    public final com.yunke.helper.assistreply.context.SessionContext e()
    {
        return this.b;
    }

    public final String f()
    {
        return this.a;
    }

    public final kotlinx.coroutines.Job g()
    {
        return this.f;
    }

    public final void h(com.yunke.helper.assistreply.session.AssistSessionState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void i(String p1)
    {
        this.d = p1;
        return;
    }

    public final void j(kotlinx.coroutines.Job p1)
    {
        this.f = p1;
        return;
    }
}
