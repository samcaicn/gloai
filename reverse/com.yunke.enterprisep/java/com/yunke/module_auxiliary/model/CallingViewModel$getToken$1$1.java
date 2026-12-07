package com.yunke.module_auxiliary.model;
final class CallingViewModel$getToken$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$getToken$1$1(com.yunke.module_auxiliary.model.CallingViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$getToken$1$1(this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$getToken$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        String v2_0 = 1;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            this.label = 1;
            p5 = com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.getToken(this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        androidx.lifecycle.MutableLiveData v0_3 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "access$getTAG$p(...)");
        String v1_3 = new StringBuilder("获取语音识别token  result= ");
        v1_3.append(((com.yunke.module_auxiliary.http.bean.ResultBean) p5));
        com.yunke.module_auxiliary.util.LogUtil.w(v0_3, v1_3.toString());
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.module_auxiliary.http.bean.TokenBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getData());
        if (v0_5 == null) {
            v2_0 = 0;
        } else {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.getToken();
            if (v0_6 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v0_8;
                if (v0_6.length() <= 0) {
                    v0_8 = 0;
                } else {
                    v0_8 = 1;
                }
                if (v0_8 != 1) {
                }
            }
        }
        if (v2_0 == null) {
            androidx.lifecycle.MutableLiveData v0_10 = this.this$0.getErrorLd();
            String v1_7 = new StringBuilder("获取token失败， result= ");
            v1_7.append(((com.yunke.module_auxiliary.http.bean.ResultBean) p5));
            v0_10.postValue(v1_7.toString());
        } else {
            String v1_10;
            String v1_9 = ((com.yunke.module_auxiliary.http.bean.TokenBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getData());
            String v2_2 = 0;
            if (v1_9 == null) {
                v1_10 = 0;
            } else {
                v1_10 = v1_9.getToken();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
            com.yunke.module_auxiliary.speech.niu.NiuParams.INSTANCE.setToken(v1_10);
            androidx.lifecycle.MutableLiveData v0_13 = this.this$0.getTokenLd();
            com.yunke.module_auxiliary.http.bean.TokenBean v5_7 = ((com.yunke.module_auxiliary.http.bean.TokenBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getData());
            if (v5_7 != null) {
                v2_2 = v5_7.getToken();
            }
            v0_13.postValue(v2_2);
        }
        return kotlin.Unit.INSTANCE;
    }
}
