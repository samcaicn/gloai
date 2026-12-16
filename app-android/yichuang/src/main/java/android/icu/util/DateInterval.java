package android.icu.util;

import android.icu.impl.number.Padder;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class DateInterval implements Serializable {
    private static final long serialVersionUID = 1;
    private final long fromDate;
    private final long toDate;

    public DateInterval(long from, long to) {
        this.fromDate = from;
        this.toDate = to;
    }

    public long getFromDate() {
        return this.fromDate;
    }

    public long getToDate() {
        return this.toDate;
    }

    public boolean equals(Object a) {
        if (!(a instanceof DateInterval)) {
            return false;
        }
        DateInterval di = (DateInterval) a;
        return this.fromDate == di.fromDate && this.toDate == di.toDate;
    }

    public int hashCode() {
        return (int) (this.fromDate + this.toDate);
    }

    public String toString() {
        return String.valueOf(this.fromDate) + Padder.FALLBACK_PADDING_STRING + String.valueOf(this.toDate);
    }
}
