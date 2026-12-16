package jxl.read.biff;

import common.Logger;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class HorizontalPageBreaksRecord extends RecordData {
    public static Biff7 biff7 = new Biff7();
    public static /* synthetic */ Class class$jxl$read$biff$HorizontalPageBreaksRecord;
    private final Logger logger;
    private int[] rowBreaks;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class Biff7 {
        private Biff7() {
        }
    }

    public HorizontalPageBreaksRecord(Record record) {
        super(record);
        Class cls = class$jxl$read$biff$HorizontalPageBreaksRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.HorizontalPageBreaksRecord");
            class$jxl$read$biff$HorizontalPageBreaksRecord = cls;
        }
        this.logger = Logger.getLogger(cls);
        byte[] data = record.getData();
        int i2 = IntegerHelper.getInt(data[0], data[1]);
        this.rowBreaks = new int[i2];
        int i3 = 2;
        for (int i4 = 0; i4 < i2; i4++) {
            this.rowBreaks[i4] = IntegerHelper.getInt(data[i3], data[i3 + 1]);
            i3 += 2;
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public int[] getRowBreaks() {
        return this.rowBreaks;
    }

    public HorizontalPageBreaksRecord(Record record, Biff7 biff72) {
        super(record);
        Class cls = class$jxl$read$biff$HorizontalPageBreaksRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.HorizontalPageBreaksRecord");
            class$jxl$read$biff$HorizontalPageBreaksRecord = cls;
        }
        this.logger = Logger.getLogger(cls);
        byte[] data = record.getData();
        int i2 = IntegerHelper.getInt(data[0], data[1]);
        this.rowBreaks = new int[i2];
        int i3 = 2;
        for (int i4 = 0; i4 < i2; i4++) {
            this.rowBreaks[i4] = IntegerHelper.getInt(data[i3], data[i3 + 1]);
            i3 += 2;
        }
    }
}
