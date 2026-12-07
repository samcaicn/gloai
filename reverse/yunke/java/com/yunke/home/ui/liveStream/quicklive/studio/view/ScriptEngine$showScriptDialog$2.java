package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$showScriptDialog$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$showScriptDialog$2(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.LiveScriptResponse) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.LiveScriptResponse p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "script");
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.g(this.this$0, p2);
        return;
    }
}
