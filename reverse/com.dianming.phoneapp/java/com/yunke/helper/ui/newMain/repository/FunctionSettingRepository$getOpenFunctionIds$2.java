package com.yunke.helper.ui.newMain.repository;
final class FunctionSettingRepository$getOpenFunctionIds$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository b;

    FunctionSettingRepository$getOpenFunctionIds$2(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$getOpenFunctionIds$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$getOpenFunctionIds$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            java.util.Set v5_1 = com.yunke.common.utils.b0.h("KEY_NEW_FUNCTION_SETTING", "");
            if ((v5_1 != null) && (v5_1.length() != 0)) {
                java.util.ArrayList v0_2 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "setting");
                java.util.Set v5_2 = com.yunke.helper.ui.newMain.repository.FunctionSettingRepository.c(v0_2, v5_1);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                java.util.Set v5_3 = v5_2.iterator();
                while (v5_3.hasNext()) {
                    kotlin.collections.CollectionsKt.addAll(v0_4, ((com.yunke.repository.model.FunctionGroup) v5_3.next()).getFunctions());
                }
                java.util.Set v5_5 = new java.util.ArrayList();
                java.util.ArrayList v0_5 = v0_4.iterator();
                while (v0_5.hasNext()) {
                    Integer v1_8 = v0_5.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.HomeFunctionItem) v1_8).getValue(), "1")) {
                        v5_5.add(v1_8);
                    }
                }
                java.util.ArrayList v0_7 = new java.util.ArrayList();
                java.util.Set v5_7 = v5_5.iterator();
                while (v5_7.hasNext()) {
                    Integer v1_7 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v5_7.next()).getId());
                    if (v1_7 != null) {
                        v0_7.add(v1_7);
                    }
                }
                return kotlin.collections.CollectionsKt.toSet(v0_7);
            } else {
                return kotlin.collections.SetsKt.emptySet();
            }
        }
    }
}
