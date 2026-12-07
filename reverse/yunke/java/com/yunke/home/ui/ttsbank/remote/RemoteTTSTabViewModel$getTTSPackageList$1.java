package com.yunke.home.ui.ttsbank.remote;
final class RemoteTTSTabViewModel$getTTSPackageList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel this$0;

    public RemoteTTSTabViewModel$getTTSPackageList$1(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel p1, int p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$name = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel$getTTSPackageList$1(this.this$0, this.$pageNum, this.$pageSize, this.$name, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel$getTTSPackageList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        java.util.List v9;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            try {
                com.yunke.home.data.HomeRepository v4 = com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel.a(this.this$0);
                int v5 = this.$pageNum;
                int v6 = this.$pageSize;
                String v7 = this.$name;
                this.label = 1;
                v9 = this;
            } catch (com.android.lib.base.data.Resource$Companion v0_1) {
                v9 = this;
                com.android.lib.base.data.Resource$Companion v11_2 = v0_1;
                Object[] v1_3 = new Object[0];
                timber.log.Timber.a.t(v11_2, "Failed to get TTS package list", v1_3);
                com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel.b(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v11_2));
            }
            p11 = v4.W(v5, v6, v7, 1, this);
            if (p11 != v0_0) {
                com.android.lib.base.data.Resource$Companion v0_4 = new StringBuilder();
                v0_4.append("getTTSPackageList result: ");
                v0_4.append(((com.yunke.home.model.response.PageData) p11));
                Object[] v1_2 = new Object[0];
                timber.log.Timber.a.a(v0_4.toString(), v1_2);
                kotlin.l v10_3 = ((com.yunke.home.model.response.PageData) p11).getList();
                if (v10_3 == null) {
                    v10_3 = kotlin.collections.o.j();
                }
                com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel.b(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v10_3));
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                try {
                    kotlin.e.b(p11);
                    v9 = this;
                } catch (com.android.lib.base.data.Resource$Companion v0_2) {
                    v11_2 = v0_2;
                    v9 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
