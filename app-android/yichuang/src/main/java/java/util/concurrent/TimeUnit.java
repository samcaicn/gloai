package java.util.concurrent;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public enum TimeUnit {
    NANOSECONDS(NANO_SCALE),
    MICROSECONDS(MICRO_SCALE),
    MILLISECONDS(MILLI_SCALE),
    SECONDS(SECOND_SCALE),
    MINUTES(MINUTE_SCALE),
    HOURS(HOUR_SCALE),
    DAYS(DAY_SCALE);

    private static final long DAY_SCALE = 86400000000000L;
    private static final long HOUR_SCALE = 3600000000000L;
    private static final long MICRO_SCALE = 1000;
    private static final long MILLI_SCALE = 1000000;
    private static final long MINUTE_SCALE = 60000000000L;
    private static final long NANO_SCALE = 1;
    private static final long SECOND_SCALE = 1000000000;
    private final long maxMicros;
    private final long maxMillis;
    private final long maxNanos;
    private final long maxSecs;
    private final long microRatio;
    private final int milliRatio;
    private final long scale;
    private final int secRatio;

    TimeUnit(long s) {
        this.scale = s;
        this.maxNanos = Long.MAX_VALUE / s;
        long ur = s >= MICRO_SCALE ? s / MICRO_SCALE : MICRO_SCALE / s;
        this.microRatio = ur;
        this.maxMicros = Long.MAX_VALUE / ur;
        long mr = s >= MILLI_SCALE ? s / MILLI_SCALE : MILLI_SCALE / s;
        this.milliRatio = (int) mr;
        this.maxMillis = Long.MAX_VALUE / mr;
        long sr = s >= SECOND_SCALE ? s / SECOND_SCALE : SECOND_SCALE / s;
        this.secRatio = (int) sr;
        this.maxSecs = Long.MAX_VALUE / sr;
    }

    private static long cvt(long d, long dst, long src) {
        if (src == dst) {
            return d;
        }
        if (src < dst) {
            return d / (dst / src);
        }
        long r = src / dst;
        long m = Long.MAX_VALUE / r;
        if (d > m) {
            return Long.MAX_VALUE;
        }
        if (d < (-m)) {
            return Long.MIN_VALUE;
        }
        return d * r;
    }

    public long convert(long sourceDuration, TimeUnit sourceUnit) {
        switch (this) {
            case NANOSECONDS:
                return sourceUnit.toNanos(sourceDuration);
            case MICROSECONDS:
                return sourceUnit.toMicros(sourceDuration);
            case MILLISECONDS:
                return sourceUnit.toMillis(sourceDuration);
            case SECONDS:
                return sourceUnit.toSeconds(sourceDuration);
            default:
                return cvt(sourceDuration, this.scale, sourceUnit.scale);
        }
    }

    public long convert(Duration duration) {
        long nanoVal;
        long secs = duration.getSeconds();
        int nano = duration.getNano();
        if (secs < 0 && nano > 0) {
            secs += NANO_SCALE;
            nano -= 1000000000;
        }
        if (this == NANOSECONDS) {
            nanoVal = nano;
        } else {
            long nanoVal2 = this.scale;
            if (nanoVal2 < SECOND_SCALE) {
                nanoVal = nano / nanoVal2;
            } else {
                if (this == SECONDS) {
                    return secs;
                }
                return secs / this.secRatio;
            }
        }
        long val = (this.secRatio * secs) + nanoVal;
        if ((secs >= this.maxSecs || secs <= (-this.maxSecs)) && ((secs != this.maxSecs || val <= 0) && (secs != (-this.maxSecs) || val >= 0))) {
            return secs > 0 ? Long.MAX_VALUE : Long.MIN_VALUE;
        }
        return val;
    }

    public long toNanos(long duration) {
        long s = this.scale;
        if (s == NANO_SCALE) {
            return duration;
        }
        long m = this.maxNanos;
        if (duration > m) {
            return Long.MAX_VALUE;
        }
        if (duration < (-m)) {
            return Long.MIN_VALUE;
        }
        return duration * s;
    }

    public long toMicros(long duration) {
        long s = this.scale;
        if (s <= MICRO_SCALE) {
            return s == MICRO_SCALE ? duration : duration / this.microRatio;
        }
        long m = this.maxMicros;
        if (duration > m) {
            return Long.MAX_VALUE;
        }
        if (duration < (-m)) {
            return Long.MIN_VALUE;
        }
        return this.microRatio * duration;
    }

    public long toMillis(long duration) {
        long s = this.scale;
        if (s <= MILLI_SCALE) {
            return s == MILLI_SCALE ? duration : duration / this.milliRatio;
        }
        long m = this.maxMillis;
        if (duration > m) {
            return Long.MAX_VALUE;
        }
        if (duration < (-m)) {
            return Long.MIN_VALUE;
        }
        return this.milliRatio * duration;
    }

    public long toSeconds(long duration) {
        long s = this.scale;
        if (s <= SECOND_SCALE) {
            return s == SECOND_SCALE ? duration : duration / this.secRatio;
        }
        long m = this.maxSecs;
        if (duration > m) {
            return Long.MAX_VALUE;
        }
        if (duration < (-m)) {
            return Long.MIN_VALUE;
        }
        return this.secRatio * duration;
    }

    public long toMinutes(long duration) {
        return cvt(duration, MINUTE_SCALE, this.scale);
    }

    public long toHours(long duration) {
        return cvt(duration, HOUR_SCALE, this.scale);
    }

    public long toDays(long duration) {
        return cvt(duration, DAY_SCALE, this.scale);
    }

    private int excessNanos(long d, long m) {
        long s = this.scale;
        if (s == NANO_SCALE) {
            return (int) (d - (MILLI_SCALE * m));
        }
        if (s == MICRO_SCALE) {
            return (int) ((MICRO_SCALE * d) - (MILLI_SCALE * m));
        }
        return 0;
    }

    public void timedWait(Object obj, long timeout) throws InterruptedException {
        if (timeout > 0) {
            long ms = toMillis(timeout);
            int ns = excessNanos(timeout, ms);
            obj.wait(ms, ns);
        }
    }

    public void timedJoin(Thread thread, long timeout) throws InterruptedException {
        if (timeout > 0) {
            long ms = toMillis(timeout);
            int ns = excessNanos(timeout, ms);
            thread.join(ms, ns);
        }
    }

    public void sleep(long timeout) throws InterruptedException {
        if (timeout > 0) {
            long ms = toMillis(timeout);
            int ns = excessNanos(timeout, ms);
            Thread.sleep(ms, ns);
        }
    }

    public ChronoUnit toChronoUnit() {
        switch (this) {
            case NANOSECONDS:
                return ChronoUnit.NANOS;
            case MICROSECONDS:
                return ChronoUnit.MICROS;
            case MILLISECONDS:
                return ChronoUnit.MILLIS;
            case SECONDS:
                return ChronoUnit.SECONDS;
            case MINUTES:
                return ChronoUnit.MINUTES;
            case HOURS:
                return ChronoUnit.HOURS;
            case DAYS:
                return ChronoUnit.DAYS;
            default:
                throw new AssertionError();
        }
    }

    public static TimeUnit of(ChronoUnit chronoUnit) {
        switch ((ChronoUnit) Objects.requireNonNull(chronoUnit, "chronoUnit")) {
            case NANOS:
                return NANOSECONDS;
            case MICROS:
                return MICROSECONDS;
            case MILLIS:
                return MILLISECONDS;
            case SECONDS:
                return SECONDS;
            case MINUTES:
                return MINUTES;
            case HOURS:
                return HOURS;
            case DAYS:
                return DAYS;
            default:
                throw new IllegalArgumentException("No TimeUnit equivalent for " + ((Object) chronoUnit));
        }
    }
}
