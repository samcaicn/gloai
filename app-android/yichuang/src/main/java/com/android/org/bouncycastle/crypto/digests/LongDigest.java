package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.crypto.ExtendedDigest;
import com.android.org.bouncycastle.util.Memoable;
import com.android.org.bouncycastle.util.Pack;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class LongDigest implements ExtendedDigest, Memoable, EncodableDigest {
    public static final long[] K = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};
    public long H1;
    public long H2;
    public long H3;
    public long H4;
    public long H5;
    public long H6;
    public long H7;
    public long H8;
    public final long[] W;
    public long byteCount1;
    public long byteCount2;
    public int wOff;
    public final byte[] xBuf;
    public int xBufOff;

    public LongDigest() {
        this.xBuf = new byte[8];
        this.W = new long[80];
        this.xBufOff = 0;
        reset();
    }

    public static long Ch(long j, long j2, long j3) {
        return ((~j) & j3) ^ (j2 & j);
    }

    public static long Maj(long j, long j2, long j3) {
        return ((j & j3) ^ (j & j2)) ^ (j2 & j3);
    }

    public static long Sum0(long j) {
        return ((j >>> 39) | (j << 25)) ^ (((j << 36) | (j >>> 28)) ^ ((j << 30) | (j >>> 34)));
    }

    public static long Sum1(long j) {
        return ((j >>> 41) | (j << 23)) ^ (((j << 50) | (j >>> 14)) ^ ((j << 46) | (j >>> 18)));
    }

    @Override // com.android.org.bouncycastle.util.Memoable
    public abstract /* synthetic */ Memoable copy();

    public final void copyIn(LongDigest longDigest) {
        byte[] bArr = longDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = longDigest.xBufOff;
        this.byteCount1 = longDigest.byteCount1;
        this.byteCount2 = longDigest.byteCount2;
        this.H1 = longDigest.H1;
        this.H2 = longDigest.H2;
        this.H3 = longDigest.H3;
        this.H4 = longDigest.H4;
        this.H5 = longDigest.H5;
        this.H6 = longDigest.H6;
        this.H7 = longDigest.H7;
        this.H8 = longDigest.H8;
        long[] jArr = this.W;
        long[] jArr2 = longDigest.W;
        System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
        this.wOff = longDigest.wOff;
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i);

    public void finish() {
        long j = this.byteCount1;
        if (j > 2305843009213693951L) {
            this.byteCount2 += j >>> 61;
            this.byteCount1 = j & 2305843009213693951L;
        }
        long j2 = this.byteCount1 << 3;
        long j3 = this.byteCount2;
        update(Byte.MIN_VALUE);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        if (this.wOff > 14) {
            processBlock();
        }
        long[] jArr = this.W;
        jArr[14] = j3;
        jArr[15] = j2;
        processBlock();
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // com.android.org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 128;
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ int getDigestSize();

    public final void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        Pack.intToBigEndian(bArr, this.xBufOff, 8);
        Pack.longToBigEndian(this.byteCount1, bArr, 12);
        Pack.longToBigEndian(this.byteCount2, bArr, 20);
        Pack.longToBigEndian(this.H1, bArr, 28);
        Pack.longToBigEndian(this.H2, bArr, 36);
        Pack.longToBigEndian(this.H3, bArr, 44);
        Pack.longToBigEndian(this.H4, bArr, 52);
        Pack.longToBigEndian(this.H5, bArr, 60);
        Pack.longToBigEndian(this.H6, bArr, 68);
        Pack.longToBigEndian(this.H7, bArr, 76);
        Pack.longToBigEndian(this.H8, bArr, 84);
        Pack.intToBigEndian(bArr, this.wOff, 92);
        for (int i = 0; i < this.wOff; i++) {
            Pack.longToBigEndian(this.W[i], bArr, (i * 8) + 96);
        }
    }

    public final void processBlock() {
        long[] jArr;
        long j = this.byteCount1;
        if (j > 2305843009213693951L) {
            this.byteCount2 += j >>> 61;
            this.byteCount1 = j & 2305843009213693951L;
        }
        int i = 16;
        while (true) {
            jArr = this.W;
            if (i > 79) {
                break;
            }
            long j2 = jArr[i - 2];
            long j3 = ((j2 >>> 6) ^ (((j2 << 45) | (j2 >>> 19)) ^ ((j2 << 3) | (j2 >>> 61)))) + jArr[i - 7];
            long j4 = jArr[i - 15];
            jArr[i] = j3 + ((((j4 >>> 8) | (j4 << 56)) ^ ((j4 << 63) | (j4 >>> 1))) ^ (j4 >>> 7)) + jArr[i - 16];
            i++;
        }
        long j5 = this.H1;
        long j6 = this.H2;
        long j7 = this.H3;
        long j8 = this.H4;
        long j9 = this.H5;
        long j10 = this.H6;
        long j11 = this.H7;
        long j12 = j10;
        long j13 = this.H8;
        int i2 = 0;
        int i3 = 0;
        long j14 = j7;
        long j15 = j9;
        long j16 = j6;
        long j17 = j8;
        long j18 = j5;
        while (i2 < 10) {
            long Sum1 = Sum1(j15) + Ch(j15, j12, j11);
            long[] jArr2 = K;
            int i4 = i3 + 1;
            long j19 = Sum1 + jArr2[i3] + jArr[i3] + j13;
            long j20 = j17 + j19;
            long Sum0 = Sum0(j18) + Maj(j18, j16, j14) + j19;
            int i5 = i3 + 2;
            long Sum12 = j11 + Sum1(j20) + Ch(j20, j15, j12) + jArr2[i4] + jArr[i4];
            long j21 = j14 + Sum12;
            long Sum02 = Sum0(Sum0) + Maj(Sum0, j18, j16) + Sum12;
            int i6 = i3 + 3;
            long Sum13 = Sum1(j21) + Ch(j21, j20, j15) + jArr2[i5] + jArr[i5] + j12;
            long j22 = j16 + Sum13;
            long Sum03 = Sum0(Sum02) + Maj(Sum02, Sum0, j18) + Sum13;
            int i7 = i3 + 4;
            long Sum14 = Sum1(j22) + Ch(j22, j21, j20) + jArr2[i6] + jArr[i6] + j15;
            long j23 = j18 + Sum14;
            long Sum04 = Sum0(Sum03) + Maj(Sum03, Sum02, Sum0) + Sum14;
            int i8 = i3 + 5;
            long Sum15 = Sum1(j23) + Ch(j23, j22, j21) + jArr2[i7] + jArr[i7] + j20;
            j13 = Sum0 + Sum15;
            long Sum05 = Sum0(Sum04) + Maj(Sum04, Sum03, Sum02) + Sum15;
            int i9 = i3 + 6;
            long Sum16 = Sum1(j13) + Ch(j13, j23, j22) + jArr2[i8] + jArr[i8] + j21;
            j11 = Sum02 + Sum16;
            j14 = Sum0(Sum05) + Maj(Sum05, Sum04, Sum03) + Sum16;
            int i10 = i3 + 7;
            long Sum17 = Sum1(j11) + Ch(j11, j13, j23) + jArr2[i9] + jArr[i9] + j22;
            j12 = Sum03 + Sum17;
            j16 = Sum0(j14) + Maj(j14, Sum05, Sum04) + Sum17;
            i3 += 8;
            long Sum18 = Sum1(j12) + Ch(j12, j11, j13) + jArr2[i10] + jArr[i10] + j23;
            long Sum06 = Sum0(j16) + Maj(j16, j14, Sum05) + Sum18;
            i2++;
            j15 = Sum04 + Sum18;
            j18 = Sum06;
            j17 = Sum05;
        }
        this.H1 += j18;
        this.H2 += j16;
        this.H3 += j14;
        this.H4 += j17;
        this.H5 += j15;
        this.H6 += j12;
        this.H7 += j11;
        this.H8 += j13;
        this.wOff = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            jArr[i11] = 0;
        }
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void reset() {
        this.byteCount1 = 0L;
        this.byteCount2 = 0L;
        int i = 0;
        this.xBufOff = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = 0;
            i2++;
        }
        this.wOff = 0;
        while (true) {
            long[] jArr = this.W;
            if (i == jArr.length) {
                return;
            }
            jArr[i] = 0;
            i++;
        }
    }

    @Override // com.android.org.bouncycastle.util.Memoable
    public abstract /* synthetic */ void reset(Memoable memoable);

    public final void restoreState(byte[] bArr) {
        int bigEndianToInt = Pack.bigEndianToInt(bArr, 8);
        this.xBufOff = bigEndianToInt;
        System.arraycopy(bArr, 0, this.xBuf, 0, bigEndianToInt);
        this.byteCount1 = Pack.bigEndianToLong(bArr, 12);
        this.byteCount2 = Pack.bigEndianToLong(bArr, 20);
        this.H1 = Pack.bigEndianToLong(bArr, 28);
        this.H2 = Pack.bigEndianToLong(bArr, 36);
        this.H3 = Pack.bigEndianToLong(bArr, 44);
        this.H4 = Pack.bigEndianToLong(bArr, 52);
        this.H5 = Pack.bigEndianToLong(bArr, 60);
        this.H6 = Pack.bigEndianToLong(bArr, 68);
        this.H7 = Pack.bigEndianToLong(bArr, 76);
        this.H8 = Pack.bigEndianToLong(bArr, 84);
        this.wOff = Pack.bigEndianToInt(bArr, 92);
        for (int i = 0; i < this.wOff; i++) {
            this.W[i] = Pack.bigEndianToLong(bArr, (i * 8) + 96);
        }
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void update(byte b) {
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        byte[] bArr = this.xBuf;
        bArr[i] = b;
        if (i2 == bArr.length) {
            this.W[this.wOff] = Pack.bigEndianToLong(bArr, 0);
            int i3 = this.wOff + 1;
            this.wOff = i3;
            if (i3 == 16) {
                processBlock();
            }
            this.xBufOff = 0;
        }
        this.byteCount1++;
    }

    public LongDigest(LongDigest longDigest) {
        this.xBuf = new byte[8];
        this.W = new long[80];
        copyIn(longDigest);
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i, int i2) {
        while (this.xBufOff != 0 && i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
        while (true) {
            byte[] bArr2 = this.xBuf;
            if (i2 <= bArr2.length) {
                break;
            }
            this.W[this.wOff] = Pack.bigEndianToLong(bArr, i);
            int i3 = this.wOff + 1;
            this.wOff = i3;
            if (i3 == 16) {
                processBlock();
            }
            i += bArr2.length;
            i2 -= bArr2.length;
            this.byteCount1 += bArr2.length;
        }
        while (i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
    }
}
