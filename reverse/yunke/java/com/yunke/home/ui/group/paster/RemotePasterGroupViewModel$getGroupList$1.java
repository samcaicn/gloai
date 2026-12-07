package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$getGroupList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.group.paster.RemotePasterGroupViewModel this$0;

    public RemotePasterGroupViewModel$getGroupList$1(com.yunke.home.ui.group.paster.RemotePasterGroupViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1(this.this$0, this.$pageNum, this.$pageSize, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_8 = kotlinx.coroutines.x0.b();
                com.android.lib.base.data.Resource$Companion v1_0 = new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$getGroupList$1$result$1(this.this$0, this.$pageNum, this.$pageSize, 0);
                this.label = 1;
                p8 = kotlinx.coroutines.g.e(v8_8, v1_0, this);
                if (p8 != v0_0) {
                    com.android.lib.base.data.Resource v8_4;
                    com.android.lib.base.data.Resource$Companion v0_2 = com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.d(this.this$0);
                    com.android.lib.base.data.Resource$Companion v1_2 = ((com.yunke.home.model.response.PageData) p8).getList();
                    if (v1_2 == null) {
                        v8_4 = com.android.lib.base.data.Resource.Companion.noData();
                    } else {
                        if (!v1_2.isEmpty()) {
                            v8_4 = com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.PageData) p8).getList());
                        } else {
                        }
                    }
                    v0_2.setValue(v8_4);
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
        } catch (com.android.lib.base.data.Resource v8_6) {
            timber.log.Timber.a.s(v8_6);
            com.yunke.home.ui.group.paster.RemotePasterGroupViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_6));
        }
        return kotlin.l.a;
    }
}
