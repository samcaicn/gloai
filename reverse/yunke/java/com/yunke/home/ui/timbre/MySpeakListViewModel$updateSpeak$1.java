package com.yunke.home.ui.timbre;
final class MySpeakListViewModel$updateSpeak$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic String $speakId;
    int label;
    final synthetic com.yunke.home.ui.timbre.MySpeakListViewModel this$0;

    public MySpeakListViewModel$updateSpeak$1(com.yunke.home.ui.timbre.MySpeakListViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$speakId = p2;
        this.$name = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.timbre.MySpeakListViewModel$updateSpeak$1(this.this$0, this.$speakId, this.$name, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.MySpeakListViewModel$updateSpeak$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.yunke.home.ui.timbre.MySpeakListViewModel v5_8 = com.yunke.home.ui.timbre.MySpeakListViewModel.a(this.this$0);
                Object[] v1_4 = this.$speakId;
                String v3_2 = kotlin.text.StringsKt__StringsKt.T0(this.$name).toString();
                this.label = 1;
                if (v5_8.v0(v1_4, v3_2, this) != v0_0) {
                    com.yunke.home.ui.timbre.MySpeakListViewModel.c(this.this$0).setValue(new p.a(kotlin.l.a));
                    this.this$0.f();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.yunke.home.ui.timbre.MySpeakListViewModel v5_3) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v5_3, "updateSpeak error", v1_2);
            com.yunke.home.ui.timbre.MySpeakListViewModel.c(this.this$0).setValue(new p.b(v5_3));
        }
        return kotlin.l.a;
    }
}
