package jxl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Sheet {
    Cell findCell(String str);

    LabelCell findLabelCell(String str);

    Cell getCell(int i2, int i3);

    Cell[] getColumn(int i2);

    jxl.format.CellFormat getColumnFormat(int i2);

    CellView getColumnView(int i2);

    int getColumnWidth(int i2);

    int getColumns();

    Image getDrawing(int i2);

    Hyperlink[] getHyperlinks();

    Range[] getMergedCells();

    String getName();

    int getNumberOfImages();

    Cell[] getRow(int i2);

    int getRowHeight(int i2);

    CellView getRowView(int i2);

    int getRows();

    SheetSettings getSettings();

    boolean isHidden();

    boolean isProtected();
}
