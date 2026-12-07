package com.yunke.home.data;
final class VideoMaterialRepository$deleteVideo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    final synthetic int $id;
    int label;

    public VideoMaterialRepository$deleteVideo$2(String p1, int p2, kotlin.coroutines.c p3)
    {
        this.$filePath = p1;
        this.$id = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.VideoMaterialRepository$deleteVideo$2(this.$filePath, this.$id, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.VideoMaterialRepository$deleteVideo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_1 = new IllegalStateException;
            v2_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_1;
        } else {
            kotlin.e.b(p3);
            if (com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().videoMaterialDao().hasFile(this.$filePath, this.$id) == null) {
                try {
                    timber.log.Timber$a v0_3 = new java.io.File(this.$filePath);
                } catch (kotlin.l v3_6) {
                    timber.log.Timber.a.s(v3_6);
                }
                if (v0_3.exists()) {
                    v0_3.delete();
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().videoMaterialDao().deleteVideoMaterial(this.$id);
            return kotlin.l.a;
        }
    }
}
