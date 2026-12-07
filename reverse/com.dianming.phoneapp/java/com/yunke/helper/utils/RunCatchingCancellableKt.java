package com.yunke.helper.utils;
public final class RunCatchingCancellableKt {

    public static final Object runCatchingCancellable(kotlin.jvm.functions.Function0 p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "block");
        try {
            return kotlin.Result.constructor-impl(p1.invoke());
        } catch (Object v1_4) {
            Object v1_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_4));
            return v1_2;
        } catch (Object v1_3) {
            throw v1_3;
        } catch (Object v1_8) {
            v1_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_8));
            return v1_2;
        }
    }
}
