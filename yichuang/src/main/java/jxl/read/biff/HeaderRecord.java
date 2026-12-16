package jxl.read.biff;

import common.Logger;
import jxl.WorkbookSettings;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;
import jxl.biff.StringHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class HeaderRecord extends RecordData {
    public static Biff7 biff7;
    public static /* synthetic */ Class class$jxl$read$biff$HeaderRecord;
    private static Logger logger;
    private String header;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Biff7 {
        private Biff7() {
        }
    }

    static {
        Class cls = class$jxl$read$biff$HeaderRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.HeaderRecord");
            class$jxl$read$biff$HeaderRecord = cls;
        }
        logger = Logger.getLogger(cls);
        biff7 = new Biff7();
    }

    public HeaderRecord(Record record, WorkbookSettings workbookSettings) {
        super(record);
        byte[] data = getRecord().getData();
        if (data.length == 0) {
            return;
        }
        int i2 = IntegerHelper.getInt(data[0], data[1]);
        if (data[2] == 1) {
            this.header = StringHelper.getUnicodeString(data, i2, 3);
        } else {
            this.header = StringHelper.getString(data, i2, 3, workbookSettings);
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public String getHeader() {
        return this.header;
    }

    public HeaderRecord(Record record, WorkbookSettings workbookSettings, Biff7 biff72) {
        super(record);
        byte[] data = getRecord().getData();
        if (data.length == 0) {
            return;
        }
        this.header = StringHelper.getString(data, data[0], 1, workbookSettings);
    }
}
