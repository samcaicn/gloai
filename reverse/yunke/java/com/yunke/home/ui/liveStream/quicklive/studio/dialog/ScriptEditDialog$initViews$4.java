package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$initViews$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$initViews$4(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        com.yunke.api.studio.model.ScriptComponent v3_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).q();
        if (v3_3 != null) {
            v3_3.setAutoPolishScript((v3_3.getAutoPolishScript() ^ 1));
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v0_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.S(this.this$0);
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v0_3.tvAutoPolishLabel.setSelected(v3_3.getAutoPolishScript());
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.g0(this.this$0, v3_3);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.V(this.this$0).invoke();
            return;
        } else {
            return;
        }
    }
}
