package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$listenerPlayState$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$listenerPlayState$1$1(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1 v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public final Object invoke(com.yunke.tts.c p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$listenerPlayState$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((com.yunke.tts.c) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v3_11 = ((com.yunke.tts.c) this.L$0);
            if (!(v3_11 instanceof com.yunke.tts.c$f)) {
                if (!(v3_11 instanceof com.yunke.tts.c$a)) {
                    if ((v3_11 instanceof com.yunke.tts.c$b)) {
                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 0);
                        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v3_4 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                        if (v3_4 != null) {
                            v3_4.u0(0, "试听失败");
                        }
                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.h(this.this$0);
                    }
                } else {
                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 0);
                    com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog v3_7 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                    if (v3_7 != null) {
                        v3_7.u0(0, 0);
                    }
                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.h(this.this$0);
                }
            } else {
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 1);
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine v2_5 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                if (v2_5 != null) {
                    v2_5.o0();
                }
            }
            return kotlin.l.a;
        }
    }
}
