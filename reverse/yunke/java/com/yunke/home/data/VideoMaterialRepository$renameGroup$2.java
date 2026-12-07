package com.yunke.home.data;
final class VideoMaterialRepository$renameGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic String $name;
    int label;

    public VideoMaterialRepository$renameGroup$2(String p1, int p2, kotlin.coroutines.c p3)
    {
        this.$name = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.VideoMaterialRepository$renameGroup$2(this.$name, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.VideoMaterialRepository$renameGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().videoMaterialGroupDao().updateVideoMaterialGroupName(this.$name, this.$groupId);
            return kotlin.l.a;
        }
    }
}
