package com.yunke.home.ui.liveStream.video.studio;
final class ChooseLocalVideoTabStudioFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment this$0;

    public ChooseLocalVideoTabStudioFragment$subscribe$1(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p7)
    {
        p7.size();
        kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
        com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment v0_0 = p7.iterator();
        int v1_2 = 0;
        while (v0_0.hasNext()) {
            v1_2 += ((com.yunke.home.model.vo.ChooseVideoLibraryVO) v0_0.next()).getVideo().getDuration();
        }
        com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment.H(this.this$0, p7.size(), ((int) (v1_2 / ((long) 1000))));
        com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment.J(this.this$0, p7.size());
        return;
    }
}
