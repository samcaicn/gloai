package jxl.write.biff;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class BOFRecord extends WritableRecordData {
    public static final SheetBOF sheet;
    public static final WorkbookGlobalsBOF workbookGlobals;
    private byte[] data;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class SheetBOF {
        private SheetBOF() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class WorkbookGlobalsBOF {
        private WorkbookGlobalsBOF() {
        }
    }

    static {
        workbookGlobals = new WorkbookGlobalsBOF();
        sheet = new SheetBOF();
    }

    public BOFRecord(WorkbookGlobalsBOF workbookGlobalsBOF) {
        super(Type.BOF);
        this.data = new byte[]{0, 6, 5, 0, -14, BinaryMemcacheOpcodes.INCREMENTQ, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }

    public BOFRecord(SheetBOF sheetBOF) {
        super(Type.BOF);
        this.data = new byte[]{0, 6, 16, 0, -14, BinaryMemcacheOpcodes.INCREMENTQ, -52, 7, 0, 0, 0, 0, 6, 0, 0, 0};
    }
}
