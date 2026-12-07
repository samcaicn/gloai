package com.yunke.module_base.http;
final class HttpScope$executeResponse$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.lib_http.bean.ResultBean $response;
    final synthetic kotlin.jvm.functions.Function3 $success;
    private synthetic Object L$0;
    int label;

    public HttpScope$executeResponse$2(com.yunke.lib_http.bean.ResultBean p1, kotlin.jvm.functions.Function3 p2, kotlin.coroutines.Continuation p3)
    {
        this.$response = p1;
        this.$success = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.module_base.http.HttpScope$executeResponse$2 v0_1 = new com.yunke.module_base.http.HttpScope$executeResponse$2(this.$response, this.$success, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.http.HttpScope$executeResponse$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.lib_http.bean.ApiException v0_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        String v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function3 v2_5 = this.label;
        Object v3_1 = 0;
        if (v2_5 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            if (this.$response.getSuccess()) {
                this.$response.setCode(com.yunke.lib_http.enums.Status.SUCCESS.getType());
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.$response.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType())) {
                throw new com.yunke.lib_http.bean.ApiException(this.$response.getCode(), this.$response.getMessage(), 0, 0, 8, 0);
            } else {
                Object v8_9;
                Object v8_8 = this.$response;
                if (v8_8 == null) {
                    v8_9 = 0;
                } else {
                    v8_9 = v8_8.getData();
                }
                kotlin.jvm.functions.Function3 v2_6 = this.$success;
                if (v8_9 != null) {
                    Object v8_10 = this.$response;
                    if (v8_10 != null) {
                        v3_1 = v8_10.getData();
                    }
                    v3_1.getClass();
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                    this.label = 2;
                    if (v2_6.invoke(v0_1, v3_1, this) != v1_0) {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                    this.label = 1;
                    if (v2_6.invoke(v0_1, "", this) != v1_0) {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                return v1_0;
            }
        } else {
            if ((v2_5 != 1) && (v2_5 != 2)) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
