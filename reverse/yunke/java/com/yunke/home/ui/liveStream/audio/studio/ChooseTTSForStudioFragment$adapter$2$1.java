package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseTTSForStudioFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment this$0;

    public ChooseTTSForStudioFragment$adapter$2$1(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p1)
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

    public final void invoke(int p1, boolean p2)
    {
        com.yunke.home.model.response.TTSInfo v1_2 = ((com.yunke.home.model.response.TTSInfo) com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.M(this.this$0).getItem(p1));
        if (v1_2 != null) {
            if (!v1_2.isSelected()) {
                com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.N(this.this$0).e(v1_2);
            } else {
                com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.N(this.this$0).a(v1_2);
            }
            com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment.P(this.this$0);
            return;
        } else {
            return;
        }
    }
}
