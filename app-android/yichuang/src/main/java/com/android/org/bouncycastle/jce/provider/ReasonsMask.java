package com.android.org.bouncycastle.jce.provider;

import com.android.org.bouncycastle.asn1.x509.ReasonFlags;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class ReasonsMask {
    public static final ReasonsMask allReasons = new ReasonsMask(33023);
    public int _reasons;

    public ReasonsMask(ReasonFlags reasonFlags) {
        byte[] bArr = reasonFlags.data;
        int min = Math.min(4, bArr.length - 1);
        int i = 0;
        for (int i2 = 0; i2 < min; i2++) {
            i |= (255 & bArr[i2]) << (i2 * 8);
        }
        if (min >= 0 && min < 4) {
            i |= (((byte) ((255 << reasonFlags.padBits) & bArr[min])) & 255) << (min * 8);
        }
        this._reasons = i;
    }

    public final boolean isAllReasons() {
        if (this._reasons == allReasons._reasons) {
            return true;
        }
        return false;
    }

    public ReasonsMask(int i) {
        this._reasons = i;
    }
}
