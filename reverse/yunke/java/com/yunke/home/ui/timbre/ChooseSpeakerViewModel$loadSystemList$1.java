package com.yunke.home.ui.timbre;
final class ChooseSpeakerViewModel$loadSystemList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.PublicVoiceListRequest $request;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.timbre.ChooseSpeakerViewModel this$0;

    public ChooseSpeakerViewModel$loadSystemList$1(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p1, com.yunke.api.home.model.PublicVoiceListRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadSystemList$1(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadSystemList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        p.b v0_1;
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p5);
                Object v5_4 = com.yunke.home.ui.timbre.ChooseSpeakerViewModel.f(this.this$0);
                Object[] v1_0 = com.yunke.home.ui.timbre.ChooseSpeakerViewModel.a(this.this$0);
                com.yunke.api.home.model.PublicVoiceListRequest v3 = this.$request;
                this.L$0 = v5_4;
                this.label = 1;
                Object[] v1_1 = v1_0.U(v3, this);
                if (v1_1 != v0_0) {
                    v0_1 = v5_4;
                    p5 = v1_1;
                    v0_1.setValue(new p.a(p5));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    v0_1 = ((androidx.lifecycle.MutableLiveData) this.L$0);
                    kotlin.e.b(p5);
                }
            }
        } catch (Object v5_2) {
            Object[] v1_4 = new Object[0];
            timber.log.Timber.a.t(v5_2, "getSystemSpeakList error", v1_4);
            com.yunke.home.ui.timbre.ChooseSpeakerViewModel.f(this.this$0).setValue(new p.b(v5_2));
        }
        return kotlin.l.a;
    }
}
