package jxl.write.biff;

import jxl.biff.DisplayFormat;
import jxl.biff.FontRecord;
import jxl.biff.XFRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class StyleXFRecord extends XFRecord {
    public StyleXFRecord(FontRecord fontRecord, DisplayFormat displayFormat) {
        super(fontRecord, displayFormat);
        setXFDetails(XFRecord.style, 65520);
    }

    public final void setCellOptions(int i2) {
        super.setXFCellOptions(i2);
    }

    public void setLocked(boolean z) {
        super.setXFLocked(z);
    }
}
