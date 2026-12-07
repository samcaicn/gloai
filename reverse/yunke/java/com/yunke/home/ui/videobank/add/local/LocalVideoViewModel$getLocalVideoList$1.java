package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$getLocalVideoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$getLocalVideoList$1(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$getLocalVideoList$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$getLocalVideoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$getLocalVideoList$1$list$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            java.util.List v7_4 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$getLocalVideoList$1$list$1 v1_0 = new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$getLocalVideoList$1$list$1(this.this$0, this.$groupId, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_4, v1_0, this);
            if (p7 == v0_0) {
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
        if (!((java.util.List) p7).isEmpty()) {
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.f(this.this$0).setValue(((java.util.List) p7));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.f(this.this$0).setValue(kotlin.collections.o.j());
            return kotlin.l.a;
        }
    }
}
