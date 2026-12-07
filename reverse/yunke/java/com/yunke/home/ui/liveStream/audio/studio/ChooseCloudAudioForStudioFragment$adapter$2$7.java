package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseCloudAudioForStudioFragment$adapter$2$7 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment this$0;

    public ChooseCloudAudioForStudioFragment$adapter$2$7(com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Boolean) p2).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2, boolean p3)
    {
        int v0_1;
        java.util.List v2_7 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Q(this.this$0).getItem(p2));
        if (v2_7 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.home.model.response.AudioLibrary) v2_7.getPayload());
        }
        if (v0_1 != 0) {
            if (p3 == null) {
                com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.R(this.this$0).f(kotlin.collections.n.e(v2_7.getPayload()));
            } else {
                com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.R(this.this$0).b(kotlin.collections.n.e(v2_7.getPayload()));
            }
        }
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.X(this.this$0);
        com.yunke.home.ui.liveStream.audio.studio.ChooseCloudAudioForStudioFragment.Y(this.this$0);
        return;
    }
}
