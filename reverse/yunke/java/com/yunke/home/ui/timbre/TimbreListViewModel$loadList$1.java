package com.yunke.home.ui.timbre;
final class TimbreListViewModel$loadList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.timbre.TimbreListViewModel this$0;

    public TimbreListViewModel$loadList$1(com.yunke.home.ui.timbre.TimbreListViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.timbre.TimbreListViewModel$loadList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.TimbreListViewModel$loadList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        p.a v0_3;
        p.a v0_0 = kotlin.coroutines.intrinsics.a.e();
        androidx.lifecycle.MutableLiveData v1_3 = this.label;
        try {
            if (v1_3 == null) {
                kotlin.e.b(p12);
                java.util.List v12_7 = com.yunke.home.ui.timbre.TimbreListViewModel.a(this.this$0);
                this.label = 1;
                p12 = v12_7.J(this);
                if (p12 != v0_0) {
                    androidx.lifecycle.MutableLiveData v1_2 = com.yunke.home.ui.timbre.TimbreListViewModel.a(this.this$0);
                    com.yunke.api.home.model.SpeakInfo v3_3 = ((com.yunke.home.ui.timbre.f) com.yunke.home.ui.timbre.TimbreListViewModel.b(this.this$0).getValue());
                    if (v3_3 == null) {
                        v3_3 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
                    }
                    com.yunke.api.home.model.SpeakInfo v3_4 = v3_3.g();
                    this.L$0 = ((java.util.List) p12);
                    this.label = 2;
                    androidx.lifecycle.MutableLiveData v1_4 = v1_2.U(v3_4, this);
                    if (v1_4 != v0_0) {
                        v0_3 = ((java.util.List) p12);
                        p12 = v1_4;
                        androidx.lifecycle.MutableLiveData v1_6 = com.yunke.home.ui.timbre.TimbreListViewModel.d(this.this$0);
                        java.util.ArrayList v2_3 = new java.util.ArrayList(kotlin.collections.p.t(v0_3, 10));
                        p.a v0_5 = v0_3.iterator();
                        while (v0_5.hasNext()) {
                            v2_3.add(new com.yunke.home.ui.timbre.l(((com.yunke.api.home.model.SpeakInfo) v0_5.next()), com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE));
                        }
                        p.a v0_7 = new java.util.ArrayList(kotlin.collections.p.t(((java.util.List) p12), 10));
                        java.util.List v12_5 = ((java.util.List) p12).iterator();
                        while (v12_5.hasNext()) {
                            v0_7.add(new com.yunke.home.ui.timbre.l(((com.yunke.api.home.model.SpeakInfo) v12_5.next()), com.yunke.home.ui.timbre.ChooseSpeakerSource.SYSTEM));
                        }
                        v1_6.setValue(new p.a(kotlin.collections.CollectionsKt___CollectionsKt.q0(v2_3, v0_7)));
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_3 == 1) {
                    kotlin.e.b(p12);
                } else {
                    if (v1_3 != 2) {
                        kotlin.l v11_4 = new IllegalStateException;
                        v11_4("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_4;
                    } else {
                        v0_3 = ((java.util.List) this.L$0);
                        kotlin.e.b(p12);
                    }
                }
            }
        } catch (p.a v0_10) {
            java.util.List v12_8 = v0_10;
            androidx.lifecycle.MutableLiveData v1_0 = new Object[0];
            timber.log.Timber.a.t(v12_8, "getTimbreList error", v1_0);
            com.yunke.home.ui.timbre.TimbreListViewModel.d(this.this$0).setValue(new p.b(v12_8));
        }
        return kotlin.l.a;
    }
}
