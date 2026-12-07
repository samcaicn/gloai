package com.yunke.home.ui.pasterbank.add.remote;
final class ShowPasterRemoteViewModel$getRemoteItemList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel this$0;

    public ShowPasterRemoteViewModel$getRemoteItemList$1(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        this.$pageSize = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel$getRemoteItemList$1(this.this$0, this.$groupId, this.$pageNum, this.$pageSize, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel$getRemoteItemList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        timber.log.Timber$a v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                String v8_1 = com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.a(this.this$0);
                Object[] v1_0 = this.$groupId;
                int v5 = this.$pageNum;
                int v6 = this.$pageSize;
                this.label = 1;
                p8 = v8_1.L(v1_0, v5, v6, this);
                if (p8 != v0_0) {
                    String v8_4 = ((com.yunke.home.model.response.PageData) p8).getList();
                    if ((v8_4 == null) || ((v8_4.isEmpty() ^ String v4_0) != 1)) {
                        com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v8_4));
                    }
                    String v8_7 = com.blankj.utilcode.util.i.g(v8_4);
                    Object[] v1_8 = new StringBuilder();
                    v1_8.append("paster_get2--json");
                    v1_8.append(v8_7);
                    v1_8.append(" ");
                    Object[] v1_9 = new Object[0];
                    timber.log.Timber.a.a(v1_8.toString(), v1_9);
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
        } catch (String v8_5) {
            com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_5));
            timber.log.Timber$a v0_10 = new StringBuilder();
            v0_10.append("paster_get2--jsone");
            v0_10.append(v8_5);
            v0_10.append(" ");
            timber.log.Timber$a v0_11 = new Object[0];
            timber.log.Timber.a.a(v0_10.toString(), v0_11);
        }
        return kotlin.l.a;
    }
}
