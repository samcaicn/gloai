package jxl.biff.formula;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Parser {
    void adjustRelativeCellReferences(int i2, int i3);

    void columnInserted(int i2, int i3, boolean z);

    void columnRemoved(int i2, int i3, boolean z);

    byte[] getBytes();

    String getFormula();

    void parse();

    void rowInserted(int i2, int i3, boolean z);

    void rowRemoved(int i2, int i3, boolean z);
}
