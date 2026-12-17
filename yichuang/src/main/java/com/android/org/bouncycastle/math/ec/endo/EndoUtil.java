package com.android.org.bouncycastle.math.ec.endo;

import com.android.org.bouncycastle.math.ec.ECConstants;
import com.android.org.bouncycastle.math.ec.ECPoint;
import com.android.org.bouncycastle.math.ec.PreCompCallback;
import com.android.org.bouncycastle.math.ec.PreCompInfo;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class EndoUtil {

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* renamed from: com.android.org.bouncycastle.math.ec.endo.EndoUtil$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class AnonymousClass1 implements PreCompCallback {
        public final /* synthetic */ ECEndomorphism val$endomorphism;
        public final /* synthetic */ ECPoint val$p;

        public AnonymousClass1(ECEndomorphism eCEndomorphism, ECPoint eCPoint) {
            this.val$endomorphism = eCEndomorphism;
            this.val$p = eCPoint;
        }

        /* JADX WARN: Type inference failed for: r3v7, types: [com.android.org.bouncycastle.math.ec.PreCompInfo, java.lang.Object, com.android.org.bouncycastle.math.ec.endo.EndoPreCompInfo] */
        @Override // com.android.org.bouncycastle.math.ec.PreCompCallback
        public final PreCompInfo precompute(PreCompInfo preCompInfo) {
            EndoPreCompInfo endoPreCompInfo;
            if (preCompInfo instanceof EndoPreCompInfo) {
                endoPreCompInfo = (EndoPreCompInfo) preCompInfo;
            } else {
                endoPreCompInfo = null;
            }
            ECEndomorphism eCEndomorphism = this.val$endomorphism;
            if (endoPreCompInfo != null && endoPreCompInfo.endomorphism == eCEndomorphism && endoPreCompInfo.mappedPoint != null) {
                return endoPreCompInfo;
            }
            ECPoint scaleX = this.val$p.scaleX(((GLVTypeBEndomorphism) eCEndomorphism).pointMap.scale);
            var obj = new Object();
            obj.endomorphism = eCEndomorphism;
            obj.mappedPoint = scaleX;
            return obj;
        }
    }

    public static BigInteger calculateB(int i, BigInteger bigInteger, BigInteger bigInteger2) {
        boolean z;
        if (bigInteger2.signum() < 0) {
            z = true;
        } else {
            z = false;
        }
        BigInteger multiply = bigInteger.multiply(bigInteger2.abs());
        boolean testBit = multiply.testBit(i - 1);
        BigInteger shiftRight = multiply.shiftRight(i);
        if (testBit) {
            shiftRight = shiftRight.add(ECConstants.ONE);
        }
        if (z) {
            return shiftRight.negate();
        }
        return shiftRight;
    }
}
