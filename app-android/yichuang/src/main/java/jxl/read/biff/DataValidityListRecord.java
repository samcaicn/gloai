package jxl.read.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DataValidityListRecord extends RecordData {
    private int numSettings;

    public DataValidityListRecord(Record record) {
        super(record);
        byte[] data = getRecord().getData();
        this.numSettings = IntegerHelper.getInt(data[14], data[15], data[16], data[17]);
    }

    public byte[] getData() {
        return getRecord().getData();
    }

    public int getNumberOfSettings() {
        return this.numSettings;
    }
}
