package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class DigitalComponentEditDialog$initPauseVideoList$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog this$0;

    public DigitalComponentEditDialog$initPauseVideoList$3(com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.l.a;
    }

    public final void invoke(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "newList");
        java.util.List v0_2 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.W(this.this$0);
        java.util.List v2_1 = kotlin.collections.CollectionsKt___CollectionsKt.F0(p2);
        v0_2.clear();
        v0_2.addAll(v2_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.DigitalComponentEditDialog.Y(this.this$0).invoke();
        return;
    }
}
