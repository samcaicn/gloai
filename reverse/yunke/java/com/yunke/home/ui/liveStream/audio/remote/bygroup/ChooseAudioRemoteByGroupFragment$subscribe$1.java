package com.yunke.home.ui.liveStream.audio.remote.bygroup;
final class ChooseAudioRemoteByGroupFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment this$0;

    public ChooseAudioRemoteByGroupFragment$subscribe$1(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment p1)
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
            com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment v0_1 = this.this$0;
            com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment.M(v0_1, (com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment.L(v0_1) + 1));
        }
        com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment v2 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p9);
        com.android.lib.base.ui.c.c(v2, p9, new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment$subscribe$1$1(p9), 0, 4, 0);
        return;
    }
}
