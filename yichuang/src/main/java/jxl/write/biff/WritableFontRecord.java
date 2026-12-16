package jxl.write.biff;

import jxl.biff.FontRecord;
import jxl.format.Font;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class WritableFontRecord extends FontRecord {
    public WritableFontRecord(String str, int i2, int i3, boolean z, int i4, int i5, int i6) {
        super(str, i2, i3, z, i4, i5, i6);
    }

    public void setBoldStyle(int i2) {
        if (!isInitialized()) {
            super.setFontBoldStyle(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setColour(int i2) {
        if (!isInitialized()) {
            super.setFontColour(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setItalic(boolean z) {
        if (!isInitialized()) {
            super.setFontItalic(z);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setPointSize(int i2) {
        if (!isInitialized()) {
            super.setFontPointSize(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setScriptStyle(int i2) {
        if (!isInitialized()) {
            super.setFontScriptStyle(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setStruckout(boolean z) {
        if (!isInitialized()) {
            super.setFontStruckout(z);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setUnderlineStyle(int i2) {
        if (!isInitialized()) {
            super.setFontUnderlineStyle(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public WritableFontRecord(Font font) {
        super(font);
    }
}
