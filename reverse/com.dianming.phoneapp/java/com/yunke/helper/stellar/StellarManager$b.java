package com.yunke.helper.stellar;
final class StellarManager$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic String c;

    StellarManager$b(String p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.stellar.StellarManager$b v0_1 = new com.yunke.helper.stellar.StellarManager$b(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.stellar.StellarManager$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            String v7_3 = roro.stellar.Stellar.a.m0(new String[] {"sh", "-c", this.c}), 0, 0);
            String v2_1 = kotlin.text.Charsets.UTF_8;
            long v4_1 = new java.io.BufferedReader(new java.io.InputStreamReader(v7_3.getInputStream(), v2_1), 8192);
            try {
                String v3_2 = kotlin.io.TextStreamsKt.readText(v4_1);
            } catch (String v7_5) {
                try {
                    throw v7_5;
                } catch (String v0_4) {
                    kotlin.io.CloseableKt.closeFinally(v4_1, v7_5);
                    throw v0_4;
                }
            }
            kotlin.io.CloseableKt.closeFinally(v4_1, 0);
            String v2_3 = new java.io.BufferedReader(new java.io.InputStreamReader(v7_3.getErrorStream(), v2_1), 8192);
            try {
                String v0_6 = kotlin.io.TextStreamsKt.readText(v2_3);
            } catch (String v7_6) {
                try {
                    throw v7_6;
                } catch (String v0_7) {
                    kotlin.io.CloseableKt.closeFinally(v2_3, v7_6);
                    throw v0_7;
                }
            }
            String v7_10;
            kotlin.io.CloseableKt.closeFinally(v2_3, 0);
            if (v7_3.f(10, java.util.concurrent.TimeUnit.SECONDS)) {
                int v1_4 = v7_3.exitValue();
                v7_3.destroy();
                String v7_9 = new StringBuilder();
                v7_9.append(v3_2);
                if (!kotlin.text.StringsKt.isBlank(v0_6)) {
                    v7_9.append("\n[stderr]\n");
                    v7_9.append(v0_6);
                }
                v7_9.append("\n[exit code] ");
                v7_9.append(v1_4);
                v7_10 = v7_9.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_10, "StringBuilder().apply(builderAction).toString()");
            } else {
                v7_3.destroy();
                String v7_12 = new StringBuilder();
                v7_12.append("命令超时（10s），已终止\n");
                v7_12.append(v3_2);
                v7_10 = v7_12.toString();
            }
            String v7_16 = kotlin.Result.constructor-impl(v7_10);
            kotlin.Result.exceptionOrNull-impl(v7_16);
            return kotlin.Result.box-impl(v7_16);
        }
    }
}
