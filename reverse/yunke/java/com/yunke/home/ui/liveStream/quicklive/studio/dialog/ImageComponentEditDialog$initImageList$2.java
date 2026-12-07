package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ImageComponentEditDialog$initImageList$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog this$0;

    public ImageComponentEditDialog$initImageList$2(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0 p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imagePathItem");
        String v0_2 = new StringBuilder();
        v0_2.append("Image item clicked: position=");
        v0_2.append(p4);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v0_2.toString(), v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.Y(this.this$0).R(p4);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.Z(this.this$0).D(p4);
        return;
    }
}
