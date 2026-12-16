package jxl.read.biff;

import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DataValiditySettingsRecord extends RecordData {
    public DataValiditySettingsRecord(Record record) {
        super(record);
    }

    public byte[] getData() {
        return getRecord().getData();
    }
}
