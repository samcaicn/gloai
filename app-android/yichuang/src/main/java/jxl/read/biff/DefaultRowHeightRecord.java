package jxl.read.biff;

import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DefaultRowHeightRecord extends RecordData {
    private int height;

    public DefaultRowHeightRecord(Record record) {
        super(record);
        byte[] data = record.getData();
        if (data.length > 2) {
            this.height = IntegerHelper.getInt(data[2], data[3]);
        }
    }

    public int getHeight() {
        return this.height;
    }
}
