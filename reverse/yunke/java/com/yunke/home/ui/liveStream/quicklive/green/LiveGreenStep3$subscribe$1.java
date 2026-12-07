package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$subscribe$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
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
        int v1 = 0;
        com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_16 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(0));
        if (v0_16 != null) {
            int v2_1;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p5);
            if (p5.intValue() <= 0) {
                v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            v0_16.setShowBadge(v2_1);
            v0_16.setBadgeText(String.valueOf(p5));
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).notifyItemChanged(0);
            if (p5.intValue() <= 0) {
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.this$0).T().R0(com.yunke.api.live.model.AudioSourceType.FRONT);
            } else {
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.i(this.this$0).T().R0(com.yunke.api.live.model.AudioSourceType.CUSTOM);
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_14 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(3));
            if (v0_14 != null) {
                if (p5.intValue() <= 0) {
                    v1 = 1;
                }
                v0_14.setEnable(v1);
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).notifyItemChanged(3);
                return;
            }
        }
        return;
    }
}
