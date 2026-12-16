package jxl.write.biff;

import jxl.BooleanCell;
import jxl.CellType;
import jxl.biff.Type;
import jxl.format.CellFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class BooleanRecord extends CellValue {
    private boolean value;

    public BooleanRecord(int i2, int i3, boolean z) {
        super(Type.BOOLERR, i2, i3);
        this.value = z;
    }

    @Override // jxl.Cell
    public String getContents() {
        return new Boolean(this.value).toString();
    }

    @Override // jxl.write.biff.CellValue, jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] data = super.getData();
        byte[] bArr = new byte[data.length + 2];
        System.arraycopy(data, 0, bArr, 0, data.length);
        if (this.value) {
            bArr[data.length] = 1;
        }
        return bArr;
    }

    @Override // jxl.Cell
    public CellType getType() {
        return CellType.BOOLEAN;
    }

    public boolean getValue() {
        return this.value;
    }

    public void setValue(boolean z) {
        this.value = z;
    }

    public BooleanRecord(int i2, int i3, boolean z, CellFormat cellFormat) {
        super(Type.BOOLERR, i2, i3, cellFormat);
        this.value = z;
    }

    public BooleanRecord(BooleanCell booleanCell) {
        super(Type.BOOLERR, booleanCell);
        this.value = booleanCell.getValue();
    }

    public BooleanRecord(int i2, int i3, BooleanRecord booleanRecord) {
        super(Type.BOOLERR, i2, i3, booleanRecord);
        this.value = booleanRecord.value;
    }
}
