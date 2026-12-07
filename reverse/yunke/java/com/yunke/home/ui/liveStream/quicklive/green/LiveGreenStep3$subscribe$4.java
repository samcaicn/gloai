package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$subscribe$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$subscribe$4(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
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

    public final void invoke(Integer p4)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_3 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(2));
        if (v0_3 != null) {
            int v2_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
            if (p4.intValue() <= 0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            v0_3.setShowBadge(v2_1);
            v0_3.setBadgeText(String.valueOf(p4));
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).notifyItemChanged(2);
            return;
        } else {
            return;
        }
    }
}
