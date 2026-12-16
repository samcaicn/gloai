package jxl.write.biff;

import jxl.biff.DisplayFormat;
import jxl.biff.FontRecord;
import jxl.biff.XFRecord;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.CellFormat;
import jxl.format.Colour;
import jxl.format.Orientation;
import jxl.format.Pattern;
import jxl.format.VerticalAlignment;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CellXFRecord extends XFRecord {
    public CellXFRecord(FontRecord fontRecord, DisplayFormat displayFormat) {
        super(fontRecord, displayFormat);
        setXFDetails(XFRecord.cell, 0);
    }

    public void setAlignment(Alignment alignment) {
        if (!isInitialized()) {
            super.setXFAlignment(alignment);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setBackground(Colour colour, Pattern pattern) {
        if (!isInitialized()) {
            super.setXFBackground(colour, pattern);
            super.setXFCellOptions(16384);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setBorder(Border border, BorderLineStyle borderLineStyle, Colour colour) {
        if (!isInitialized()) {
            if (border == Border.ALL) {
                super.setXFBorder(Border.LEFT, borderLineStyle, colour);
                super.setXFBorder(Border.RIGHT, borderLineStyle, colour);
                super.setXFBorder(Border.TOP, borderLineStyle, colour);
                super.setXFBorder(Border.BOTTOM, borderLineStyle, colour);
                return;
            }
            if (border == Border.NONE) {
                Border border2 = Border.LEFT;
                BorderLineStyle borderLineStyle2 = BorderLineStyle.NONE;
                Colour colour2 = Colour.BLACK;
                super.setXFBorder(border2, borderLineStyle2, colour2);
                super.setXFBorder(Border.RIGHT, borderLineStyle2, colour2);
                super.setXFBorder(Border.TOP, borderLineStyle2, colour2);
                super.setXFBorder(Border.BOTTOM, borderLineStyle2, colour2);
                return;
            }
            super.setXFBorder(border, borderLineStyle, colour);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setIndentation(int i2) {
        if (!isInitialized()) {
            super.setXFIndentation(i2);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setLocked(boolean z) {
        if (!isInitialized()) {
            super.setXFLocked(z);
            super.setXFCellOptions(32768);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setOrientation(Orientation orientation) {
        if (!isInitialized()) {
            super.setXFOrientation(orientation);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setShrinkToFit(boolean z) {
        if (!isInitialized()) {
            super.setXFShrinkToFit(z);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setVerticalAlignment(VerticalAlignment verticalAlignment) {
        if (!isInitialized()) {
            super.setXFVerticalAlignment(verticalAlignment);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public void setWrap(boolean z) {
        if (!isInitialized()) {
            super.setXFWrap(z);
            return;
        }
        throw new JxlWriteException(JxlWriteException.formatInitialized);
    }

    public CellXFRecord(XFRecord xFRecord) {
        super(xFRecord);
        setXFDetails(XFRecord.cell, 0);
    }

    public CellXFRecord(CellFormat cellFormat) {
        super(cellFormat);
    }
}
