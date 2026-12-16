package jxl.biff;

import jxl.read.biff.Record;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class RecordData {
    private int code;
    private Record record;

    public RecordData(Record record) {
        this.record = record;
        this.code = record.getCode();
    }

    public final int getCode() {
        return this.code;
    }

    public Record getRecord() {
        return this.record;
    }

    public RecordData(Type type) {
        this.code = type.value;
    }
}
