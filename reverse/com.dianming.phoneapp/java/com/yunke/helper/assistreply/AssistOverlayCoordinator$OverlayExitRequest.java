package com.yunke.helper.assistreply;
public final class AssistOverlayCoordinator$OverlayExitRequest {
    public static final int e;
    private final long a;
    private final com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind b;
    private final boolean c;
    private final kotlin.jvm.functions.Function0 d;

    static AssistOverlayCoordinator$OverlayExitRequest()
    {
        return;
    }

    public AssistOverlayCoordinator$OverlayExitRequest(long p2, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind p4, boolean p5, kotlin.jvm.functions.Function0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "action");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        return;
    }

    public final kotlin.jvm.functions.Function0 a()
    {
        return this.d;
    }

    public final boolean b()
    {
        return this.c;
    }

    public final long c()
    {
        return this.a;
    }

    public final com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind d()
    {
        return this.b;
    }
}
