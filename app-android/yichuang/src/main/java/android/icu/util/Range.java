package android.icu.util;

import java.util.Date;

/* compiled from: RangeDateRule.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class Range {
    public DateRule rule;
    public Date start;

    public Range(Date start, DateRule rule) {
        this.start = start;
        this.rule = rule;
    }
}
