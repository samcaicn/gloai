package com.yunke.home.ui;
final class MainViewModel$onTokenInvalid$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $message;
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$onTokenInvalid$1(com.yunke.home.ui.MainViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$message = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.MainViewModel$onTokenInvalid$1(this.this$0, this.$message, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$onTokenInvalid$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.base.YKAppContext v0_0 = kotlin.coroutines.intrinsics.a.e();
        Boolean v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.utils.l v6_16 = kotlinx.coroutines.x0.b();
            Boolean v1_1 = new com.yunke.home.ui.MainViewModel$onTokenInvalid$1$loggedIn$1(0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_16, v1_1, this);
            if (p6 != v0_0) {
                if (((Boolean) p6).booleanValue()) {
                    com.android.lib.base.utils.l v6_3 = kotlinx.coroutines.x0.b();
                    Boolean v1_4 = new com.yunke.home.ui.MainViewModel$onTokenInvalid$1$1(0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v6_3, v1_4, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_2 != 2) {
                    String v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
        com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
        com.android.lib.base.utils.l v6_10 = this.$message;
        if ((v6_10 != null) && ((!kotlin.text.StringsKt__StringsKt.W(v6_10)) && (!com.yunke.home.ui.MainViewModel.e(this.this$0)))) {
            com.yunke.home.ui.MainViewModel.q(this.this$0, 1);
            com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), this.$message);
        }
        return kotlin.l.a;
    }
}
