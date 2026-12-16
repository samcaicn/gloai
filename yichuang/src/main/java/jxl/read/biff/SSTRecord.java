package jxl.read.biff;

import common.Assert;
import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;
import jxl.biff.StringHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class SSTRecord extends RecordData {
    private int[] continuationBreaks;
    private String[] strings;
    private int totalStrings;
    private int uniqueStrings;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class BooleanHolder {
        public boolean value;

        private BooleanHolder() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class ByteArrayHolder {
        public byte[] bytes;

        private ByteArrayHolder() {
        }
    }

    public SSTRecord(Record record, Record[] recordArr, WorkbookSettings workbookSettings) {
        super(record);
        int i2 = 0;
        for (Record record2 : recordArr) {
            i2 += record2.getLength();
        }
        byte[] bArr = new byte[i2 + getRecord().getLength()];
        System.arraycopy(getRecord().getData(), 0, bArr, 0, getRecord().getLength());
        int length = getRecord().getLength() + 0;
        this.continuationBreaks = new int[recordArr.length];
        for (int i3 = 0; i3 < recordArr.length; i3++) {
            Record record3 = recordArr[i3];
            System.arraycopy(record3.getData(), 0, bArr, length, record3.getLength());
            this.continuationBreaks[i3] = length;
            length += record3.getLength();
        }
        this.totalStrings = IntegerHelper.getInt(bArr[0], bArr[1], bArr[2], bArr[3]);
        int i4 = IntegerHelper.getInt(bArr[4], bArr[5], bArr[6], bArr[7]);
        this.uniqueStrings = i4;
        this.strings = new String[i4];
        readStrings(bArr, 8, workbookSettings);
    }

    private int getChars(byte[] bArr, ByteArrayHolder byteArrayHolder, int i2, BooleanHolder booleanHolder, int i3) {
        int[] iArr;
        if (booleanHolder.value) {
            byteArrayHolder.bytes = new byte[i3];
        } else {
            byteArrayHolder.bytes = new byte[i3 * 2];
        }
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.continuationBreaks;
            if (i4 >= iArr.length || z) {
                break;
            }
            z = i2 <= iArr[i4] && byteArrayHolder.bytes.length + i2 > iArr[i4];
            if (!z) {
                i4++;
            }
        }
        if (!z) {
            byte[] bArr2 = byteArrayHolder.bytes;
            System.arraycopy(bArr, i2, bArr2, 0, bArr2.length);
            return byteArrayHolder.bytes.length;
        }
        int i5 = iArr[i4] - i2;
        System.arraycopy(bArr, i2, byteArrayHolder.bytes, 0, i5);
        return i5 + getContinuedString(bArr, byteArrayHolder, i5, i4, booleanHolder, i3 - (booleanHolder.value ? i5 : i5 / 2));
    }

    private int getContinuedString(byte[] bArr, ByteArrayHolder byteArrayHolder, int i2, int i3, BooleanHolder booleanHolder, int i4) {
        int i5 = i3;
        int i6 = i4;
        int i7 = this.continuationBreaks[i3];
        int i8 = 0;
        int i9 = i2;
        while (i6 > 0) {
            Assert.verify(i5 < this.continuationBreaks.length, "continuation break index");
            boolean z = booleanHolder.value;
            if (z && bArr[i7] == 0) {
                int[] iArr = this.continuationBreaks;
                int min = i5 == iArr.length - 1 ? i6 : Math.min(i6, (iArr[i5 + 1] - i7) - 1);
                System.arraycopy(bArr, i7 + 1, byteArrayHolder.bytes, i9, min);
                i9 += min;
                i8 += min + 1;
                i6 -= min;
                booleanHolder.value = true;
            } else if (!z && bArr[i7] != 0) {
                int[] iArr2 = this.continuationBreaks;
                int min2 = i5 == iArr2.length - 1 ? i6 * 2 : Math.min(i6 * 2, (iArr2[i5 + 1] - i7) - 1);
                System.arraycopy(bArr, i7 + 1, byteArrayHolder.bytes, i9, min2);
                i9 += min2;
                i8 += min2 + 1;
                i6 -= min2 / 2;
                booleanHolder.value = false;
            } else if (!z && bArr[i7] == 0) {
                int[] iArr3 = this.continuationBreaks;
                int min3 = i5 == iArr3.length - 1 ? i6 : Math.min(i6, (iArr3[i5 + 1] - i7) - 1);
                for (int i10 = 0; i10 < min3; i10++) {
                    byteArrayHolder.bytes[i9] = bArr[i7 + i10 + 1];
                    i9 += 2;
                }
                i8 += min3 + 1;
                i6 -= min3;
                booleanHolder.value = false;
            } else {
                byte[] bArr2 = byteArrayHolder.bytes;
                int i11 = i9 * 2;
                int i12 = i6 * 2;
                byteArrayHolder.bytes = new byte[i11 + i12];
                for (int i13 = 0; i13 < i9; i13++) {
                    byteArrayHolder.bytes[i13 * 2] = bArr2[i13];
                }
                int[] iArr4 = this.continuationBreaks;
                if (i5 != iArr4.length - 1) {
                    i12 = Math.min(i12, (iArr4[i5 + 1] - i7) - 1);
                }
                System.arraycopy(bArr, i7 + 1, byteArrayHolder.bytes, i11, i12);
                i8 += i12 + 1;
                i6 -= i12 / 2;
                booleanHolder.value = false;
                i9 = i11 + i12;
            }
            i5++;
            int[] iArr5 = this.continuationBreaks;
            if (i5 < iArr5.length) {
                i7 = iArr5[i5];
            }
        }
        return i8;
    }

    private void readStrings(byte[] bArr, int i2, WorkbookSettings workbookSettings) {
        String unicodeString;
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.uniqueStrings) {
            int i7 = IntegerHelper.getInt(bArr[i3], bArr[i3 + 1]);
            int i8 = i3 + 2;
            byte b = bArr[i8];
            int i9 = i8 + 1;
            boolean z = (b & 4) != 0;
            boolean z2 = (b & 8) != 0;
            if (z2) {
                i4 = IntegerHelper.getInt(bArr[i9], bArr[i9 + 1]);
                i9 += 2;
            }
            int i10 = i4;
            if (z) {
                i5 = IntegerHelper.getInt(bArr[i9], bArr[i9 + 1], bArr[i9 + 2], bArr[i9 + 3]);
                i9 += 4;
            }
            int i11 = i9;
            int i12 = i5;
            boolean z3 = (b & 1) == 0;
            ByteArrayHolder byteArrayHolder = new ByteArrayHolder();
            BooleanHolder booleanHolder = new BooleanHolder();
            booleanHolder.value = z3;
            int chars = i11 + getChars(bArr, byteArrayHolder, i11, booleanHolder, i7);
            if (booleanHolder.value) {
                unicodeString = StringHelper.getString(byteArrayHolder.bytes, i7, 0, workbookSettings);
            } else {
                unicodeString = StringHelper.getUnicodeString(byteArrayHolder.bytes, i7, 0);
            }
            this.strings[i6] = unicodeString;
            if (z2) {
                chars += i10 * 4;
            }
            if (z) {
                chars += i12;
            }
            i3 = chars;
            if (i3 > bArr.length) {
                Assert.verify(false, "pos exceeds record length");
            }
            i6++;
            i4 = i10;
            i5 = i12;
        }
    }

    public String getString(int i2) {
        Assert.verify(i2 < this.uniqueStrings);
        return this.strings[i2];
    }
}
