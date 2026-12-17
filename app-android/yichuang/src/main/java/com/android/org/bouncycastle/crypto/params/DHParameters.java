package com.android.org.bouncycastle.crypto.params;

import com.android.org.bouncycastle.crypto.CipherParameters;
import com.android.org.bouncycastle.util.Properties;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class DHParameters implements CipherParameters {
    public final BigInteger g;
    public final BigInteger j;
    public final int l;
    public final int m;
    public final BigInteger p;
    public final BigInteger q;
    public final DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(0, bigInteger, bigInteger2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        BigInteger bigInteger = this.q;
        if (bigInteger != null) {
            if (!bigInteger.equals(dHParameters.q)) {
                return false;
            }
        } else if (dHParameters.q != null) {
            return false;
        }
        if (!dHParameters.p.equals(this.p) || !dHParameters.g.equals(this.g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.p.hashCode() ^ this.g.hashCode();
        BigInteger bigInteger = this.q;
        if (bigInteger != null) {
            i = bigInteger.hashCode();
        } else {
            i = 0;
        }
        return i ^ hashCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DHParameters(int r10, java.math.BigInteger r11, java.math.BigInteger r12) {
        /*
            r9 = this;
            r0 = 160(0xa0, float:2.24E-43)
            if (r10 != 0) goto L6
        L4:
            r5 = r0
            goto La
        L6:
            if (r10 >= r0) goto L4
            r0 = r10
            goto L4
        La:
            r7 = 0
            r8 = 0
            r4 = 0
            r1 = r9
            r2 = r11
            r3 = r12
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.crypto.params.DHParameters.<init>(int, java.math.BigInteger, java.math.BigInteger):void");
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i, int i2, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        if (i2 != 0) {
            if (i2 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i2 < i) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i > bigInteger.bitLength() && !Properties.isOverrideSet("com.android.org.bouncycastle.dh.allow_unsafe_p_value")) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.g = bigInteger2;
        this.p = bigInteger;
        this.q = bigInteger3;
        this.m = i;
        this.l = i2;
        this.j = bigInteger4;
        this.validation = dHValidationParameters;
    }
}
