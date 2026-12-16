package jxl.read.biff;

import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;
import jxl.biff.StringHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class FooterRecord extends RecordData {
    public static Biff7 biff7 = new Biff7();
    private String footer;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Biff7 {
        private Biff7() {
        }
    }

    public FooterRecord(Record record, WorkbookSettings workbookSettings) {
        super(record);
        byte[] data = getRecord().getData();
        if (data.length == 0) {
            return;
        }
        int i2 = IntegerHelper.getInt(data[0], data[1]);
        if (data[2] == 1) {
            this.footer = StringHelper.getUnicodeString(data, i2, 3);
        } else {
            this.footer = StringHelper.getString(data, i2, 3, workbookSettings);
        }
    }

    public String getFooter() {
        return this.footer;
    }

    public FooterRecord(Record record, WorkbookSettings workbookSettings, Biff7 biff72) {
        super(record);
        byte[] data = getRecord().getData();
        if (data.length == 0) {
            return;
        }
        this.footer = StringHelper.getString(data, data[0], 1, workbookSettings);
    }
}
