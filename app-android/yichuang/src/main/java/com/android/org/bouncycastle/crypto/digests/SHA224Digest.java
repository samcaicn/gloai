package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.util.Memoable;
import com.android.org.bouncycastle.util.Pack;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class SHA224Digest extends GeneralDigest implements EncodableDigest {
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

    public SHA224Digest() {
        this.X = new int[64];
        reset();
    }

    public static int Ch(int i, int i2, int i3) {
        return ((~i) & i3) ^ (i2 & i);
    }

    public static int Maj(int i, int i2, int i3) {
        return ((i & i3) ^ (i & i2)) ^ (i2 & i3);
    }

    public static int Sum0(int i) {
        return ((i << 10) | (i >>> 22)) ^ (((i >>> 2) | (i << 30)) ^ ((i >>> 13) | (i << 19)));
    }

    public static int Sum1(int i) {
        return ((i << 7) | (i >>> 25)) ^ (((i >>> 6) | (i << 26)) ^ ((i >>> 11) | (i << 21)));
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA224Digest(this);
    }

    public final void doCopy(SHA224Digest sHA224Digest) {
        copyIn(sHA224Digest);
        this.H1 = sHA224Digest.H1;
        this.H2 = sHA224Digest.H2;
        this.H3 = sHA224Digest.H3;
        this.H4 = sHA224Digest.H4;
        this.H5 = sHA224Digest.H5;
        this.H6 = sHA224Digest.H6;
        this.H7 = sHA224Digest.H7;
        this.H8 = sHA224Digest.H8;
        int[] iArr = this.X;
        int[] iArr2 = sHA224Digest.X;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.xOff = sHA224Digest.xOff;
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
        reset();
        return 28;
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-224";
    }

    @Override // com.android.org.bouncycastle.crypto.digests.GeneralDigest, com.android.org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 28;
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
            int Ch = Ch(i9, i10, i11) + Sum1(i9);
            int[] iArr2 = K;
            int i15 = Ch + iArr2[i13] + iArr[i13] + i12;
            int i16 = i8 + i15;
            int Maj = Maj(i5, i6, i7) + Sum0(i5) + i15;
            int i17 = i13 + 1;
            int Ch2 = Ch(i16, i9, i10) + Sum1(i16) + iArr2[i17] + iArr[i17] + i11;
            int i18 = i7 + Ch2;
            int Maj2 = Maj(Maj, i5, i6) + Sum0(Maj) + Ch2;
            int i19 = i13 + 2;
            int Ch3 = Ch(i18, i16, i9) + Sum1(i18) + iArr2[i19] + iArr[i19] + i10;
            int i20 = i6 + Ch3;
            int Maj3 = Maj(Maj2, Maj, i5) + Sum0(Maj2) + Ch3;
            int i21 = i13 + 3;
            int Ch4 = Ch(i20, i18, i16) + Sum1(i20) + iArr2[i21] + iArr[i21] + i9;
            int i22 = i5 + Ch4;
            int Maj4 = Maj(Maj3, Maj2, Maj) + Sum0(Maj3) + Ch4;
            int i23 = i13 + 4;
            int Ch5 = Ch(i22, i20, i18) + Sum1(i22) + iArr2[i23] + iArr[i23] + i16;
            i12 = Maj + Ch5;
            i8 = Maj(Maj4, Maj3, Maj2) + Sum0(Maj4) + Ch5;
            int i24 = i13 + 5;
            int Ch6 = Ch(i12, i22, i20) + Sum1(i12) + iArr2[i24] + iArr[i24] + i18;
            i11 = Maj2 + Ch6;
            i7 = Maj(i8, Maj4, Maj3) + Sum0(i8) + Ch6;
            int i25 = i13 + 6;
            int Ch7 = Ch(i11, i12, i22) + Sum1(i11) + iArr2[i25] + iArr[i25] + i20;
            i10 = Maj3 + Ch7;
            i6 = Maj(i7, i8, Maj4) + Sum0(i7) + Ch7;
            int i26 = i13 + 7;
            int Ch8 = Ch(i10, i11, i12) + Sum1(i10) + iArr2[i26] + iArr[i26] + i22;
            i9 = Maj4 + Ch8;
            i5 = Maj(i6, i7, i8) + Sum0(i6) + Ch8;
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
        this.H1 = -1056596264;
        this.H2 = 914150663;
        this.H3 = 812702999;
        this.H4 = -150054599;
        this.H5 = -4191439;
        this.H6 = 1750603025;
        this.H7 = 1694076839;
        this.H8 = -1090891868;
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

    public SHA224Digest(SHA224Digest sHA224Digest) {
        super(sHA224Digest);
        this.X = new int[64];
        doCopy(sHA224Digest);
    }

    public SHA224Digest(byte[] bArr) {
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
        doCopy((SHA224Digest) memoable);
    }
}
