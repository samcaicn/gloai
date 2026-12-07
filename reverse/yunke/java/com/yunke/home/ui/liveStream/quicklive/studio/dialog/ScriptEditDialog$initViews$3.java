package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$initViews$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$initViews$3(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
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
        android.widget.TextView v3_7 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).q();
        boolean v0_1 = 0;
        if (v3_7 != null) {
            int v1_2;
            int v1_1 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).q();
            if (v1_1 == 0) {
                v1_2 = 0;
            } else {
                v1_2 = v1_1.isLoop();
            }
            v3_7.setLoop((v1_2 ^ 1));
        }
        android.widget.TextView v3_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.S(this.this$0);
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        android.widget.TextView v3_5 = v3_3.tvLoopLabel;
        int v1_6 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).q();
        if (v1_6 != 0) {
            v0_1 = v1_6.isLoop();
        }
        v3_5.setSelected(v0_1);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.V(this.this$0).invoke();
        return;
    }
}
