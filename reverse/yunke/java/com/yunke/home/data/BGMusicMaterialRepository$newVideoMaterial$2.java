package com.yunke.home.data;
final class BGMusicMaterialRepository$newVideoMaterial$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.BGMusicMaterialEntity $videoMaterialEntity;
    int label;

    public BGMusicMaterialRepository$newVideoMaterial$2(com.yunke.home.model.db.table.BGMusicMaterialEntity p1, kotlin.coroutines.c p2)
    {
        this.$videoMaterialEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$newVideoMaterial$2(this.$videoMaterialEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$newVideoMaterial$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            return d4.a.d(com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialDao().addVoiceMaterial(this.$videoMaterialEntity));
        }
    }
}
