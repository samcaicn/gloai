package com.yunke.rpa.business;
final class RPAManager$stopLive$13$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic String $liveTaskId;
    final synthetic Long $taskId;

    public RPAManager$stopLive$13$1(Long p1, String p2)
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

    public final void invoke(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "pkg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "errorText");
        com.yunke.rpa.business.d.g(this.$taskId, this.$liveTaskId, p2, p3);
        return;
    }
}
