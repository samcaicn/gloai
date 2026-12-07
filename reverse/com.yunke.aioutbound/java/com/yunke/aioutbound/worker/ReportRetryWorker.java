package com.yunke.aioutbound.worker;
public final class ReportRetryWorker extends androidx.work.CoroutineWorker {
    public static final hv3 Companion = None;
    private static final String TAG = "ReportRetryWorker";
    private static final String WORK_NAME = "report_retry_work";

    static ReportRetryWorker()
    {
        com.yunke.aioutbound.worker.ReportRetryWorker.Companion = new hv3();
        return;
    }

    public ReportRetryWorker(android.content.Context p1, androidx.work.WorkerParameters p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1, p2);
        return;
    }

    public Object doWork(kotlin.coroutines.Continuation p6)
    {
        com.yunke.aioutbound.worker.b v0_2;
        if (!(p6 instanceof com.yunke.aioutbound.worker.b)) {
            v0_2 = new com.yunke.aioutbound.worker.b(this, p6);
        } else {
            v0_2 = ((com.yunke.aioutbound.worker.b) p6);
            iv3 v1_4 = ((com.yunke.aioutbound.worker.b) p6).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.worker.b) p6).label = (v1_4 - -2147483648);
            }
        }
        String v5_1 = v0_2.result;
        Object v6_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        iv3 v1_1 = v0_2.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            String v5_2 = kotlinx.coroutines.Dispatchers.getIO();
            iv3 v1_3 = new iv3(2, 0);
            v0_2.label = 1;
            v5_1 = kotlinx.coroutines.BuildersKt.withContext(v5_2, v1_3, v0_2);
            if (v5_1 == v6_1) {
                return v6_1;
            }
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v5_1.getClass();
        return v5_1;
    }
}
