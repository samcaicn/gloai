package android.net;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.UserHandle;
import android.util.ArraySet;
import android.util.Range;
import java.util.Collection;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class UidRange implements Parcelable {
    public static final Parcelable.Creator<UidRange> CREATOR = new Parcelable.Creator<UidRange>() { // from class: android.net.UidRange.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UidRange createFromParcel(Parcel in) {
            int start = in.readInt();
            int stop = in.readInt();
            return new UidRange(start, stop);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UidRange[] newArray(int size) {
            return new UidRange[size];
        }
    };
    public final int start;
    public final int stop;

    public UidRange(int startUid, int stopUid) {
        if (startUid < 0) {
            throw new IllegalArgumentException("Invalid start UID.");
        }
        if (stopUid < 0) {
            throw new IllegalArgumentException("Invalid stop UID.");
        }
        if (startUid > stopUid) {
            throw new IllegalArgumentException("Invalid UID range.");
        }
        this.start = startUid;
        this.stop = stopUid;
    }

    public static UidRange createForUser(UserHandle user) {
        UserHandle nextUser = UserHandle.of(user.getIdentifier() + 1);
        int start = user.getUid(0);
        int end = nextUser.getUid(0) - 1;
        return new UidRange(start, end);
    }

    public int getStartUser() {
        return UserHandle.getUserHandleForUid(this.start).getIdentifier();
    }

    public int getEndUser() {
        return UserHandle.getUserHandleForUid(this.stop).getIdentifier();
    }

    public boolean contains(int uid) {
        return this.start <= uid && uid <= this.stop;
    }

    public int count() {
        return (this.stop + 1) - this.start;
    }

    public boolean containsRange(UidRange other) {
        return this.start <= other.start && other.stop <= this.stop;
    }

    public int hashCode() {
        int result = (17 * 31) + this.start;
        return (result * 31) + this.stop;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UidRange)) {
            return false;
        }
        UidRange other = (UidRange) o;
        return this.start == other.start && this.stop == other.stop;
    }

    public String toString() {
        return this.start + "-" + this.stop;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.start);
        dest.writeInt(this.stop);
    }

    public static boolean containsUid(Collection<UidRange> ranges, int uid) {
        if (ranges == null) {
            return false;
        }
        for (UidRange range : ranges) {
            if (range.contains(uid)) {
                return true;
            }
        }
        return false;
    }

    public static ArraySet<UidRange> fromIntRanges(Set<Range<Integer>> ranges) {
        if (ranges == null) {
            return null;
        }
        ArraySet<UidRange> uids = new ArraySet<>();
        for (Range<Integer> range : ranges) {
            uids.add(new UidRange(range.getLower().intValue(), range.getUpper().intValue()));
        }
        return uids;
    }

    public static ArraySet<Range<Integer>> toIntRanges(Set<UidRange> ranges) {
        if (ranges == null) {
            return null;
        }
        ArraySet<Range<Integer>> uids = new ArraySet<>();
        for (UidRange range : ranges) {
            uids.add(new Range<>(Integer.valueOf(range.start), Integer.valueOf(range.stop)));
        }
        return uids;
    }

    public static boolean hasSameUids(Set<UidRange> uids1, Set<UidRange> uids2) {
        if (uids1 == null) {
            return uids2 == null;
        }
        if (uids2 == null) {
            return false;
        }
        Set<UidRange> remainingUids = new ArraySet<>(uids2);
        for (UidRange range : uids1) {
            if (!remainingUids.contains(range)) {
                return false;
            }
            remainingUids.remove(range);
        }
        return remainingUids.isEmpty();
    }
}
