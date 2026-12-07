package com.yunke.home.ui.liveStream.video.local;
final class ChooseLocalVideoByGroupFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment this$0;

    public ChooseLocalVideoByGroupFragment$subscribe$1(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p9)
    {
        if (((p9 instanceof p.a)) && (!((java.util.Collection) ((p.a) p9).c()).isEmpty())) {
            com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment v0_1 = this.this$0;
            com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment.M(v0_1, (com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment.L(v0_1) + 1));
        }
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment v2 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p9);
        com.android.lib.base.ui.c.c(v2, p9, 0, 0, 6, 0);
        return;
    }
}
