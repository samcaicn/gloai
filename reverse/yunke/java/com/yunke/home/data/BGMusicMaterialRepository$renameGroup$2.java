package com.yunke.home.data;
final class BGMusicMaterialRepository$renameGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    final synthetic String $name;
    int label;

    public BGMusicMaterialRepository$renameGroup$2(String p1, long p2, kotlin.coroutines.c p4)
    {
        this.$name = p1;
        this.$groupId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$renameGroup$2(this.$name, this.$groupId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$renameGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialGroupDao().updateVoiceMaterialGroupName(this.$name, this.$groupId);
            return kotlin.l.a;
        }
    }
}
