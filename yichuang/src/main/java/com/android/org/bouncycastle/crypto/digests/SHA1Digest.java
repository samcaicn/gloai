package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.util.Memoable;
import com.android.org.bouncycastle.util.Pack;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    public int H1;
    public int H2;
    public int H3;
    public int H4;
    public int H5;
    public final int[] X;
    public int xOff;

    public SHA1Digest() {
        this.X = new int[80];
        reset();
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    public final void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = this.X;
        int[] iArr2 = sHA1Digest.X;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.xOff = sHA1Digest.xOff;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(bArr, this.H1, i);
        Pack.intToBigEndian(bArr, this.H2, i + 4);
        Pack.intToBigEndian(bArr, this.H3, i + 8);
        Pack.intToBigEndian(bArr, this.H4, i + 12);
        Pack.intToBigEndian(bArr, this.H5, i + 16);
        reset();
        return 20;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        populateState(bArr);
        Pack.intToBigEndian(bArr, this.H1, 16);
        Pack.intToBigEndian(bArr, this.H2, 20);
        Pack.intToBigEndian(bArr, this.H3, 24);
        Pack.intToBigEndian(bArr, this.H4, 28);
        Pack.intToBigEndian(bArr, this.H5, 32);
        Pack.intToBigEndian(bArr, this.xOff, 36);
        for (int i = 0; i != this.xOff; i++) {
            Pack.intToBigEndian(bArr, this.X[i], (i * 4) + 40);
        }
        return bArr;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest
    public final void processBlock() {
        int[] iArr;
        int i = 16;
        while (true) {
            iArr = this.X;
            if (i >= 80) {
                break;
            }
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
            i++;
        }
        int i3 = this.H1;
        int i4 = this.H2;
        int i5 = this.H3;
        int i6 = this.H4;
        int i7 = this.H5;
        int i8 = 0;
        for (int i9 = 0; i9 < 4; i9++) {
            int m = SHA1Digest$$ExternalSyntheticOutline0.m(((i4 & i5) | ((~i4) & i6)) + ((i3 << 5) | (i3 >>> 27)), iArr[i8], 1518500249, i7);
            int i10 = (i4 >>> 2) | (i4 << 30);
            int m2 = SHA1Digest$$ExternalSyntheticOutline0.m(((i3 & i10) | ((~i3) & i5)) + ((m << 5) | (m >>> 27)), iArr[i8 + 1], 1518500249, i6);
            int i11 = (i3 >>> 2) | (i3 << 30);
            int m3 = SHA1Digest$$ExternalSyntheticOutline0.m(((m & i11) | ((~m) & i10)) + ((m2 << 5) | (m2 >>> 27)), iArr[i8 + 2], 1518500249, i5);
            i7 = (m >>> 2) | (m << 30);
            int i12 = i8 + 4;
            i4 = SHA1Digest$$ExternalSyntheticOutline0.m(((m2 & i7) | ((~m2) & i11)) + ((m3 << 5) | (m3 >>> 27)), iArr[i8 + 3], 1518500249, i10);
            i6 = (m2 >>> 2) | (m2 << 30);
            i8 += 5;
            i3 = SHA1Digest$$ExternalSyntheticOutline0.m(((m3 & i6) | ((~m3) & i7)) + ((i4 << 5) | (i4 >>> 27)), iArr[i12], 1518500249, i11);
            i5 = (m3 >>> 2) | (m3 << 30);
        }
        for (int i13 = 0; i13 < 4; i13++) {
            int m4 = SHA1Digest$$ExternalSyntheticOutline0.m(((i3 << 5) | (i3 >>> 27)) + ((i4 ^ i5) ^ i6), iArr[i8], 1859775393, i7);
            int i14 = (i4 >>> 2) | (i4 << 30);
            int m5 = SHA1Digest$$ExternalSyntheticOutline0.m(((m4 << 5) | (m4 >>> 27)) + ((i3 ^ i14) ^ i5), iArr[i8 + 1], 1859775393, i6);
            int i15 = (i3 >>> 2) | (i3 << 30);
            int m6 = SHA1Digest$$ExternalSyntheticOutline0.m(((m5 << 5) | (m5 >>> 27)) + ((m4 ^ i15) ^ i14), iArr[i8 + 2], 1859775393, i5);
            i7 = (m4 >>> 2) | (m4 << 30);
            int i16 = i8 + 4;
            i4 = SHA1Digest$$ExternalSyntheticOutline0.m(((m6 << 5) | (m6 >>> 27)) + ((m5 ^ i7) ^ i15), iArr[i8 + 3], 1859775393, i14);
            i6 = (m5 >>> 2) | (m5 << 30);
            i8 += 5;
            i3 = SHA1Digest$$ExternalSyntheticOutline0.m(((i4 << 5) | (i4 >>> 27)) + ((m6 ^ i6) ^ i7), iArr[i16], 1859775393, i15);
            i5 = (m6 >>> 2) | (m6 << 30);
        }
        for (int i17 = 0; i17 < 4; i17++) {
            int m7 = SHA1Digest$$ExternalSyntheticOutline0.m((((i5 | i6) & i4) | (i5 & i6)) + ((i3 << 5) | (i3 >>> 27)), iArr[i8], -1894007588, i7);
            int i18 = (i4 >>> 2) | (i4 << 30);
            int m8 = SHA1Digest$$ExternalSyntheticOutline0.m((((i18 | i5) & i3) | (i18 & i5)) + ((m7 << 5) | (m7 >>> 27)), iArr[i8 + 1], -1894007588, i6);
            int i19 = (i3 >>> 2) | (i3 << 30);
            int m9 = SHA1Digest$$ExternalSyntheticOutline0.m((((i19 | i18) & m7) | (i19 & i18)) + ((m8 << 5) | (m8 >>> 27)), iArr[i8 + 2], -1894007588, i5);
            i7 = (m7 >>> 2) | (m7 << 30);
            int i20 = i8 + 4;
            i4 = SHA1Digest$$ExternalSyntheticOutline0.m((((i7 | i19) & m8) | (i7 & i19)) + ((m9 << 5) | (m9 >>> 27)), iArr[i8 + 3], -1894007588, i18);
            i6 = (m8 >>> 2) | (m8 << 30);
            i8 += 5;
            i3 = SHA1Digest$$ExternalSyntheticOutline0.m((((i6 | i7) & m9) | (i6 & i7)) + ((i4 << 5) | (i4 >>> 27)), iArr[i20], -1894007588, i19);
            i5 = (m9 >>> 2) | (m9 << 30);
        }
        for (int i21 = 0; i21 <= 3; i21++) {
            int m10 = SHA1Digest$$ExternalSyntheticOutline0.m(((i3 << 5) | (i3 >>> 27)) + ((i4 ^ i5) ^ i6), iArr[i8], -899497514, i7);
            int i22 = (i4 >>> 2) | (i4 << 30);
            int m11 = SHA1Digest$$ExternalSyntheticOutline0.m(((m10 << 5) | (m10 >>> 27)) + ((i3 ^ i22) ^ i5), iArr[i8 + 1], -899497514, i6);
            int i23 = (i3 >>> 2) | (i3 << 30);
            int m12 = SHA1Digest$$ExternalSyntheticOutline0.m(((m11 << 5) | (m11 >>> 27)) + ((m10 ^ i23) ^ i22), iArr[i8 + 2], -899497514, i5);
            i7 = (m10 >>> 2) | (m10 << 30);
            int i24 = i8 + 4;
            i4 = SHA1Digest$$ExternalSyntheticOutline0.m(((m12 << 5) | (m12 >>> 27)) + ((m11 ^ i7) ^ i23), iArr[i8 + 3], -899497514, i22);
            i6 = (m11 >>> 2) | (m11 << 30);
            i8 += 5;
            i3 = SHA1Digest$$ExternalSyntheticOutline0.m(((i4 << 5) | (i4 >>> 27)) + ((m12 ^ i6) ^ i7), iArr[i24], -899497514, i23);
            i5 = (m12 >>> 2) | (m12 << 30);
        }
        this.H1 += i3;
        this.H2 += i4;
        this.H3 += i5;
        this.H4 += i6;
        this.H5 += i7;
        this.xOff = 0;
        for (int i25 = 0; i25 < 16; i25++) {
            iArr[i25] = 0;
        }
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest
    public final void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest
    public final void processWord(byte[] bArr, int i) {
        int i2 = (bArr[i + 3] & 255) | (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int i3 = this.xOff;
        this.X[i3] = i2;
        int i4 = i3 + 1;
        this.xOff = i4;
        if (i4 == 16) {
            processBlock();
        }
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[80];
        this.H1 = Pack.bigEndianToInt(bArr, 16);
        this.H2 = Pack.bigEndianToInt(bArr, 20);
        this.H3 = Pack.bigEndianToInt(bArr, 24);
        this.H4 = Pack.bigEndianToInt(bArr, 28);
        this.H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            this.X[i] = Pack.bigEndianToInt(bArr, (i * 4) + 40);
        }
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
