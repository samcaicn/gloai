package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$getGroupList$1$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.group.paster.RemotePasterGroupViewModel this$0;

    public RemotePasterGroupViewModel$getGroupList$1$result$1(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1$result$1(this.this$0, this.$pageNum, this.$pageSize, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1$result$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.group.paster.RemotePasterGroupViewModel v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            String v7_1 = new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1$result$1$1(this.this$0, this.$pageNum, this.$pageSize, 0);
            this.label = 1;
            IllegalStateException v6_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v7_1, this, 1, 0);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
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
