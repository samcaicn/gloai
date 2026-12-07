package com.yunke.aioutbound.worker;
public final class GroupSyncWorker extends androidx.work.CoroutineWorker {

    public GroupSyncWorker(android.content.Context p1, androidx.work.WorkerParameters p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1, p2);
        return;
    }

    public Object doWork(kotlin.coroutines.Continuation p5)
    {
        com.yunke.aioutbound.worker.a v0_2;
        if (!(p5 instanceof com.yunke.aioutbound.worker.a)) {
            v0_2 = new com.yunke.aioutbound.worker.a(this, p5);
        } else {
            v0_2 = ((com.yunke.aioutbound.worker.a) p5);
            int v1_2 = ((com.yunke.aioutbound.worker.a) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.worker.a) p5).label = (v1_2 - -2147483648);
            }
        }
        h62 v4_1 = v0_2.result;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = v0_2.label;
        try {
            if (v1_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v4_1);
                v0_2.label = 1;
                if (zp1.a.a(v0_2) == v5_1) {
                    return v5_1;
                }
            } else {
                if (v1_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v4_1);
                }
            }
        } catch (Exception) {
            h62 v4_6 = new g62;
            v4_6();
            return v4_6;
        }
        return i62.a();
    }
}
