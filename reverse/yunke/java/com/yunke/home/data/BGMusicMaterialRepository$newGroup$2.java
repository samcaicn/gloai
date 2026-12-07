package com.yunke.home.data;
final class BGMusicMaterialRepository$newGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupName;
    int label;

    public BGMusicMaterialRepository$newGroup$2(String p1, kotlin.coroutines.c p2)
    {
        this.$groupName = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$newGroup$2(this.$groupName, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$newGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v11_3 = new IllegalStateException;
            v11_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v11_3;
        } else {
            kotlin.e.b(p12);
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialGroupDao().upsertVoiceMaterialGroup(new com.yunke.home.model.db.table.BGMusicMaterialGroupEntity(0, this.$groupName, 0, 0, 0, 0, 61, 0));
            return d4.a.a(1);
        }
    }
}
