package jxl.write;

import java.text.DecimalFormat;
import jxl.biff.DisplayFormat;
import jxl.write.biff.NumberFormatRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class NumberFormat extends NumberFormatRecord implements DisplayFormat {
    public NumberFormat(String str) {
        super(str);
        new DecimalFormat(str);
    }
}
