package com.yunke.home.ui.pasterbank.add.remote;
final class RemotePasterTabViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel this$0;

    public RemotePasterTabViewModel$getVideoListByGroupId$1(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, this.$pageNum, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_2 = this.label;
        int v2 = 1;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                com.android.lib.base.data.Resource$Companion v1_1;
                com.android.lib.base.data.Resource v6_10 = com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_4 = this.$groupId;
                if (v1_4 == null) {
                    v1_1 = 0;
                } else {
                    if (v1_4.length() != 0) {
                        v1_1 = this.$groupId;
                    } else {
                    }
                }
                int v3 = this.$pageNum;
                this.label = 1;
                p6 = v6_10.N(v1_1, v3, 20, this);
                if (p6 != v0_0) {
                    com.android.lib.base.data.Resource v6_3 = ((com.yunke.home.model.response.PageData) p6).getList();
                    if ((v6_3 == null) || ((v6_3.isEmpty() ^ v2) != v2)) {
                        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v6_3));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (com.android.lib.base.data.Resource v6_7) {
            com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v6_7));
        }
        return kotlin.l.a;
    }
}
