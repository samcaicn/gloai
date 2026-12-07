package com.yunke.home.data;
final class InteractionMaterialRepository$saveInteractionVoice$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $voiceEntities;
    int label;

    public InteractionMaterialRepository$saveInteractionVoice$2(java.util.List p1, kotlin.coroutines.c p2)
    {
        this.$voiceEntities = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$saveInteractionVoice$2(this.$voiceEntities, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$saveInteractionVoice$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            kotlin.l v1_1 = this.$voiceEntities.iterator();
            while (v1_1.hasNext()) {
                com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialVoiceDao().insert(((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v1_1.next()));
            }
            return kotlin.l.a;
        }
    }
}
