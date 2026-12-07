package com.yunke.helper.ui.newMain.repository;
final class FunctionSettingRepository$refreshFunctionSetting$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository c;

    FunctionSettingRepository$refreshFunctionSetting$2(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionSetting$2 v0_1 = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionSetting$2(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionSetting$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_3 = this.a;
        if (v1_3 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            try {
                com.yunke.helper.utils.FunctionConfigHelper v6_4 = kotlin.Result.constructor-impl(com.yunke.common.net.d.witchNewWxz().a0(new com.yunke.common.net.request.TypeIntBody().setType(1)).execute());
            } catch (com.yunke.helper.utils.FunctionConfigHelper v6_5) {
                v6_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_5));
            }
            java.util.List v3 = 0;
            if (kotlin.Result.isFailure-impl(v6_4)) {
                v6_4 = 0;
            }
            com.yunke.helper.utils.FunctionConfigHelper v6_7 = ((retrofit2.Response) v6_4);
            if (v6_7 != null) {
                if (v6_7.code() != 404) {
                    if (v6_7.isSuccessful()) {
                        com.yunke.helper.utils.FunctionConfigHelper v6_9 = ((com.yunke.entity.YunkeDataListEntity) v6_7.body());
                        if (v6_9 != null) {
                            v3 = v6_9.getData();
                        }
                        if ((v3 != null) && (!v3.isEmpty())) {
                            com.yunke.helper.utils.FunctionConfigHelper.a.o(v3);
                        } else {
                            com.yunke.common.utils.b0.s("KEY_NEW_FUNCTION_SETTING", "");
                            com.yunke.helper.utils.j.a();
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    com.yunke.helper.utils.FunctionConfigHelper v6_14 = this.c;
                    this.a = 1;
                    if (com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.e(v6_14, this) == v0_0) {
                        return v0_0;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
