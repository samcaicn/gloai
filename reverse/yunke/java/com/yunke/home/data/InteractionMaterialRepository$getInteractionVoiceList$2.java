package com.yunke.home.data;
final class InteractionMaterialRepository$getInteractionVoiceList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $mid;
    int label;

    public InteractionMaterialRepository$getInteractionVoiceList$2(long p1, kotlin.coroutines.c p3)
    {
        this.$mid = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$getInteractionVoiceList$2(this.$mid, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$getInteractionVoiceList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialVoiceDao().getListByMId(this.$mid);
        }
    }
}
