package android.system;

import libcore.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StructTimespec implements Comparable<StructTimespec> {
    public final long tv_nsec;
    public final long tv_sec;

    public StructTimespec(long tv_sec, long tv_nsec) {
        this.tv_sec = tv_sec;
        this.tv_nsec = tv_nsec;
        if (tv_nsec < 0 || tv_nsec > 999999999) {
            throw new IllegalArgumentException("tv_nsec value " + tv_nsec + " is not in [0, 999999999]");
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(StructTimespec other) {
        if (this.tv_sec > other.tv_sec) {
            return 1;
        }
        if (this.tv_sec < other.tv_sec) {
            return -1;
        }
        if (this.tv_nsec > other.tv_nsec) {
            return 1;
        }
        return this.tv_nsec < other.tv_nsec ? -1 : 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        StructTimespec that = (StructTimespec) o;
        if (this.tv_sec == that.tv_sec && this.tv_nsec == that.tv_nsec) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int result = (int) (this.tv_sec ^ (this.tv_sec >>> 32));
        return (result * 31) + ((int) (this.tv_nsec ^ (this.tv_nsec >>> 32)));
    }

    public String toString() {
        return Objects.toString(this);
    }
}
