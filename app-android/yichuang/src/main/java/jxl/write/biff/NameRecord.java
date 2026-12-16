package jxl.write.biff;

import io.netty.handler.codec.http.HttpConstants;
import jxl.biff.IntegerHelper;
import jxl.biff.StringHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;
import jxl.read.biff.NameRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class NameRecord extends WritableRecordData {
    private static final int areaReference = 59;
    private static final int cellReference = 58;
    private static final int subExpression = 41;
    private static final int union = 16;
    private byte[] data;
    private int index;
    private String name;
    private NameRange[] ranges;
    private int sheetRef;

    public NameRecord(jxl.read.biff.NameRecord nameRecord, int i2) {
        super(Type.NAME);
        int i3 = 0;
        this.sheetRef = 0;
        this.data = nameRecord.getData();
        this.name = nameRecord.getName();
        this.sheetRef = nameRecord.getSheetRef();
        this.index = i2;
        NameRecord.NameRange[] ranges = nameRecord.getRanges();
        this.ranges = new NameRange[ranges.length];
        while (true) {
            NameRange[] nameRangeArr = this.ranges;
            if (i3 >= nameRangeArr.length) {
                return;
            }
            nameRangeArr[i3] = new NameRange(ranges[i3]);
            i3++;
        }
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = this.data;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[this.name.length() + 15 + 11];
        this.data = bArr2;
        IntegerHelper.getTwoBytes(0, bArr2, 0);
        byte[] bArr3 = this.data;
        bArr3[2] = 0;
        bArr3[3] = (byte) this.name.length();
        IntegerHelper.getTwoBytes(11, this.data, 4);
        IntegerHelper.getTwoBytes(this.ranges[0].externalSheet, this.data, 6);
        IntegerHelper.getTwoBytes(this.ranges[0].externalSheet, this.data, 8);
        StringHelper.getBytes(this.name, this.data, 15);
        int length = this.name.length() + 15;
        this.data[length] = HttpConstants.SEMICOLON;
        byte[] data = this.ranges[0].getData();
        System.arraycopy(data, 0, this.data, length + 1, data.length);
        return this.data;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public NameRange[] getRanges() {
        return this.ranges;
    }

    public int getSheetRef() {
        return this.sheetRef;
    }

    public void setSheetRef(int i2) {
        this.sheetRef = i2;
        IntegerHelper.getTwoBytes(i2, this.data, 8);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class NameRange {
        private int columnFirst;
        private int columnLast;
        private int externalSheet;
        private int rowFirst;
        private int rowLast;

        public NameRange(NameRecord.NameRange nameRange) {
            this.columnFirst = nameRange.getFirstColumn();
            this.rowFirst = nameRange.getFirstRow();
            this.columnLast = nameRange.getLastColumn();
            this.rowLast = nameRange.getLastRow();
            this.externalSheet = nameRange.getExternalSheet();
        }

        public byte[] getData() {
            byte[] bArr = new byte[10];
            IntegerHelper.getTwoBytes(NameRecord.this.sheetRef, bArr, 0);
            IntegerHelper.getTwoBytes(this.rowFirst, bArr, 2);
            IntegerHelper.getTwoBytes(this.rowLast, bArr, 4);
            IntegerHelper.getTwoBytes(this.columnFirst & 255, bArr, 6);
            IntegerHelper.getTwoBytes(this.columnLast & 255, bArr, 8);
            return bArr;
        }

        public int getExternalSheet() {
            return this.externalSheet;
        }

        public int getFirstColumn() {
            return this.columnFirst;
        }

        public int getFirstRow() {
            return this.rowFirst;
        }

        public int getLastColumn() {
            return this.columnLast;
        }

        public int getLastRow() {
            return this.rowLast;
        }

        public NameRange(int i2, int i3, int i4, int i5, int i6) {
            this.columnFirst = i5;
            this.rowFirst = i3;
            this.columnLast = i6;
            this.rowLast = i4;
            this.externalSheet = i2;
        }
    }

    public NameRecord(String str, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(Type.NAME);
        this.sheetRef = 0;
        this.name = str;
        this.index = i2;
        this.sheetRef = 0;
        this.ranges = r9;
        NameRange[] nameRangeArr = {new NameRange(i3, i4, i5, i6, i7)};
    }
}
