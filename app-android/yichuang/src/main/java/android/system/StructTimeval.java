package android.system;

import libcore.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructTimeval {
    public final long tv_sec;
    public final long tv_usec;

    private StructTimeval(long tv_sec, long tv_usec) {
        this.tv_sec = tv_sec;
        this.tv_usec = tv_usec;
        if (tv_usec < 0 || tv_usec > 999999) {
            throw new IllegalArgumentException("tv_usec value " + tv_usec + " is not in [0, 999999]");
        }
    }

    public static StructTimeval fromMillis(long millis) {
        long tv_sec = millis / 1000;
        if (tv_sec * 1000 > millis) {
            tv_sec--;
        }
        long tv_usec = (millis - (tv_sec * 1000)) * 1000;
        return new StructTimeval(tv_sec, tv_usec);
    }

    public long toMillis() {
        return (this.tv_sec * 1000) + (this.tv_usec / 1000);
    }

    public String toString() {
        return Objects.toString(this);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StructTimeval that = (StructTimeval) o;
        if (this.tv_sec == that.tv_sec && this.tv_usec == that.tv_usec) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return java.util.Objects.hash(Long.valueOf(this.tv_sec), Long.valueOf(this.tv_usec));
    }
}
