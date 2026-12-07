package com.yunke.home.ui.ttsbank.choose;
final class TTSPackageChooseViewModel$getTTSDetailList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $ttsInfos;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel this$0;

    public TTSPackageChooseViewModel$getTTSDetailList$1(java.util.List p1, com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel p2, kotlin.coroutines.c p3)
    {
        this.$ttsInfos = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSDetailList$1(this.$ttsInfos, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSDetailList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        kotlin.l v0_6;
        java.util.Iterator v9;
        java.util.ArrayList v8;
        Object v6 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v0_9 = this.label;
        try {
            if (v0_9 == null) {
                kotlin.e.b(p18);
                v9 = new java.util.ArrayList();
                v8 = this.$ttsInfos.iterator();
                if (!v8.hasNext()) {
                    com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(this.$ttsInfos, v9)));
                } else {
                    kotlin.l v0_15 = ((com.yunke.home.model.response.TTSInfo) v8.next());
                    long v1_10 = com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.a(this.this$0);
                    long v3_0 = v0_15.getUuid();
                    this.L$0 = v9;
                    this.L$1 = v8;
                    this.label = 1;
                    v0_6 = v1_10.V(0, 0, v3_0, 0, this);
                    if (v0_6 == v6) {
                        return v6;
                    } else {
                        kotlin.l v0_8 = ((com.yunke.home.model.response.PageData) v0_6).getList();
                        if (v0_8 == null) {
                        } else {
                            kotlin.l v0_10 = v0_8.iterator();
                            while (v0_10.hasNext()) {
                                long v1_13 = ((com.yunke.home.model.response.TTSLibrary) v0_10.next());
                                int v2_4 = v1_13.getTargetUrl();
                                if (v2_4 != 0) {
                                    if (v2_4.length() != 0) {
                                        v9.add(new com.yunke.home.model.response.AudioLibrary(v1_13.getUuid(), v1_13.getUuid(), v1_13.getTargetUrl(), (v1_13.getDuration() * ((long) 1000)), String.valueOf(System.currentTimeMillis())));
                                    } else {
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                if (v0_9 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.l v0_5 = ((java.util.Iterator) this.L$1);
                    long v1_5 = ((java.util.List) this.L$0);
                    kotlin.e.b(p18);
                    v8 = v0_5;
                    v9 = v1_5;
                    v0_6 = p18;
                }
            }
        } catch (kotlin.l v0_19) {
            int v2_7 = new Object[0];
            timber.log.Timber.a.t(v0_19, "Failed to get TTS detail list", v2_7);
            com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_19));
        }
        return kotlin.l.a;
    }
}
