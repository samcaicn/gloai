package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$updatePreviewState$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $message;
    final synthetic boolean $playing;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$updatePreviewState$1(boolean p1, com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p2, String p3)
    {
        this.$playing = p1;
        this.this$0 = p2;
        this.$message = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        if (!this.$playing) {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.d0(this.this$0, -1);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.e0(this.this$0, -1);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.b0(this.this$0).B(-1, -1);
        }
        if ((this.$message != null) && (!this.$playing)) {
            android.content.Context v1_1 = this.this$0.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, this.$message);
        }
        return;
    }
}
