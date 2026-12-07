package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailViewModel$getTTSDetailList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $packageId;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel this$0;

    public TTSDetailViewModel$getTTSDetailList$1(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p1, int p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$packageId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getTTSDetailList$1(this.this$0, this.$pageNum, this.$pageSize, this.$packageId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getTTSDetailList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        java.util.List v10;
        java.util.Iterator v1_4;
        java.util.List v5_1;
        com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel v4_2;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p12);
            try {
                java.util.List v5_0 = com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.c(this.this$0);
                long v6_0 = d4.a.c(this.$pageNum);
                Integer v7 = d4.a.c(this.$pageSize);
                long v8_0 = this.$packageId;
                this.label = 1;
                v10 = this;
            } catch (Exception v0_2) {
                v10 = this;
                com.android.lib.base.data.Resource v12_7 = v0_2;
                java.util.Iterator v1_6 = new Object[0];
                timber.log.Timber.a.t(v12_7, "Failed to get TTS detail list", v1_6);
                com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.e(v10.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v12_7));
            }
            p12 = v5_0.V(v6_0, v7, v8_0, 1, this);
            if (p12 != v0_0) {
                java.util.Iterator v1_2 = new StringBuilder();
                v1_2.append("getTTSDetailList result: ");
                v1_2.append(((com.yunke.home.model.response.PageData) p12));
                com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel v4_1 = new Object[0];
                timber.log.Timber.a.a(v1_2.toString(), v4_1);
                androidx.lifecycle.MutableLiveData v11_4 = ((com.yunke.home.model.response.PageData) p12).getList();
                if (v11_4 == null) {
                    v11_4 = kotlin.collections.o.j();
                }
                com.android.lib.base.data.Resource v12_5 = v10.this$0;
                v1_4 = v11_4.iterator();
                v5_1 = v11_4;
                v4_2 = v12_5;
                while (v1_4.hasNext()) {
                    androidx.lifecycle.MutableLiveData v11_10 = ((com.yunke.home.model.response.TTSLibrary) v1_4.next());
                    v11_10.setDuration((v11_10.getDuration() * ((long) 1000)));
                    v10.L$0 = v5_1;
                    v10.L$1 = v4_2;
                    v10.L$2 = v1_4;
                    v10.label = 2;
                    if (com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.a(v4_2, v11_10, v10) == v0_0) {
                        return v0_0;
                    }
                }
                com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.e(v10.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v5_1));
            } else {
                return v0_0;
            }
        } else {
            try {
                if (v1_0 == 1) {
                    kotlin.e.b(p12);
                    v10 = this;
                } else {
                    if (v1_0 != 2) {
                        androidx.lifecycle.MutableLiveData v11_5 = new IllegalStateException;
                        v11_5("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_5;
                    } else {
                        v1_4 = ((java.util.Iterator) this.L$2);
                        v4_2 = ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel) this.L$1);
                        v5_1 = ((java.util.List) this.L$0);
                        kotlin.e.b(p12);
                        v10 = this;
                    }
                }
            } catch (Exception v0_3) {
                v12_7 = v0_3;
                v10 = this;
            }
        }
        return kotlin.l.a;
    }
}
