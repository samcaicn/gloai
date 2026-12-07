package com.yunke.helper.ui.web;
final class WindowWebActivity$startTimeout$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic android.webkit.WebView c;
    final synthetic com.yunke.helper.ui.web.WindowWebActivity d;

    WindowWebActivity$startTimeout$1(android.webkit.WebView p1, com.yunke.helper.ui.web.WindowWebActivity p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.web.WindowWebActivity$startTimeout$1 v0_1 = new com.yunke.helper.ui.web.WindowWebActivity$startTimeout$1(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.web.WindowWebActivity$startTimeout$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.just.agentweb.AgentWeb v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.webkit.WebView v1_1 = this.a;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(p5);
                this.b = ((kotlinx.coroutines.CoroutineScope) this.b);
                this.a = 1;
                if (kotlinx.coroutines.DelayKt.delay(8000, this) != v0_0) {
                    com.yunke.util.j.c("WindowWebActivity", "页面加载超时（8秒），停止加载");
                    com.just.agentweb.WebCreator v5_5 = this.c;
                    if (v5_5 == null) {
                        com.just.agentweb.WebCreator v5_6 = this.d;
                        android.webkit.WebView v1_2 = 0;
                        try {
                            if (com.yunke.helper.ui.web.WindowWebActivity.L(v5_6) != null) {
                                com.just.agentweb.WebCreator v5_7 = com.yunke.helper.ui.web.WindowWebActivity.L(v5_6);
                                if (v5_7 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAgentWeb");
                                    v5_7 = 0;
                                }
                                v1_2 = v5_7.getWebCreator().getWebView();
                            }
                        } catch (Exception) {
                        }
                        v5_5 = v1_2;
                    }
                    if (v5_5 != null) {
                        v5_5.stopLoading();
                    }
                    com.just.agentweb.WebCreator v5_11 = com.yunke.helper.ui.web.WindowWebActivity.K(this.d);
                    if (v5_11 != null) {
                        v5_11.t();
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p5);
                }
            }
        } catch (java.util.concurrent.CancellationException) {
            com.yunke.util.j.c("WindowWebActivity", "超时任务已取消");
        } catch (com.just.agentweb.WebCreator v5_12) {
            com.just.agentweb.WebCreator v5_13 = v5_12.getMessage();
            com.just.agentweb.AgentWeb v0_5 = new StringBuilder();
            v0_5.append("超时处理异常: ");
            v0_5.append(v5_13);
            com.yunke.util.j.c("WindowWebActivity", v0_5.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
