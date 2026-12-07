package com.yunke.home.ui.ttsbank.choose;
final class TTSPackageChooseViewModel$getTTSPackageList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic java.util.List $selectInfoList;
    int label;
    final synthetic com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel this$0;

    public TTSPackageChooseViewModel$getTTSPackageList$1(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel p1, int p2, int p3, String p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$name = p4;
        this.$selectInfoList = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSPackageList$1(this.this$0, this.$pageNum, this.$pageSize, this.$name, this.$selectInfoList, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSPackageList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        java.util.List v9;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.TTSInfo v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            try {
                java.util.Iterator v4_2 = com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.a(this.this$0);
                boolean v5_0 = this.$pageNum;
                String v6_0 = this.$pageSize;
                String v7 = this.$name;
                this.label = 1;
                v9 = this;
            } catch (com.android.lib.base.data.Resource$Companion v0_1) {
                v9 = this;
                androidx.lifecycle.MutableLiveData v11_2 = v0_1;
                com.yunke.home.model.response.TTSInfo v1_6 = new Object[0];
                timber.log.Timber.a.t(v11_2, "Failed to get TTS package list", v1_6);
                com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.c(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v11_2));
            }
            p11 = v4_2.W(v5_0, v6_0, v7, 0, this);
            if (p11 != v0_0) {
                com.android.lib.base.data.Resource$Companion v0_4 = new StringBuilder();
                v0_4.append("getTTSPackageList result: ");
                v0_4.append(((com.yunke.home.model.response.PageData) p11));
                com.yunke.home.model.response.TTSInfo v1_2 = new Object[0];
                timber.log.Timber.a.a(v0_4.toString(), v1_2);
                com.android.lib.base.data.Resource v10_3 = ((com.yunke.home.model.response.PageData) p11).getList();
                if (v10_3 == null) {
                    v10_3 = kotlin.collections.o.j();
                }
                androidx.lifecycle.MutableLiveData v11_4 = v9.$selectInfoList;
                com.android.lib.base.data.Resource$Companion v0_6 = v10_3.iterator();
                while (v0_6.hasNext()) {
                    com.yunke.home.model.response.TTSInfo v1_5 = ((com.yunke.home.model.response.TTSInfo) v0_6.next());
                    if ((v11_4 == null) || (!v11_4.isEmpty())) {
                        java.util.Iterator v4_1 = v11_4.iterator();
                        while (v4_1.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.response.TTSInfo) v4_1.next()).getUuid(), v1_5.getUuid())) {
                                v1_5.setSelected(1);
                            }
                            return kotlin.l.a;
                        }
                    } else {
                    }
                    v1_5.setSelected(0);
                }
                com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.c(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v10_3));
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                com.android.lib.base.data.Resource v10_1 = new IllegalStateException;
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
