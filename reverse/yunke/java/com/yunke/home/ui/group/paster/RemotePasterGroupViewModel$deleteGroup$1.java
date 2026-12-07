package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$deleteGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $position;
    int label;
    final synthetic com.yunke.home.ui.group.paster.RemotePasterGroupViewModel this$0;

    public RemotePasterGroupViewModel$deleteGroup$1(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p1, int p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$position = p2;
        this.$groupId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$deleteGroup$1(this.this$0, this.$position, this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$deleteGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Integer v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                com.android.lib.base.data.Resource v7_7 = kotlinx.coroutines.x0.b();
                Integer v1_0 = new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$deleteGroup$1$1(this.this$0, this.$groupId, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v7_7, v1_0, this) != v0_0) {
                    com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.c(this.$position)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (com.android.lib.base.data.Resource v7_3) {
            com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v7_3));
        }
        return kotlin.l.a;
    }
}
