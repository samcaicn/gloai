package com.yunke.helper.ui.newMain.material.repository;
final class MaterialLocalStore$pruneHitLogs$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    MaterialLocalStore$pruneHitLogs$2(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneHitLogs$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore$pruneHitLogs$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                kotlin.Result v9_14 = this.b;
                long v4_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                StringBuilder v1_1 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getNewPhraseryDao();
                long v4_2 = (System.currentTimeMillis() - 2592000000);
                this.a = 1;
                p9 = v1_1.deleteHitLogsBefore(v9_14, v4_2, this);
                if (p9 != v0_0) {
                    kotlin.Result v9_4 = ((Number) p9).intValue();
                    if (v9_4 > null) {
                        String v0_3 = new StringBuilder();
                        v0_3.append("pruneHitLogs 清理 ");
                        v0_3.append(v9_4);
                        v0_3.append(" 条");
                        com.yunke.util.j.c("MaterialLocalStore", v0_3.toString());
                    }
                    kotlin.Result v9_9 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        } catch (kotlin.Result v9_11) {
            v9_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_11));
        } catch (kotlin.Result v9_10) {
            throw v9_10;
        } catch (kotlin.Result v9_7) {
            v9_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_7));
        }
        String v0_4 = kotlin.Result.exceptionOrNull-impl(v9_9);
        if (v0_4 != null) {
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("pruneHitLogs 失败：");
            v1_5.append(v0_4);
            com.yunke.util.j.c("MaterialLocalStore", v1_5.toString());
        }
        return kotlin.Result.box-impl(v9_9);
    }
}
