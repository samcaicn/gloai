package java.math;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class MutableBigInteger {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int KNUTH_POW2_THRESH_LEN = 6;
    static final int KNUTH_POW2_THRESH_ZEROS = 3;
    static final MutableBigInteger ONE = new MutableBigInteger(1);
    int intLen;
    int offset;
    int[] value;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger() {
        this.offset = 0;
        this.value = new int[1];
        this.intLen = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger(int val) {
        this.offset = 0;
        this.value = new int[1];
        this.intLen = 1;
        this.value[0] = val;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger(int[] val) {
        this.offset = 0;
        this.value = val;
        this.intLen = val.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger(BigInteger b) {
        this.offset = 0;
        this.intLen = b.mag.length;
        this.value = Arrays.copyOf(b.mag, this.intLen);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger(MutableBigInteger val) {
        this.offset = 0;
        this.intLen = val.intLen;
        this.value = Arrays.copyOfRange(val.value, val.offset, val.offset + this.intLen);
    }

    private void ones(int n) {
        if (n > this.value.length) {
            this.value = new int[n];
        }
        Arrays.fill(this.value, -1);
        this.offset = 0;
        this.intLen = n;
    }

    private int[] getMagnitudeArray() {
        if (this.offset > 0 || this.value.length != this.intLen) {
            int[] tmp = Arrays.copyOfRange(this.value, this.offset, this.offset + this.intLen);
            Arrays.fill(this.value, 0);
            this.offset = 0;
            this.intLen = tmp.length;
            this.value = tmp;
        }
        return this.value;
    }

    private long toLong() {
        if (this.intLen == 0) {
            return 0L;
        }
        long d = this.value[this.offset] & 4294967295L;
        if (this.intLen != 2) {
            return d;
        }
        return (4294967295L & this.value[this.offset + 1]) | (d << 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger toBigInteger(int sign) {
        if (this.intLen == 0 || sign == 0) {
            return BigInteger.ZERO;
        }
        return new BigInteger(getMagnitudeArray(), sign);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigInteger toBigInteger() {
        normalize();
        return toBigInteger(!isZero() ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BigDecimal toBigDecimal(int sign, int scale) {
        if (this.intLen == 0 || sign == 0) {
            return BigDecimal.zeroValueOf(scale);
        }
        int[] mag = getMagnitudeArray();
        int len = mag.length;
        int d = mag[0];
        if (len > 2 || (d < 0 && len == 2)) {
            return new BigDecimal(new BigInteger(mag, sign), Long.MIN_VALUE, scale, 0);
        }
        long v = len == 2 ? ((d & 4294967295L) << 32) | (mag[1] & 4294967295L) : d & 4294967295L;
        return BigDecimal.valueOf(sign == -1 ? -v : v, scale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long toCompactValue(int sign) {
        if (this.intLen == 0 || sign == 0) {
            return 0L;
        }
        int[] mag = getMagnitudeArray();
        int len = mag.length;
        int d = mag[0];
        if (len <= 2) {
            if (d < 0 && len == 2) {
                return Long.MIN_VALUE;
            }
            long v = len == 2 ? ((d & 4294967295L) << 32) | (mag[1] & 4294967295L) : d & 4294967295L;
            return sign == -1 ? -v : v;
        }
        return Long.MIN_VALUE;
    }

    void clear() {
        this.intLen = 0;
        this.offset = 0;
        int n = this.value.length;
        for (int index = 0; index < n; index++) {
            this.value[index] = 0;
        }
    }

    void reset() {
        this.intLen = 0;
        this.offset = 0;
    }

    final int compare(MutableBigInteger b) {
        int blen = b.intLen;
        if (this.intLen < blen) {
            return -1;
        }
        if (this.intLen > blen) {
            return 1;
        }
        int[] bval = b.value;
        int i = this.offset;
        int j = b.offset;
        while (i < this.intLen + this.offset) {
            int b1 = this.value[i] - 2147483648;
            int b2 = bval[j] - 2147483648;
            if (b1 < b2) {
                return -1;
            }
            if (b1 > b2) {
                return 1;
            }
            i++;
            j++;
        }
        return 0;
    }

    private int compareShifted(MutableBigInteger b, int ints) {
        int blen = b.intLen;
        int alen = this.intLen - ints;
        if (alen < blen) {
            return -1;
        }
        if (alen > blen) {
            return 1;
        }
        int[] bval = b.value;
        int i = this.offset;
        int j = b.offset;
        while (i < this.offset + alen) {
            int b1 = this.value[i] - 2147483648;
            int b2 = bval[j] - 2147483648;
            if (b1 < b2) {
                return -1;
            }
            if (b1 > b2) {
                return 1;
            }
            i++;
            j++;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int compareHalf(MutableBigInteger b) {
        int blen = b.intLen;
        int len = this.intLen;
        if (len <= 0) {
            return blen <= 0 ? 0 : -1;
        }
        if (len > blen) {
            return 1;
        }
        if (len < blen - 1) {
            return -1;
        }
        int[] bval = b.value;
        int bstart = 0;
        int carry = 0;
        if (len != blen) {
            if (bval[0] != 1) {
                return -1;
            }
            bstart = 0 + 1;
            carry = Integer.MIN_VALUE;
        }
        int[] val = this.value;
        int i = this.offset;
        int bv = bstart;
        while (i < this.offset + len) {
            int j = bv + 1;
            int bv2 = bval[bv];
            long hb = ((bv2 >>> 1) + carry) & 4294967295L;
            int i2 = i + 1;
            long v = val[i] & 4294967295L;
            if (v != hb) {
                return v < hb ? -1 : 1;
            }
            carry = (bv2 & 1) << 31;
            bv = j;
            i = i2;
        }
        return carry == 0 ? 0 : -1;
    }

    private final int getLowestSetBit() {
        if (this.intLen == 0) {
            return -1;
        }
        int j = this.intLen - 1;
        while (j > 0 && this.value[this.offset + j] == 0) {
            j--;
        }
        int b = this.value[this.offset + j];
        if (b == 0) {
            return -1;
        }
        return (((this.intLen - 1) - j) << 5) + Integer.numberOfTrailingZeros(b);
    }

    private final int getInt(int index) {
        return this.value[this.offset + index];
    }

    private final long getLong(int index) {
        return this.value[this.offset + index] & 4294967295L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void normalize() {
        if (this.intLen == 0) {
            this.offset = 0;
            return;
        }
        int index = this.offset;
        if (this.value[index] != 0) {
            return;
        }
        int indexBound = this.intLen + index;
        do {
            index++;
            if (index >= indexBound) {
                break;
            }
        } while (this.value[index] == 0);
        int numZeros = index - this.offset;
        this.intLen -= numZeros;
        this.offset = this.intLen != 0 ? this.offset + numZeros : 0;
    }

    private final void ensureCapacity(int len) {
        if (this.value.length < len) {
            this.value = new int[len];
            this.offset = 0;
            this.intLen = len;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] toIntArray() {
        int[] result = new int[this.intLen];
        for (int i = 0; i < this.intLen; i++) {
            result[i] = this.value[this.offset + i];
        }
        return result;
    }

    void setInt(int index, int val) {
        this.value[this.offset + index] = val;
    }

    void setValue(int[] val, int length) {
        this.value = val;
        this.intLen = length;
        this.offset = 0;
    }

    void copyValue(MutableBigInteger src) {
        int len = src.intLen;
        if (this.value.length < len) {
            this.value = new int[len];
        }
        System.arraycopy((Object) src.value, src.offset, (Object) this.value, 0, len);
        this.intLen = len;
        this.offset = 0;
    }

    void copyValue(int[] val) {
        int len = val.length;
        if (this.value.length < len) {
            this.value = new int[len];
        }
        System.arraycopy((Object) val, 0, (Object) this.value, 0, len);
        this.intLen = len;
        this.offset = 0;
    }

    boolean isOne() {
        if (this.intLen == 1 && this.value[this.offset] == 1) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isZero() {
        if (this.intLen == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    boolean isEven() {
        if (this.intLen == 0 || (this.value[(this.offset + this.intLen) - 1] & 1) == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isOdd() {
        if (!isZero() && (this.value[(this.offset + this.intLen) - 1] & 1) == 1) {
            return true;
        }
        return $assertionsDisabled;
    }

    boolean isNormal() {
        if (this.intLen + this.offset > this.value.length) {
            return $assertionsDisabled;
        }
        if (this.intLen != 0 && this.value[this.offset] == 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    public String toString() {
        BigInteger b = toBigInteger(1);
        return b.toString();
    }

    void safeRightShift(int n) {
        if (n / 32 >= this.intLen) {
            reset();
        } else {
            rightShift(n);
        }
    }

    void rightShift(int n) {
        if (this.intLen == 0) {
            return;
        }
        int nInts = n >>> 5;
        int nBits = n & 31;
        this.intLen -= nInts;
        if (nBits == 0) {
            return;
        }
        int bitsInHighWord = BigInteger.bitLengthForInt(this.value[this.offset]);
        if (nBits >= bitsInHighWord) {
            primitiveLeftShift(32 - nBits);
            this.intLen--;
        } else {
            primitiveRightShift(nBits);
        }
    }

    void safeLeftShift(int n) {
        if (n > 0) {
            leftShift(n);
        }
    }

    void leftShift(int n) {
        if (this.intLen == 0) {
            return;
        }
        int nInts = n >>> 5;
        int nBits = n & 31;
        int bitsInHighWord = BigInteger.bitLengthForInt(this.value[this.offset]);
        if (n <= 32 - bitsInHighWord) {
            primitiveLeftShift(nBits);
            return;
        }
        int newLen = this.intLen + nInts + 1;
        if (nBits <= 32 - bitsInHighWord) {
            newLen--;
        }
        if (this.value.length < newLen) {
            int[] result = new int[newLen];
            for (int i = 0; i < this.intLen; i++) {
                result[i] = this.value[this.offset + i];
            }
            setValue(result, newLen);
        } else if (this.value.length - this.offset >= newLen) {
            for (int i2 = 0; i2 < newLen - this.intLen; i2++) {
                this.value[this.offset + this.intLen + i2] = 0;
            }
        } else {
            for (int i3 = 0; i3 < this.intLen; i3++) {
                this.value[i3] = this.value[this.offset + i3];
            }
            for (int i4 = this.intLen; i4 < newLen; i4++) {
                this.value[i4] = 0;
            }
            this.offset = 0;
        }
        this.intLen = newLen;
        if (nBits == 0) {
            return;
        }
        if (nBits <= 32 - bitsInHighWord) {
            primitiveLeftShift(nBits);
        } else {
            primitiveRightShift(32 - nBits);
        }
    }

    private int divadd(int[] a, int[] result, int offset) {
        long carry = 0;
        for (int j = a.length - 1; j >= 0; j--) {
            long sum = (a[j] & 4294967295L) + (4294967295L & result[j + offset]) + carry;
            result[j + offset] = (int) sum;
            carry = sum >>> 32;
        }
        int j2 = (int) carry;
        return j2;
    }

    private int mulsub(int[] q, int[] a, int x, int len, int offset) {
        long xLong = x & 4294967295L;
        long carry = 0;
        int offset2 = offset + len;
        int j = len - 1;
        while (j >= 0) {
            long product = ((a[j] & 4294967295L) * xLong) + carry;
            long difference = q[offset2] - product;
            int offset3 = offset2 - 1;
            q[offset2] = (int) difference;
            carry = (product >>> 32) + ((difference & 4294967295L) > (((long) (~((int) product))) & 4294967295L) ? 1 : 0);
            j--;
            offset2 = offset3;
            xLong = xLong;
        }
        return (int) carry;
    }

    private int mulsubBorrow(int[] q, int[] a, int x, int len, int offset) {
        long xLong = x & 4294967295L;
        long carry = 0;
        int offset2 = offset + len;
        int j = len - 1;
        while (j >= 0) {
            long product = ((a[j] & 4294967295L) * xLong) + carry;
            long difference = q[offset2] - product;
            carry = (product >>> 32) + ((difference & 4294967295L) > (((long) (~((int) product))) & 4294967295L) ? 1 : 0);
            j--;
            offset2--;
            xLong = xLong;
        }
        return (int) carry;
    }

    private final void primitiveRightShift(int n) {
        int[] val = this.value;
        int n2 = 32 - n;
        int i = (this.offset + this.intLen) - 1;
        int c = val[i];
        while (i > this.offset) {
            int b = c;
            c = val[i - 1];
            val[i] = (c << n2) | (b >>> n);
            i--;
        }
        int i2 = this.offset;
        val[i2] = val[i2] >>> n;
    }

    private final void primitiveLeftShift(int n) {
        int[] val = this.value;
        int n2 = 32 - n;
        int i = this.offset;
        int c = val[i];
        int m = (this.intLen + i) - 1;
        while (i < m) {
            int b = c;
            c = val[i + 1];
            val[i] = (b << n) | (c >>> n2);
            i++;
        }
        int i2 = (this.offset + this.intLen) - 1;
        val[i2] = val[i2] << n;
    }

    private BigInteger getLower(int n) {
        if (isZero()) {
            return BigInteger.ZERO;
        }
        if (this.intLen < n) {
            return toBigInteger(1);
        }
        int len = n;
        while (len > 0 && this.value[(this.offset + this.intLen) - len] == 0) {
            len--;
        }
        int sign = len <= 0 ? 0 : 1;
        return new BigInteger(Arrays.copyOfRange(this.value, (this.offset + this.intLen) - len, this.offset + this.intLen), sign);
    }

    private void keepLower(int n) {
        if (this.intLen >= n) {
            this.offset += this.intLen - n;
            this.intLen = n;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(MutableBigInteger addend) {
        int rstart = this.intLen;
        int y = addend.intLen;
        int resultLen = this.intLen > addend.intLen ? this.intLen : addend.intLen;
        int[] result = this.value.length < resultLen ? new int[resultLen] : this.value;
        int rstart2 = result.length - 1;
        long carry = 0;
        while (rstart > 0 && y > 0) {
            int x = rstart - 1;
            long sum = (this.value[this.offset + x] & 4294967295L) + (addend.value[addend.offset + r3] & 4294967295L) + carry;
            result[rstart2] = (int) sum;
            carry = sum >>> 32;
            rstart2--;
            rstart = x;
            y--;
        }
        while (rstart > 0) {
            rstart--;
            if (carry != 0 || result != this.value || rstart2 != this.offset + rstart) {
                long sum2 = (this.value[this.offset + rstart] & 4294967295L) + carry;
                result[rstart2] = (int) sum2;
                carry = sum2 >>> 32;
                rstart2--;
            } else {
                return;
            }
        }
        while (y > 0) {
            y--;
            long sum3 = (addend.value[addend.offset + y] & 4294967295L) + carry;
            result[rstart2] = (int) sum3;
            carry = sum3 >>> 32;
            rstart2--;
        }
        if (carry > 0) {
            resultLen++;
            if (result.length < resultLen) {
                int[] temp = new int[resultLen];
                System.arraycopy((Object) result, 0, (Object) temp, 1, result.length);
                temp[0] = 1;
                result = temp;
            } else {
                int i = rstart2 - 1;
                result[rstart2] = 1;
            }
        }
        this.value = result;
        this.intLen = resultLen;
        this.offset = result.length - resultLen;
    }

    void addShifted(MutableBigInteger addend, int n) {
        long j;
        if (addend.isZero()) {
            return;
        }
        int x = this.intLen;
        int y = addend.intLen + n;
        int resultLen = this.intLen > y ? this.intLen : y;
        int[] result = this.value.length < resultLen ? new int[resultLen] : this.value;
        int rstart = result.length - 1;
        long carry = 0;
        while (true) {
            j = 4294967295L;
            if (x <= 0 || y <= 0) {
                break;
            }
            x--;
            y--;
            int bval = addend.offset + y < addend.value.length ? addend.value[addend.offset + y] : 0;
            long sum = (this.value[this.offset + x] & 4294967295L) + (bval & 4294967295L) + carry;
            result[rstart] = (int) sum;
            carry = sum >>> 32;
            rstart--;
        }
        long carry2 = carry;
        while (x > 0) {
            x--;
            if (carry2 != 0 || result != this.value || rstart != this.offset + x) {
                long sum2 = (this.value[this.offset + x] & 4294967295L) + carry2;
                result[rstart] = (int) sum2;
                carry2 = sum2 >>> 32;
                rstart--;
            } else {
                return;
            }
        }
        while (y > 0) {
            y--;
            int bval2 = addend.offset + y < addend.value.length ? addend.value[addend.offset + y] : 0;
            long sum3 = (bval2 & j) + carry2;
            result[rstart] = (int) sum3;
            carry2 = sum3 >>> 32;
            rstart--;
            j = 4294967295L;
        }
        if (carry2 > 0) {
            resultLen++;
            if (result.length < resultLen) {
                int[] temp = new int[resultLen];
                System.arraycopy((Object) result, 0, (Object) temp, 1, result.length);
                temp[0] = 1;
                result = temp;
            } else {
                int i = rstart - 1;
                result[rstart] = 1;
            }
        }
        this.value = result;
        this.intLen = resultLen;
        this.offset = result.length - resultLen;
    }

    void addDisjoint(MutableBigInteger addend, int n) {
        int[] result;
        if (addend.isZero()) {
            return;
        }
        int x = this.intLen;
        int y = addend.intLen + n;
        int resultLen = this.intLen > y ? this.intLen : y;
        if (this.value.length < resultLen) {
            result = new int[resultLen];
        } else {
            result = this.value;
            Arrays.fill(this.value, this.offset + this.intLen, this.value.length, 0);
        }
        int rstart = result.length - 1;
        System.arraycopy((Object) this.value, this.offset, (Object) result, (rstart + 1) - x, x);
        int y2 = y - x;
        int rstart2 = rstart - x;
        int len = Math.min(y2, addend.value.length - addend.offset);
        System.arraycopy((Object) addend.value, addend.offset, (Object) result, (rstart2 + 1) - y2, len);
        for (int i = ((rstart2 + 1) - y2) + len; i < rstart2 + 1; i++) {
            result[i] = 0;
        }
        this.value = result;
        this.intLen = resultLen;
        this.offset = result.length - resultLen;
    }

    void addLower(MutableBigInteger addend, int n) {
        MutableBigInteger a = new MutableBigInteger(addend);
        if (a.offset + a.intLen >= n) {
            a.offset = (a.offset + a.intLen) - n;
            a.intLen = n;
        }
        a.normalize();
        add(a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int subtract(MutableBigInteger b) {
        MutableBigInteger a = this;
        int[] result = this.value;
        MutableBigInteger b2 = b;
        int sign = a.compare(b2);
        if (sign == 0) {
            reset();
            return 0;
        }
        if (sign < 0) {
            a = b;
            b2 = a;
        }
        int resultLen = a.intLen;
        if (result.length < resultLen) {
            result = new int[resultLen];
        }
        long diff = 0;
        int x = a.intLen;
        int y = b2.intLen;
        int rstart = result.length - 1;
        while (y > 0) {
            x--;
            y--;
            diff = ((a.value[a.offset + x] & 4294967295L) - (b2.value[b2.offset + y] & 4294967295L)) - ((int) (-(diff >> 32)));
            result[rstart] = (int) diff;
            rstart--;
        }
        while (x > 0) {
            x--;
            diff = (a.value[a.offset + x] & 4294967295L) - ((int) (-(diff >> 32)));
            result[rstart] = (int) diff;
            rstart--;
        }
        this.value = result;
        this.intLen = resultLen;
        this.offset = this.value.length - resultLen;
        normalize();
        return sign;
    }

    private int difference(MutableBigInteger b) {
        MutableBigInteger a = this;
        int sign = a.compare(b);
        if (sign == 0) {
            return 0;
        }
        if (sign < 0) {
            a = b;
            b = a;
        }
        long diff = 0;
        int x = a.intLen;
        int y = b.intLen;
        while (y > 0) {
            x--;
            y--;
            diff = ((a.value[a.offset + x] & 4294967295L) - (4294967295L & b.value[b.offset + y])) - ((int) (-(diff >> 32)));
            a.value[a.offset + x] = (int) diff;
        }
        while (x > 0) {
            x--;
            diff = (a.value[a.offset + x] & 4294967295L) - ((int) (-(diff >> 32)));
            a.value[a.offset + x] = (int) diff;
        }
        a.normalize();
        return sign;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void multiply(MutableBigInteger y, MutableBigInteger z) {
        long j;
        MutableBigInteger mutableBigInteger = this;
        MutableBigInteger mutableBigInteger2 = y;
        int xLen = mutableBigInteger.intLen;
        int yLen = mutableBigInteger2.intLen;
        int newLen = xLen + yLen;
        if (z.value.length < newLen) {
            z.value = new int[newLen];
        }
        z.offset = 0;
        z.intLen = newLen;
        long carry = 0;
        int j2 = yLen - 1;
        int k = (yLen + xLen) - 1;
        while (true) {
            j = 4294967295L;
            if (j2 < 0) {
                break;
            }
            long product = ((mutableBigInteger2.value[mutableBigInteger2.offset + j2] & 4294967295L) * (mutableBigInteger.value[(xLen - 1) + mutableBigInteger.offset] & 4294967295L)) + carry;
            z.value[k] = (int) product;
            carry = product >>> 32;
            j2--;
            k--;
            mutableBigInteger = this;
            mutableBigInteger2 = y;
        }
        z.value[xLen - 1] = (int) carry;
        int i = xLen - 2;
        while (i >= 0) {
            long carry2 = 0;
            int j3 = yLen - 1;
            int k2 = yLen + i;
            while (j3 >= 0) {
                long product2 = ((y.value[y.offset + j3] & j) * (this.value[this.offset + i] & 4294967295L)) + (z.value[k2] & 4294967295L) + carry2;
                z.value[k2] = (int) product2;
                carry2 = product2 >>> 32;
                j3--;
                k2--;
                j = 4294967295L;
            }
            z.value[i] = (int) carry2;
            i--;
            j = j;
        }
        z.normalize();
    }

    void mul(int y, MutableBigInteger z) {
        int[] zval;
        if (y == 1) {
            z.copyValue(this);
            return;
        }
        if (y == 0) {
            z.clear();
            return;
        }
        long ylong = y & 4294967295L;
        if (z.value.length < this.intLen + 1) {
            zval = new int[this.intLen + 1];
        } else {
            zval = z.value;
        }
        long carry = 0;
        for (int i = this.intLen - 1; i >= 0; i--) {
            long product = ((this.value[this.offset + i] & 4294967295L) * ylong) + carry;
            zval[i + 1] = (int) product;
            carry = product >>> 32;
        }
        if (carry == 0) {
            z.offset = 1;
            z.intLen = this.intLen;
        } else {
            z.offset = 0;
            z.intLen = this.intLen + 1;
            zval[0] = (int) carry;
        }
        z.value = zval;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int divideOneWord(int divisor, MutableBigInteger quotient) {
        long divisorLong;
        int q;
        long divisorLong2 = divisor & 4294967295L;
        if (this.intLen == 1) {
            long dividendValue = 4294967295L & this.value[this.offset];
            int q2 = (int) (dividendValue / divisorLong2);
            int r = (int) (dividendValue - (q2 * divisorLong2));
            quotient.value[0] = q2;
            quotient.intLen = q2 == 0 ? 0 : 1;
            quotient.offset = 0;
            return r;
        }
        if (quotient.value.length < this.intLen) {
            quotient.value = new int[this.intLen];
        }
        quotient.offset = 0;
        quotient.intLen = this.intLen;
        int shift = Integer.numberOfLeadingZeros(divisor);
        int rem = this.value[this.offset];
        long remLong = rem & 4294967295L;
        if (remLong < divisorLong2) {
            quotient.value[0] = 0;
        } else {
            quotient.value[0] = (int) (remLong / divisorLong2);
            rem = (int) (remLong - (quotient.value[0] * divisorLong2));
            remLong = rem & 4294967295L;
        }
        int xlen = this.intLen;
        while (true) {
            xlen--;
            if (xlen <= 0) {
                break;
            }
            long dividendEstimate = (this.value[(this.offset + this.intLen) - xlen] & 4294967295L) | (remLong << 32);
            if (dividendEstimate >= 0) {
                q = (int) (dividendEstimate / divisorLong2);
                rem = (int) (dividendEstimate - (q * divisorLong2));
                divisorLong = divisorLong2;
            } else {
                long tmp = divWord(dividendEstimate, divisor);
                divisorLong = divisorLong2;
                int q3 = (int) (tmp & 4294967295L);
                int i = (int) (tmp >>> 32);
                q = q3;
                rem = i;
            }
            quotient.value[this.intLen - xlen] = q;
            remLong = rem & 4294967295L;
            divisorLong2 = divisorLong;
        }
        quotient.normalize();
        if (shift > 0) {
            return rem % divisor;
        }
        return rem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger divide(MutableBigInteger b, MutableBigInteger quotient) {
        return divide(b, quotient, true);
    }

    MutableBigInteger divide(MutableBigInteger b, MutableBigInteger quotient, boolean needRemainder) {
        if (b.intLen < 80 || this.intLen - b.intLen < 40) {
            return divideKnuth(b, quotient, needRemainder);
        }
        return divideAndRemainderBurnikelZiegler(b, quotient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger divideKnuth(MutableBigInteger b, MutableBigInteger quotient) {
        return divideKnuth(b, quotient, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger divideKnuth(MutableBigInteger b, MutableBigInteger quotient, boolean needRemainder) {
        int trailingZeroBits;
        if (b.intLen == 0) {
            throw new ArithmeticException("BigInteger divide by zero");
        }
        if (this.intLen == 0) {
            quotient.offset = 0;
            quotient.intLen = 0;
            if (needRemainder) {
                return new MutableBigInteger();
            }
            return null;
        }
        int cmp = compare(b);
        if (cmp < 0) {
            quotient.offset = 0;
            quotient.intLen = 0;
            if (needRemainder) {
                return new MutableBigInteger(this);
            }
            return null;
        }
        if (cmp == 0) {
            int[] iArr = quotient.value;
            quotient.intLen = 1;
            iArr[0] = 1;
            quotient.offset = 0;
            if (needRemainder) {
                return new MutableBigInteger();
            }
            return null;
        }
        quotient.clear();
        if (b.intLen == 1) {
            int r = divideOneWord(b.value[b.offset], quotient);
            if (!needRemainder) {
                return null;
            }
            if (r == 0) {
                return new MutableBigInteger();
            }
            return new MutableBigInteger(r);
        }
        if (this.intLen >= 6 && (trailingZeroBits = Math.min(getLowestSetBit(), b.getLowestSetBit())) >= 96) {
            MutableBigInteger a = new MutableBigInteger(this);
            MutableBigInteger b2 = new MutableBigInteger(b);
            a.rightShift(trailingZeroBits);
            b2.rightShift(trailingZeroBits);
            MutableBigInteger r2 = a.divideKnuth(b2, quotient);
            r2.leftShift(trailingZeroBits);
            return r2;
        }
        return divideMagnitude(b, quotient, needRemainder);
    }

    MutableBigInteger divideAndRemainderBurnikelZiegler(MutableBigInteger b, MutableBigInteger quotient) {
        int r = this.intLen;
        int s = b.intLen;
        quotient.intLen = 0;
        quotient.offset = 0;
        if (r < s) {
            return this;
        }
        int m = 1 << (32 - Integer.numberOfLeadingZeros(s / 80));
        int j = ((s + m) - 1) / m;
        int n = j * m;
        long n32 = n * 32;
        int sigma = (int) Math.max(0L, n32 - b.bitLength());
        MutableBigInteger bShifted = new MutableBigInteger(b);
        bShifted.safeLeftShift(sigma);
        MutableBigInteger aShifted = new MutableBigInteger(this);
        aShifted.safeLeftShift(sigma);
        int t = (int) ((aShifted.bitLength() + n32) / n32);
        if (t < 2) {
            t = 2;
        }
        MutableBigInteger a1 = aShifted.getBlock(t - 1, t, n);
        MutableBigInteger z = aShifted.getBlock(t - 2, t, n);
        z.addDisjoint(a1, n);
        MutableBigInteger qi = new MutableBigInteger();
        int i = t - 2;
        while (i > 0) {
            MutableBigInteger qi2 = qi;
            MutableBigInteger ri = z.divide2n1n(bShifted, qi2);
            z = aShifted.getBlock(i - 1, t, n);
            z.addDisjoint(ri, n);
            quotient.addShifted(qi2, i * n);
            i--;
            r = r;
            qi = qi2;
        }
        MutableBigInteger qi3 = qi;
        MutableBigInteger ri2 = z.divide2n1n(bShifted, qi3);
        quotient.add(qi3);
        ri2.rightShift(sigma);
        return ri2;
    }

    private MutableBigInteger divide2n1n(MutableBigInteger b, MutableBigInteger quotient) {
        int n = b.intLen;
        if (n % 2 != 0 || n < 80) {
            return divideKnuth(b, quotient);
        }
        MutableBigInteger aUpper = new MutableBigInteger(this);
        aUpper.safeRightShift((n / 2) * 32);
        keepLower(n / 2);
        MutableBigInteger q1 = new MutableBigInteger();
        MutableBigInteger r1 = aUpper.divide3n2n(b, q1);
        addDisjoint(r1, n / 2);
        MutableBigInteger r2 = divide3n2n(b, quotient);
        quotient.addDisjoint(q1, n / 2);
        return r2;
    }

    private MutableBigInteger divide3n2n(MutableBigInteger b, MutableBigInteger quotient) {
        MutableBigInteger r;
        MutableBigInteger d;
        int n = b.intLen / 2;
        MutableBigInteger a12 = new MutableBigInteger(this);
        a12.safeRightShift(n * 32);
        MutableBigInteger b1 = new MutableBigInteger(b);
        b1.safeRightShift(n * 32);
        BigInteger b2 = b.getLower(n);
        if (compareShifted(b, n) < 0) {
            r = a12.divide2n1n(b1, quotient);
            d = new MutableBigInteger(quotient.toBigInteger().multiply(b2));
        } else {
            quotient.ones(n);
            a12.add(b1);
            b1.leftShift(n * 32);
            a12.subtract(b1);
            r = a12;
            d = new MutableBigInteger(b2);
            d.leftShift(n * 32);
            d.subtract(new MutableBigInteger(b2));
        }
        r.leftShift(n * 32);
        r.addLower(this, n);
        while (r.compare(d) < 0) {
            r.add(b);
            quotient.subtract(ONE);
        }
        r.subtract(d);
        return r;
    }

    private MutableBigInteger getBlock(int index, int numBlocks, int blockLength) {
        int blockEnd;
        int blockStart = index * blockLength;
        if (blockStart >= this.intLen) {
            return new MutableBigInteger();
        }
        if (index == numBlocks - 1) {
            blockEnd = this.intLen;
        } else {
            int blockEnd2 = index + 1;
            blockEnd = blockEnd2 * blockLength;
        }
        if (blockEnd > this.intLen) {
            return new MutableBigInteger();
        }
        int[] newVal = Arrays.copyOfRange(this.value, (this.offset + this.intLen) - blockEnd, (this.offset + this.intLen) - blockStart);
        return new MutableBigInteger(newVal);
    }

    long bitLength() {
        if (this.intLen == 0) {
            return 0L;
        }
        return (this.intLen * 32) - Integer.numberOfLeadingZeros(this.value[this.offset]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long divide(long v, MutableBigInteger quotient) {
        if (v == 0) {
            throw new ArithmeticException("BigInteger divide by zero");
        }
        if (this.intLen == 0) {
            quotient.offset = 0;
            quotient.intLen = 0;
            return 0L;
        }
        if (v < 0) {
            v = -v;
        }
        int d = (int) (v >>> 32);
        quotient.clear();
        if (d == 0) {
            return divideOneWord((int) v, quotient) & 4294967295L;
        }
        return divideLongMagnitude(v, quotient).toLong();
    }

    private static void copyAndShift(int[] src, int srcFrom, int srcLen, int[] dst, int dstFrom, int shift) {
        int n2 = 32 - shift;
        int c = src[srcFrom];
        for (int i = 0; i < srcLen - 1; i++) {
            int b = c;
            srcFrom++;
            c = src[srcFrom];
            dst[dstFrom + i] = (b << shift) | (c >>> n2);
        }
        int i2 = dstFrom + srcLen;
        dst[i2 - 1] = c << shift;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.math.MutableBigInteger divideMagnitude(java.math.MutableBigInteger r34, java.math.MutableBigInteger r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.math.MutableBigInteger.divideMagnitude(java.math.MutableBigInteger, java.math.MutableBigInteger, boolean):java.math.MutableBigInteger");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.math.MutableBigInteger divideLongMagnitude(long r30, java.math.MutableBigInteger r32) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.math.MutableBigInteger.divideLongMagnitude(long, java.math.MutableBigInteger):java.math.MutableBigInteger");
    }

    private int divaddLong(int dh, int dl, int[] result, int offset) {
        result[offset + 1] = (int) ((dl & 4294967295L) + (result[offset + 1] & 4294967295L));
        long sum = (dh & 4294967295L) + (4294967295L & result[offset]) + 0;
        result[offset] = (int) sum;
        long carry = sum >>> 32;
        return (int) carry;
    }

    private int mulsubLong(int[] q, int dh, int dl, int x, int offset) {
        long xLong = x & 4294967295L;
        int offset2 = offset + 2;
        long product = (dl & 4294967295L) * xLong;
        long difference = q[offset2] - product;
        int offset3 = offset2 - 1;
        q[offset2] = (int) difference;
        long carry = (product >>> 32) + ((difference & 4294967295L) > (((long) (~((int) product))) & 4294967295L) ? 1 : 0);
        long product2 = ((dh & 4294967295L) * xLong) + carry;
        long difference2 = q[offset3] - product2;
        int i = offset3 - 1;
        q[offset3] = (int) difference2;
        long carry2 = (product2 >>> 32) + ((difference2 & 4294967295L) > (((long) (~((int) product2))) & 4294967295L) ? 1 : 0);
        return (int) carry2;
    }

    private boolean unsignedLongCompare(long one, long two) {
        if (one - Long.MIN_VALUE > Long.MIN_VALUE + two) {
            return true;
        }
        return $assertionsDisabled;
    }

    static long divWord(long n, int d) {
        long dLong = d & 4294967295L;
        if (dLong == 1) {
            return (4294967295L & ((int) n)) | (0 << 32);
        }
        long q = (n >>> 1) / (dLong >>> 1);
        long r = n - (q * dLong);
        while (r < 0) {
            r += dLong;
            q--;
        }
        while (r >= dLong) {
            r -= dLong;
            q++;
        }
        return (4294967295L & q) | (r << 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger sqrt() {
        if (isZero()) {
            return new MutableBigInteger(0);
        }
        if (this.value.length == 1 && (this.value[0] & 4294967295L) < 4) {
            return ONE;
        }
        if (bitLength() <= 63) {
            long v = new BigInteger(this.value, 1).longValueExact();
            long xk = (long) Math.floor(Math.sqrt(v));
            while (true) {
                long xk1 = ((v / xk) + xk) / 2;
                if (xk1 >= xk) {
                    return new MutableBigInteger(new int[]{(int) (xk >>> 32), (int) (4294967295L & xk)});
                }
                xk = xk1;
            }
        } else {
            int bitLength = (int) bitLength();
            if (bitLength != bitLength()) {
                throw new ArithmeticException("bitLength() integer overflow");
            }
            int shift = bitLength - 63;
            if (shift % 2 == 1) {
                shift++;
            }
            MutableBigInteger xk2 = new MutableBigInteger(this);
            xk2.rightShift(shift);
            xk2.normalize();
            double d = new BigInteger(xk2.value, 1).doubleValue();
            BigInteger bi = BigInteger.valueOf((long) Math.ceil(Math.sqrt(d)));
            MutableBigInteger xk3 = new MutableBigInteger(bi.mag);
            xk3.leftShift(shift / 2);
            MutableBigInteger xk12 = new MutableBigInteger();
            while (true) {
                divide(xk3, xk12, $assertionsDisabled);
                xk12.add(xk3);
                xk12.rightShift(1);
                if (xk12.compare(xk3) >= 0) {
                    return xk3;
                }
                xk3.copyValue(xk12);
                xk12.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger hybridGCD(MutableBigInteger b) {
        MutableBigInteger a = this;
        MutableBigInteger q = new MutableBigInteger();
        while (b.intLen != 0) {
            if (Math.abs(a.intLen - b.intLen) < 2) {
                return a.binaryGCD(b);
            }
            MutableBigInteger r = a.divide(b, q);
            a = b;
            b = r;
        }
        return a;
    }

    private MutableBigInteger binaryGCD(MutableBigInteger v) {
        MutableBigInteger u = this;
        MutableBigInteger r = new MutableBigInteger();
        int s1 = u.getLowestSetBit();
        int s2 = v.getLowestSetBit();
        int k = s1 < s2 ? s1 : s2;
        if (k != 0) {
            u.rightShift(k);
            v.rightShift(k);
        }
        boolean uOdd = k == s1;
        MutableBigInteger t = uOdd ? v : u;
        int tsign = uOdd ? -1 : 1;
        while (true) {
            int lb = t.getLowestSetBit();
            if (lb < 0) {
                break;
            }
            t.rightShift(lb);
            if (tsign > 0) {
                u = t;
            } else {
                v = t;
            }
            if (u.intLen < 2 && v.intLen < 2) {
                int x = u.value[u.offset];
                int y = v.value[v.offset];
                r.value[0] = binaryGcd(x, y);
                r.intLen = 1;
                r.offset = 0;
                if (k > 0) {
                    r.leftShift(k);
                }
                return r;
            }
            int x2 = u.difference(v);
            tsign = x2;
            if (x2 == 0) {
                break;
            }
            t = tsign >= 0 ? u : v;
        }
        if (k > 0) {
            u.leftShift(k);
        }
        return u;
    }

    static int binaryGcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        if (a == 0) {
            return b;
        }
        int aZeros = Integer.numberOfTrailingZeros(a);
        int bZeros = Integer.numberOfTrailingZeros(b);
        int a2 = a >>> aZeros;
        int b2 = b >>> bZeros;
        int t = aZeros < bZeros ? aZeros : bZeros;
        while (a2 != b2) {
            if (a2 - 2147483648 > Integer.MIN_VALUE + b2) {
                int a3 = a2 - b2;
                a2 = a3 >>> Integer.numberOfTrailingZeros(a3);
            } else {
                int b3 = b2 - a2;
                b2 = b3 >>> Integer.numberOfTrailingZeros(b3);
            }
        }
        return a2 << t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MutableBigInteger mutableModInverse(MutableBigInteger p) {
        if (p.isOdd()) {
            return modInverse(p);
        }
        if (isEven()) {
            throw new ArithmeticException("BigInteger not invertible.");
        }
        int powersOf2 = p.getLowestSetBit();
        MutableBigInteger oddMod = new MutableBigInteger(p);
        oddMod.rightShift(powersOf2);
        if (oddMod.isOne()) {
            return modInverseMP2(powersOf2);
        }
        MutableBigInteger oddPart = modInverse(oddMod);
        MutableBigInteger evenPart = modInverseMP2(powersOf2);
        MutableBigInteger y1 = modInverseBP2(oddMod, powersOf2);
        MutableBigInteger y2 = oddMod.modInverseMP2(powersOf2);
        MutableBigInteger temp1 = new MutableBigInteger();
        MutableBigInteger temp2 = new MutableBigInteger();
        MutableBigInteger result = new MutableBigInteger();
        oddPart.leftShift(powersOf2);
        oddPart.multiply(y1, result);
        evenPart.multiply(oddMod, temp1);
        temp1.multiply(y2, temp2);
        result.add(temp2);
        return result.divide(p, temp1);
    }

    MutableBigInteger modInverseMP2(int k) {
        if (isEven()) {
            throw new ArithmeticException("Non-invertible. (GCD != 1)");
        }
        if (k > 64) {
            return euclidModInverse(k);
        }
        int t = inverseMod32(this.value[(this.offset + this.intLen) - 1]);
        if (k < 33) {
            return new MutableBigInteger(k == 32 ? t : ((1 << k) - 1) & t);
        }
        long pLong = this.value[(this.offset + this.intLen) - 1] & 4294967295L;
        if (this.intLen > 1) {
            pLong |= this.value[(this.offset + this.intLen) - 2] << 32;
        }
        long tLong = 4294967295L & t;
        long tLong2 = tLong * (2 - (pLong * tLong));
        long tLong3 = k == 64 ? tLong2 : tLong2 & ((1 << k) - 1);
        MutableBigInteger result = new MutableBigInteger(new int[2]);
        result.value[0] = (int) (tLong3 >>> 32);
        result.value[1] = (int) tLong3;
        result.intLen = 2;
        result.normalize();
        return result;
    }

    static int inverseMod32(int val) {
        int t = val * (2 - (val * val));
        int t2 = t * (2 - (val * t));
        int t3 = t2 * (2 - (val * t2));
        return t3 * (2 - (val * t3));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long inverseMod64(long val) {
        long t = val * (2 - (val * val));
        long t2 = t * (2 - (val * t));
        long t3 = t2 * (2 - (val * t2));
        long t4 = t3 * (2 - (val * t3));
        return t4 * (2 - (val * t4));
    }

    static MutableBigInteger modInverseBP2(MutableBigInteger mod, int k) {
        return fixup(new MutableBigInteger(1), new MutableBigInteger(mod), k);
    }

    private MutableBigInteger modInverse(MutableBigInteger mod) {
        MutableBigInteger p = new MutableBigInteger(mod);
        MutableBigInteger f = new MutableBigInteger(this);
        MutableBigInteger g = new MutableBigInteger(p);
        SignedMutableBigInteger c = new SignedMutableBigInteger(1);
        SignedMutableBigInteger d = new SignedMutableBigInteger();
        int k = 0;
        if (f.isEven()) {
            int trailingZeros = f.getLowestSetBit();
            f.rightShift(trailingZeros);
            d.leftShift(trailingZeros);
            k = trailingZeros;
        }
        while (!f.isOne()) {
            if (f.isZero()) {
                throw new ArithmeticException("BigInteger not invertible.");
            }
            if (f.compare(g) < 0) {
                MutableBigInteger temp = f;
                f = g;
                g = temp;
                SignedMutableBigInteger sTemp = d;
                d = c;
                c = sTemp;
            }
            if (((f.value[(f.offset + f.intLen) - 1] ^ g.value[(g.offset + g.intLen) - 1]) & 3) == 0) {
                f.subtract(g);
                c.signedSubtract(d);
            } else {
                f.add(g);
                c.signedAdd(d);
            }
            int trailingZeros2 = f.getLowestSetBit();
            f.rightShift(trailingZeros2);
            d.leftShift(trailingZeros2);
            k += trailingZeros2;
        }
        if (c.compare(p) >= 0) {
            MutableBigInteger remainder = c.divide(p, new MutableBigInteger());
            c.copyValue(remainder);
        }
        if (c.sign < 0) {
            c.signedAdd(p);
        }
        return fixup(c, p, k);
    }

    static MutableBigInteger fixup(MutableBigInteger c, MutableBigInteger p, int k) {
        MutableBigInteger temp = new MutableBigInteger();
        int r = -inverseMod32(p.value[(p.offset + p.intLen) - 1]);
        int numWords = k >> 5;
        for (int i = 0; i < numWords; i++) {
            int v = c.value[(c.offset + c.intLen) - 1] * r;
            p.mul(v, temp);
            c.add(temp);
            c.intLen--;
        }
        int i2 = k & 31;
        if (i2 != 0) {
            int v2 = c.value[(c.offset + c.intLen) - 1] * r;
            p.mul(v2 & ((1 << i2) - 1), temp);
            c.add(temp);
            c.rightShift(i2);
        }
        int v3 = c.compare(p);
        if (v3 >= 0) {
            return c.divide(p, new MutableBigInteger());
        }
        return c;
    }

    MutableBigInteger euclidModInverse(int k) {
        MutableBigInteger b = new MutableBigInteger(1);
        b.leftShift(k);
        MutableBigInteger mod = new MutableBigInteger(b);
        MutableBigInteger a = new MutableBigInteger(this);
        MutableBigInteger q = new MutableBigInteger();
        MutableBigInteger b2 = b.divide(a, q);
        MutableBigInteger t1 = new MutableBigInteger(q);
        MutableBigInteger t0 = new MutableBigInteger(1);
        MutableBigInteger temp = new MutableBigInteger();
        while (!b2.isOne()) {
            MutableBigInteger r = a.divide(b2, q);
            if (r.intLen == 0) {
                throw new ArithmeticException("BigInteger not invertible.");
            }
            a = r;
            if (q.intLen == 1) {
                t1.mul(q.value[q.offset], temp);
            } else {
                q.multiply(t1, temp);
            }
            MutableBigInteger swapper = q;
            MutableBigInteger q2 = temp;
            t0.add(q2);
            if (a.isOne()) {
                return t0;
            }
            MutableBigInteger r2 = b2.divide(a, q2);
            if (r2.intLen == 0) {
                throw new ArithmeticException("BigInteger not invertible.");
            }
            b2 = r2;
            if (q2.intLen == 1) {
                t0.mul(q2.value[q2.offset], swapper);
            } else {
                q2.multiply(t0, swapper);
            }
            q = swapper;
            temp = q2;
            t1.add(q);
        }
        mod.subtract(t1);
        return mod;
    }
}
