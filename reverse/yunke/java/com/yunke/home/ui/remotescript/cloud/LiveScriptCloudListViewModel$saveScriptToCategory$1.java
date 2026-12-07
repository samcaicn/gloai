package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListViewModel$saveScriptToCategory$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $categoryId;
    final synthetic Long $goodsId;
    final synthetic String $trimmed;
    final synthetic String $trimmedTitle;
    int label;
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel this$0;

    public LiveScriptCloudListViewModel$saveScriptToCategory$1(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel p1, String p2, String p3, int p4, Long p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$trimmedTitle = p2;
        this.$trimmed = p3;
        this.$categoryId = p4;
        this.$goodsId = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$saveScriptToCategory$1(this.this$0, this.$trimmedTitle, this.$trimmed, this.$categoryId, this.$goodsId, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel$saveScriptToCategory$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        Object v10;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p14);
            try {
                com.yunke.home.data.HomeRepository v4 = com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.c(this.this$0);
                String v5 = this.$trimmedTitle;
                String v6 = this.$trimmed;
                Integer v7 = d4.a.c(this.$categoryId);
                Long v8 = this.$goodsId;
                this.label = 1;
                v10 = this;
                try {
                    if (com.yunke.home.data.HomeRepository.o0(v4, v5, v6, v7, v8, 0, this, 16, 0) != v0_0) {
                        com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.f(v10.this$0).setValue(new p.a(kotlin.l.a));
                        androidx.lifecycle.MutableLiveData v13_4 = v10.this$0;
                        p.b v14_5 = v10.$categoryId;
                        v10.label = 2;
                        if (com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.a(v13_4, v14_5, v10) == v0_0) {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                } catch (Exception v0_1) {
                    p.b v14_2 = v0_1;
                    Exception v0_4 = new Object[0];
                    timber.log.Timber.a.t(v14_2, "save cloud script failed", v0_4);
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListViewModel.f(v10.this$0).setValue(new p.b(v14_2));
                }
            } catch (Exception v0_1) {
                v10 = this;
            }
        } else {
            try {
                if (v1_0 == 1) {
                    kotlin.e.b(p14);
                    v10 = this;
                } else {
                    if (v1_0 != 2) {
                        androidx.lifecycle.MutableLiveData v13_6 = new IllegalStateException;
                        v13_6("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_6;
                    } else {
                        kotlin.e.b(p14);
                    }
                }
            } catch (Exception v0_2) {
                v14_2 = v0_2;
                v10 = this;
            }
        }
        return kotlin.l.a;
    }
}
