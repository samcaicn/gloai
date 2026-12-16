package jxl.write.biff;

import jxl.biff.FormatRecord;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DateFormatRecord extends FormatRecord {
    public DateFormatRecord(String str) {
        setFormatString(replace(replace(str, "a", "AM/PM"), "S", "0"));
    }
}
