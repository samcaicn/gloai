package com.yunke.home.data;
final class PasterMaterialRepository$deleteVideo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    final synthetic long $id;
    int label;

    public PasterMaterialRepository$deleteVideo$2(long p1, String p3, kotlin.coroutines.c p4)
    {
        this.$id = p1;
        this.$filePath = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.PasterMaterialRepository$deleteVideo$2(this.$id, this.$filePath, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterMaterialRepository$deleteVideo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            try {
                long v0_1 = new java.io.File(this.$filePath);
            } catch (com.yunke.home.model.db.dao.PasterMaterialDao v3_2) {
                timber.log.Timber.a.s(v3_2);
                com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterMaterialDao().deleteVoiceMaterial(this.$id);
                return kotlin.l.a;
            }
            if (!v0_1.exists()) {
                com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterMaterialDao().deleteVoiceMaterial(this.$id);
                return kotlin.l.a;
            } else {
                v0_1.delete();
                com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterMaterialDao().deleteVoiceMaterial(this.$id);
                return kotlin.l.a;
            }
        }
    }
}
