package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
final class ScriptEditDialog$initViews$11 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog this$0;

    public ScriptEditDialog$initViews$11(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1)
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

    public final void invoke(com.yunke.home.model.response.LiveScriptResponse p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "script");
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.c0(this.this$0).invoke();
        return;
    }
}
