package com.android.org.bouncycastle.math.ec;

import com.android.org.bouncycastle.math.ec.FixedPointUtil;
import com.android.org.bouncycastle.math.raw.Nat;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class FixedPointCombMultiplier extends AbstractECMultiplier {
    @Override // com.android.org.bouncycastle.math.ec.AbstractECMultiplier
    public final ECPoint multiplyPositive(ECPoint eCPoint, BigInteger bigInteger) {
        ECCurve curve = eCPoint.getCurve();
        if (bigInteger.bitLength() <= FixedPointUtil.getCombSize(curve)) {
            ECCurve curve2 = eCPoint.getCurve();
            FixedPointPreCompInfo fixedPointPreCompInfo = (FixedPointPreCompInfo) curve2.precompute(eCPoint, "bc_fixed_point", new FixedPointUtil.AnonymousClass1(curve2, eCPoint));
            ECLookupTable eCLookupTable = fixedPointPreCompInfo.lookupTable;
            int i = fixedPointPreCompInfo.width;
            int i2 = ((r0 + i) - 1) / i;
            ECPoint infinity = curve.getInfinity();
            int i3 = i * i2;
            int[] fromBigInteger = Nat.fromBigInteger(i3, bigInteger);
            int i4 = i3 - 1;
            for (int i5 = 0; i5 < i2; i5++) {
                int i6 = 0;
                for (int i7 = i4 - i5; i7 >= 0; i7 -= i2) {
                    int i8 = fromBigInteger[i7 >>> 5] >>> (i7 & 31);
                    i6 = ((i6 ^ (i8 >>> 1)) << 1) ^ i8;
                }
                infinity = infinity.twicePlus(eCLookupTable.lookup(i6));
            }
            return infinity.add(fixedPointPreCompInfo.offset);
        }
        throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
    }
}
