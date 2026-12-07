package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$addGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $groupName;
    int label;
    final synthetic com.yunke.home.ui.group.paster.RemotePasterGroupViewModel this$0;

    public RemotePasterGroupViewModel$addGroup$1(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$groupName = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1(this.this$0, this.$groupId, this.$groupName, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Boolean v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_7 = kotlinx.coroutines.x0.b();
                Boolean v1_0 = new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1$1(this.this$0, this.$groupId, this.$groupName, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v8_7, v1_0, this) != v0_0) {
                    com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                } else {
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
        } catch (com.android.lib.base.data.Resource v8_3) {
            com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_3));
        }
        return kotlin.l.a;
    }
}
