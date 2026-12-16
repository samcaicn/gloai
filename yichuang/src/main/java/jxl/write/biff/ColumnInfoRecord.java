package jxl.write.biff;

import jxl.biff.FormattingRecords;
import jxl.biff.IndexMapping;
import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;
import jxl.biff.XFRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ColumnInfoRecord extends WritableRecordData {
    private int column;
    private byte[] data;
    private boolean hidden;
    private XFRecord style;
    private int width;
    private int xfIndex;

    public ColumnInfoRecord(int i2, int i3, XFRecord xFRecord) {
        super(Type.COLINFO);
        this.column = i2;
        this.width = i3;
        this.style = xFRecord;
        this.xfIndex = xFRecord.getXFIndex();
        this.hidden = false;
    }

    public void decrementColumn() {
        this.column--;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ColumnInfoRecord)) {
            return false;
        }
        ColumnInfoRecord columnInfoRecord = (ColumnInfoRecord) obj;
        if (this.column != columnInfoRecord.column || this.xfIndex != columnInfoRecord.xfIndex || this.width != columnInfoRecord.width || this.hidden != columnInfoRecord.hidden) {
            return false;
        }
        XFRecord xFRecord = this.style;
        if ((xFRecord != null || columnInfoRecord.style == null) && (xFRecord == null || columnInfoRecord.style != null)) {
            return xFRecord.equals(columnInfoRecord.style);
        }
        return false;
    }

    public XFRecord getCellFormat() {
        return this.style;
    }

    public int getColumn() {
        return this.column;
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[12];
        this.data = bArr;
        IntegerHelper.getTwoBytes(this.column, bArr, 0);
        IntegerHelper.getTwoBytes(this.column, this.data, 2);
        IntegerHelper.getTwoBytes(this.width, this.data, 4);
        IntegerHelper.getTwoBytes(this.xfIndex, this.data, 6);
        IntegerHelper.getTwoBytes(this.hidden ? 7 : 6, this.data, 8);
        return this.data;
    }

    public boolean getHidden() {
        return this.hidden;
    }

    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i2 = ((((((10823 + this.column) * 79) + this.xfIndex) * 79) + this.width) * 79) + (this.hidden ? 1 : 0);
        XFRecord xFRecord = this.style;
        return xFRecord != null ? i2 ^ xFRecord.hashCode() : i2;
    }

    public void incrementColumn() {
        this.column++;
    }

    public void rationalize(IndexMapping indexMapping) {
        this.xfIndex = indexMapping.getNewIndex(this.xfIndex);
    }

    public void setHidden(boolean z) {
        this.hidden = z;
    }

    public ColumnInfoRecord(jxl.read.biff.ColumnInfoRecord columnInfoRecord, int i2, FormattingRecords formattingRecords) {
        super(Type.COLINFO);
        this.column = i2;
        this.width = columnInfoRecord.getWidth();
        int xFIndex = columnInfoRecord.getXFIndex();
        this.xfIndex = xFIndex;
        this.style = formattingRecords.getXFRecord(xFIndex);
    }
}
