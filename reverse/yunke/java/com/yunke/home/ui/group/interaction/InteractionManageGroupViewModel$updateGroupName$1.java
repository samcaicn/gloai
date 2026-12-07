package com.yunke.home.ui.group.interaction;
final class InteractionManageGroupViewModel$updateGroupName$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $newName;
    int label;
    final synthetic com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel this$0;

    public InteractionManageGroupViewModel$updateGroupName$1(com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$newName = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel$updateGroupName$1(this.this$0, this.$groupId, this.$newName, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel$updateGroupName$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel.l(this.this$0);
            int v1_0 = Integer.parseInt(this.$groupId);
            String v3 = this.$newName;
            this.label = 1;
            if (v5_3.m(v1_0, v3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
