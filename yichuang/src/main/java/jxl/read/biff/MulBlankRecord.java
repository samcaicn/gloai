package jxl.read.biff;

import common.Logger;
import jxl.biff.IntegerHelper;
import jxl.biff.RecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class MulBlankRecord extends RecordData {
    public static /* synthetic */ Class class$jxl$read$biff$MulBlankRecord;
    private static Logger logger;
    private int colFirst;
    private int colLast;
    private int numblanks;
    private int row;
    private int[] xfIndices;

    static {
        Class cls = class$jxl$read$biff$MulBlankRecord;
        if (cls == null) {
            cls = class$("jxl.read.biff.MulBlankRecord");
            class$jxl$read$biff$MulBlankRecord = cls;
        }
        logger = Logger.getLogger(cls);
    }

    public MulBlankRecord(Record record) {
        super(record);
        byte[] data = getRecord().getData();
        int length = getRecord().getLength();
        this.row = IntegerHelper.getInt(data[0], data[1]);
        this.colFirst = IntegerHelper.getInt(data[2], data[3]);
        int i2 = IntegerHelper.getInt(data[length - 2], data[length - 1]);
        this.colLast = i2;
        int i3 = (i2 - this.colFirst) + 1;
        this.numblanks = i3;
        this.xfIndices = new int[i3];
        readBlanks(data);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private void readBlanks(byte[] bArr) {
        int i2 = 4;
        for (int i3 = 0; i3 < this.numblanks; i3++) {
            this.xfIndices[i3] = IntegerHelper.getInt(bArr[i2], bArr[i2 + 1]);
            i2 += 2;
        }
    }

    public int getFirstColumn() {
        return this.colFirst;
    }

    public int getNumberOfColumns() {
        return this.numblanks;
    }

    public int getRow() {
        return this.row;
    }

    public int getXFIndex(int i2) {
        return this.xfIndices[i2];
    }
}
