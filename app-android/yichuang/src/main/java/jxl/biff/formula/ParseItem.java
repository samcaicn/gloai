package jxl.biff.formula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class ParseItem {
    private ParseItem parent;
    private boolean volatileFunction = false;
    private boolean alternateCode = false;

    public abstract void adjustRelativeCellReferences(int i2, int i3);

    public abstract void columnInserted(int i2, int i3, boolean z);

    public abstract void columnRemoved(int i2, int i3, boolean z);

    public abstract byte[] getBytes();

    public abstract void getString(StringBuffer stringBuffer);

    public final boolean isVolatile() {
        return this.volatileFunction;
    }

    public abstract void rowInserted(int i2, int i3, boolean z);

    public abstract void rowRemoved(int i2, int i3, boolean z);

    public void setAlternateCode() {
        this.alternateCode = true;
    }

    public void setParent(ParseItem parseItem) {
        this.parent = parseItem;
    }

    public void setVolatile() {
        this.volatileFunction = true;
        ParseItem parseItem = this.parent;
        if (parseItem == null || parseItem.isVolatile()) {
            return;
        }
        this.parent.setVolatile();
    }

    public final boolean useAlternateCode() {
        return this.alternateCode;
    }
}
