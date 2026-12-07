package com.yunke.home.ui.timbre;
final class ChooseSpeakerViewModel$loadList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerViewModel this$0;

    public ChooseSpeakerViewModel$loadList$1(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        androidx.lifecycle.MutableLiveData v0_1;
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        p.a v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p7);
                java.util.List v7_8 = com.yunke.home.ui.timbre.ChooseSpeakerViewModel.a(this.this$0);
                this.label = 1;
                p7 = v7_8.J(this);
                if (p7 != v0_0) {
                    p.a v1_1 = com.yunke.home.ui.timbre.ChooseSpeakerViewModel.a(this.this$0);
                    com.yunke.home.ui.timbre.l v3_0 = this.this$0;
                    com.yunke.home.ui.timbre.l v3_2 = com.yunke.home.ui.timbre.ChooseSpeakerViewModel.g(v3_0, ((com.yunke.home.ui.timbre.f) com.yunke.home.ui.timbre.ChooseSpeakerViewModel.b(v3_0).getValue())).g();
                    this.L$0 = ((java.util.List) p7);
                    this.label = 2;
                    p.a v1_3 = v1_1.U(v3_2, this);
                    if (v1_3 != v0_0) {
                        v0_1 = ((java.util.List) p7);
                        p7 = v1_3;
                        p.a v1_5 = new java.util.ArrayList(kotlin.collections.p.t(v0_1, 10));
                        androidx.lifecycle.MutableLiveData v0_3 = v0_1.iterator();
                        while (v0_3.hasNext()) {
                            v1_5.add(new com.yunke.home.ui.timbre.l(((com.yunke.api.home.model.SpeakInfo) v0_3.next()), com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE));
                        }
                        androidx.lifecycle.MutableLiveData v0_5 = new java.util.ArrayList(kotlin.collections.p.t(((java.util.List) p7), 10));
                        java.util.List v7_4 = ((java.util.List) p7).iterator();
                        while (v7_4.hasNext()) {
                            v0_5.add(new com.yunke.home.ui.timbre.l(((com.yunke.api.home.model.SpeakInfo) v7_4.next()), com.yunke.home.ui.timbre.ChooseSpeakerSource.SYSTEM));
                        }
                        com.yunke.home.ui.timbre.ChooseSpeakerViewModel.e(this.this$0).setValue(new p.a(kotlin.collections.CollectionsKt___CollectionsKt.q0(v1_5, v0_5)));
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 == 1) {
                    kotlin.e.b(p7);
                } else {
                    if (v1_2 != 2) {
                        kotlin.l v6_2 = new IllegalStateException;
                        v6_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v6_2;
                    } else {
                        v0_1 = ((java.util.List) this.L$0);
                        kotlin.e.b(p7);
                    }
                }
            }
        } catch (java.util.List v7_7) {
            p.a v1_9 = new Object[0];
            timber.log.Timber.a.t(v7_7, "getChooseSpeakerList error", v1_9);
            com.yunke.home.ui.timbre.ChooseSpeakerViewModel.e(this.this$0).setValue(new p.b(v7_7));
        }
        return kotlin.l.a;
    }
}
