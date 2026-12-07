package com.yunke.home.ui;
final class MainViewModel$checkNewVersion$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $force;
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$checkNewVersion$1(boolean p1, com.yunke.home.ui.MainViewModel p2, kotlin.coroutines.c p3)
    {
        this.$force = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.MainViewModel$checkNewVersion$1(this.$force, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$checkNewVersion$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        try {
            if (v1_0 == 0) {
                kotlin.e.b(p8);
                if ((this.$force) || ((System.currentTimeMillis() - com.yunke.home.ui.MainViewModel.f(this.this$0)) >= 120000)) {
                    com.android.lib.base.utils.common.SingleLiveData v8_4 = com.yunke.home.ui.MainViewModel.b(this.this$0);
                    this.label = 1;
                    p8 = v8_4.F(this);
                    if (p8 == v0_0) {
                        return v0_0;
                    }
                } else {
                    if (com.yunke.home.ui.MainViewModel.a(this.this$0) != null) {
                        com.android.lib.base.utils.common.SingleLiveData v8_8 = com.yunke.home.ui.MainViewModel.k(this.this$0);
                        kotlin.l v7_2 = com.yunke.home.ui.MainViewModel.a(this.this$0);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_2);
                        v8_8.setValue(com.android.lib.base.data.Resource.Companion.success(v7_2));
                        return kotlin.l.a;
                    } else {
                        com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                        return kotlin.l.a;
                    }
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v7_8 = new IllegalStateException;
                    v7_8("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_8;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (com.android.lib.base.utils.common.SingleLiveData v8_12) {
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_12));
            return kotlin.l.a;
        }
        com.yunke.home.ui.MainViewModel.m(this.this$0, ((com.yunke.home.model.response.VersionInfo) p8));
        com.yunke.home.ui.MainViewModel.r(this.this$0, System.currentTimeMillis());
        if (((com.yunke.home.model.response.VersionInfo) p8) != null) {
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.VersionInfo) p8)));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
            return kotlin.l.a;
        }
    }
}
