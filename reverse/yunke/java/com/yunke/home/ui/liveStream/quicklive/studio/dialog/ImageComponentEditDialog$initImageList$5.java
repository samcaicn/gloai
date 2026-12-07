package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ImageComponentEditDialog$initImageList$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog this$0;

    public ImageComponentEditDialog$initImageList$5(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog p1)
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

    public final void invoke(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "updatedList");
        java.util.ArrayList v1_3 = new Object[0];
        timber.log.Timber.a.a("Image list order updated", v1_3);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.X(this.this$0).getImagePathList().clear();
        java.util.List v0_4 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.X(this.this$0).getImagePathList();
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.p.t(p4, 10));
        com.yunke.home.ui.liveStream.quicklive.studio.view.ImageComponentEngine v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            v1_1.add(((com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0) v4_1.next()).b());
        }
        v0_4.addAll(v1_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.Y(this.this$0).T();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ImageComponentEditDialog.b0(this.this$0).invoke();
        return;
    }
}
