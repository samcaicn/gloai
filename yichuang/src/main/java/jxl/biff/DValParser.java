package jxl.biff;

import common.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DValParser {
    private static int PROMPT_BOX_AT_CELL_MASK;
    private static int PROMPT_BOX_VISIBLE_MASK;
    private static int VALIDITY_DATA_CACHED_MASK;
    public static /* synthetic */ Class class$jxl$biff$DValParser;
    private static Logger logger;
    private int numDVRecords;
    private boolean promptBoxAtCell;
    private boolean promptBoxVisible;
    private boolean validityDataCached;

    static {
        Class cls = class$jxl$biff$DValParser;
        if (cls == null) {
            cls = class$("jxl.biff.DValParser");
            class$jxl$biff$DValParser = cls;
        }
        logger = Logger.getLogger(cls);
        PROMPT_BOX_VISIBLE_MASK = 1;
        PROMPT_BOX_AT_CELL_MASK = 2;
        VALIDITY_DATA_CACHED_MASK = 4;
    }

    public DValParser(byte[] bArr) {
        int i2 = IntegerHelper.getInt(bArr[0], bArr[1]);
        this.promptBoxVisible = (PROMPT_BOX_VISIBLE_MASK & i2) != 0;
        this.promptBoxAtCell = (PROMPT_BOX_AT_CELL_MASK & i2) != 0;
        this.validityDataCached = (i2 & VALIDITY_DATA_CACHED_MASK) != 0;
        this.numDVRecords = IntegerHelper.getInt(bArr[14], bArr[15], bArr[16], bArr[17]);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public void dvRemoved() {
        this.numDVRecords--;
    }

    public byte[] getData() {
        byte[] bArr = new byte[18];
        boolean z = this.promptBoxVisible;
        boolean z2 = this.promptBoxAtCell;
        boolean z3 = this.validityDataCached;
        IntegerHelper.getFourBytes(-1, bArr, 10);
        IntegerHelper.getFourBytes(this.numDVRecords, bArr, 14);
        return bArr;
    }

    public int getNumberOfDVRecords() {
        return this.numDVRecords;
    }
}
