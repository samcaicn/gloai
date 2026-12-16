package kotlinx.coroutines;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* synthetic */ class aa {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[CoroutineStart.values().length];
        a = iArr;
        iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
        iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
        iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        iArr[CoroutineStart.LAZY.ordinal()] = 4;
        int[] iArr2 = new int[CoroutineStart.values().length];
        b = iArr2;
        iArr2[CoroutineStart.DEFAULT.ordinal()] = 1;
        iArr2[CoroutineStart.ATOMIC.ordinal()] = 2;
        iArr2[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
        iArr2[CoroutineStart.LAZY.ordinal()] = 4;
    }
}
