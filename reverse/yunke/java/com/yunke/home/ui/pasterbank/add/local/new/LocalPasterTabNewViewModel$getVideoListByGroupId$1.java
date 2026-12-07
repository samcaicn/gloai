package com.yunke.home.ui.pasterbank.add.local.new;
final class LocalPasterTabNewViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel this$0;

    public LocalPasterTabNewViewModel$getVideoListByGroupId$1(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                com.android.lib.base.data.Resource v6_7 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel.a(this.this$0);
                long v3 = this.$groupId;
                this.label = 1;
                p6 = v6_7.g(v3, this);
                if (p6 != v0_0) {
                    com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p6)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (com.android.lib.base.data.Resource v6_2) {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v6_2));
        }
        return kotlin.l.a;
    }
}
