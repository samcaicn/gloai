package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$deleteVoice$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Long $groupId;
    final synthetic int $pasterCount;
    final synthetic int $sceneCount;
    final synthetic long $videoId;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$deleteVoice$1(Long p1, com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p2, long p3, int p5, int p6, kotlin.coroutines.c p7)
    {
        this.$groupId = p1;
        this.this$0 = p2;
        this.$videoId = p3;
        this.$sceneCount = p5;
        this.$pasterCount = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$deleteVoice$1(this.$groupId, this.this$0, this.$videoId, this.$sceneCount, this.$pasterCount, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$deleteVoice$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_1 = new IllegalStateException;
            v5_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_1;
        } else {
            kotlin.e.b(p6);
            com.yunke.home.model.db.dao.PasterMaterialDao v6_8 = this.$groupId;
            if (v6_8 != null) {
                com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialGroupDao().updateGroup(v6_8.longValue(), this.$sceneCount, this.$pasterCount);
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialDao().deleteVoiceMaterial(this.$videoId);
            return kotlin.l.a;
        }
    }
}
