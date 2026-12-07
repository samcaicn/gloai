package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class DigitalPersonComponentEngine$showEditDialog$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine this$0;

    public DigitalPersonComponentEngine$showEditDialog$4(com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine p1)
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

    public final void invoke(int p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("Video index changed: ");
        v1_1.append(p4);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a(v1_1.toString(), v2_2);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog v3_2 = com.yunke.home.ui.liveStream.quicklive.studio.view.DigitalPersonComponentEngine.w(this.this$0);
        if (v3_2 != null) {
            v3_2.v0(p4);
        }
        return;
    }
}
