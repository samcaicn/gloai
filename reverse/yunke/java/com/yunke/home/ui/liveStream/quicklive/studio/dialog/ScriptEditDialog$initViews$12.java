package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$initViews$12 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$initViews$12(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.response.LiveScriptResponse) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.LiveScriptResponse p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "script");
        if (com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.Y(this.this$0) != p3) {
            if (com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.U(this.this$0) != p3) {
                int v0_4;
                int v0_3 = com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.a0(this.this$0).q();
                if (v0_3 == 0) {
                    v0_4 = 0;
                } else {
                    v0_4 = v0_3.getScriptVoiceId();
                }
                if ((v0_4 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v0_4))) {
                    if ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.U(this.this$0) >= 0) || (com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.Y(this.this$0) >= 0)) {
                        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.X(this.this$0).invoke();
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.e0(this.this$0, p3);
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.d0(this.this$0, -1);
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.W(this.this$0).invoke(p2);
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.b0(this.this$0).B(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.Y(this.this$0), com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.U(this.this$0));
                    return;
                } else {
                    int v1_4 = this.this$0.getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getContext(...)");
                    com.android.lib.base.utils.l.a.d(v1_4, "请先选择音色");
                    return;
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.X(this.this$0).invoke();
                return;
            }
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.X(this.this$0).invoke();
            return;
        }
    }
}
