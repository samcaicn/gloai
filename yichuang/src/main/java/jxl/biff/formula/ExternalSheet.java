package jxl.biff.formula;

import jxl.read.biff.BOFRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ExternalSheet {
    int getExternalSheetIndex(int i2);

    int getExternalSheetIndex(String str);

    String getExternalSheetName(int i2);

    int getLastExternalSheetIndex(int i2);

    int getLastExternalSheetIndex(String str);

    BOFRecord getWorkbookBof();
}
