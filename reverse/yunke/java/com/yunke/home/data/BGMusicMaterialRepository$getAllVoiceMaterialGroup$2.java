package com.yunke.home.data;
final class BGMusicMaterialRepository$getAllVoiceMaterialGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $offset;
    final synthetic int $pageSize;
    int label;

    public BGMusicMaterialRepository$getAllVoiceMaterialGroup$2(int p1, int p2, kotlin.coroutines.c p3)
    {
        this.$pageSize = p1;
        this.$offset = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$getAllVoiceMaterialGroup$2(this.$pageSize, this.$offset, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$getAllVoiceMaterialGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            return com.yunke.home.model.db.MaterialDatabase.Companion.get(com.yunke.base.YKAppContext.Companion.getContext()).bgMusicMaterialGroupDao().getVoiceMaterialGroups(this.$pageSize, this.$offset);
        }
    }
}
