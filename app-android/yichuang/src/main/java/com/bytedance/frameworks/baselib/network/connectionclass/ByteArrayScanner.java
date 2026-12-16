package com.bytedance.frameworks.baselib.network.connectionclass;

import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class ByteArrayScanner {
    private int mCurrentOffset;
    private byte[] mData;
    private char mDelimiter;
    private boolean mDelimiterSet;
    private int mTotalLength;

    ByteArrayScanner() {
    }

    private int advance() throws NoSuchElementException {
        int i;
        int i2;
        throwIfNotReset();
        throwIfDelimiterNotSet();
        int i3 = this.mTotalLength;
        int i4 = this.mCurrentOffset;
        if (i3 <= i4) {
            throw new NoSuchElementException("Reading past end of input stream at " + this.mCurrentOffset + ".");
        }
        int indexOf = indexOf(this.mData, i4, i3, this.mDelimiter);
        if (indexOf == -1) {
            i2 = this.mTotalLength;
            i = i2 - this.mCurrentOffset;
        } else {
            i = indexOf - this.mCurrentOffset;
            i2 = indexOf + 1;
        }
        this.mCurrentOffset = i2;
        return i;
    }

    private static int indexOf(byte[] bArr, int i, int i2, char c) {
        while (i < i2) {
            if (bArr[i] == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private static int parseInt(byte[] bArr, int i, int i2) throws NumberFormatException {
        int i3 = 0;
        while (i < i2) {
            int i4 = i + 1;
            int i5 = bArr[i] - 48;
            if (i5 < 0 || i5 > 9) {
                StringBuilder sb = new StringBuilder();
                sb.append("Invalid int in buffer at ");
                sb.append(i4 - 1);
                sb.append(".");
                throw new NumberFormatException(sb.toString());
            }
            i3 = (i3 * 10) + i5;
            i = i4;
        }
        return i3;
    }

    private void throwIfDelimiterNotSet() {
        if (!this.mDelimiterSet) {
            throw new IllegalStateException("Must call useDelimiter first");
        }
    }

    private void throwIfNotReset() {
        if (this.mData == null) {
            throw new IllegalStateException("Must call reset first");
        }
    }

    public int nextInt() throws NoSuchElementException {
        throwIfNotReset();
        throwIfDelimiterNotSet();
        int i = this.mCurrentOffset;
        return parseInt(this.mData, i, advance() + i);
    }

    public String nextString() throws NoSuchElementException {
        throwIfNotReset();
        throwIfDelimiterNotSet();
        return new String(this.mData, this.mCurrentOffset, advance());
    }

    public boolean nextStringEquals(String str) throws NoSuchElementException {
        int i = this.mCurrentOffset;
        if (str.length() != advance()) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) != this.mData[i]) {
                return false;
            }
            i++;
        }
        return true;
    }

    public ByteArrayScanner reset(byte[] bArr, int i) {
        this.mData = bArr;
        this.mCurrentOffset = 0;
        this.mTotalLength = i;
        this.mDelimiterSet = false;
        return this;
    }

    public void skip() throws NoSuchElementException {
        throwIfNotReset();
        throwIfDelimiterNotSet();
        advance();
    }

    public ByteArrayScanner useDelimiter(char c) {
        throwIfNotReset();
        this.mDelimiter = c;
        this.mDelimiterSet = true;
        return this;
    }
}
