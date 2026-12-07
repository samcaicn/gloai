package com.yunke.home.ui.group.interaction;
final class ManageRemoteGroupViewModel$addGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $groupName;
    int label;
    final synthetic com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel this$0;

    public ManageRemoteGroupViewModel$addGroup$1(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupName = p2;
        this.$groupId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$addGroup$1(this.this$0, this.$groupName, this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$addGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Boolean v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_8 = com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.a(this.this$0);
                Boolean v1_2 = this.$groupName;
                String v3 = this.$groupId;
                this.label = 1;
                if (v5_8.b(v1_2, v3, this) != v0_0) {
                    com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_3) {
            com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_3));
        }
        return kotlin.l.a;
    }
}
