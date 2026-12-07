package com.yunke.home.ui.alai.dataset;
final class ALDatasetChooseViewModel$loadDatasets$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel this$0;

    public ALDatasetChooseViewModel$loadDatasets$1(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel$loadDatasets$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel$loadDatasets$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_0 = this.label;
        int v3 = 1;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                androidx.lifecycle.MutableLiveData v6_1 = com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.c(this.this$0);
                this.label = 1;
                p6 = v6_1.o(50, 0, this);
                if (p6 != v0_0) {
                    com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.a(this.this$0).addAll(((java.util.List) p6));
                    com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.g(this.this$0, ((java.util.List) p6).size());
                    com.android.lib.base.data.Resource v0_5 = com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.e(this.this$0);
                    if (((java.util.List) p6).size() < 50) {
                        v3 = 0;
                    } else {
                    }
                    com.android.lib.base.data.Resource v0_10;
                    v0_5.setValue(d4.a.a(v3));
                    androidx.lifecycle.MutableLiveData v6_7 = com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.d(this.this$0);
                    if (com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.a(this.this$0).isEmpty()) {
                        v0_10 = com.android.lib.base.data.Resource.Companion.noData();
                    } else {
                        v0_10 = com.android.lib.base.data.Resource.Companion.success(new java.util.ArrayList(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.a(this.this$0)));
                    }
                    v6_7.setValue(v0_10);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v6_8) {
            java.util.List v2_3 = new Object[0];
            timber.log.Timber.a.t(v6_8, "loadDatasets failed", v2_3);
            com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v6_8));
            com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel.e(this.this$0).setValue(d4.a.a(0));
        }
        return kotlin.l.a;
    }
}
