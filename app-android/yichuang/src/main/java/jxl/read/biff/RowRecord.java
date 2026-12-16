package jxl.read.biff;

import common.Logger;
import jxl.biff.BaseCompoundFile;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class RowRecord extends RecordData {
    public static /* synthetic */ Class class$jxl$read$biff$RowRecord = null;
    private static final int defaultHeightIndicator = 255;
    private static Logger logger;
    private boolean collapsed;
    private boolean defaultFormat;
    private boolean matchesDefFontHeight;
    private int rowHeight;
    private int rowNumber;
    private int xfIndex;

    static {
        Class cls = class$jxl$read$biff$RowRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.RowRecord");
            class$jxl$read$biff$RowRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public RowRecord(Record record) {
        super(record);
        byte[] data = getRecord().getData();
        this.rowNumber = IntegerHelper.getInt(data[0], data[1]);
        this.rowHeight = IntegerHelper.getInt(data[6], data[7]);
        int i2 = IntegerHelper.getInt(data[12], data[13], data[14], data[15]);
        this.collapsed = (i2 & 32) != 0;
        this.matchesDefFontHeight = (i2 & 64) == 0;
        this.defaultFormat = (i2 & BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE) != 0;
        this.xfIndex = (i2 & 268369920) >> 16;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public int getRowHeight() {
        return this.rowHeight;
    }

    public int getRowNumber() {
        return this.rowNumber;
    }

    public int getXFIndex() {
        return this.xfIndex;
    }

    public boolean hasDefaultFormat() {
        return this.defaultFormat;
    }

    public boolean isCollapsed() {
        return this.collapsed;
    }

    public boolean isDefaultHeight() {
        return this.rowHeight == 255;
    }

    public boolean matchesDefaultFontHeight() {
        return this.matchesDefFontHeight;
    }
}
