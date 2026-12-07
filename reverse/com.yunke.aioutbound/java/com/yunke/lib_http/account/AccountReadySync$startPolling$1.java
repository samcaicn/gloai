package com.yunke.lib_http.account;
final class AccountReadySync$startPolling$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    int label;

    public AccountReadySync$startPolling$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.lib_http.account.AccountReadySync$startPolling$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_http.account.AccountReadySync$startPolling$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        long[] v8_0;
        long v3_0;
        long v6_0;
        int v1_0;
        int v5;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            Object v11_8 = com.yunke.lib_http.account.AccountReadySync.access$getBACKOFF_DELAYS_MS$p();
            v1_0 = v11_8.length;
            v5 = 0;
            v8_0 = v11_8;
            v6_0 = 0;
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v3_0 = this.J$1;
                v1_0 = this.I$1;
                v5 = this.I$0;
                v6_0 = this.J$0;
                v8_0 = ((long[]) this.L$0);
                kotlin.ResultKt.throwOnFailure(p11);
                v6_0 += v3_0;
                v5++;
            }
        }
        if (v5 >= v1_0) {
            if (!com.yunke.lib_http.account.AccountReadySync.access$getReadyNotified$p().get()) {
                ec4.l((v6_0 / 1000), "账号同步超时（约 ", "s），继续监听工作台账号变化", "AccountReadySync");
            }
            return kotlin.Unit.INSTANCE;
        } else {
            v3_0 = v8_0[v5];
            if (!com.yunke.lib_http.account.AccountReadySync.access$getReadyNotified$p().get()) {
                com.yunke.lib_http.account.AccountReadySync.access$trySyncAccount(com.yunke.lib_http.account.AccountReadySync.INSTANCE, "poll");
                if (!com.yunke.lib_http.account.AccountReadySync.access$getReadyNotified$p().get()) {
                    this.L$0 = v8_0;
                    this.J$0 = v6_0;
                    this.I$0 = v5;
                    this.I$1 = v1_0;
                    this.J$1 = v3_0;
                    this.label = 1;
                    if (kotlinx.coroutines.DelayKt.delay(v3_0, this) != v0_0) {
                    } else {
                        return v0_0;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
