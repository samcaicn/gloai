package jxl.write;

import jxl.CellView;
import jxl.Range;
import jxl.Sheet;
import jxl.format.CellFormat;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface WritableSheet extends Sheet {
    void addCell(WritableCell writableCell);

    void addHyperlink(WritableHyperlink writableHyperlink);

    void addImage(WritableImage writableImage);

    void addRowPageBreak(int i2);

    WritableImage getImage(int i2);

    @Override // jxl.Sheet
    int getNumberOfImages();

    WritableCell getWritableCell(int i2, int i3);

    WritableHyperlink[] getWritableHyperlinks();

    void insertColumn(int i2);

    void insertRow(int i2);

    Range mergeCells(int i2, int i3, int i4, int i5);

    void removeColumn(int i2);

    void removeHyperlink(WritableHyperlink writableHyperlink);

    void removeHyperlink(WritableHyperlink writableHyperlink, boolean z);

    void removeImage(WritableImage writableImage);

    void removeRow(int i2);

    void setColumnView(int i2, int i3);

    void setColumnView(int i2, int i3, CellFormat cellFormat);

    void setColumnView(int i2, CellView cellView);

    void setFooter(String str, String str2, String str3);

    void setHeader(String str, String str2, String str3);

    void setHidden(boolean z);

    void setName(String str);

    void setPageSetup(PageOrientation pageOrientation);

    void setPageSetup(PageOrientation pageOrientation, double d, double d2);

    void setPageSetup(PageOrientation pageOrientation, PaperSize paperSize, double d, double d2);

    void setProtected(boolean z);

    void setRowView(int i2, int i3);

    void setRowView(int i2, int i3, boolean z);

    void setRowView(int i2, boolean z);

    void unmergeCells(Range range);
}
