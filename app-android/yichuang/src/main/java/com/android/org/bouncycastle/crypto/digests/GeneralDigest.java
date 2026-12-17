package com.android.org.bouncycastle.crypto.digests;

import com.android.org.bouncycastle.crypto.ExtendedDigest;
import com.android.org.bouncycastle.util.Memoable;
import com.android.org.bouncycastle.util.Pack;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class GeneralDigest implements ExtendedDigest, Memoable {
    public long byteCount;
    public final byte[] xBuf;
    public int xBufOff;

    public GeneralDigest() {
        this.xBuf = new byte[4];
        this.xBufOff = 0;
    }

    @Override // com.android.org.bouncycastle.util.Memoable
    public abstract /* synthetic */ Memoable copy();

    public final void copyIn(GeneralDigest generalDigest) {
        byte[] bArr = generalDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = generalDigest.xBufOff;
        this.byteCount = generalDigest.byteCount;
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ int doFinal(byte[] bArr, int i);

    public void finish() {
        long j = this.byteCount << 3;
        update(Byte.MIN_VALUE);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processLength(j);
        processBlock();
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ String getAlgorithmName();

    @Override // com.android.org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public abstract /* synthetic */ int getDigestSize();

    public final void populateState(byte[] bArr) {
        System.arraycopy(this.xBuf, 0, bArr, 0, this.xBufOff);
        Pack.intToBigEndian(bArr, this.xBufOff, 4);
        Pack.longToBigEndian(this.byteCount, bArr, 8);
    }

    public abstract void processBlock();

    public abstract void processLength(long j);

    public abstract void processWord(byte[] bArr, int i);

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i >= bArr.length) {
                return;
            }
            bArr[i] = 0;
            i++;
        }
    }

    @Override // com.android.org.bouncycastle.util.Memoable
    public abstract /* synthetic */ void reset(Memoable memoable);

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void update(byte b) {
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        byte[] bArr = this.xBuf;
        bArr[i] = b;
        if (i2 == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    public GeneralDigest(GeneralDigest generalDigest) {
        this.xBuf = new byte[4];
        copyIn(generalDigest);
    }

    @Override // com.android.org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i, int i2) {
        int i3 = 0;
        int max = Math.max(0, i2);
        int i4 = this.xBufOff;
        byte[] bArr2 = this.xBuf;
        if (i4 != 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= max) {
                    i3 = i5;
                    break;
                }
                int i6 = this.xBufOff;
                int i7 = i6 + 1;
                this.xBufOff = i7;
                int i8 = i5 + 1;
                bArr2[i6] = bArr[i5 + i];
                if (i7 == 4) {
                    processWord(bArr2, 0);
                    this.xBufOff = 0;
                    i3 = i8;
                    break;
                }
                i5 = i8;
            }
        }
        int i9 = ((max - i3) & (-4)) + i3;
        while (i3 < i9) {
            processWord(bArr, i + i3);
            i3 += 4;
        }
        while (i3 < max) {
            int i10 = this.xBufOff;
            this.xBufOff = i10 + 1;
            bArr2[i10] = bArr[i3 + i];
            i3++;
        }
        this.byteCount += max;
    }

    public GeneralDigest(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        this.xBuf = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this.xBufOff = Pack.bigEndianToInt(bArr, 4);
        this.byteCount = Pack.bigEndianToLong(bArr, 8);
    }
}
