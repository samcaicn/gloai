package jxl.biff;

import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class WorkspaceInformationRecord extends WritableRecordData {
    private static final int defaultOptions = 1217;
    private static final int fitToPages = 256;
    private int wsoptions;

    public WorkspaceInformationRecord(Record record) {
        super(record);
        byte[] data = getRecord().getData();
        this.wsoptions = IntegerHelper.getInt(data[0], data[1]);
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        byte[] bArr = new byte[2];
        IntegerHelper.getTwoBytes(this.wsoptions, bArr, 0);
        return bArr;
    }

    public boolean getFitToPages() {
        return (this.wsoptions & 256) != 0;
    }

    public void setFitToPages(boolean z) {
        this.wsoptions = z ? this.wsoptions | 256 : this.wsoptions & (-257);
    }

    public WorkspaceInformationRecord() {
        super(Type.WSBOOL);
        this.wsoptions = defaultOptions;
    }
}
