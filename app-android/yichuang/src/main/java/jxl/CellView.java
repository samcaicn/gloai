package jxl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class CellView {
    private jxl.format.CellFormat format;
    private boolean hidden = false;
    private boolean depUsed = false;
    private int dimension = 1;
    private int size = 1;

    public boolean depUsed() {
        return this.depUsed;
    }

    public int getDimension() {
        return this.dimension;
    }

    public jxl.format.CellFormat getFormat() {
        return this.format;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public void setDimension(int i2) {
        this.dimension = i2;
        this.depUsed = true;
    }

    public void setFormat(jxl.format.CellFormat cellFormat) {
        this.format = cellFormat;
    }

    public void setHidden(boolean z) {
        this.hidden = z;
    }

    public void setSize(int i2) {
        this.size = i2;
        this.depUsed = false;
    }
}
