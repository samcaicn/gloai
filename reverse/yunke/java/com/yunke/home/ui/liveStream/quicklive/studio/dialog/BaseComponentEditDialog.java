package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public class BaseComponentEditDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.a w;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.b0 x;

    public BaseComponentEditDialog(android.content.Context p2, com.yunke.home.ui.liveStream.quicklive.studio.view.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "componentEngine");
        super(p2);
        super.w = p3;
        return;
    }

    public void E()
    {
        super.E();
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.b0 v0_1 = this.x;
        if (v0_1 != null) {
            v0_1.onDismiss();
        }
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.view.a getComponentEngine()
    {
        return this.w;
    }

    public final void setEditDialogListener(com.yunke.home.ui.liveStream.quicklive.studio.dialog.b0 p1)
    {
        this.x = p1;
        return;
    }
}
