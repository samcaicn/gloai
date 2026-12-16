package jxl.write.biff;

import jxl.write.WriteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class JxlWriteException extends WriteException {
    public static WriteMessage formatInitialized = new WriteMessage("Attempt to modify a referenced format");
    public static WriteMessage cellReferenced = new WriteMessage("Cell has already been added to a worksheet");
    public static WriteMessage maxRowsExceeded = new WriteMessage("The maximum number of rows permitted on a worksheet been exceeded");
    public static WriteMessage maxColumnsExceeded = new WriteMessage("The maximum number of columns permitted on a worksheet has been exceeded");
    public static WriteMessage copyPropertySets = new WriteMessage("Error encounted when copying additional property sets");

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class WriteMessage {
        public String message;

        public WriteMessage(String str) {
            this.message = str;
        }
    }

    public JxlWriteException(WriteMessage writeMessage) {
        super(writeMessage.message);
    }
}
