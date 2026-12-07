package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$getLocalPasterList$1$list$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$getLocalPasterList$1$list$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1$list$1(this.this$0, this.$groupId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1$list$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_2 = new IllegalStateException;
            v2_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_2;
        } else {
            kotlin.e.b(p3);
            return com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialDao().getVoiceMaterialByGroupId(this.$groupId);
        }
    }
}
