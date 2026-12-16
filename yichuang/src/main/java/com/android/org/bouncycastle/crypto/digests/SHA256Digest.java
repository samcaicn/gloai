package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.util.Memoable;
import com.android.org.bouncycastle.util.Pack;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class SHA256Digest extends GeneralDigest implements EncodableDigest {
    public static final int[] K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public int H1;
    public int H2;
    public int H3;
    public int H4;
    public int H5;
    public int H6;
    public int H7;
    public int H8;
    public final int[] X;
    public int xOff;

    public SHA256Digest() {
        this.X = new int[64];
        reset();
    }

    public static int Ch$1(int i, int i2, int i3) {
        return ((~i) & i3) ^ (i2 & i);
    }

    public static int Maj$1(int i, int i2, int i3) {
        return ((i ^ i2) & i3) | (i & i2);
    }

    public static int Sum0$1(int i) {
        return ((i << 10) | (i >>> 22)) ^ (((i >>> 2) | (i << 30)) ^ ((i >>> 13) | (i << 19)));
    }

    public static int Sum1$1(int i) {
        return ((i << 7) | (i >>> 25)) ^ (((i >>> 6) | (i << 26)) ^ ((i >>> 11) | (i << 21)));
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA256Digest(this);
    }

    public final void copyIn(SHA256Digest sHA256Digest) {
        copyIn((GeneralDigest) sHA256Digest);
        this.H1 = sHA256Digest.H1;
        this.H2 = sHA256Digest.H2;
        this.H3 = sHA256Digest.H3;
        this.H4 = sHA256Digest.H4;
        this.H5 = sHA256Digest.H5;
        this.H6 = sHA256Digest.H6;
        this.H7 = sHA256Digest.H7;
        this.H8 = sHA256Digest.H8;
        int[] iArr = this.X;
        int[] iArr2 = sHA256Digest.X;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.xOff = sHA256Digest.xOff;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(bArr, this.H1, i);
        Pack.intToBigEndian(bArr, this.H2, i + 4);
        Pack.intToBigEndian(bArr, this.H3, i + 8);
        Pack.intToBigEndian(bArr, this.H4, i + 12);
        Pack.intToBigEndian(bArr, this.H5, i + 16);
        Pack.intToBigEndian(bArr, this.H6, i + 20);
        Pack.intToBigEndian(bArr, this.H7, i + 24);
        Pack.intToBigEndian(bArr, this.H8, i + 28);
        reset();
        return 32;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-256";
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 52];
        populateState(bArr);
        Pack.intToBigEndian(bArr, this.H1, 16);
        Pack.intToBigEndian(bArr, this.H2, 20);
        Pack.intToBigEndian(bArr, this.H3, 24);
        Pack.intToBigEndian(bArr, this.H4, 28);
        Pack.intToBigEndian(bArr, this.H5, 32);
        Pack.intToBigEndian(bArr, this.H6, 36);
        Pack.intToBigEndian(bArr, this.H7, 40);
        Pack.intToBigEndian(bArr, this.H8, 44);
        Pack.intToBigEndian(bArr, this.xOff, 48);
        for (int i = 0; i != this.xOff; i++) {
            Pack.intToBigEndian(bArr, this.X[i], (i * 4) + 52);
        }
        return bArr;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest
    public final void processBlock() {
        int[] iArr;
        int i = 16;
        while (true) {
            iArr = this.X;
            if (i > 63) {
                break;
            }
            int i2 = iArr[i - 2];
            int i3 = ((i2 >>> 10) ^ (((i2 >>> 17) | (i2 << 15)) ^ ((i2 >>> 19) | (i2 << 13)))) + iArr[i - 7];
            int i4 = iArr[i - 15];
            iArr[i] = i3 + ((i4 >>> 3) ^ (((i4 >>> 7) | (i4 << 25)) ^ ((i4 >>> 18) | (i4 << 14)))) + iArr[i - 16];
            i++;
        }
        int i5 = this.H1;
        int i6 = this.H2;
        int i7 = this.H3;
        int i8 = this.H4;
        int i9 = this.H5;
        int i10 = this.H6;
        int i11 = this.H7;
        int i12 = this.H8;
        int i13 = 0;
        for (int i14 = 0; i14 < 8; i14++) {
            int Ch$1 = Ch$1(i9, i10, i11) + Sum1$1(i9);
            int[] iArr2 = K;
            int i15 = Ch$1 + iArr2[i13] + iArr[i13] + i12;
            int i16 = i8 + i15;
            int Maj$1 = Maj$1(i5, i6, i7) + Sum0$1(i5) + i15;
            int i17 = i13 + 1;
            int Ch$12 = Ch$1(i16, i9, i10) + Sum1$1(i16) + iArr2[i17] + iArr[i17] + i11;
            int i18 = i7 + Ch$12;
            int Maj$12 = Maj$1(Maj$1, i5, i6) + Sum0$1(Maj$1) + Ch$12;
            int i19 = i13 + 2;
            int Ch$13 = Ch$1(i18, i16, i9) + Sum1$1(i18) + iArr2[i19] + iArr[i19] + i10;
            int i20 = i6 + Ch$13;
            int Maj$13 = Maj$1(Maj$12, Maj$1, i5) + Sum0$1(Maj$12) + Ch$13;
            int i21 = i13 + 3;
            int Ch$14 = Ch$1(i20, i18, i16) + Sum1$1(i20) + iArr2[i21] + iArr[i21] + i9;
            int i22 = i5 + Ch$14;
            int Maj$14 = Maj$1(Maj$13, Maj$12, Maj$1) + Sum0$1(Maj$13) + Ch$14;
            int i23 = i13 + 4;
            int Ch$15 = Ch$1(i22, i20, i18) + Sum1$1(i22) + iArr2[i23] + iArr[i23] + i16;
            i12 = Maj$1 + Ch$15;
            i8 = Maj$1(Maj$14, Maj$13, Maj$12) + Sum0$1(Maj$14) + Ch$15;
            int i24 = i13 + 5;
            int Ch$16 = Ch$1(i12, i22, i20) + Sum1$1(i12) + iArr2[i24] + iArr[i24] + i18;
            i11 = Maj$12 + Ch$16;
            i7 = Maj$1(i8, Maj$14, Maj$13) + Sum0$1(i8) + Ch$16;
            int i25 = i13 + 6;
            int Ch$17 = Ch$1(i11, i12, i22) + Sum1$1(i11) + iArr2[i25] + iArr[i25] + i20;
            i10 = Maj$13 + Ch$17;
            i6 = Maj$1(i7, i8, Maj$14) + Sum0$1(i7) + Ch$17;
            int i26 = i13 + 7;
            int Ch$18 = Ch$1(i10, i11, i12) + Sum1$1(i10) + iArr2[i26] + iArr[i26] + i22;
            i9 = Maj$14 + Ch$18;
            i5 = Maj$1(i6, i7, i8) + Sum0$1(i6) + Ch$18;
            i13 += 8;
        }
        this.H1 += i5;
        this.H2 += i6;
        this.H3 += i7;
        this.H4 += i8;
        this.H5 += i9;
        this.H6 += i10;
        this.H7 += i11;
        this.H8 += i12;
        this.xOff = 0;
        for (int i27 = 0; i27 < 16; i27++) {
            iArr[i27] = 0;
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
        this.H1 = 1779033703;
        this.H2 = -1150833019;
        this.H3 = 1013904242;
        this.H4 = -1521486534;
        this.H5 = 1359893119;
        this.H6 = -1694144372;
        this.H7 = 528734635;
        this.H8 = 1541459225;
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

    public SHA256Digest(SHA256Digest sHA256Digest) {
        super(sHA256Digest);
        this.X = new int[64];
        copyIn(sHA256Digest);
    }

    public SHA256Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[64];
        this.H1 = Pack.bigEndianToInt(bArr, 16);
        this.H2 = Pack.bigEndianToInt(bArr, 20);
        this.H3 = Pack.bigEndianToInt(bArr, 24);
        this.H4 = Pack.bigEndianToInt(bArr, 28);
        this.H5 = Pack.bigEndianToInt(bArr, 32);
        this.H6 = Pack.bigEndianToInt(bArr, 36);
        this.H7 = Pack.bigEndianToInt(bArr, 40);
        this.H8 = Pack.bigEndianToInt(bArr, 44);
        this.xOff = Pack.bigEndianToInt(bArr, 48);
        for (int i = 0; i != this.xOff; i++) {
            this.X[i] = Pack.bigEndianToInt(bArr, (i * 4) + 52);
        }
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((SHA256Digest) memoable);
    }
}
