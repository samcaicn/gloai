package com.yunke.home.ui.liveStream.video.studio;
final class ChooseCloudVideoForStudioFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment this$0;

    public ChooseCloudVideoForStudioFragment$adapter$2$1(com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment p1)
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

    public final void invoke(int p2)
    {
        com.yunke.home.model.vo.TreeGroupVO v2_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.Q(this.this$0).getItem(p2));
        if (v2_2 != null) {
            com.yunke.home.ui.liveStream.video.studio.ChooseCloudVideoForStudioFragment.O(this.this$0, v2_2);
            return;
        } else {
            return;
        }
    }
}
