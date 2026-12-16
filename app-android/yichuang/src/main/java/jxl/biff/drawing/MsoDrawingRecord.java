package jxl.biff.drawing;

import common.Logger;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;
import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class MsoDrawingRecord extends WritableRecordData {
    public static /* synthetic */ Class class$jxl$biff$drawing$MsoDrawingRecord;
    private static Logger logger;
    private byte[] data;
    private boolean first;

    static {
        Class cls = class$jxl$biff$drawing$MsoDrawingRecord;
        if (cls == null) {
            cls = class$("jxl.biff.drawing.MsoDrawingRecord");
            class$jxl$biff$drawing$MsoDrawingRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public MsoDrawingRecord(Record record) {
        super(record);
        this.data = getRecord().getData();
        this.first = false;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }

    @Override // jxl.biff.RecordData
    public Record getRecord() {
        return super.getRecord();
    }

    public boolean isFirst() {
        return this.first;
    }

    public void setFirst() {
        this.first = true;
    }

    public MsoDrawingRecord(byte[] bArr) {
        super(Type.MSODRAWING);
        this.data = bArr;
        this.first = false;
    }
}
