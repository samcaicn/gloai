package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$previewVoice$1$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$previewVoice$1$4(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Throwable) p1));
        return kotlin.l.a;
    }

    public final void invoke(Throwable p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "error");
        Object[] v2 = new Object[0];
        timber.log.Timber.a.f(p5, "Preview TTS error", v2);
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v5_1 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
        if (v5_1 != null) {
            v5_1.u0(0, "试听失败");
        }
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.h(this.this$0);
        return;
    }
}
