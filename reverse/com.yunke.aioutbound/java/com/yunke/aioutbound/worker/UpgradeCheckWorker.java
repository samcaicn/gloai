package com.yunke.aioutbound.worker;
public final class UpgradeCheckWorker extends androidx.work.CoroutineWorker {

    public UpgradeCheckWorker(android.content.Context p1, androidx.work.WorkerParameters p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1, p2);
        return;
    }

    public Object doWork(kotlin.coroutines.Continuation p6)
    {
        com.yunke.aioutbound.worker.c v0_2;
        if (!(p6 instanceof com.yunke.aioutbound.worker.c)) {
            v0_2 = new com.yunke.aioutbound.worker.c(this, p6);
        } else {
            v0_2 = ((com.yunke.aioutbound.worker.c) p6);
            Object v1_2 = ((com.yunke.aioutbound.worker.c) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.worker.c) p6).label = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ks4 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Object v6_2 = kotlinx.coroutines.Dispatchers.getIO();
            ks4 v2_2 = new ks4(this, 0);
            v0_2.label = 1;
            v6_1 = kotlinx.coroutines.BuildersKt.withContext(v6_2, v2_2, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        v6_1.getClass();
        return v6_1;
    }
}
