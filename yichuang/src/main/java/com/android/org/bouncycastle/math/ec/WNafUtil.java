package com.android.org.bouncycastle.math.ec;

import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class WNafUtil {
    public static final int[] DEFAULT_WINDOW_SIZE_CUTOFFS = {13, 41, 121, 337, 897, 2305};
    public static final byte[] EMPTY_BYTES = new byte[0];
    public static final int[] EMPTY_INTS = new int[0];
    public static final ECPoint[] EMPTY_POINTS = new ECPoint[0];

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* renamed from: com.android.org.bouncycastle.math.ec.WNafUtil$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class AnonymousClass3 implements PreCompCallback {
        public final /* synthetic */ WNafPreCompInfo val$fromWNaf;
        public final /* synthetic */ boolean val$includeNegated = true;
        public final /* synthetic */ ScaleXPointMap val$pointMap;

        public AnonymousClass3(WNafPreCompInfo wNafPreCompInfo, ScaleXPointMap scaleXPointMap) {
            this.val$fromWNaf = wNafPreCompInfo;
            this.val$pointMap = scaleXPointMap;
        }

        @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
        public final PreCompInfo precompute(PreCompInfo preCompInfo) {
            WNafPreCompInfo wNafPreCompInfo;
            ECPoint[] eCPointArr;
            ECPoint[] eCPointArr2;
            if (preCompInfo instanceof WNafPreCompInfo) {
                wNafPreCompInfo = (WNafPreCompInfo) preCompInfo;
            } else {
                wNafPreCompInfo = null;
            }
            WNafPreCompInfo wNafPreCompInfo2 = this.val$fromWNaf;
            int i = wNafPreCompInfo2.width;
            int length = wNafPreCompInfo2.preComp.length;
            boolean z = this.val$includeNegated;
            if (wNafPreCompInfo != null && wNafPreCompInfo.width >= i && (eCPointArr = wNafPreCompInfo.preComp) != null && eCPointArr.length >= length && (!z || ((eCPointArr2 = wNafPreCompInfo.preCompNeg) != null && eCPointArr2.length >= length))) {
                int i2 = wNafPreCompInfo.promotionCountdown;
                if (i2 > 0) {
                    wNafPreCompInfo.promotionCountdown = i2 - 1;
                }
                return wNafPreCompInfo;
            }
            WNafPreCompInfo wNafPreCompInfo3 = new WNafPreCompInfo();
            wNafPreCompInfo3.promotionCountdown = wNafPreCompInfo2.promotionCountdown;
            ECPoint eCPoint = this.val$fromWNaf.twice;
            if (eCPoint != null) {
                wNafPreCompInfo3.twice = eCPoint.scaleX(this.val$pointMap.scale);
            }
            ECPoint[] eCPointArr3 = this.val$fromWNaf.preComp;
            int length2 = eCPointArr3.length;
            ECPoint[] eCPointArr4 = new ECPoint[length2];
            for (int i3 = 0; i3 < eCPointArr3.length; i3++) {
                eCPointArr4[i3] = eCPointArr3[i3].scaleX(this.val$pointMap.scale);
            }
            wNafPreCompInfo3.preComp = eCPointArr4;
            wNafPreCompInfo3.width = i;
            if (this.val$includeNegated) {
                ECPoint[] eCPointArr5 = new ECPoint[length2];
                for (int i4 = 0; i4 < length2; i4++) {
                    eCPointArr5[i4] = eCPointArr4[i4].negate();
                }
                wNafPreCompInfo3.preCompNeg = eCPointArr5;
            }
            return wNafPreCompInfo3;
        }
    }

    public static void configureBasepoint(ECPoint eCPoint) {
        int bitLength;
        ECCurve curve = eCPoint.getCurve();
        if (curve == null) {
            return;
        }
        BigInteger order = curve.getOrder();
        if (order == null) {
            bitLength = curve.getFieldSize() + 1;
        } else {
            bitLength = order.bitLength();
        }
        final int min = Math.min(16, getWindowSize(bitLength, 16, DEFAULT_WINDOW_SIZE_CUTOFFS) + 3);
        curve.precompute(eCPoint, "bc_wnaf", new PreCompCallback() { // from class: com.android.org.bouncycastle.math.ec.WNafUtil.1
            @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
            public final PreCompInfo precompute(PreCompInfo preCompInfo) {
                WNafPreCompInfo wNafPreCompInfo;
                if (preCompInfo instanceof WNafPreCompInfo) {
                    wNafPreCompInfo = (WNafPreCompInfo) preCompInfo;
                } else {
                    wNafPreCompInfo = null;
                }
                if (wNafPreCompInfo != null && wNafPreCompInfo.confWidth == min) {
                    wNafPreCompInfo.promotionCountdown = 0;
                    return wNafPreCompInfo;
                }
                WNafPreCompInfo wNafPreCompInfo2 = new WNafPreCompInfo();
                wNafPreCompInfo2.promotionCountdown = 0;
                wNafPreCompInfo2.confWidth = min;
                if (wNafPreCompInfo != null) {
                    wNafPreCompInfo2.preComp = wNafPreCompInfo.preComp;
                    wNafPreCompInfo2.preCompNeg = wNafPreCompInfo.preCompNeg;
                    wNafPreCompInfo2.twice = wNafPreCompInfo.twice;
                    wNafPreCompInfo2.width = wNafPreCompInfo.width;
                }
                return wNafPreCompInfo2;
            }
        });
    }

    public static byte[] generateWindowNaf(int i, BigInteger bigInteger) {
        int i2;
        byte[] bArr = EMPTY_BYTES;
        if (i == 2) {
            if (bigInteger.signum() != 0) {
                BigInteger add = bigInteger.shiftLeft(1).add(bigInteger);
                int bitLength = add.bitLength();
                int i3 = bitLength - 1;
                byte[] bArr2 = new byte[i3];
                BigInteger xor = add.xor(bigInteger);
                int i4 = 1;
                while (i4 < i3) {
                    if (xor.testBit(i4)) {
                        int i5 = i4 - 1;
                        if (bigInteger.testBit(i4)) {
                            i2 = -1;
                        } else {
                            i2 = 1;
                        }
                        bArr2[i5] = (byte) i2;
                        i4++;
                    }
                    i4++;
                }
                bArr2[bitLength - 2] = 1;
                return bArr2;
            }
            return bArr;
        }
        if (i >= 2 && i <= 8) {
            if (bigInteger.signum() == 0) {
                return bArr;
            }
            int bitLength2 = bigInteger.bitLength() + 1;
            byte[] bArr3 = new byte[bitLength2];
            int i6 = 1 << i;
            int i7 = i6 - 1;
            int i8 = i6 >>> 1;
            int i9 = 0;
            int i10 = 0;
            boolean z = false;
            while (i9 <= bigInteger.bitLength()) {
                if (bigInteger.testBit(i9) == z) {
                    i9++;
                } else {
                    bigInteger = bigInteger.shiftRight(i9);
                    int intValue = bigInteger.intValue() & i7;
                    if (z) {
                        intValue++;
                    }
                    if ((intValue & i8) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        intValue -= i6;
                    }
                    if (i10 > 0) {
                        i9--;
                    }
                    int i11 = i10 + i9;
                    bArr3[i11] = (byte) intValue;
                    i10 = i11 + 1;
                    i9 = i;
                }
            }
            if (bitLength2 > i10) {
                byte[] bArr4 = new byte[i10];
                System.arraycopy(bArr3, 0, bArr4, 0, i10);
                return bArr4;
            }
            return bArr3;
        }
        throw new IllegalArgumentException("'width' must be in the range [2, 8]");
    }

    public static int getNafWeight(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static int getWindowSize(int i, int i2, int[] iArr) {
        int i3 = 0;
        while (i3 < iArr.length && i >= iArr[i3]) {
            i3++;
        }
        return Math.max(2, Math.min(i2, i3 + 2));
    }

    public static WNafPreCompInfo precompute(final ECPoint eCPoint, final int i) {
        final ECCurve curve = eCPoint.getCurve();
        return (WNafPreCompInfo) curve.precompute(eCPoint, "bc_wnaf", new PreCompCallback() { // from class: com.android.org.bouncycastle.math.ec.WNafUtil.2
            public final /* synthetic */ boolean val$includeNegated = true;

            /* JADX WARN: Removed duplicated region for block: B:60:0x0106 A[LOOP:0: B:59:0x0104->B:60:0x0106, LOOP_END] */
            @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.android.org.bouncycastle.math.ec.PreCompInfo precompute(com.android.org.bouncycastle.math.ec.PreCompInfo r14) {
                /*
                    Method dump skipped, instructions count: 325
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.WNafUtil.AnonymousClass2.precompute(com.android.org.bouncycastle.math.ec.PreCompInfo):com.android.org.bouncycastle.math.ec.PreCompInfo");
            }
        });
    }
}
