package com.yunke.home.data;
final class HomeRepository$getSystemSpeakList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.PublicVoiceListRequest $request;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getSystemSpeakList$2(com.yunke.home.data.HomeRepository p1, com.yunke.api.home.model.PublicVoiceListRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.HomeRepository$getSystemSpeakList$2(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getSystemSpeakList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        java.util.ArrayList v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.model.SpeakInfo v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            java.util.Iterator v6_1 = new com.yunke.home.data.HomeRepository$getSystemSpeakList$2$list$1(this.this$0, this.$request, 0);
            this.label = 1;
            p6 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v6_1, this, 1, 0);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                com.yunke.home.data.HomeRepository v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        java.util.Iterator v6_3 = ((java.util.List) p6);
        if (((java.util.List) p6) == null) {
            v6_3 = kotlin.collections.o.j();
        }
        com.yunke.home.data.HomeRepository v5_2 = this.this$0;
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.p.t(v6_3, 10));
        java.util.Iterator v6_4 = v6_3.iterator();
        while (v6_4.hasNext()) {
            v0_2.add(com.yunke.home.data.HomeRepository.j(v5_2, ((com.yunke.api.home.model.PublicVoiceItem) v6_4.next())));
        }
        return v0_2;
    }
}
