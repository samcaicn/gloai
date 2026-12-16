package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* synthetic */ class b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CoroutineScheduler.c.values().length];
        a = iArr;
        iArr[CoroutineScheduler.c.PARKING.ordinal()] = 1;
        iArr[CoroutineScheduler.c.BLOCKING.ordinal()] = 2;
        iArr[CoroutineScheduler.c.CPU_ACQUIRED.ordinal()] = 3;
        iArr[CoroutineScheduler.c.DORMANT.ordinal()] = 4;
        iArr[CoroutineScheduler.c.TERMINATED.ordinal()] = 5;
    }
}
