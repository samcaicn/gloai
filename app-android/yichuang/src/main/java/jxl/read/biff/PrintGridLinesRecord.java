package jxl.read.biff;

import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class PrintGridLinesRecord extends RecordData {
    private boolean printGridLines;

    public PrintGridLinesRecord(Record record) {
        super(record);
        this.printGridLines = record.getData()[0] == 1;
    }

    public boolean getPrintGridLines() {
        return this.printGridLines;
    }
}
