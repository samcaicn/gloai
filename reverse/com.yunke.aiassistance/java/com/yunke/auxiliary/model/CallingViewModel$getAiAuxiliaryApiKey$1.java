package com.yunke.auxiliary.model;
final class CallingViewModel$getAiAuxiliaryApiKey$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.auxiliary.model.CallingViewModel this$0;

    CallingViewModel$getAiAuxiliaryApiKey$1(com.yunke.auxiliary.model.CallingViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return ((kotlin.coroutines.Continuation) new com.yunke.auxiliary.model.CallingViewModel$getAiAuxiliaryApiKey$1(this.this$0, p3));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.auxiliary.model.CallingViewModel$getAiAuxiliaryApiKey$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v5_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v6_5 = this.label;
        try {
            if (v6_5 == null) {
                kotlin.ResultKt.throwOnFailure(p14);
                this.label = 1;
                p14 = com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE.getApiKey(((kotlin.coroutines.Continuation) this));
                if (p14 != v5_4) {
                    String v5_2 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "access$getTAG$p(...)");
                    com.yunke.auxiliary.util.LogUtil.w(v5_2, new StringBuilder("获取API Key响应: code=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getCode()).append(", message=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getMessage()).append(", data=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getData()).toString());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.auxiliary.http.bean.ResultBean) p14).getCode(), "200")) {
                        int v4_12;
                        int v4_11 = ((com.yunke.auxiliary.http.bean.ApiKeyBean) ((com.yunke.auxiliary.http.bean.ResultBean) p14).getData());
                        String v5_5 = 0;
                        if (v4_11 == 0) {
                            v4_12 = 0;
                        } else {
                            v4_12 = v4_11.getKey();
                        }
                        int v4_13 = ((CharSequence) v4_12);
                        if (v4_13 != 0) {
                            if (v4_13.length() != 0) {
                                Boolean v0_13 = ((com.yunke.auxiliary.http.bean.ResultBean) p14).getData();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_13);
                                Boolean v0_3 = ((com.yunke.auxiliary.http.bean.ApiKeyBean) v0_13).getKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                                com.yunke.auxiliary.model.CallingViewModel.access$setMApiKey$p(this.this$0, v0_3);
                                androidx.lifecycle.MutableLiveData v14_18 = ((com.yunke.auxiliary.http.bean.ApiKeyBean) ((com.yunke.auxiliary.http.bean.ResultBean) p14).getData());
                                if (v14_18 != null) {
                                    v5_5 = v14_18.getExpires_at();
                                }
                                androidx.lifecycle.MutableLiveData v14_20 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_20, "access$getTAG$p(...)");
                                if (v0_3.length() > 20) {
                                    Boolean v0_15 = v0_3.substring(0, 20);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "substring(...)");
                                    v0_3 = new StringBuilder().append(v0_15).append("...").toString();
                                }
                                com.yunke.auxiliary.util.LogUtil.w(v14_20, new StringBuilder("获取到API Key: ").append(v0_3).append(", expires_at=").append(v5_5).toString());
                                this.this$0.getTokenLd().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                            } else {
                            }
                        }
                    }
                    String v2_2 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "access$getTAG$p(...)");
                    com.yunke.auxiliary.util.LogUtil.w(v2_2, new StringBuilder("获取API Key失败: code=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getCode()).append(", message=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getMessage()).append(", data=").append(((com.yunke.auxiliary.http.bean.ResultBean) p14).getData()).toString());
                    com.yunke.auxiliary.model.CallingViewModel.access$setMApiKey$p(this.this$0, "");
                } else {
                    return v5_4;
                }
            } else {
                if (v6_5 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v14_3) {
            Boolean v0_10 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "access$getTAG$p(...)");
            com.yunke.auxiliary.util.LogUtil.w(v0_10, new StringBuilder("获取API Key失败: ").append(v14_3.getMessage()).toString());
            com.yunke.auxiliary.model.CallingViewModel.access$setMApiKey$p(this.this$0, "");
        }
        return kotlin.Unit.INSTANCE;
    }
}
