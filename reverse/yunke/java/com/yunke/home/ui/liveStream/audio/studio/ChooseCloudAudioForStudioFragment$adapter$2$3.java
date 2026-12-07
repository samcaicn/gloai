package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseCloudAudioForStudioFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment this$0;

    public ChooseCloudAudioForStudioFragment$adapter$2$3(com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        if (com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.T(this.this$0)) {
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.S(this.this$0).clear();
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.U(this.this$0, 0);
        }
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Q(this.this$0).getItem(p3));
        if (v3_2 != null) {
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.S(this.this$0).add(v3_2);
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.V(this.this$0, v3_2.getId());
            com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.W(this.this$0);
            this.this$0.C();
            return;
        } else {
            return;
        }
    }
}
