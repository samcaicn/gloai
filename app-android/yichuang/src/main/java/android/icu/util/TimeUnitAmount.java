package android.icu.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class TimeUnitAmount extends Measure {
    public TimeUnitAmount(Number number, TimeUnit unit) {
        super(number, unit);
    }

    public TimeUnitAmount(double number, TimeUnit unit) {
        super(Double.valueOf(number), unit);
    }

    public TimeUnit getTimeUnit() {
        return (TimeUnit) getUnit();
    }
}
