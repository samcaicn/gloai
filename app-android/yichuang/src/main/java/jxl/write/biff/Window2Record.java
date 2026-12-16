package jxl.write.biff;

import jxl.SheetSettings;
import jxl.biff.BaseCompoundFile;
import jxl.biff.Type;
import jxl.biff.WritableRecordData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class Window2Record extends WritableRecordData {
    private byte[] data;

    public Window2Record(SheetSettings sheetSettings) {
        super(Type.WINDOW2);
        int i2 = sheetSettings.isSelected() ? 6 : 0;
        int i3 = (sheetSettings.getShowGridLines() ? 2 : 0) | 4 | 0;
        int i4 = (sheetSettings.getDisplayZeroValues() ? i3 | 16 : i3) | 32 | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE;
        if (sheetSettings.getHorizontalFreeze() != 0 || sheetSettings.getVerticalFreeze() != 0) {
            i4 |= 8;
            i2 |= 1;
        }
        this.data = new byte[]{(byte) i4, (byte) i2, 0, 0, 0, 0, 64, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    @Override // jxl.biff.WritableRecordData
    public byte[] getData() {
        return this.data;
    }
}
