package com.yunke.home.ui.liveStream.video.studio;
final class ChooseLocalVideoTabStudioFragment$subscribe$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment this$0;

    public ChooseLocalVideoTabStudioFragment$subscribe$4(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p1)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog v0_2 = com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment.A(this.this$0);
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
            v0_2.Y(p1);
        }
        return;
    }
}
