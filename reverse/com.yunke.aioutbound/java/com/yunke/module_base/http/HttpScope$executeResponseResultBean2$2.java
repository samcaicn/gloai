package com.yunke.module_base.http;
final class HttpScope$executeResponseResultBean2$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.lib_http.bean.ResultBean $response;
    final synthetic kotlin.jvm.functions.Function3 $success;
    private synthetic Object L$0;
    int label;

    public HttpScope$executeResponseResultBean2$2(com.yunke.lib_http.bean.ResultBean p1, kotlin.jvm.functions.Function3 p2, kotlin.coroutines.Continuation p3)
    {
        this.$response = p1;
        this.$success = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.module_base.http.HttpScope$executeResponseResultBean2$2 v0_1 = new com.yunke.module_base.http.HttpScope$executeResponseResultBean2$2(this.$response, this.$success, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.http.HttpScope$executeResponseResultBean2$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.yunke.lib_http.bean.ApiException v0_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function3 v2_2 = this.label;
        Object v3_1 = 0;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            if (this.$response.getSuccess()) {
                this.$response.setCode("10000");
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.$response.getCode(), "10000")) {
                throw new com.yunke.lib_http.bean.ApiException(this.$response.getCode().toString(), this.$response.getMsg(), 0, 0, 8, 0);
            } else {
                Object v8_10;
                Object v8_9 = this.$response;
                if (v8_9 == null) {
                    v8_10 = 0;
                } else {
                    v8_10 = v8_9.getData();
                }
                kotlin.jvm.functions.Function3 v2_3 = this.$success;
                if (v8_10 != null) {
                    Object v8_11 = this.$response;
                    if (v8_11 != null) {
                        v3_1 = v8_11.getData();
                    }
                    v3_1.getClass();
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                    this.label = 2;
                    if (v2_3.invoke(v0_1, v3_1, this) != v1_1) {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                    this.label = 1;
                    if (v2_3.invoke(v0_1, "", this) != v1_1) {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                return v1_1;
            }
        } else {
            if ((v2_2 != 1) && (v2_2 != 2)) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
