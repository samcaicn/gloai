package com.yunke.rpa.business;
final class RPAManager$stopLive$7$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic String $liveTaskId;
    final synthetic Long $taskId;

    public RPAManager$stopLive$7$1(Long p1, String p2)
    {
        this.$taskId = p1;
        this.$liveTaskId = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.l.a;
    }

    public final void invoke(String p13, String p14)
    {
        int v4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "pkg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "errorText");
        if (p14.length() <= 0) {
            v4 = 0;
        } else {
            v4 = 1;
        }
        int v5;
        if (p14.length() <= 0) {
            v5 = 0;
        } else {
            v5 = 1;
        }
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.RPAManager$onStopLiveFailed$1(this.$taskId, this.$liveTaskId, v4, v5, p13, p14, 0), 3, 0);
        return;
    }
}
