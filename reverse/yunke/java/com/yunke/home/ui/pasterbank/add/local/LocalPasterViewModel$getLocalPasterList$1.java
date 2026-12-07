package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$getLocalPasterList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$getLocalPasterList$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1(this.this$0, this.$groupId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1$list$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            com.android.lib.base.data.Resource v8_4 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1$list$1 v1_0 = new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1$list$1(this.this$0, this.$groupId, 0);
            this.label = 1;
            p8 = kotlinx.coroutines.g.e(v8_4, v1_0, this);
            if (p8 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                kotlin.e.b(p8);
            }
        }
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p8)));
        return kotlin.l.a;
    }
}
