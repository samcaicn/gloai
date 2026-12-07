package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep3$itemAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 this$0;

    public LiveGreenStep3$itemAdapter$2$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3 p1)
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
        String v2_2 = ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.j(this.this$0).getItem(p2));
        if (v2_2 != null) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep3.l(this.this$0, v2_2.getId());
            return;
        } else {
            return;
        }
    }
}
