package jxl.read.biff;

import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PrintHeadersRecord extends RecordData {
    private boolean printHeaders;

    public PrintHeadersRecord(Record record) {
        super(record);
        this.printHeaders = record.getData()[0] == 1;
    }

    public boolean getPrintHeaders() {
        return this.printHeaders;
    }
}
