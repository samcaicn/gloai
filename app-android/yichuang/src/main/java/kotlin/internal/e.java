package kotlin.internal;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.ad;

/* compiled from: UProgressionUtil.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0006\u001a*\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class e {
    private static final int b(int i, int i2, int i3) {
        int b = ad.b(i, i3);
        int b2 = ad.b(i2, i3);
        int a = ad.a(b, b2);
        int c = UInt.c(b - b2);
        return a >= 0 ? c : UInt.c(c + i3);
    }

    private static final long b(long j, long j2, long j3) {
        long b = ad.b(j, j3);
        long b2 = ad.b(j2, j3);
        int a = ad.a(b, b2);
        long c = ULong.c(b - b2);
        return a >= 0 ? c : ULong.c(c + j3);
    }

    public static final int a(int i, int i2, int i3) {
        if (i3 > 0) {
            return ad.a(i, i2) >= 0 ? i2 : UInt.c(i2 - b(i2, i, UInt.c(i3)));
        }
        if (i3 < 0) {
            return ad.a(i, i2) <= 0 ? i2 : UInt.c(i2 + b(i, i2, UInt.c(-i3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    public static final long a(long j, long j2, long j3) {
        if (j3 > 0) {
            return ad.a(j, j2) >= 0 ? j2 : ULong.c(j2 - b(j2, j, ULong.c(j3)));
        }
        if (j3 < 0) {
            return ad.a(j, j2) <= 0 ? j2 : ULong.c(j2 + b(j, j2, ULong.c(-j3)));
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
