package jxl.write.biff;

import common.Logger;
import jxl.WorkbookSettings;
import jxl.biff.DVParser;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;
import jxl.biff.formula.FormulaException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DataValiditySettingsRecord extends WritableRecordData {
    public static /* synthetic */ Class class$jxl$write$biff$DataValiditySettingsRecord;
    private static final Logger logger;
    private byte[] data;
    private DVParser dvParser;
    private WritableWorkbookImpl workbook;
    private WorkbookSettings workbookSettings;

    static {
        Class cls = class$jxl$write$biff$DataValiditySettingsRecord;
        if (cls == null) {
            cls = class$("jxl.write.biff.DataValiditySettingsRecord");
            class$jxl$write$biff$DataValiditySettingsRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public DataValiditySettingsRecord(jxl.read.biff.DataValiditySettingsRecord dataValiditySettingsRecord, WritableWorkbookImpl writableWorkbookImpl, WorkbookSettings workbookSettings) {
        super(Type.DV);
        this.workbook = writableWorkbookImpl;
        this.workbookSettings = workbookSettings;
        this.data = dataValiditySettingsRecord.getData();
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void initialize() {
        try {
            if (this.dvParser == null) {
                byte[] bArr = this.data;
                WritableWorkbookImpl writableWorkbookImpl = this.workbook;
                this.dvParser = new DVParser(bArr, writableWorkbookImpl, writableWorkbookImpl, this.workbookSettings);
            }
        } catch (FormulaException e) {
            Logger logger2 = logger;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Cannot read drop down range ");
            stringBuffer.append(e.getMessage());
            logger2.warn(stringBuffer.toString());
            e.printStackTrace();
        }
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        DVParser dVParser = this.dvParser;
        if (dVParser == null) {
            return this.data;
        }
        return dVParser.getData();
    }

    public int getFirstColumn() {
        if (this.dvParser == null) {
            initialize();
        }
        return this.dvParser.getFirstColumn();
    }

    public int getFirstRow() {
        if (this.dvParser == null) {
            initialize();
        }
        return this.dvParser.getFirstRow();
    }

    public int getLastColumn() {
        if (this.dvParser == null) {
            initialize();
        }
        return this.dvParser.getLastColumn();
    }

    public int getLastRow() {
        if (this.dvParser == null) {
            initialize();
        }
        return this.dvParser.getLastRow();
    }

    public void insertColumn(int i2) {
        if (this.dvParser == null) {
            initialize();
        }
        this.dvParser.insertColumn(i2);
    }

    public void insertRow(int i2) {
        if (this.dvParser == null) {
            initialize();
        }
        this.dvParser.insertRow(i2);
    }

    public void removeColumn(int i2) {
        if (this.dvParser == null) {
            initialize();
        }
        this.dvParser.removeColumn(i2);
    }

    public void removeRow(int i2) {
        if (this.dvParser == null) {
            initialize();
        }
        this.dvParser.removeRow(i2);
    }

    public DataValiditySettingsRecord(DataValiditySettingsRecord dataValiditySettingsRecord, WritableWorkbookImpl writableWorkbookImpl, WorkbookSettings workbookSettings) {
        super(Type.DV);
        this.workbook = writableWorkbookImpl;
        this.workbookSettings = workbookSettings;
        byte[] bArr = new byte[dataValiditySettingsRecord.data.length];
        this.data = bArr;
        System.arraycopy(dataValiditySettingsRecord.data, 0, bArr, 0, bArr.length);
    }
}
