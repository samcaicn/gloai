package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$addGroup$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $groupId;
    final synthetic String $groupName;
    int label;
    final synthetic com.yunke.home.ui.group.paster.RemotePasterGroupViewModel this$0;

    public RemotePasterGroupViewModel$addGroup$1$1$1(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$groupName = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1$1$1(this.this$0, this.$groupId, this.$groupName, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$addGroup$1$1$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.AddGroupRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_3 = com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.a(this.this$0);
            com.yunke.home.model.request.AddGroupRequest v1_0 = new com.yunke.home.model.request.AddGroupRequest(this.$groupId, "4", this.$groupName);
            this.label = 1;
            IllegalStateException v6_1 = v7_3.k(v1_0, this);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
