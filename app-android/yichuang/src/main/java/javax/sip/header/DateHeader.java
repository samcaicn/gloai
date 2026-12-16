package javax.sip.header;

import java.util.Calendar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_28_039.dex */
public interface DateHeader extends Header {
    public static final String NAME = "Date";

    Calendar getDate();

    void setDate(Calendar calendar);
}
