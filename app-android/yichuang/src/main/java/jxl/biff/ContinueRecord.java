package jxl.biff;

import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class ContinueRecord extends WritableRecordData {
    private byte[] data;

    public ContinueRecord(Record record) {
        super(record);
        this.data = record.getData();
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }

    public ContinueRecord(byte[] bArr) {
        super(Type.CONTINUE);
        this.data = bArr;
    }
}
