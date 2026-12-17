package com.android.org.bouncycastle.math.ec;

import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class FixedPointUtil {

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* renamed from: com.android.org.bouncycastle.math.ec.FixedPointUtil$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class AnonymousClass1 implements PreCompCallback {
        public final /* synthetic */ ECCurve val$c;
        public final /* synthetic */ ECPoint val$p;

        public AnonymousClass1(ECCurve eCCurve, ECPoint eCPoint) {
            this.val$c = eCCurve;
            this.val$p = eCPoint;
        }

        /* JADX WARN: Type inference failed for: r2v8, types: [com.android.org.bouncycastle.math.ec.FixedPointPreCompInfo, com.android.org.bouncycastle.math.ec.PreCompInfo, java.lang.Object] */
        @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
        public final PreCompInfo precompute(PreCompInfo preCompInfo) {
            FixedPointPreCompInfo fixedPointPreCompInfo;
            int i;
            ECLookupTable eCLookupTable;
            if (preCompInfo instanceof FixedPointPreCompInfo) {
                fixedPointPreCompInfo = (FixedPointPreCompInfo) preCompInfo;
            } else {
                fixedPointPreCompInfo = null;
            }
            ECCurve eCCurve = this.val$c;
            int combSize = FixedPointUtil.getCombSize(eCCurve);
            if (combSize > 250) {
                i = 6;
            } else {
                i = 5;
            }
            int i2 = 1 << i;
            if (fixedPointPreCompInfo != null && (eCLookupTable = fixedPointPreCompInfo.lookupTable) != null && eCLookupTable.getSize() >= i2) {
                return fixedPointPreCompInfo;
            }
            int i3 = ((combSize + i) - 1) / i;
            ECPoint[] eCPointArr = new ECPoint[i + 1];
            eCPointArr[0] = this.val$p;
            for (int i4 = 1; i4 < i; i4++) {
                eCPointArr[i4] = eCPointArr[i4 - 1].timesPow2(i3);
            }
            eCPointArr[i] = eCPointArr[0].subtract(eCPointArr[1]);
            eCCurve.normalizeAll(eCPointArr);
            ECPoint[] eCPointArr2 = new ECPoint[i2];
            eCPointArr2[0] = eCPointArr[0];
            for (int i5 = i - 1; i5 >= 0; i5--) {
                ECPoint eCPoint = eCPointArr[i5];
                int i6 = 1 << i5;
                for (int i7 = i6; i7 < i2; i7 += i6 << 1) {
                    eCPointArr2[i7] = eCPointArr2[i7 - i6].add(eCPoint);
                }
            }
            eCCurve.normalizeAll(eCPointArr2);
            var obj = new Object();
            obj.offset = null;
            obj.lookupTable = null;
            obj.width = -1;
            obj.lookupTable = eCCurve.createCacheSafeLookupTable(eCPointArr2, 0, i2);
            obj.offset = eCPointArr[i];
            obj.width = i;
            return obj;
        }
    }

    public static int getCombSize(ECCurve eCCurve) {
        BigInteger order = eCCurve.getOrder();
        if (order == null) {
            return eCCurve.getFieldSize() + 1;
        }
        return order.bitLength();
    }
}
