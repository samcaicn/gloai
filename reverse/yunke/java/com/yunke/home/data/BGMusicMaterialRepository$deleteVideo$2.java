package com.yunke.home.data;
final class BGMusicMaterialRepository$deleteVideo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    final synthetic long $id;
    int label;

    public BGMusicMaterialRepository$deleteVideo$2(String p1, long p2, kotlin.coroutines.c p4)
    {
        this.$filePath = p1;
        this.$id = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$deleteVideo$2(this.$filePath, this.$id, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$deleteVideo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v3_1 = new IllegalStateException;
            v3_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_1;
        } else {
            kotlin.e.b(p4);
            if (com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialDao().hasFile(this.$filePath, this.$id) == null) {
                try {
                    timber.log.Timber$a v0_3 = new java.io.File(this.$filePath);
                } catch (kotlin.l v4_6) {
                    timber.log.Timber.a.s(v4_6);
                }
                if (v0_3.exists()) {
                    v0_3.delete();
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialDao().deleteVoiceMaterial(this.$id);
            return kotlin.l.a;
        }
    }
}
