package jxl.write.biff;

import java.text.NumberFormat;
import jxl.CellType;
import jxl.NumberCell;
import jxl.biff.DoubleHelper;
import jxl.biff.Type;
import jxl.format.CellFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class NumberRecord extends CellValue {
    private double value;

    public NumberRecord(int i2, int i3, double d) {
        super(Type.NUMBER, i2, i3);
        this.value = d;
    }

    @Override // jxl.Cell
    public String getContents() {
        return Double.toString(this.value);
    }

    @Override // jxl.write.biff.CellValue, jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] data = super.getData();
        byte[] bArr = new byte[data.length + 8];
        System.arraycopy(data, 0, bArr, 0, data.length);
        DoubleHelper.getIEEEBytes(this.value, bArr, data.length);
        return bArr;
    }

    public NumberFormat getNumberFormat() {
        return null;
    }

    @Override // jxl.Cell
    public CellType getType() {
        return CellType.NUMBER;
    }

    public double getValue() {
        return this.value;
    }

    public void setValue(double d) {
        this.value = d;
    }

    public NumberRecord(int i2, int i3, double d, CellFormat cellFormat) {
        super(Type.NUMBER, i2, i3, cellFormat);
        this.value = d;
    }

    public NumberRecord(NumberCell numberCell) {
        super(Type.NUMBER, numberCell);
        this.value = numberCell.getValue();
    }

    public NumberRecord(int i2, int i3, NumberRecord numberRecord) {
        super(Type.NUMBER, i2, i3, numberRecord);
        this.value = numberRecord.value;
    }
}
