package com.yunke.home.ui.liveStream.video.sequence.local;
final class LocalVideoKeywordView$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView this$0;

    public LocalVideoKeywordView$adapter$2$1(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView p1)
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

    public final void invoke(int p5)
    {
        com.yunke.home.model.vo.LocalVideoKeywordVO v0_3 = ((com.yunke.home.model.vo.LocalVideoKeywordVO) com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView.a(this.this$0).getItem(p5));
        if (v0_3 != null) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            java.util.Iterator v2_2 = com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView.a(this.this$0).g().iterator();
            while (v2_2.hasNext()) {
                v1_1.addAll(((com.yunke.home.model.vo.LocalVideoKeywordVO) v2_2.next()).getKeywords());
            }
            com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView$a v4_2 = com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView.b(this.this$0);
            if (v4_2 != null) {
                v4_2.a(p5, v0_3, v1_1);
            }
        }
        return;
    }
}
