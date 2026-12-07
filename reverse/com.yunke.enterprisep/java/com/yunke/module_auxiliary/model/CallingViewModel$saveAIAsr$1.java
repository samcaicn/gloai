package com.yunke.module_auxiliary.model;
final class CallingViewModel$saveAIAsr$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $phone;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$saveAIAsr$1(String p1, com.yunke.module_auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$phone = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$saveAIAsr$1(this.$phone, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$saveAIAsr$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.module_auxiliary.model.CallingViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                String v1_4 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getContext(...)");
                this.label = 1;
                p8 = com.yunke.module_auxiliary.util.ContactsDataSource.INSTANCE.getLastCallLog(v1_4, this);
                if (p8 != v0_0) {
                    com.yunke.module_auxiliary.http.api.ApiServiceImpl v4_1;
                    String v1_1 = com.yunke.module_auxiliary.util.AccountUtil.getUserId();
                    String v3_0 = this.$phone;
                    if (((com.yunke.module_auxiliary.http.bean.CallLogBean) p8) == null) {
                        v4_1 = 0;
                    } else {
                        v4_1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(((com.yunke.module_auxiliary.http.bean.CallLogBean) p8).getDatelong());
                    }
                    String v5_1 = new StringBuilder();
                    v5_1.append(v1_1);
                    v5_1.append(v3_0);
                    v5_1.append(v4_1);
                    String v1_3 = com.yunke.module_auxiliary.util.YKMd5.MD5(v5_1.toString());
                    String v3_4 = new com.google.gson.Gson().toJson(com.yunke.module_auxiliary.model.CallingViewModel.access$getAsrList$p(this.this$0));
                    com.yunke.module_auxiliary.http.api.ApiServiceImpl v4_6 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "access$getTAG$p(...)");
                    String v5_4 = new StringBuilder("callActionId=");
                    v5_4.append(v1_3);
                    v5_4.append("   asr=");
                    v5_4.append(v3_4);
                    com.yunke.module_auxiliary.util.LogUtil.w(v4_6, v5_4.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(((com.yunke.module_auxiliary.http.bean.CallLogBean) p8));
                    this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_3);
                    this.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_4);
                    this.label = 2;
                    if (com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.saveAIAsr(v1_3, v3_4, this) != v0_0) {
                        com.yunke.module_auxiliary.model.CallingViewModel.access$getAsrList$p(this.this$0).clear();
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 == 1) {
                    kotlin.ResultKt.throwOnFailure(p8);
                } else {
                    if (v1_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        com.yunke.module_auxiliary.model.CallingViewModel v0 = ((String) this.L$1);
                        kotlin.ResultKt.throwOnFailure(p8);
                    }
                }
            }
        } catch (kotlin.Unit v8_8) {
            v8_8.printStackTrace();
        }
        return kotlin.Unit.INSTANCE;
    }
}
