package com.yunke.helper.ui.newMain.frag;
final class NewHostingFragment$onCreateView$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic com.yunke.helper.ui.newMain.frag.NewHostingFragment e;

    NewHostingFragment$onCreateView$1$1$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p1, androidx.compose.runtime.MutableState p2, com.yunke.helper.ui.newMain.frag.NewHostingFragment p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1 v0_1 = new com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        Boolean v1_0;
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1$1 v7;
        Throwable v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            v1_0 = this.c.o();
            if ((v1_0 == null) || ((com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.a(this.d) == null) || (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.a(this.d), v1_0)))) {
                v7 = this;
            } else {
                Throwable v11_7 = com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.a(this.d);
                kotlin.Result$Companion v3_1 = new StringBuilder();
                v3_1.append("running flipped ");
                v3_1.append(v11_7);
                v3_1.append("->");
                v3_1.append(v1_0);
                v3_1.append(" → refresh widget");
                com.yunke.util.j.a("HostingHome", v3_1.toString());
                try {
                    android.content.Context v5 = this.e.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "requireContext()");
                    this.b = v1_0;
                    this.a = 1;
                    v7 = this;
                    try {
                        if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.refreshHostingStandalone$default(com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE, v5, 0, this, 2, 0) != v0_0) {
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } else {
                            return v0_0;
                        }
                    } catch (Throwable v0_1) {
                        Throwable v11_15 = v0_1;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v11_15));
                    }
                } catch (Throwable v0_1) {
                    v7 = this;
                }
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v1_0 = ((Boolean) this.b);
                try {
                    kotlin.ResultKt.throwOnFailure(p11);
                    v7 = this;
                } catch (Throwable v0_4) {
                    v11_15 = v0_4;
                    v7 = this;
                }
            }
        }
        com.yunke.helper.ui.newMain.frag.NewHostingFragment$onCreateView$1$1.b(v7.d, v1_0);
        return kotlin.Unit.INSTANCE;
    }
}
