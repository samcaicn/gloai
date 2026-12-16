package android.net;

import android.annotation.SystemApi;
import android.net.NetworkStats;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.NetworkStatsUtils;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import java.io.CharArrayWriter;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import libcore.util.EmptyArray;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NetworkStats implements Parcelable, Iterable<Entry> {
    private static final String CLATD_INTERFACE_PREFIX = "v4-";
    public static final int DEFAULT_NETWORK_ALL = -1;
    public static final int DEFAULT_NETWORK_NO = 0;
    public static final int DEFAULT_NETWORK_YES = 1;
    public static final String IFACE_VT = "vt_data0";
    private static final int IPV4V6_HEADER_DELTA = 20;
    public static final int METERED_ALL = -1;
    public static final int METERED_NO = 0;
    public static final int METERED_YES = 1;
    public static final int ROAMING_ALL = -1;
    public static final int ROAMING_NO = 0;
    public static final int ROAMING_YES = 1;
    public static final int SET_ALL = -1;
    public static final int SET_DBG_VPN_IN = 1001;
    public static final int SET_DBG_VPN_OUT = 1002;
    public static final int SET_DEBUG_START = 1000;
    public static final int SET_DEFAULT = 0;
    public static final int SET_FOREGROUND = 1;
    public static final int STATS_PER_IFACE = 0;
    public static final int STATS_PER_UID = 1;
    private static final String TAG = "NetworkStats";
    public static final int TAG_ALL = -1;
    public static final int TAG_NONE = 0;
    public static final int UID_ALL = -1;
    public static final int UID_TETHERING = -5;
    private int capacity;
    private int[] defaultNetwork;
    private long elapsedRealtime;
    private String[] iface;
    private int[] metered;
    private long[] operations;
    private int[] roaming;
    private long[] rxBytes;
    private long[] rxPackets;
    private int[] set;
    private int size;
    private int[] tag;
    private long[] txBytes;
    private long[] txPackets;
    private int[] uid;
    public static final String IFACE_ALL = null;
    public static final String[] INTERFACES_ALL = null;
    public static final Parcelable.Creator<NetworkStats> CREATOR = new Parcelable.Creator<NetworkStats>() { // from class: android.net.NetworkStats.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkStats createFromParcel(Parcel in) {
            return new NetworkStats(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkStats[] newArray(int size) {
            return new NetworkStats[size];
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface DefaultNetwork {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Meteredness {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface NonMonotonicObserver<C> {
        void foundNonMonotonic(NetworkStats networkStats, int i, NetworkStats networkStats2, int i2, C c);

        void foundNonMonotonic(NetworkStats networkStats, int i, C c);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Roaming {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface State {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface StatsType {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Entry {
        public int defaultNetwork;
        public String iface;
        public int metered;
        public long operations;
        public int roaming;
        public long rxBytes;
        public long rxPackets;
        public int set;
        public int tag;
        public long txBytes;
        public long txPackets;
        public int uid;

        public Entry() {
            this(NetworkStats.IFACE_ALL, -1, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L);
        }

        public Entry(String iface, int uid, int set, int tag, int metered, int roaming, int defaultNetwork, long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
            this.iface = iface;
            this.uid = uid;
            this.set = set;
            this.tag = tag;
            this.metered = metered;
            this.roaming = roaming;
            this.defaultNetwork = defaultNetwork;
            this.rxBytes = rxBytes;
            this.rxPackets = rxPackets;
            this.txBytes = txBytes;
            this.txPackets = txPackets;
            this.operations = operations;
        }

        public boolean isNegative() {
            return this.rxBytes < 0 || this.rxPackets < 0 || this.txBytes < 0 || this.txPackets < 0 || this.operations < 0;
        }

        public boolean isEmpty() {
            return this.rxBytes == 0 && this.rxPackets == 0 && this.txBytes == 0 && this.txPackets == 0 && this.operations == 0;
        }

        public void add(Entry another) {
            this.rxBytes += another.rxBytes;
            this.rxPackets += another.rxPackets;
            this.txBytes += another.txBytes;
            this.txPackets += another.txPackets;
            this.operations += another.operations;
        }

        public String getIface() {
            return this.iface;
        }

        public int getUid() {
            return this.uid;
        }

        public int getSet() {
            return this.set;
        }

        public int getTag() {
            return this.tag;
        }

        public int getMetered() {
            return this.metered;
        }

        public int getRoaming() {
            return this.roaming;
        }

        public int getDefaultNetwork() {
            return this.defaultNetwork;
        }

        public long getRxBytes() {
            return this.rxBytes;
        }

        public long getRxPackets() {
            return this.rxPackets;
        }

        public long getTxBytes() {
            return this.txBytes;
        }

        public long getTxPackets() {
            return this.txPackets;
        }

        public long getOperations() {
            return this.operations;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Entry setKeys(String iface, int uid, int set, int tag, int metered, int roaming, int defaultNetwork) {
            this.iface = iface;
            this.uid = uid;
            this.set = set;
            this.tag = tag;
            this.metered = metered;
            this.roaming = roaming;
            this.defaultNetwork = defaultNetwork;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Entry setValues(long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
            this.rxBytes = rxBytes;
            this.rxPackets = rxPackets;
            this.txBytes = txBytes;
            this.txPackets = txPackets;
            this.operations = operations;
            return this;
        }

        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("iface=").append(this.iface);
            builder.append(" uid=").append(this.uid);
            builder.append(" set=").append(NetworkStats.setToString(this.set));
            builder.append(" tag=").append(NetworkStats.tagToString(this.tag));
            builder.append(" metered=").append(NetworkStats.meteredToString(this.metered));
            builder.append(" roaming=").append(NetworkStats.roamingToString(this.roaming));
            builder.append(" defaultNetwork=").append(NetworkStats.defaultNetworkToString(this.defaultNetwork));
            builder.append(" rxBytes=").append(this.rxBytes);
            builder.append(" rxPackets=").append(this.rxPackets);
            builder.append(" txBytes=").append(this.txBytes);
            builder.append(" txPackets=").append(this.txPackets);
            builder.append(" operations=").append(this.operations);
            return builder.toString();
        }

        public boolean equals(Object o) {
            if (!(o instanceof Entry)) {
                return false;
            }
            Entry e = (Entry) o;
            return this.uid == e.uid && this.set == e.set && this.tag == e.tag && this.metered == e.metered && this.roaming == e.roaming && this.defaultNetwork == e.defaultNetwork && this.rxBytes == e.rxBytes && this.rxPackets == e.rxPackets && this.txBytes == e.txBytes && this.txPackets == e.txPackets && this.operations == e.operations && TextUtils.equals(this.iface, e.iface);
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.uid), Integer.valueOf(this.set), Integer.valueOf(this.tag), Integer.valueOf(this.metered), Integer.valueOf(this.roaming), Integer.valueOf(this.defaultNetwork), this.iface);
        }
    }

    public NetworkStats(long elapsedRealtime, int initialSize) {
        this.elapsedRealtime = elapsedRealtime;
        this.size = 0;
        if (initialSize > 0) {
            this.capacity = initialSize;
            this.iface = new String[initialSize];
            this.uid = new int[initialSize];
            this.set = new int[initialSize];
            this.tag = new int[initialSize];
            this.metered = new int[initialSize];
            this.roaming = new int[initialSize];
            this.defaultNetwork = new int[initialSize];
            this.rxBytes = new long[initialSize];
            this.rxPackets = new long[initialSize];
            this.txBytes = new long[initialSize];
            this.txPackets = new long[initialSize];
            this.operations = new long[initialSize];
            return;
        }
        clear();
    }

    public NetworkStats(Parcel parcel) {
        this.elapsedRealtime = parcel.readLong();
        this.size = parcel.readInt();
        this.capacity = parcel.readInt();
        this.iface = parcel.createStringArray();
        this.uid = parcel.createIntArray();
        this.set = parcel.createIntArray();
        this.tag = parcel.createIntArray();
        this.metered = parcel.createIntArray();
        this.roaming = parcel.createIntArray();
        this.defaultNetwork = parcel.createIntArray();
        this.rxBytes = parcel.createLongArray();
        this.rxPackets = parcel.createLongArray();
        this.txBytes = parcel.createLongArray();
        this.txPackets = parcel.createLongArray();
        this.operations = parcel.createLongArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.elapsedRealtime);
        dest.writeInt(this.size);
        dest.writeInt(this.capacity);
        dest.writeStringArray(this.iface);
        dest.writeIntArray(this.uid);
        dest.writeIntArray(this.set);
        dest.writeIntArray(this.tag);
        dest.writeIntArray(this.metered);
        dest.writeIntArray(this.roaming);
        dest.writeIntArray(this.defaultNetwork);
        dest.writeLongArray(this.rxBytes);
        dest.writeLongArray(this.rxPackets);
        dest.writeLongArray(this.txBytes);
        dest.writeLongArray(this.txPackets);
        dest.writeLongArray(this.operations);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public NetworkStats m29clone() {
        NetworkStats clone = new NetworkStats(this.elapsedRealtime, this.size);
        Entry entry = null;
        for (int i = 0; i < this.size; i++) {
            entry = getValues(i, entry);
            clone.insertEntry(entry);
        }
        return clone;
    }

    public void clear() {
        this.capacity = 0;
        this.iface = EmptyArray.STRING;
        this.uid = EmptyArray.INT;
        this.set = EmptyArray.INT;
        this.tag = EmptyArray.INT;
        this.metered = EmptyArray.INT;
        this.roaming = EmptyArray.INT;
        this.defaultNetwork = EmptyArray.INT;
        this.rxBytes = EmptyArray.LONG;
        this.rxPackets = EmptyArray.LONG;
        this.txBytes = EmptyArray.LONG;
        this.txPackets = EmptyArray.LONG;
        this.operations = EmptyArray.LONG;
    }

    public NetworkStats insertEntry(String iface, long rxBytes, long rxPackets, long txBytes, long txPackets) {
        return insertEntry(iface, -1, 0, 0, 0, 0, 0, rxBytes, rxPackets, txBytes, txPackets, 0L);
    }

    public NetworkStats insertEntry(String iface, int uid, int set, int tag, long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
        return insertEntry(new Entry(iface, uid, set, tag, 0, 0, 0, rxBytes, rxPackets, txBytes, txPackets, operations));
    }

    public NetworkStats insertEntry(String iface, int uid, int set, int tag, int metered, int roaming, int defaultNetwork, long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
        return insertEntry(new Entry(iface, uid, set, tag, metered, roaming, defaultNetwork, rxBytes, rxPackets, txBytes, txPackets, operations));
    }

    public NetworkStats insertEntry(Entry entry) {
        if (this.size >= this.capacity) {
            int newLength = (Math.max(this.size, 10) * 3) / 2;
            this.iface = (String[]) Arrays.copyOf(this.iface, newLength);
            this.uid = Arrays.copyOf(this.uid, newLength);
            this.set = Arrays.copyOf(this.set, newLength);
            this.tag = Arrays.copyOf(this.tag, newLength);
            this.metered = Arrays.copyOf(this.metered, newLength);
            this.roaming = Arrays.copyOf(this.roaming, newLength);
            this.defaultNetwork = Arrays.copyOf(this.defaultNetwork, newLength);
            this.rxBytes = Arrays.copyOf(this.rxBytes, newLength);
            this.rxPackets = Arrays.copyOf(this.rxPackets, newLength);
            this.txBytes = Arrays.copyOf(this.txBytes, newLength);
            this.txPackets = Arrays.copyOf(this.txPackets, newLength);
            this.operations = Arrays.copyOf(this.operations, newLength);
            this.capacity = newLength;
        }
        setValues(this.size, entry);
        this.size++;
        return this;
    }

    private void setValues(int i, Entry entry) {
        this.iface[i] = entry.iface;
        this.uid[i] = entry.uid;
        this.set[i] = entry.set;
        this.tag[i] = entry.tag;
        this.metered[i] = entry.metered;
        this.roaming[i] = entry.roaming;
        this.defaultNetwork[i] = entry.defaultNetwork;
        this.rxBytes[i] = entry.rxBytes;
        this.rxPackets[i] = entry.rxPackets;
        this.txBytes[i] = entry.txBytes;
        this.txPackets[i] = entry.txPackets;
        this.operations[i] = entry.operations;
    }

    @Override // java.lang.Iterable
    @SystemApi
    public Iterator<Entry> iterator() {
        return new Iterator<Entry>() { // from class: android.net.NetworkStats.1
            int mIndex = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.mIndex < NetworkStats.this.size;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.Iterator
            public Entry next() {
                NetworkStats networkStats = NetworkStats.this;
                int i = this.mIndex;
                this.mIndex = i + 1;
                return networkStats.getValues(i, null);
            }
        };
    }

    public Entry getValues(int i, Entry recycle) {
        Entry entry = recycle != null ? recycle : new Entry();
        entry.iface = this.iface[i];
        entry.uid = this.uid[i];
        entry.set = this.set[i];
        entry.tag = this.tag[i];
        entry.metered = this.metered[i];
        entry.roaming = this.roaming[i];
        entry.defaultNetwork = this.defaultNetwork[i];
        entry.rxBytes = this.rxBytes[i];
        entry.rxPackets = this.rxPackets[i];
        entry.txBytes = this.txBytes[i];
        entry.txPackets = this.txPackets[i];
        entry.operations = this.operations[i];
        return entry;
    }

    private void maybeCopyEntry(int dest, int src) {
        if (dest == src) {
            return;
        }
        this.iface[dest] = this.iface[src];
        this.uid[dest] = this.uid[src];
        this.set[dest] = this.set[src];
        this.tag[dest] = this.tag[src];
        this.metered[dest] = this.metered[src];
        this.roaming[dest] = this.roaming[src];
        this.defaultNetwork[dest] = this.defaultNetwork[src];
        this.rxBytes[dest] = this.rxBytes[src];
        this.rxPackets[dest] = this.rxPackets[src];
        this.txBytes[dest] = this.txBytes[src];
        this.txPackets[dest] = this.txPackets[src];
        this.operations[dest] = this.operations[src];
    }

    public long getElapsedRealtime() {
        return this.elapsedRealtime;
    }

    public void setElapsedRealtime(long time) {
        this.elapsedRealtime = time;
    }

    public long getElapsedRealtimeAge() {
        return SystemClock.elapsedRealtime() - this.elapsedRealtime;
    }

    public int size() {
        return this.size;
    }

    public int internalSize() {
        return this.capacity;
    }

    @Deprecated
    public NetworkStats combineValues(String iface, int uid, int tag, long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
        return combineValues(iface, uid, 0, tag, rxBytes, rxPackets, txBytes, txPackets, operations);
    }

    public NetworkStats combineValues(String iface, int uid, int set, int tag, long rxBytes, long rxPackets, long txBytes, long txPackets, long operations) {
        return combineValues(new Entry(iface, uid, set, tag, 0, 0, 0, rxBytes, rxPackets, txBytes, txPackets, operations));
    }

    public NetworkStats combineValues(Entry entry) {
        int i = findIndex(entry.iface, entry.uid, entry.set, entry.tag, entry.metered, entry.roaming, entry.defaultNetwork);
        if (i == -1) {
            insertEntry(entry);
        } else {
            long[] jArr = this.rxBytes;
            jArr[i] = jArr[i] + entry.rxBytes;
            long[] jArr2 = this.rxPackets;
            jArr2[i] = jArr2[i] + entry.rxPackets;
            long[] jArr3 = this.txBytes;
            jArr3[i] = jArr3[i] + entry.txBytes;
            long[] jArr4 = this.txPackets;
            jArr4[i] = jArr4[i] + entry.txPackets;
            long[] jArr5 = this.operations;
            jArr5[i] = jArr5[i] + entry.operations;
        }
        return this;
    }

    public NetworkStats addEntry(Entry entry) {
        return m29clone().combineValues(entry);
    }

    public NetworkStats add(NetworkStats another) {
        NetworkStats ret = m29clone();
        ret.combineAllValues(another);
        return ret;
    }

    public void combineAllValues(NetworkStats another) {
        Entry entry = null;
        for (int i = 0; i < another.size; i++) {
            entry = another.getValues(i, entry);
            combineValues(entry);
        }
    }

    public int findIndex(String iface, int uid, int set, int tag, int metered, int roaming, int defaultNetwork) {
        for (int i = 0; i < this.size; i++) {
            if (uid == this.uid[i] && set == this.set[i] && tag == this.tag[i] && metered == this.metered[i] && roaming == this.roaming[i] && defaultNetwork == this.defaultNetwork[i] && Objects.equals(iface, this.iface[i])) {
                return i;
            }
        }
        return -1;
    }

    public int findIndexHinted(String iface, int uid, int set, int tag, int metered, int roaming, int defaultNetwork, int hintIndex) {
        int i;
        for (int offset = 0; offset < this.size; offset++) {
            int halfOffset = offset / 2;
            if (offset % 2 == 0) {
                i = (hintIndex + halfOffset) % this.size;
            } else {
                int i2 = this.size;
                i = (((i2 + hintIndex) - halfOffset) - 1) % this.size;
            }
            if (uid == this.uid[i] && set == this.set[i] && tag == this.tag[i] && metered == this.metered[i] && roaming == this.roaming[i] && defaultNetwork == this.defaultNetwork[i] && Objects.equals(iface, this.iface[i])) {
                return i;
            }
        }
        return -1;
    }

    public void spliceOperationsFrom(NetworkStats stats) {
        for (int i = 0; i < this.size; i++) {
            int j = stats.findIndex(this.iface[i], this.uid[i], this.set[i], this.tag[i], this.metered[i], this.roaming[i], this.defaultNetwork[i]);
            if (j == -1) {
                this.operations[i] = 0;
            } else {
                this.operations[i] = stats.operations[j];
            }
        }
    }

    public String[] getUniqueIfaces() {
        HashSet<String> ifaces = new HashSet<>();
        for (String iface : this.iface) {
            if (iface != IFACE_ALL) {
                ifaces.add(iface);
            }
        }
        return (String[]) ifaces.toArray(new String[ifaces.size()]);
    }

    public int[] getUniqueUids() {
        SparseBooleanArray uids = new SparseBooleanArray();
        for (int uid : this.uid) {
            uids.put(uid, true);
        }
        int size = uids.size();
        int[] result = new int[size];
        for (int i = 0; i < size; i++) {
            result[i] = uids.keyAt(i);
        }
        return result;
    }

    public long getTotalBytes() {
        Entry entry = getTotal(null);
        return entry.rxBytes + entry.txBytes;
    }

    public Entry getTotal(Entry recycle) {
        return getTotal(recycle, null, -1, false);
    }

    public Entry getTotal(Entry recycle, int limitUid) {
        return getTotal(recycle, null, limitUid, false);
    }

    public Entry getTotal(Entry recycle, HashSet<String> limitIface) {
        return getTotal(recycle, limitIface, -1, false);
    }

    public Entry getTotalIncludingTags(Entry recycle) {
        return getTotal(recycle, null, -1, true);
    }

    private Entry getTotal(Entry recycle, HashSet<String> limitIface, int limitUid, boolean includeTags) {
        boolean matchesUid;
        Entry entry = recycle != null ? recycle : new Entry();
        entry.iface = IFACE_ALL;
        entry.uid = limitUid;
        entry.set = -1;
        entry.tag = 0;
        entry.metered = -1;
        entry.roaming = -1;
        entry.defaultNetwork = -1;
        entry.rxBytes = 0L;
        entry.rxPackets = 0L;
        entry.txBytes = 0L;
        entry.txPackets = 0L;
        entry.operations = 0L;
        for (int i = 0; i < this.size; i++) {
            boolean matchesIface = true;
            if (limitUid != -1 && limitUid != this.uid[i]) {
                matchesUid = false;
            } else {
                matchesUid = true;
            }
            if (limitIface != null && !limitIface.contains(this.iface[i])) {
                matchesIface = false;
            }
            if (matchesUid && matchesIface && (this.tag[i] == 0 || includeTags)) {
                entry.rxBytes += this.rxBytes[i];
                entry.rxPackets += this.rxPackets[i];
                entry.txBytes += this.txBytes[i];
                entry.txPackets += this.txPackets[i];
                entry.operations += this.operations[i];
            }
        }
        return entry;
    }

    public long getTotalPackets() {
        long total = 0;
        for (int i = this.size - 1; i >= 0; i--) {
            total += this.rxPackets[i] + this.txPackets[i];
        }
        return total;
    }

    public NetworkStats subtract(NetworkStats right) {
        return subtract(this, right, null, null);
    }

    public static <C> NetworkStats subtract(NetworkStats left, NetworkStats right, NonMonotonicObserver<C> observer, C cookie) {
        return subtract(left, right, observer, cookie, null);
    }

    public static <C> NetworkStats subtract(NetworkStats left, NetworkStats right, NonMonotonicObserver<C> observer, C cookie, NetworkStats recycle) {
        long deltaRealtime;
        NetworkStats result;
        int i;
        Entry entry;
        long deltaRealtime2;
        NetworkStats result2;
        long j;
        NetworkStats networkStats = right;
        long deltaRealtime3 = left.elapsedRealtime - networkStats.elapsedRealtime;
        if (deltaRealtime3 >= 0) {
            deltaRealtime = deltaRealtime3;
        } else {
            if (observer != null) {
                observer.foundNonMonotonic(left, -1, right, -1, cookie);
            }
            deltaRealtime = 0;
        }
        Entry entry2 = new Entry();
        if (recycle != null && recycle.capacity >= left.size) {
            recycle.size = 0;
            recycle.elapsedRealtime = deltaRealtime;
            result = recycle;
        } else {
            result = new NetworkStats(deltaRealtime, left.size);
        }
        int i2 = 0;
        while (i2 < left.size) {
            entry2.iface = left.iface[i2];
            entry2.uid = left.uid[i2];
            entry2.set = left.set[i2];
            entry2.tag = left.tag[i2];
            entry2.metered = left.metered[i2];
            entry2.roaming = left.roaming[i2];
            entry2.defaultNetwork = left.defaultNetwork[i2];
            entry2.rxBytes = left.rxBytes[i2];
            entry2.rxPackets = left.rxPackets[i2];
            entry2.txBytes = left.txBytes[i2];
            entry2.txPackets = left.txPackets[i2];
            entry2.operations = left.operations[i2];
            NetworkStats result3 = result;
            NetworkStats networkStats2 = networkStats;
            int j2 = right.findIndexHinted(entry2.iface, entry2.uid, entry2.set, entry2.tag, entry2.metered, entry2.roaming, entry2.defaultNetwork, i2);
            if (j2 != -1) {
                entry2.rxBytes -= networkStats2.rxBytes[j2];
                entry2.rxPackets -= networkStats2.rxPackets[j2];
                entry2.txBytes -= networkStats2.txBytes[j2];
                entry2.txPackets -= networkStats2.txPackets[j2];
                entry2.operations -= networkStats2.operations[j2];
            }
            if (!entry2.isNegative()) {
                i = i2;
                entry = entry2;
                deltaRealtime2 = deltaRealtime;
                result2 = result3;
                j = 0;
            } else {
                if (observer == null) {
                    i = i2;
                    entry = entry2;
                    deltaRealtime2 = deltaRealtime;
                    result2 = result3;
                } else {
                    i = i2;
                    result2 = result3;
                    entry = entry2;
                    deltaRealtime2 = deltaRealtime;
                    observer.foundNonMonotonic(left, i, right, j2, cookie);
                }
                j = 0;
                entry.rxBytes = Math.max(entry.rxBytes, 0L);
                entry.rxPackets = Math.max(entry.rxPackets, 0L);
                entry.txBytes = Math.max(entry.txBytes, 0L);
                entry.txPackets = Math.max(entry.txPackets, 0L);
                entry.operations = Math.max(entry.operations, 0L);
            }
            result2.insertEntry(entry);
            i2 = i + 1;
            networkStats = right;
            deltaRealtime = deltaRealtime2;
            result = result2;
            entry2 = entry;
        }
        return result;
    }

    public static void apply464xlatAdjustments(NetworkStats baseTraffic, NetworkStats stackedTraffic, Map<String, String> stackedIfaces) {
        Entry entry = null;
        for (int i = 0; i < stackedTraffic.size; i++) {
            entry = stackedTraffic.getValues(i, entry);
            if (entry != null && entry.iface != null && entry.iface.startsWith(CLATD_INTERFACE_PREFIX)) {
                entry.rxBytes += entry.rxPackets * 20;
                entry.txBytes += entry.txPackets * 20;
                stackedTraffic.setValues(i, entry);
            }
        }
    }

    public void apply464xlatAdjustments(Map<String, String> stackedIfaces) {
        apply464xlatAdjustments(this, this, stackedIfaces);
    }

    @Deprecated
    public NetworkStats groupedByIface() {
        if (SdkLevel.isAtLeastV()) {
            throw new UnsupportedOperationException("groupedByIface is not supported");
        }
        final Entry temp = new Entry();
        NetworkStats mappedStats = mapKeysNotNull(new Function() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return NetworkStats.lambda$groupedByIface$0(NetworkStats.Entry.this, (NetworkStats.Entry) obj);
            }
        });
        for (int i = 0; i < mappedStats.size; i++) {
            mappedStats.operations[i] = 0;
        }
        return mappedStats;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Entry lambda$groupedByIface$0(Entry temp, Entry entry) {
        if (entry.getTag() != 0) {
            return null;
        }
        return temp.setKeys(entry.getIface(), -1, -1, 0, -1, -1, -1);
    }

    @Deprecated
    public NetworkStats groupedByUid() {
        if (SdkLevel.isAtLeastV()) {
            throw new UnsupportedOperationException("groupedByUid is not supported");
        }
        final Entry temp = new Entry();
        return mapKeysNotNull(new Function() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return NetworkStats.lambda$groupedByUid$1(NetworkStats.Entry.this, (NetworkStats.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Entry lambda$groupedByUid$1(Entry temp, Entry entry) {
        if (entry.getTag() != 0) {
            return null;
        }
        return temp.setKeys(IFACE_ALL, entry.getUid(), -1, 0, -1, -1, -1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$removeUids$2(int[] uids, Entry e) {
        return !CollectionUtils.contains(uids, e.uid);
    }

    public void removeUids(final int[] uids) {
        filter(new Predicate() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NetworkStats.lambda$removeUids$2(uids, (NetworkStats.Entry) obj);
            }
        });
    }

    public NetworkStats removeEmptyEntries() {
        NetworkStats ret = m29clone();
        ret.filter(new Predicate() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NetworkStats.lambda$removeEmptyEntries$3((NetworkStats.Entry) obj);
            }
        });
        return ret;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$removeEmptyEntries$3(Entry e) {
        return (e.rxBytes == 0 && e.rxPackets == 0 && e.txBytes == 0 && e.txPackets == 0 && e.operations == 0) ? false : true;
    }

    public NetworkStats withoutInterfaces() {
        final Entry temp = new Entry();
        return mapKeysNotNull(new Function() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                NetworkStats.Entry keys;
                keys = NetworkStats.Entry.this.setKeys(NetworkStats.IFACE_ALL, r2.getUid(), r2.getSet(), r2.getTag(), r2.getMetered(), r2.getRoaming(), ((NetworkStats.Entry) obj).getDefaultNetwork());
                return keys;
            }
        });
    }

    private NetworkStats mapKeysNotNull(Function<Entry, Entry> f) {
        NetworkStats ret = new NetworkStats(0L, 1);
        Iterator<Entry> it = iterator();
        while (it.hasNext()) {
            Entry e = it.next();
            Entry transformed = f.apply(e);
            if (transformed != null) {
                if (transformed == e) {
                    throw new IllegalStateException("A new entry must be created.");
                }
                transformed.setValues(e.getRxBytes(), e.getRxPackets(), e.getTxBytes(), e.getTxPackets(), e.getOperations());
                ret.combineValues(transformed);
            }
        }
        return ret;
    }

    public void filter(final int limitUid, final String[] limitIfaces, final int limitTag) {
        if (limitUid == -1 && limitTag == -1 && limitIfaces == INTERFACES_ALL) {
            return;
        }
        filter(new Predicate() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda5
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NetworkStats.lambda$filter$5(limitUid, limitTag, limitIfaces, (NetworkStats.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$filter$5(int limitUid, int limitTag, String[] limitIfaces, Entry e) {
        return (limitUid == -1 || limitUid == e.uid) && (limitTag == -1 || limitTag == e.tag) && (limitIfaces == INTERFACES_ALL || CollectionUtils.contains(limitIfaces, e.iface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$filterDebugEntries$6(Entry e) {
        return e.set < 1000;
    }

    public void filterDebugEntries() {
        filter(new Predicate() { // from class: android.net.NetworkStats$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return NetworkStats.lambda$filterDebugEntries$6((NetworkStats.Entry) obj);
            }
        });
    }

    private void filter(Predicate<Entry> predicate) {
        Entry entry = new Entry();
        int nextOutputEntry = 0;
        for (int i = 0; i < this.size; i++) {
            entry = getValues(i, entry);
            if (predicate.test(entry)) {
                if (nextOutputEntry != i) {
                    setValues(nextOutputEntry, entry);
                }
                nextOutputEntry++;
            }
        }
        this.size = nextOutputEntry;
    }

    public void dump(String prefix, PrintWriter pw) {
        pw.print(prefix);
        pw.print("NetworkStats: elapsedRealtime=");
        pw.println(this.elapsedRealtime);
        for (int i = 0; i < this.size; i++) {
            pw.print(prefix);
            pw.print("  [");
            pw.print(i);
            pw.print("]");
            pw.print(" iface=");
            pw.print(this.iface[i]);
            pw.print(" uid=");
            pw.print(this.uid[i]);
            pw.print(" set=");
            pw.print(setToString(this.set[i]));
            pw.print(" tag=");
            pw.print(tagToString(this.tag[i]));
            pw.print(" metered=");
            pw.print(meteredToString(this.metered[i]));
            pw.print(" roaming=");
            pw.print(roamingToString(this.roaming[i]));
            pw.print(" defaultNetwork=");
            pw.print(defaultNetworkToString(this.defaultNetwork[i]));
            pw.print(" rxBytes=");
            pw.print(this.rxBytes[i]);
            pw.print(" rxPackets=");
            pw.print(this.rxPackets[i]);
            pw.print(" txBytes=");
            pw.print(this.txBytes[i]);
            pw.print(" txPackets=");
            pw.print(this.txPackets[i]);
            pw.print(" operations=");
            pw.println(this.operations[i]);
        }
    }

    public static String setToString(int set) {
        switch (set) {
            case -1:
                return "ALL";
            case 0:
                return "DEFAULT";
            case 1:
                return "FOREGROUND";
            case SET_DBG_VPN_IN /* 1001 */:
                return "DBG_VPN_IN";
            case SET_DBG_VPN_OUT /* 1002 */:
                return "DBG_VPN_OUT";
            default:
                return "UNKNOWN";
        }
    }

    public static String setToCheckinString(int set) {
        switch (set) {
            case -1:
                return "all";
            case 0:
                return "def";
            case 1:
                return "fg";
            case SET_DBG_VPN_IN /* 1001 */:
                return "vpnin";
            case SET_DBG_VPN_OUT /* 1002 */:
                return "vpnout";
            default:
                return "unk";
        }
    }

    public static boolean setMatches(int querySet, int dataSet) {
        if (querySet == dataSet) {
            return true;
        }
        return querySet == -1 && dataSet < 1000;
    }

    public static String tagToString(int tag) {
        return "0x" + Integer.toHexString(tag);
    }

    public static String meteredToString(int metered) {
        switch (metered) {
            case -1:
                return "ALL";
            case 0:
                return "NO";
            case 1:
                return "YES";
            default:
                return "UNKNOWN";
        }
    }

    public static String roamingToString(int roaming) {
        switch (roaming) {
            case -1:
                return "ALL";
            case 0:
                return "NO";
            case 1:
                return "YES";
            default:
                return "UNKNOWN";
        }
    }

    public static String defaultNetworkToString(int defaultNetwork) {
        switch (defaultNetwork) {
            case -1:
                return "ALL";
            case 0:
                return "NO";
            case 1:
                return "YES";
            default:
                return "UNKNOWN";
        }
    }

    public String toString() {
        CharArrayWriter writer = new CharArrayWriter();
        dump("", new PrintWriter(writer));
        return writer.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void migrateTun(int tunUid, String tunIface, List<String> underlyingIfaces) {
        Entry tunIfaceTotal = new Entry();
        Entry[] perInterfaceTotal = new Entry[underlyingIfaces.size()];
        Entry underlyingIfacesTotal = new Entry();
        for (int i = 0; i < perInterfaceTotal.length; i++) {
            perInterfaceTotal[i] = new Entry();
        }
        tunAdjustmentInit(tunUid, tunIface, underlyingIfaces, tunIfaceTotal, perInterfaceTotal, underlyingIfacesTotal);
        Entry[] moved = addTrafficToApplications(tunUid, tunIface, underlyingIfaces, tunIfaceTotal, perInterfaceTotal, underlyingIfacesTotal);
        deductTrafficFromVpnApp(tunUid, underlyingIfaces, moved);
    }

    private void tunAdjustmentInit(int tunUid, String tunIface, List<String> underlyingIfaces, Entry tunIfaceTotal, Entry[] perInterfaceTotal, Entry underlyingIfacesTotal) {
        Entry recycle = new Entry();
        for (int i = 0; i < this.size; i++) {
            getValues(i, recycle);
            if (recycle.uid == -1) {
                throw new IllegalStateException("Cannot adjust VPN accounting on an iface aggregated NetworkStats.");
            }
            if (recycle.set == 1001 || recycle.set == 1002) {
                throw new IllegalStateException("Cannot adjust VPN accounting on a NetworkStats containing SET_DBG_VPN_*");
            }
            if (recycle.tag == 0) {
                if (tunUid == 1000) {
                    if (tunIface.equals(recycle.iface)) {
                        tunIfaceTotal.add(recycle);
                        underlyingIfacesTotal.add(recycle);
                        if (perInterfaceTotal.length > 0) {
                            perInterfaceTotal[0].add(recycle);
                        }
                    }
                } else if (recycle.uid == tunUid) {
                    int j = 0;
                    while (true) {
                        if (j >= underlyingIfaces.size()) {
                            break;
                        }
                        if (!Objects.equals(underlyingIfaces.get(j), recycle.iface)) {
                            j++;
                        } else {
                            perInterfaceTotal[j].add(recycle);
                            underlyingIfacesTotal.add(recycle);
                            break;
                        }
                    }
                } else if (tunIface.equals(recycle.iface)) {
                    tunIfaceTotal.add(recycle);
                }
            }
        }
    }

    private Entry[] addTrafficToApplications(int tunUid, String tunIface, List<String> underlyingIfaces, Entry tunIfaceTotal, Entry[] perInterfaceTotal, Entry underlyingIfacesTotal) {
        long totalTxBytes;
        long txPacketsAcrossUnderlyingIfaces;
        long totalTxPackets;
        long operationsAcrossUnderlyingIfaces;
        int origSize;
        int i;
        int i2 = tunUid;
        Entry[] moved = new Entry[underlyingIfaces.size()];
        for (int i3 = 0; i3 < underlyingIfaces.size(); i3++) {
            moved[i3] = new Entry();
        }
        Entry tmpEntry = new Entry();
        int origSize2 = this.size;
        int i4 = 0;
        while (i4 < origSize2) {
            if (Objects.equals(this.iface[i4], tunIface) && (this.uid[i4] != i2 || i2 == 1000)) {
                tmpEntry.uid = this.uid[i4];
                tmpEntry.tag = this.tag[i4];
                tmpEntry.metered = this.metered[i4];
                tmpEntry.roaming = this.roaming[i4];
                tmpEntry.defaultNetwork = this.defaultNetwork[i4];
                long totalRxBytes = 0;
                if (tunIfaceTotal.rxBytes > 0) {
                    long rxBytesAcrossUnderlyingIfaces = NetworkStatsUtils.multiplySafeByRational(underlyingIfacesTotal.rxBytes, this.rxBytes[i4], tunIfaceTotal.rxBytes);
                    totalRxBytes = Math.min(this.rxBytes[i4], rxBytesAcrossUnderlyingIfaces);
                }
                long totalRxPackets = 0;
                if (tunIfaceTotal.rxPackets > 0) {
                    long rxPacketsAcrossUnderlyingIfaces = NetworkStatsUtils.multiplySafeByRational(underlyingIfacesTotal.rxPackets, this.rxPackets[i4], tunIfaceTotal.rxPackets);
                    totalRxPackets = Math.min(this.rxPackets[i4], rxPacketsAcrossUnderlyingIfaces);
                }
                long txBytesAcrossUnderlyingIfaces = 0;
                if (tunIfaceTotal.txBytes > 0) {
                    long j = underlyingIfacesTotal.txBytes;
                    long j2 = this.txBytes[i4];
                    long totalTxBytes2 = tunIfaceTotal.txBytes;
                    long txBytesAcrossUnderlyingIfaces2 = NetworkStatsUtils.multiplySafeByRational(j, j2, totalTxBytes2);
                    txBytesAcrossUnderlyingIfaces = Math.min(this.txBytes[i4], txBytesAcrossUnderlyingIfaces2);
                }
                long totalTxPackets2 = tunIfaceTotal.txPackets;
                if (totalTxPackets2 <= 0) {
                    totalTxBytes = txBytesAcrossUnderlyingIfaces;
                    txPacketsAcrossUnderlyingIfaces = 0;
                } else {
                    long j3 = underlyingIfacesTotal.txPackets;
                    long j4 = this.txPackets[i4];
                    totalTxBytes = txBytesAcrossUnderlyingIfaces;
                    long totalTxBytes3 = tunIfaceTotal.txPackets;
                    long txPacketsAcrossUnderlyingIfaces2 = NetworkStatsUtils.multiplySafeByRational(j3, j4, totalTxBytes3);
                    txPacketsAcrossUnderlyingIfaces = Math.min(this.txPackets[i4], txPacketsAcrossUnderlyingIfaces2);
                }
                long totalOperations = tunIfaceTotal.operations;
                if (totalOperations <= 0) {
                    totalTxPackets = txPacketsAcrossUnderlyingIfaces;
                    operationsAcrossUnderlyingIfaces = 0;
                } else {
                    long j5 = underlyingIfacesTotal.operations;
                    long j6 = this.operations[i4];
                    totalTxPackets = txPacketsAcrossUnderlyingIfaces;
                    long totalTxPackets3 = tunIfaceTotal.operations;
                    long operationsAcrossUnderlyingIfaces2 = NetworkStatsUtils.multiplySafeByRational(j5, j6, totalTxPackets3);
                    operationsAcrossUnderlyingIfaces = Math.min(this.operations[i4], operationsAcrossUnderlyingIfaces2);
                }
                int j7 = 0;
                while (j7 < underlyingIfaces.size()) {
                    tmpEntry.iface = underlyingIfaces.get(j7);
                    tmpEntry.rxBytes = 0L;
                    tmpEntry.set = this.set[i4];
                    if (underlyingIfacesTotal.rxBytes <= 0) {
                        origSize = origSize2;
                        i = i4;
                    } else {
                        origSize = origSize2;
                        i = i4;
                        tmpEntry.rxBytes = NetworkStatsUtils.multiplySafeByRational(totalRxBytes, perInterfaceTotal[j7].rxBytes, underlyingIfacesTotal.rxBytes);
                    }
                    tmpEntry.rxPackets = 0L;
                    if (underlyingIfacesTotal.rxPackets > 0) {
                        tmpEntry.rxPackets = NetworkStatsUtils.multiplySafeByRational(totalRxPackets, perInterfaceTotal[j7].rxPackets, underlyingIfacesTotal.rxPackets);
                    }
                    tmpEntry.txBytes = 0L;
                    if (underlyingIfacesTotal.txBytes > 0) {
                        tmpEntry.txBytes = NetworkStatsUtils.multiplySafeByRational(totalTxBytes, perInterfaceTotal[j7].txBytes, underlyingIfacesTotal.txBytes);
                    }
                    tmpEntry.txPackets = 0L;
                    if (underlyingIfacesTotal.txPackets > 0) {
                        tmpEntry.txPackets = NetworkStatsUtils.multiplySafeByRational(totalTxPackets, perInterfaceTotal[j7].txPackets, underlyingIfacesTotal.txPackets);
                    }
                    tmpEntry.operations = 0L;
                    if (underlyingIfacesTotal.operations > 0) {
                        tmpEntry.operations = NetworkStatsUtils.multiplySafeByRational(operationsAcrossUnderlyingIfaces, perInterfaceTotal[j7].operations, underlyingIfacesTotal.operations);
                    }
                    combineValues(tmpEntry);
                    if (this.tag[i] == 0) {
                        moved[j7].add(tmpEntry);
                        tmpEntry.set = SET_DBG_VPN_IN;
                        combineValues(tmpEntry);
                    }
                    j7++;
                    origSize2 = origSize;
                    i4 = i;
                }
            }
            i4++;
            i2 = tunUid;
            origSize2 = origSize2;
        }
        return moved;
    }

    private void deductTrafficFromVpnApp(int tunUid, List<String> underlyingIfaces, Entry[] moved) {
        if (tunUid == 1000) {
            return;
        }
        for (int i = 0; i < underlyingIfaces.size(); i++) {
            moved[i].uid = tunUid;
            moved[i].set = SET_DBG_VPN_OUT;
            moved[i].tag = 0;
            moved[i].iface = underlyingIfaces.get(i);
            moved[i].metered = -1;
            moved[i].roaming = -1;
            moved[i].defaultNetwork = -1;
            combineValues(moved[i]);
            int idxVpnBackground = findIndex(underlyingIfaces.get(i), tunUid, 0, 0, 0, 0, 0);
            if (idxVpnBackground != -1) {
                tunSubtract(idxVpnBackground, this, moved[i]);
            }
            int idxVpnForeground = findIndex(underlyingIfaces.get(i), tunUid, 1, 0, 0, 0, 0);
            if (idxVpnForeground != -1) {
                tunSubtract(idxVpnForeground, this, moved[i]);
            }
        }
    }

    private static void tunSubtract(int i, NetworkStats left, Entry right) {
        long rxBytes = Math.min(left.rxBytes[i], right.rxBytes);
        long[] jArr = left.rxBytes;
        jArr[i] = jArr[i] - rxBytes;
        right.rxBytes -= rxBytes;
        long rxPackets = Math.min(left.rxPackets[i], right.rxPackets);
        long[] jArr2 = left.rxPackets;
        jArr2[i] = jArr2[i] - rxPackets;
        right.rxPackets -= rxPackets;
        long txBytes = Math.min(left.txBytes[i], right.txBytes);
        long[] jArr3 = left.txBytes;
        jArr3[i] = jArr3[i] - txBytes;
        right.txBytes -= txBytes;
        long txPackets = Math.min(left.txPackets[i], right.txPackets);
        long[] jArr4 = left.txPackets;
        jArr4[i] = jArr4[i] - txPackets;
        right.txPackets -= txPackets;
    }
}
