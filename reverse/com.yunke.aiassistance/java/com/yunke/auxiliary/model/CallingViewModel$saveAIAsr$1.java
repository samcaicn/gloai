package com.yunke.auxiliary.model;
final class CallingViewModel$saveAIAsr$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.auxiliary.model.CallingViewModel this$0;

    CallingViewModel$saveAIAsr$1(String p1, com.yunke.auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$phone = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return ((kotlin.coroutines.Continuation) new com.yunke.auxiliary.model.CallingViewModel$saveAIAsr$1(this.$phone, this.this$0, p4));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.auxiliary.model.CallingViewModel$saveAIAsr$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.auxiliary.model.CallingViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p7);
                String v1_6 = com.yunke.auxiliary.AuxiliaryUtil.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getContext(...)");
                this.label = 1;
                p7 = com.yunke.auxiliary.util.ContactsDataSource.INSTANCE.getLastCallLog(v1_6, ((kotlin.coroutines.Continuation) this));
                if (p7 != v0_0) {
                    Object v7_2;
                    String v1_1 = com.yunke.auxiliary.util.AccountUtil.getUserId();
                    com.yunke.auxiliary.http.api.ApiServiceImpl v3_0 = this.$phone;
                    if (((com.yunke.auxiliary.http.bean.CallLogBean) p7) == null) {
                        v7_2 = 0;
                    } else {
                        v7_2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(((com.yunke.auxiliary.http.bean.CallLogBean) p7).getDatelong());
                    }
                    Object v7_5 = com.yunke.auxiliary.util.YKMd5.MD5(new StringBuilder().append(v1_1).append(v3_0).append(v7_2).toString());
                    String v1_5 = com.yunke.auxiliary.model.CallingViewModel.access$getGson$cp().toJson(com.yunke.auxiliary.model.CallingViewModel.access$getAsrList$p(this.this$0));
                    com.yunke.auxiliary.http.api.ApiServiceImpl v3_5 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "access$getTAG$p(...)");
                    com.yunke.auxiliary.util.LogUtil.w(v3_5, new StringBuilder("callActionId=").append(v7_5).append("   asr=").append(v1_5).toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_5);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                    this.label = 2;
                    if (com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE.saveAIAsr(v7_5, v1_5, ((kotlin.coroutines.Continuation) this)) != v0_0) {
                        com.yunke.auxiliary.model.CallingViewModel.access$getAsrList$p(this.this$0).clear();
                    } else {
                        return v0_0;
                    }
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p7);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(p7);
                    }
                }
            }
        } catch (Object v7_9) {
            v7_9.printStackTrace();
        }
        return kotlin.Unit.INSTANCE;
    }
}
