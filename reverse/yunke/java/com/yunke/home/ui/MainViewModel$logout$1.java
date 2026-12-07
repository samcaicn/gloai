package com.yunke.home.ui;
final class MainViewModel$logout$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$logout$1(com.yunke.home.ui.MainViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.MainViewModel$logout$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$logout$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_1 = com.yunke.home.ui.MainViewModel.b(this.this$0);
                this.label = 1;
                if (v8_1.f0(this) != v0_0) {
                    com.android.lib.base.data.Resource v8_4 = kotlinx.coroutines.x0.b();
                    timber.log.Timber$a v1_3 = new com.yunke.home.ui.MainViewModel$logout$1$1(0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v8_4, v1_3, this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p8);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v7_1 = new IllegalStateException;
                        v7_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v7_1;
                    } else {
                        kotlin.e.b(p8);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v8_3) {
            Object[] v6 = new Object[0];
            timber.log.Timber.a.t(v8_3, "退出登录失败", v6);
        }
        j2.a.a.k(com.yunke.base.YKAppContext.Companion.getContext());
        com.yunke.home.ui.MainViewModel.n(this.this$0, 0);
        com.yunke.home.ui.MainViewModel.h(this.this$0).setValue(0);
        com.yunke.home.ui.MainViewModel.i(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(0)));
        return kotlin.l.a;
    }
}
