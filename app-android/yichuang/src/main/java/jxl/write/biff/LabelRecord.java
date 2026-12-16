package jxl.write.biff;

import common.Assert;
import common.Logger;
import jxl.CellType;
import jxl.LabelCell;
import jxl.biff.FormattingRecords;
import jxl.biff.IntegerHelper;
import jxl.biff.Type;
import jxl.format.CellFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class LabelRecord extends CellValue {
    public static /* synthetic */ Class class$jxl$write$biff$LabelRecord;
    private static Logger logger;
    private String contents;
    private int index;
    private SharedStrings sharedStrings;

    static {
        Class cls = class$jxl$write$biff$LabelRecord;
        if (cls == null) {
            cls = class$("jxl.write.biff.LabelRecord");
            class$jxl$write$biff$LabelRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public LabelRecord(int i2, int i3, String str) {
        super(Type.LABELSST, i2, i3);
        this.contents = str;
        if (str == null) {
            this.contents = "";
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.Cell
    public String getContents() {
        return this.contents;
    }

    @Override // jxl.write.biff.CellValue, jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] data = super.getData();
        byte[] bArr = new byte[data.length + 4];
        System.arraycopy(data, 0, bArr, 0, data.length);
        IntegerHelper.getFourBytes(this.index, bArr, data.length);
        return bArr;
    }

    public String getString() {
        return this.contents;
    }

    @Override // jxl.Cell
    public CellType getType() {
        return CellType.LABEL;
    }

    @Override // jxl.write.biff.CellValue
    public void setCellDetails(FormattingRecords formattingRecords, SharedStrings sharedStrings, WritableSheetImpl writableSheetImpl) {
        super.setCellDetails(formattingRecords, sharedStrings, writableSheetImpl);
        this.sharedStrings = sharedStrings;
        int index = sharedStrings.getIndex(this.contents);
        this.index = index;
        this.contents = this.sharedStrings.get(index);
    }

    public void setString(String str) {
        if (str == null) {
            str = "";
        }
        this.contents = str;
        if (isReferenced()) {
            Assert.verify(this.sharedStrings != null);
            int index = this.sharedStrings.getIndex(this.contents);
            this.index = index;
            this.contents = this.sharedStrings.get(index);
        }
    }

    public LabelRecord(int i2, int i3, String str, CellFormat cellFormat) {
        super(Type.LABELSST, i2, i3, cellFormat);
        this.contents = str;
        if (str == null) {
            this.contents = "";
        }
    }

    public LabelRecord(int i2, int i3, LabelRecord labelRecord) {
        super(Type.LABELSST, i2, i3, labelRecord);
        this.contents = labelRecord.contents;
    }

    public LabelRecord(LabelCell labelCell) {
        super(Type.LABELSST, labelCell);
        String string = labelCell.getString();
        this.contents = string;
        if (string == null) {
            this.contents = "";
        }
    }
}
