package android.net;

import android.annotation.SystemApi;
import android.net.NetworkStats;
import android.net.NetworkStatsCollection;
import android.net.NetworkStatsHistory;
import android.net.NetworkTemplate;
import android.net.connectivity.android.net.NetworkIdentitySet;
import android.net.connectivity.android.net.NetworkStatsAccess;
import android.net.connectivity.android.util.IndentingPrintWriter;
import android.net.connectivity.com.android.internal.util.FileRotator;
import android.net.connectivity.com.android.modules.utils.FastDataInput;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.connectivity.com.android.net.module.util.NetworkStatsUtils;
import android.os.Binder;
import android.telephony.SubscriptionPlan;
import android.util.ArrayMap;
import android.util.AtomicFile;
import android.util.Log;
import android.util.Range;
import android.util.proto.ProtoOutputStream;
import java.io.BufferedInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.ProtocolException;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import libcore.io.IoUtils;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class NetworkStatsCollection implements FileRotator.Reader, FileRotator.Writer {
    private static final int FILE_MAGIC = 1095648596;
    private static final String TAG = NetworkStatsCollection.class.getSimpleName();
    private static final int VERSION_NETWORK_INIT = 1;
    private static final int VERSION_UID_INIT = 1;
    private static final int VERSION_UID_WITH_IDENT = 2;
    private static final int VERSION_UID_WITH_SET = 4;
    private static final int VERSION_UID_WITH_TAG = 3;
    private static final int VERSION_UNIFIED_INIT = 16;
    private final long mBucketDurationMillis;
    private boolean mDirty;
    private long mEndMillis;
    private long mStartMillis;
    private ArrayMap<Key, NetworkStatsHistory> mStats;
    private long mTotalBytes;
    private final boolean mUseFastDataInput;

    public NetworkStatsCollection(long bucketDurationMillis) {
        this(bucketDurationMillis, false);
    }

    public NetworkStatsCollection(long bucketDurationMillis, boolean useFastDataInput) {
        this.mStats = new ArrayMap<>();
        this.mBucketDurationMillis = bucketDurationMillis;
        this.mUseFastDataInput = useFastDataInput;
        reset();
    }

    public void clear() {
        reset();
    }

    public void reset() {
        this.mStats.clear();
        this.mStartMillis = Long.MAX_VALUE;
        this.mEndMillis = Long.MIN_VALUE;
        this.mTotalBytes = 0L;
        this.mDirty = false;
    }

    public long getStartMillis() {
        return this.mStartMillis;
    }

    public long getFirstAtomicBucketMillis() {
        if (this.mStartMillis == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return this.mStartMillis + this.mBucketDurationMillis;
    }

    public long getEndMillis() {
        return this.mEndMillis;
    }

    public long getTotalBytes() {
        return this.mTotalBytes;
    }

    public boolean isDirty() {
        return this.mDirty;
    }

    public void clearDirty() {
        this.mDirty = false;
    }

    public boolean isEmpty() {
        return this.mStartMillis == Long.MAX_VALUE && this.mEndMillis == Long.MIN_VALUE;
    }

    public long roundUp(long time) {
        if (time == Long.MIN_VALUE || time == Long.MAX_VALUE || time == -1) {
            return time;
        }
        long mod = time % this.mBucketDurationMillis;
        if (mod > 0) {
            return (time - mod) + this.mBucketDurationMillis;
        }
        return time;
    }

    public long roundDown(long time) {
        if (time == Long.MIN_VALUE || time == Long.MAX_VALUE || time == -1) {
            return time;
        }
        long mod = time % this.mBucketDurationMillis;
        if (mod > 0) {
            return time - mod;
        }
        return time;
    }

    public int[] getRelevantUids(int accessLevel) {
        return getRelevantUids(accessLevel, Binder.getCallingUid());
    }

    public int[] getRelevantUids(int accessLevel, int callerUid) {
        int j;
        ArrayList<Integer> uids = new ArrayList<>();
        for (int i = 0; i < this.mStats.size(); i++) {
            Key key = this.mStats.keyAt(i);
            if (NetworkStatsAccess.isAccessibleToUser(key.uid, callerUid, accessLevel) && (j = Collections.binarySearch(uids, new Integer(key.uid))) < 0) {
                uids.add(~j, Integer.valueOf(key.uid));
            }
        }
        return CollectionUtils.toIntArray(uids);
    }

    public NetworkStatsHistory getHistory(NetworkTemplate template, SubscriptionPlan augmentPlan, int uid, int set, int tag, int fields, long start, long end, int accessLevel, int callerUid) {
        long collectEnd;
        long augmentStart;
        long collectEnd2;
        long augmentEnd;
        long collectStart;
        long j;
        if (NetworkStatsAccess.isAccessibleToUser(uid, callerUid, accessLevel)) {
            int bucketEstimate = (int) NetworkStatsUtils.constrain((end - start) / this.mBucketDurationMillis, 0L, 15552000000L / this.mBucketDurationMillis);
            NetworkStatsHistory combined = new NetworkStatsHistory(this.mBucketDurationMillis, bucketEstimate, fields);
            if (start == end) {
                return combined;
            }
            long augmentStart2 = -1;
            long augmentEnd2 = augmentPlan != null ? augmentPlan.getDataUsageTime() : -1L;
            long collectStart2 = start;
            long collectEnd3 = end;
            if (augmentEnd2 == -1) {
                collectEnd = collectEnd3;
            } else {
                Iterator<Range<ZonedDateTime>> it = augmentPlan.cycleIterator();
                while (true) {
                    if (!it.hasNext()) {
                        collectEnd = collectEnd3;
                        break;
                    }
                    Range<ZonedDateTime> cycle = it.next();
                    long cycleStart = cycle.getLower().toInstant().toEpochMilli();
                    long cycleEnd = cycle.getUpper().toInstant().toEpochMilli();
                    if (cycleStart <= augmentEnd2 && augmentEnd2 < cycleEnd) {
                        augmentStart2 = cycleStart;
                        collectStart2 = Long.min(collectStart2, augmentStart2);
                        collectEnd = Long.max(collectEnd3, augmentEnd2);
                        break;
                    }
                    collectEnd3 = collectEnd3;
                }
            }
            if (augmentStart2 == -1) {
                augmentStart = augmentStart2;
                collectEnd2 = collectEnd;
                augmentEnd = augmentEnd2;
                collectStart = collectStart2;
            } else {
                long augmentStart3 = roundUp(augmentStart2);
                long augmentEnd3 = roundDown(augmentEnd2);
                long collectStart3 = roundDown(collectStart2);
                augmentStart = augmentStart3;
                collectEnd2 = roundUp(collectEnd);
                augmentEnd = augmentEnd3;
                collectStart = collectStart3;
            }
            for (int i = 0; i < this.mStats.size(); i++) {
                Key key = this.mStats.keyAt(i);
                if (key.uid == uid && NetworkStats.setMatches(set, key.set)) {
                    if (key.tag == tag && templateMatches(template, key.ident)) {
                        NetworkStatsHistory value = this.mStats.valueAt(i);
                        combined.recordHistory(value, collectStart, collectEnd2);
                    }
                }
            }
            if (augmentStart != -1) {
                NetworkStatsHistory.Entry entry = combined.getValues(augmentStart, augmentEnd, null);
                if (entry.rxBytes == 0 || entry.txBytes == 0) {
                    j = 0;
                    long j2 = augmentStart;
                    long j3 = augmentEnd;
                    combined.recordData(j2, j3, new NetworkStats.Entry(NetworkStats.IFACE_ALL, -1, 0, 0, 0, 0, 0, 1L, 0L, 1L, 0L, 0L));
                    combined.getValues(j2, j3, entry);
                } else {
                    j = 0;
                }
                long rawBytes = entry.rxBytes + entry.txBytes == j ? 1L : entry.rxBytes + entry.txBytes;
                long rawRxBytes = entry.rxBytes == 0 ? 1L : entry.rxBytes;
                long rawTxBytes = entry.txBytes == 0 ? 1L : entry.txBytes;
                long targetBytes = augmentPlan.getDataUsageBytes();
                long targetRxBytes = NetworkStatsUtils.multiplySafeByRational(targetBytes, rawRxBytes, rawBytes);
                long targetTxBytes = NetworkStatsUtils.multiplySafeByRational(targetBytes, rawTxBytes, rawBytes);
                long beforeTotal = combined.getTotalBytes();
                int i2 = 0;
                while (i2 < combined.size()) {
                    combined.getValues(i2, entry);
                    long targetBytes2 = targetBytes;
                    if (entry.bucketStart >= augmentStart && entry.bucketStart + entry.bucketDuration <= augmentEnd) {
                        entry.rxBytes = NetworkStatsUtils.multiplySafeByRational(targetRxBytes, entry.rxBytes, rawRxBytes);
                        entry.txBytes = NetworkStatsUtils.multiplySafeByRational(targetTxBytes, entry.txBytes, rawTxBytes);
                        entry.rxPackets = 0L;
                        entry.txPackets = 0L;
                        combined.setValues(i2, entry);
                    }
                    i2++;
                    targetBytes = targetBytes2;
                }
                long deltaTotal = combined.getTotalBytes() - beforeTotal;
                if (deltaTotal != 0) {
                    Log.d(TAG, "Augmented network usage by " + deltaTotal + " bytes");
                }
                NetworkStatsHistory sliced = new NetworkStatsHistory(this.mBucketDurationMillis, bucketEstimate, fields);
                sliced.recordHistory(combined, start, end);
                return sliced;
            }
            return combined;
        }
        throw new SecurityException("Network stats history of uid " + uid + " is forbidden for caller " + callerUid);
    }

    public NetworkStats getSummary(NetworkTemplate networkTemplate, long j, long j2, int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        NetworkStats networkStats = new NetworkStats(j2 - j, 24);
        if (j == j2) {
            return networkStats;
        }
        NetworkStats.Entry entry = new NetworkStats.Entry();
        NetworkStatsHistory.Entry entry2 = null;
        for (int i3 = 0; i3 < this.mStats.size(); i3++) {
            Key keyAt = this.mStats.keyAt(i3);
            if (keyAt != null && templateMatches(networkTemplate, keyAt.ident) && NetworkStatsAccess.isAccessibleToUser(keyAt.uid, i2, i) && keyAt.set < 1000) {
                NetworkStatsHistory.Entry values = this.mStats.valueAt(i3).getValues(j, j2, currentTimeMillis, entry2);
                entry.iface = NetworkStats.IFACE_ALL;
                entry.uid = keyAt.uid;
                entry.set = keyAt.set;
                entry.tag = keyAt.tag;
                entry.defaultNetwork = keyAt.ident.areAllMembersOnDefaultNetwork() ? 1 : 0;
                entry.metered = keyAt.ident.isAnyMemberMetered() ? 1 : 0;
                entry.roaming = keyAt.ident.isAnyMemberRoaming() ? 1 : 0;
                entry.rxBytes = values.rxBytes;
                entry.rxPackets = values.rxPackets;
                entry.txBytes = values.txBytes;
                entry.txPackets = values.txPackets;
                entry.operations = values.operations;
                if (!entry.isEmpty()) {
                    networkStats.combineValues(entry);
                }
                entry2 = values;
            }
        }
        return networkStats;
    }

    public void recordData(NetworkIdentitySet ident, int uid, int set, int tag, long start, long end, NetworkStats.Entry entry) {
        NetworkStatsHistory history = findOrCreateHistory(ident, uid, set, tag);
        history.recordData(start, end, entry);
        noteRecordedHistory(history.getStart(), history.getEnd(), entry.rxBytes + entry.txBytes);
    }

    public void recordHistory(Key key, NetworkStatsHistory history) {
        Objects.requireNonNull(key);
        Objects.requireNonNull(history);
        if (history.size() == 0) {
            return;
        }
        noteRecordedHistory(history.getStart(), history.getEnd(), history.getTotalBytes());
        NetworkStatsHistory target = this.mStats.get(key);
        if (target == null) {
            target = new NetworkStatsHistory(history.getBucketDuration());
            this.mStats.put(key, target);
        }
        target.recordEntireHistory(history);
    }

    public void recordCollection(NetworkStatsCollection another) {
        Objects.requireNonNull(another);
        for (int i = 0; i < another.mStats.size(); i++) {
            Key key = another.mStats.keyAt(i);
            NetworkStatsHistory value = another.mStats.valueAt(i);
            recordHistory(key, value);
        }
    }

    private NetworkStatsHistory findOrCreateHistory(NetworkIdentitySet ident, int uid, int set, int tag) {
        Key key = new Key(ident, uid, set, tag);
        NetworkStatsHistory existing = this.mStats.get(key);
        NetworkStatsHistory updated = null;
        if (existing == null) {
            updated = new NetworkStatsHistory(this.mBucketDurationMillis, 10);
        } else if (existing.getBucketDuration() != this.mBucketDurationMillis) {
            updated = new NetworkStatsHistory(existing, this.mBucketDurationMillis);
        }
        if (updated != null) {
            this.mStats.put(key, updated);
            return updated;
        }
        return existing;
    }

    public void read(InputStream in) throws IOException {
        if (this.mUseFastDataInput) {
            read(FastDataInput.obtain(in));
        } else {
            read((DataInput) new DataInputStream(in));
        }
    }

    private void read(DataInput in) throws IOException {
        int magic = in.readInt();
        if (magic != FILE_MAGIC) {
            throw new ProtocolException("unexpected magic: " + magic);
        }
        int version = in.readInt();
        switch (version) {
            case 16:
                int identSize = in.readInt();
                for (int i = 0; i < identSize; i++) {
                    NetworkIdentitySet ident = new NetworkIdentitySet(in);
                    int size = in.readInt();
                    for (int j = 0; j < size; j++) {
                        int uid = in.readInt();
                        int set = in.readInt();
                        int tag = in.readInt();
                        Key key = new Key(ident, uid, set, tag);
                        NetworkStatsHistory history = new NetworkStatsHistory(in);
                        recordHistory(key, history);
                    }
                }
                return;
            default:
                throw new ProtocolException("unexpected version: " + version);
        }
    }

    public void write(OutputStream out) throws IOException {
        write((DataOutput) new DataOutputStream(out));
        out.flush();
    }

    private void write(DataOutput out) throws IOException {
        HashMap<NetworkIdentitySet, ArrayList<Key>> keysByIdent = new HashMap<>();
        for (Key key : this.mStats.keySet()) {
            ArrayList<Key> keys = keysByIdent.get(key.ident);
            if (keys == null) {
                keys = new ArrayList<>();
                keysByIdent.put(key.ident, keys);
            }
            keys.add(key);
        }
        out.writeInt(FILE_MAGIC);
        out.writeInt(16);
        out.writeInt(keysByIdent.size());
        for (NetworkIdentitySet ident : keysByIdent.keySet()) {
            ArrayList<Key> keys2 = keysByIdent.get(ident);
            ident.writeToStream(out);
            out.writeInt(keys2.size());
            Iterator<Key> it = keys2.iterator();
            while (it.hasNext()) {
                Key key2 = it.next();
                NetworkStatsHistory history = this.mStats.get(key2);
                out.writeInt(key2.uid);
                out.writeInt(key2.set);
                out.writeInt(key2.tag);
                history.writeToStream(out);
            }
        }
    }

    @Deprecated
    public void readLegacyNetwork(File file) throws IOException {
        int magic;
        AtomicFile inputFile = new AtomicFile(file);
        DataInputStream in = null;
        try {
            in = new DataInputStream(new BufferedInputStream(inputFile.openRead()));
            magic = in.readInt();
        } catch (FileNotFoundException e) {
        } catch (Throwable th) {
            IoUtils.closeQuietly((AutoCloseable) null);
            throw th;
        }
        if (magic != FILE_MAGIC) {
            throw new ProtocolException("unexpected magic: " + magic);
        }
        int version = in.readInt();
        switch (version) {
            case 1:
                int size = in.readInt();
                for (int i = 0; i < size; i++) {
                    NetworkIdentitySet ident = new NetworkIdentitySet(in);
                    NetworkStatsHistory history = new NetworkStatsHistory(in);
                    Key key = new Key(ident, -1, -1, 0);
                    recordHistory(key, history);
                }
                break;
            default:
                throw new ProtocolException("unexpected version: " + version);
        }
        IoUtils.closeQuietly(in);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0025. Please report as an issue. */
    @Deprecated
    public void readLegacyUid(File file, boolean onlyTags) throws IOException {
        int magic;
        AtomicFile inputFile = new AtomicFile(file);
        DataInputStream in = null;
        try {
            in = new DataInputStream(new BufferedInputStream(inputFile.openRead()));
            magic = in.readInt();
            try {
            } catch (FileNotFoundException e) {
            } catch (Throwable th) {
                th = th;
                IoUtils.closeQuietly(in);
                throw th;
            }
        } catch (FileNotFoundException e2) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (magic != FILE_MAGIC) {
            throw new ProtocolException("unexpected magic: " + magic);
        }
        int version = in.readInt();
        switch (version) {
            case 1:
                IoUtils.closeQuietly(in);
                return;
            case 2:
                IoUtils.closeQuietly(in);
                return;
            case 3:
            case 4:
                int identSize = in.readInt();
                for (int i = 0; i < identSize; i++) {
                    NetworkIdentitySet ident = new NetworkIdentitySet(in);
                    int size = in.readInt();
                    for (int j = 0; j < size; j++) {
                        int uid = in.readInt();
                        int set = version >= 4 ? in.readInt() : 0;
                        int tag = in.readInt();
                        Key key = new Key(ident, uid, set, tag);
                        NetworkStatsHistory history = new NetworkStatsHistory(in);
                        if ((tag == 0) != onlyTags) {
                            recordHistory(key, history);
                        }
                    }
                }
                IoUtils.closeQuietly(in);
                return;
            default:
                throw new ProtocolException("unexpected version: " + version);
        }
    }

    public void removeUids(int[] uids) {
        ArrayList<Key> knownKeys = new ArrayList<>();
        knownKeys.addAll(this.mStats.keySet());
        Iterator<Key> it = knownKeys.iterator();
        while (it.hasNext()) {
            Key key = it.next();
            try {
                if (CollectionUtils.contains(uids, key.uid) || (key.uid >= 9991000 && CollectionUtils.contains(uids, Integer.parseInt(Integer.toString(key.uid).substring(3))))) {
                    if (key.tag == 0) {
                        NetworkStatsHistory uidHistory = this.mStats.get(key);
                        NetworkStatsHistory removedHistory = findOrCreateHistory(key.ident, -4, 0, 0);
                        removedHistory.recordEntireHistory(uidHistory);
                    }
                    this.mStats.remove(key);
                    this.mDirty = true;
                }
            } catch (NullPointerException | NumberFormatException e) {
                Log.d(TAG, "remove cloneapp uid error " + key.uid);
            }
        }
    }

    public void removeHistoryBefore(long cutoffMillis) {
        ArrayList<Key> knownKeys = new ArrayList<>();
        knownKeys.addAll(this.mStats.keySet());
        Iterator<Key> it = knownKeys.iterator();
        while (it.hasNext()) {
            Key key = it.next();
            NetworkStatsHistory history = this.mStats.get(key);
            if (history.getStart() <= cutoffMillis) {
                history.removeBucketsStartingBefore(cutoffMillis);
                if (history.size() == 0) {
                    this.mStats.remove(key);
                }
                this.mDirty = true;
            }
        }
    }

    private void noteRecordedHistory(long startMillis, long endMillis, long totalBytes) {
        if (startMillis < this.mStartMillis) {
            this.mStartMillis = startMillis;
        }
        if (endMillis > this.mEndMillis) {
            this.mEndMillis = endMillis;
        }
        this.mTotalBytes += totalBytes;
        this.mDirty = true;
    }

    private int estimateBuckets() {
        return (int) (Math.min(this.mEndMillis - this.mStartMillis, 3024000000L) / this.mBucketDurationMillis);
    }

    private ArrayList<Key> getSortedKeys() {
        ArrayList<Key> keys = new ArrayList<>();
        keys.addAll(this.mStats.keySet());
        Collections.sort(keys, new Comparator() { // from class: android.net.NetworkStatsCollection$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare;
                compare = NetworkStatsCollection.Key.compare((NetworkStatsCollection.Key) obj, (NetworkStatsCollection.Key) obj2);
                return compare;
            }
        });
        return keys;
    }

    public void dump(IndentingPrintWriter pw) {
        Iterator<Key> it = getSortedKeys().iterator();
        while (it.hasNext()) {
            Key key = it.next();
            pw.print("ident=");
            pw.print(key.ident.toString());
            pw.print(" uid=");
            pw.print(key.uid);
            pw.print(" set=");
            pw.print(NetworkStats.setToString(key.set));
            pw.print(" tag=");
            pw.println(NetworkStats.tagToString(key.tag));
            NetworkStatsHistory history = this.mStats.get(key);
            pw.increaseIndent();
            history.dump(pw, true);
            pw.decreaseIndent();
        }
    }

    public void dumpDebug(ProtoOutputStream proto, long tag) {
        long start = proto.start(tag);
        Iterator<Key> it = getSortedKeys().iterator();
        while (it.hasNext()) {
            Key key = it.next();
            long startStats = proto.start(2246267895809L);
            long startKey = proto.start(1146756268033L);
            key.ident.dumpDebug(proto, 1146756268033L);
            proto.write(1120986464258L, key.uid);
            proto.write(1120986464259L, key.set);
            proto.write(1120986464260L, key.tag);
            proto.end(startKey);
            NetworkStatsHistory history = this.mStats.get(key);
            history.dumpDebug(proto, 1146756268034L);
            proto.end(startStats);
        }
        proto.end(start);
    }

    public void dumpCheckin(PrintWriter pw, long start, long end) {
        dumpCheckin(pw, start, end, new NetworkTemplate.Builder(1).setMeteredness(1).build(), "cell");
        dumpCheckin(pw, start, end, new NetworkTemplate.Builder(4).build(), "wifi");
        dumpCheckin(pw, start, end, new NetworkTemplate.Builder(5).build(), "eth");
        dumpCheckin(pw, start, end, new NetworkTemplate.Builder(8).build(), "bt");
        dumpCheckin(pw, start, end, new NetworkTemplate.Builder(9).build(), "proxy");
    }

    private void dumpCheckin(PrintWriter pw, long start, long end, NetworkTemplate groupTemplate, String groupPrefix) {
        NetworkStatsHistory groupHistory;
        ArrayMap<Key, NetworkStatsHistory> grouped = new ArrayMap<>();
        for (int i = 0; i < this.mStats.size(); i++) {
            Key key = this.mStats.keyAt(i);
            NetworkStatsHistory value = this.mStats.valueAt(i);
            if (templateMatches(groupTemplate, key.ident) && key.set < 1000) {
                Key groupKey = new Key(new NetworkIdentitySet(), key.uid, key.set, key.tag);
                NetworkStatsHistory groupHistory2 = grouped.get(groupKey);
                if (groupHistory2 != null) {
                    groupHistory = groupHistory2;
                } else {
                    NetworkStatsHistory groupHistory3 = new NetworkStatsHistory(value.getBucketDuration());
                    grouped.put(groupKey, groupHistory3);
                    groupHistory = groupHistory3;
                }
                groupHistory.recordHistory(value, start, end);
            }
        }
        for (int i2 = 0; i2 < grouped.size(); i2++) {
            Key key2 = grouped.keyAt(i2);
            NetworkStatsHistory value2 = grouped.valueAt(i2);
            if (value2.size() != 0) {
                pw.print("c,");
                pw.print(groupPrefix);
                pw.print(',');
                pw.print(key2.uid);
                pw.print(',');
                pw.print(NetworkStats.setToCheckinString(key2.set));
                pw.print(',');
                pw.print(key2.tag);
                pw.println();
                value2.dumpCheckin(pw);
            }
        }
    }

    private static boolean templateMatches(NetworkTemplate template, NetworkIdentitySet identSet) {
        Iterator<NetworkIdentity> it = identSet.iterator();
        while (it.hasNext()) {
            NetworkIdentity ident = it.next();
            if (template.matches(ident)) {
                return true;
            }
        }
        return false;
    }

    public Map<Key, NetworkStatsHistory> getEntries() {
        return new ArrayMap(this.mStats);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private final long mBucketDurationMillis;
        private final ArrayMap<Key, NetworkStatsHistory> mEntries = new ArrayMap<>();

        public Builder(long bucketDurationMillis) {
            this.mBucketDurationMillis = bucketDurationMillis;
        }

        public Builder addEntry(Key key, NetworkStatsHistory history) {
            Objects.requireNonNull(key);
            Objects.requireNonNull(history);
            List<NetworkStatsHistory.Entry> historyEntries = history.getEntries();
            NetworkStatsHistory existing = this.mEntries.get(key);
            int size = historyEntries.size() + (existing != null ? existing.size() : 0);
            NetworkStatsHistory.Builder historyBuilder = new NetworkStatsHistory.Builder(this.mBucketDurationMillis, size);
            if (existing != null) {
                for (NetworkStatsHistory.Entry entry : existing.getEntries()) {
                    historyBuilder.addEntry(entry);
                }
            }
            for (NetworkStatsHistory.Entry entry2 : historyEntries) {
                historyBuilder.addEntry(entry2);
            }
            this.mEntries.put(key, historyBuilder.build());
            return this;
        }

        public NetworkStatsCollection build() {
            NetworkStatsCollection collection = new NetworkStatsCollection(this.mBucketDurationMillis);
            for (int i = 0; i < this.mEntries.size(); i++) {
                collection.recordHistory(this.mEntries.keyAt(i), this.mEntries.valueAt(i));
            }
            return collection;
        }
    }

    private static String str(Key key) {
        StringBuilder sb = new StringBuilder().append(key.ident.toString()).append(" uid=").append(key.uid);
        if (key.set != 1) {
            sb.append(" set=").append(key.set);
        }
        if (key.tag != 0) {
            sb.append(" tag=").append(key.tag);
        }
        return sb.toString();
    }

    private static boolean couldKeyChangeOnImport(Key key) {
        if (key.ident.isEmpty()) {
            return false;
        }
        NetworkIdentity firstIdent = key.ident.iterator().next();
        return (firstIdent.getType() == 0 || firstIdent.getRatType() == -1) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        return "Missing migrated history for legacy key " + str(r4) + ", legacy history was " + r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String compareStats(android.net.NetworkStatsCollection r10, android.net.NetworkStatsCollection r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.NetworkStatsCollection.compareStats(android.net.NetworkStatsCollection, android.net.NetworkStatsCollection, boolean):java.lang.String");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Key {
        public final NetworkIdentitySet ident;
        private final int mHashCode;
        public final int set;
        public final int tag;
        public final int uid;

        public Key(Set<NetworkIdentity> ident, int uid, int set, int tag) {
            this(new NetworkIdentitySet((Set<NetworkIdentity>) Objects.requireNonNull(ident)), uid, set, tag);
        }

        public Key(NetworkIdentitySet ident, int uid, int set, int tag) {
            this.ident = (NetworkIdentitySet) Objects.requireNonNull(ident);
            this.uid = uid;
            this.set = set;
            this.tag = tag;
            this.mHashCode = Objects.hash(ident, Integer.valueOf(uid), Integer.valueOf(set), Integer.valueOf(tag));
        }

        public int hashCode() {
            return this.mHashCode;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return this.uid == key.uid && this.set == key.set && this.tag == key.tag && Objects.equals(this.ident, key.ident);
        }

        public static int compare(Key left, Key right) {
            Objects.requireNonNull(left);
            Objects.requireNonNull(right);
            int res = 0;
            if (left.ident != null && right.ident != null) {
                res = NetworkIdentitySet.compare(left.ident, right.ident);
            }
            if (res == 0) {
                res = Integer.compare(left.uid, right.uid);
            }
            if (res == 0) {
                res = Integer.compare(left.set, right.set);
            }
            if (res == 0) {
                return Integer.compare(left.tag, right.tag);
            }
            return res;
        }
    }
}
