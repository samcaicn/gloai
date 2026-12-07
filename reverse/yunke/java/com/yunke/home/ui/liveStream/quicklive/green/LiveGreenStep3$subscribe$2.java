package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$subscribe$2(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Integer) p1));
        return kotlin.l.a;
    }

    public final void invoke(Integer p5)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_3 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(4));
        if (v0_3 != null) {
            long v2_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
            if (p5.intValue() <= 0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            v0_3.setShowBadge(v2_1);
            v0_3.setBadgeText(a3.k.a(((long) p5.intValue())));
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).notifyItemChanged(4);
            return;
        } else {
            return;
        }
    }
}
