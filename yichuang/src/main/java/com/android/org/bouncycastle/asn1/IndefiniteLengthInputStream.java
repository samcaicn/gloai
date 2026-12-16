package com.android.org.bouncycastle.asn1;

import java.io.EOFException;
import java.io.InputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class IndefiniteLengthInputStream extends LimitedInputStream {
    public int _b1;
    public int _b2;
    public boolean _eofOn00;
    public boolean _eofReached;

    public IndefiniteLengthInputStream(InputStream inputStream, int i) {
        super(inputStream, i);
        this._eofReached = false;
        this._eofOn00 = true;
        this._b1 = inputStream.read();
        int read = inputStream.read();
        this._b2 = read;
        if (read >= 0) {
            checkForEof();
            return;
        }
        throw new EOFException();
    }

    public final boolean checkForEof() {
        if (!this._eofReached && this._eofOn00 && this._b1 == 0 && this._b2 == 0) {
            this._eofReached = true;
            setParentEofDetect();
        }
        return this._eofReached;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (!this._eofOn00 && i2 >= 3) {
            if (this._eofReached) {
                return -1;
            }
            int read = this._in.read(bArr, i + 2, i2 - 2);
            if (read >= 0) {
                bArr[i] = (byte) this._b1;
                bArr[i + 1] = (byte) this._b2;
                this._b1 = this._in.read();
                int read2 = this._in.read();
                this._b2 = read2;
                if (read2 >= 0) {
                    return read + 2;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }
        return super.read(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (checkForEof()) {
            return -1;
        }
        int read = this._in.read();
        if (read >= 0) {
            int i = this._b1;
            this._b1 = this._b2;
            this._b2 = read;
            return i;
        }
        throw new EOFException();
    }
}
