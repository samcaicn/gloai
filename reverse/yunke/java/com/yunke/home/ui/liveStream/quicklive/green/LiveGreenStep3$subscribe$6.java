package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$subscribe$6 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$subscribe$6(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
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

    public final void invoke(Integer p3)
    {
        com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO v0_3 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(1));
        if (v0_3 != null) {
            if ((p3 != 0) && (p3.intValue() == 1)) {
                int v3_2 = 0;
            } else {
                v3_2 = 1;
            }
            v0_3.setEnable(v3_2);
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).notifyItemChanged(1);
            return;
        } else {
            return;
        }
    }
}
