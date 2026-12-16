package jxl.read.biff;

import common.Logger;
import jxl.biff.BaseCompoundFile;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Window2Record extends RecordData {
    public static /* synthetic */ Class class$jxl$read$biff$Window2Record;
    private static Logger logger;
    private boolean displayZeroValues;
    private boolean frozenNotSplit;
    private boolean frozenPanes;
    private boolean selected;
    private boolean showGridLines;

    static {
        Class cls = class$jxl$read$biff$Window2Record;
        if (cls == null) {
            cls = class$("jxl.read.biff.Window2Record");
            class$jxl$read$biff$Window2Record = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public Window2Record(Record record) {
        super(record);
        byte[] data = record.getData();
        int i2 = IntegerHelper.getInt(data[0], data[1]);
        this.selected = (i2 & BaseCompoundFile.BIG_BLOCK_SIZE) != 0;
        this.showGridLines = (i2 & 2) != 0;
        this.frozenPanes = (i2 & 8) != 0;
        this.displayZeroValues = (i2 & 16) != 0;
        this.frozenNotSplit = (i2 & 256) != 0;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public boolean getDisplayZeroValues() {
        return this.displayZeroValues;
    }

    public boolean getFrozen() {
        return this.frozenPanes;
    }

    public boolean getFrozenNotSplit() {
        return this.frozenNotSplit;
    }

    public boolean getShowGridLines() {
        return this.showGridLines;
    }

    public boolean isSelected() {
        return this.selected;
    }
}
