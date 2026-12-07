package com.yunke.home.data;
final class BGMusicMaterialRepository$getAudioByGroupId$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;

    public BGMusicMaterialRepository$getAudioByGroupId$2(long p1, kotlin.coroutines.c p3)
    {
        this.$groupId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$getAudioByGroupId$2(this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$getAudioByGroupId$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.List v4_4 = new IllegalStateException;
            v4_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_4;
        } else {
            kotlin.e.b(p5);
            if (this.$groupId != -1) {
                return com.yunke.home.model.db.MaterialDatabase.Companion.get(com.yunke.base.YKAppContext.Companion.getContext()).bgMusicMaterialDao().getVoiceMaterialByGroupId(this.$groupId);
            } else {
                return com.yunke.home.model.db.MaterialDatabase.Companion.get(com.yunke.base.YKAppContext.Companion.getContext()).bgMusicMaterialDao().getMaterialList();
            }
        }
    }
}
