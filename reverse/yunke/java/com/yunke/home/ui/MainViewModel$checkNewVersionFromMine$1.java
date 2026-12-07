package com.yunke.home.ui;
final class MainViewModel$checkNewVersionFromMine$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.MainViewModel this$0;

    public MainViewModel$checkNewVersionFromMine$1(com.yunke.home.ui.MainViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.MainViewModel$checkNewVersionFromMine$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainViewModel$checkNewVersionFromMine$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.utils.common.SingleLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_10 = com.yunke.home.ui.MainViewModel.b(this.this$0);
                this.label = 1;
                p4 = v4_10.F(this);
                if (p4 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (com.android.lib.base.data.Resource v4_2) {
            com.android.lib.base.data.Resource$Companion v1_1 = com.android.lib.base.data.Resource.Companion;
            com.yunke.home.ui.MainViewModel.l(this.this$0).setValue(v1_1.error(v4_2));
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(v1_1.error(v4_2));
            return kotlin.l.a;
        }
        com.yunke.home.ui.MainViewModel.m(this.this$0, ((com.yunke.home.model.response.VersionInfo) p4));
        com.yunke.home.ui.MainViewModel.r(this.this$0, System.currentTimeMillis());
        if (((com.yunke.home.model.response.VersionInfo) p4) != null) {
            com.android.lib.base.data.Resource$Companion v1_3 = com.android.lib.base.data.Resource.Companion;
            com.yunke.home.ui.MainViewModel.l(this.this$0).setValue(v1_3.success(((com.yunke.home.model.response.VersionInfo) p4)));
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(v1_3.success(((com.yunke.home.model.response.VersionInfo) p4)));
            return kotlin.l.a;
        } else {
            com.android.lib.base.utils.common.SingleLiveData v0_7 = com.android.lib.base.data.Resource.Companion;
            com.yunke.home.ui.MainViewModel.l(this.this$0).setValue(v0_7.noData());
            com.yunke.home.ui.MainViewModel.k(this.this$0).setValue(v0_7.noData());
            return kotlin.l.a;
        }
    }
}
