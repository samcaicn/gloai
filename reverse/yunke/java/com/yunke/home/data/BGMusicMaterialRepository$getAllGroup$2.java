package com.yunke.home.data;
final class BGMusicMaterialRepository$getAllGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public BGMusicMaterialRepository$getAllGroup$2(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.data.BGMusicMaterialRepository$getAllGroup$2;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$getAllGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p1)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v0_5 = new IllegalStateException;
            v0_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v0_5;
        } else {
            kotlin.e.b(p1);
            return com.yunke.home.model.db.MaterialDatabase.Companion.get(com.yunke.base.YKAppContext.Companion.getContext()).bgMusicMaterialGroupDao().getAll();
        }
    }
}
