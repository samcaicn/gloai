package com.android.internal.os;

import android.os.BatteryStats;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Slog;
import android.util.proto.ProtoOutputStream;
import com.android.internal.logging.nano.MetricsProto;
import com.android.internal.midi.EventScheduler;
import com.android.internal.util.FastPrintWriter;
import java.io.File;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ProcessCpuTracker {
    private static final boolean DEBUG = false;
    static final int PROCESS_FULL_STAT_MAJOR_FAULTS = 2;
    static final int PROCESS_FULL_STAT_MINOR_FAULTS = 1;
    static final int PROCESS_FULL_STAT_STIME = 4;
    static final int PROCESS_FULL_STAT_UTIME = 3;
    static final int PROCESS_FULL_STAT_VSIZE = 5;
    static final int PROCESS_SCHEDSTAT_CPU_DELAY_TIME = 1;
    static final int PROCESS_SCHEDSTAT_CPU_TIME = 0;
    static final int PROCESS_STAT_MAJOR_FAULTS = 1;
    static final int PROCESS_STAT_MINOR_FAULTS = 0;
    static final int PROCESS_STAT_STIME = 3;
    static final int PROCESS_STAT_UTIME = 2;
    private static final String TAG = "ProcessCpuTracker";
    private static final boolean localLOGV = false;
    private long mBaseIdleTime;
    private long mBaseIoWaitTime;
    private long mBaseIrqTime;
    private long mBaseSoftIrqTime;
    private long mBaseSystemTime;
    private long mBaseUserTime;
    private int[] mCurPids;
    private int[] mCurThreadPids;
    private long mCurrentSampleRealTime;
    private long mCurrentSampleTime;
    private long mCurrentSampleWallTime;
    private final boolean mIncludeThreads;
    private final long mJiffyMillis;
    private long mLastSampleRealTime;
    private long mLastSampleTime;
    private long mLastSampleWallTime;
    private int mRelIdleTime;
    private int mRelIoWaitTime;
    private int mRelIrqTime;
    private int mRelSoftIrqTime;
    private boolean mRelStatsAreGood;
    private int mRelSystemTime;
    private int mRelUserTime;
    private boolean mWorkingProcsSorted;
    private static final int[] PROCESS_STATS_FORMAT = {32, 544, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224};
    private static final int[] PROCESS_FULL_STATS_FORMAT = {32, 4640, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224, 32, 32, 32, 32, 32, 32, 32, 8224};
    private static final int[] PROCESS_SCHEDSTATS_FORMAT = {8224, 8224};
    private static final int[] SYSTEM_CPU_FORMAT = {MetricsProto.MetricsEvent.OVERVIEW_SELECT_TIMEOUT, 8224, 8224, 8224, 8224, 8224, 8224, 8224};
    private static final int[] LOAD_AVERAGE_FORMAT = {16416, 16416, 16416};
    private static final Comparator<Stats> sLoadComparator = new Comparator<Stats>() { // from class: com.android.internal.os.ProcessCpuTracker.1
        @Override // java.util.Comparator
        public final int compare(Stats sta, Stats stb) {
            int ta = sta.rel_utime + sta.rel_stime;
            int tb = stb.rel_utime + stb.rel_stime;
            if (ta != tb) {
                return ta > tb ? -1 : 1;
            }
            if (sta.added != stb.added) {
                return sta.added ? -1 : 1;
            }
            if (sta.removed != stb.removed) {
                return sta.added ? -1 : 1;
            }
            return 0;
        }
    };
    private final long[] mProcessStatsData = new long[4];
    private final String[] mProcessFullStatsStringData = new String[6];
    private final long[] mProcessFullStatsData = new long[6];
    private final long[] mSystemCpuData = new long[7];
    private final float[] mLoadAverageData = new float[3];
    public IProcessCpuTrackerExt mProcessCpuTrackerExt = (IProcessCpuTrackerExt) ExtLoader.type(IProcessCpuTrackerExt.class).base(this).create();
    private float mLoad1 = 0.0f;
    private float mLoad5 = 0.0f;
    private float mLoad15 = 0.0f;
    private final ArrayList<Stats> mProcStats = new ArrayList<>();
    private final ArrayList<Stats> mWorkingProcs = new ArrayList<>();
    private boolean mFirst = true;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface FilterStats {
        boolean needed(Stats stats);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Stats {
        public boolean active;
        public boolean added;
        public String baseName;
        public long base_majfaults;
        public long base_minfaults;
        public long base_stime;
        public long base_uptime;
        public long base_utime;
        public BatteryStats.Uid.Proc batteryStats;
        final String cmdlineFile;
        public int cpuThousandths;
        public boolean interesting;
        public String name;
        public int nameWidth;
        public final int pid;
        public int rel_majfaults;
        public int rel_minfaults;
        public int rel_stime;
        public long rel_uptime;
        public int rel_utime;
        public boolean removed;
        final String statFile;
        final ArrayList<Stats> threadStats;
        final String threadsDir;
        public final int uid;
        public long vsize;
        public boolean working;
        final ArrayList<Stats> workingThreads;

        Stats(int _pid, int parentPid, boolean includeThreads) {
            this.pid = _pid;
            if (parentPid < 0) {
                File procDir = new File("/proc", Integer.toString(this.pid));
                this.uid = getUid(procDir.toString());
                this.statFile = new File(procDir, "stat").toString();
                this.cmdlineFile = new File(procDir, "cmdline").toString();
                this.threadsDir = new File(procDir, "task").toString();
                if (includeThreads) {
                    this.threadStats = new ArrayList<>();
                    this.workingThreads = new ArrayList<>();
                    return;
                } else {
                    this.threadStats = null;
                    this.workingThreads = null;
                    return;
                }
            }
            File taskDir = new File(new File(new File("/proc", Integer.toString(parentPid)), "task"), Integer.toString(this.pid));
            this.uid = getUid(taskDir.toString());
            this.statFile = new File(taskDir, "stat").toString();
            this.cmdlineFile = null;
            this.threadsDir = null;
            this.threadStats = null;
            this.workingThreads = null;
        }

        private static int getUid(String path) {
            try {
                return Os.stat(path).st_uid;
            } catch (ErrnoException e) {
                Slog.w(ProcessCpuTracker.TAG, "Failed to stat(" + path + "): " + e);
                return -1;
            }
        }
    }

    public ProcessCpuTracker(boolean includeThreads) {
        this.mIncludeThreads = includeThreads;
        long jiffyHz = Os.sysconf(OsConstants._SC_CLK_TCK);
        this.mJiffyMillis = 1000 / jiffyHz;
        if (this.mProcessCpuTrackerExt != null) {
            this.mProcessCpuTrackerExt.init(this.mProcStats);
        }
    }

    public void onLoadChanged(float load1, float load5, float load15) {
    }

    public int onMeasureProcessName(String name) {
        return 0;
    }

    public void init() {
        this.mFirst = true;
        update();
    }

    public void update() {
        synchronized (this) {
            updateLocked();
        }
    }

    private void updateLocked() {
        long j;
        long j2;
        long j3;
        long uptimeMillis = SystemClock.uptimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = this.mSystemCpuData;
        boolean z = true;
        if (Process.readProcFile("/proc/stat", SYSTEM_CPU_FORMAT, null, jArr, null)) {
            long j4 = (jArr[0] + jArr[1]) * this.mJiffyMillis;
            long j5 = jArr[2] * this.mJiffyMillis;
            j3 = currentTimeMillis;
            long j6 = jArr[3] * this.mJiffyMillis;
            j2 = elapsedRealtime;
            long j7 = jArr[4] * this.mJiffyMillis;
            j = uptimeMillis;
            long j8 = jArr[5] * this.mJiffyMillis;
            long j9 = jArr[6] * this.mJiffyMillis;
            this.mRelUserTime = (int) (j4 - this.mBaseUserTime);
            this.mRelSystemTime = (int) (j5 - this.mBaseSystemTime);
            this.mRelIoWaitTime = (int) (j7 - this.mBaseIoWaitTime);
            this.mRelIrqTime = (int) (j8 - this.mBaseIrqTime);
            this.mRelSoftIrqTime = (int) (j9 - this.mBaseSoftIrqTime);
            this.mRelIdleTime = (int) (j6 - this.mBaseIdleTime);
            z = true;
            this.mRelStatsAreGood = true;
            this.mBaseUserTime = j4;
            this.mBaseSystemTime = j5;
            this.mBaseIoWaitTime = j7;
            this.mBaseIrqTime = j8;
            this.mBaseSoftIrqTime = j9;
            this.mBaseIdleTime = j6;
        } else {
            j = uptimeMillis;
            j2 = elapsedRealtime;
            j3 = currentTimeMillis;
        }
        this.mLastSampleTime = this.mCurrentSampleTime;
        this.mCurrentSampleTime = j;
        this.mLastSampleRealTime = this.mCurrentSampleRealTime;
        this.mCurrentSampleRealTime = j2;
        this.mLastSampleWallTime = this.mCurrentSampleWallTime;
        this.mCurrentSampleWallTime = j3;
        if (this.mProcessCpuTrackerExt != null) {
            this.mProcessCpuTrackerExt.updateLastSampleWallTime(this.mLastSampleWallTime);
            this.mProcessCpuTrackerExt.updateCurrentSampleWallTime(this.mCurrentSampleWallTime);
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            boolean z2 = z;
            this.mCurPids = collectStats("/proc", -1, this.mFirst, this.mCurPids, this.mProcStats);
            if (this.mProcessCpuTrackerExt != null) {
                this.mProcessCpuTrackerExt.updateProcStats(this.mProcStats);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            float[] fArr = this.mLoadAverageData;
            if (Process.readProcFile("/proc/loadavg", LOAD_AVERAGE_FORMAT, null, null, fArr)) {
                float f = fArr[0];
                float f2 = fArr[z2 ? 1 : 0];
                float f3 = fArr[2];
                if (f != this.mLoad1 || f2 != this.mLoad5 || f3 != this.mLoad15) {
                    this.mLoad1 = f;
                    this.mLoad5 = f2;
                    this.mLoad15 = f3;
                    if (this.mProcessCpuTrackerExt != null) {
                        this.mProcessCpuTrackerExt.updateLoad(this.mLoad1, this.mLoad5, this.mLoad15);
                    }
                    onLoadChanged(f, f2, f3);
                }
            }
            this.mWorkingProcsSorted = false;
            this.mFirst = false;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [float[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r15v3 */
    private int[] collectStats(String statsFile, int parentPid, boolean first, int[] curPids, ArrayList<Stats> allProcs) {
        int[] pids;
        ArrayList<Stats> arrayList;
        int[] pids2;
        int NP;
        ArrayList<Stats> arrayList2;
        int i;
        int i2;
        int i3;
        int i4;
        int NS;
        Stats st;
        long stime;
        long utime;
        long majfaults;
        long uptime;
        int i5 = parentPid;
        ArrayList<Stats> arrayList3 = allProcs;
        int[] pids3 = Process.getPids(statsFile, curPids);
        boolean z = false;
        int NP2 = pids3 == null ? 0 : pids3.length;
        if (this.mProcessCpuTrackerExt != null) {
            this.mProcessCpuTrackerExt.initMaxCpuInfo();
        }
        var r15 = 0;
        try {
            int NS2 = allProcs.size();
            int curStatsIndex = 0;
            int NS3 = NS2;
            int i6 = 0;
            while (true) {
                if (i6 >= NP2) {
                    pids = pids3;
                    arrayList = arrayList3;
                    break;
                }
                int pid = pids3[i6];
                if (pid < 0) {
                    pids = pids3;
                    arrayList = arrayList3;
                    break;
                }
                Stats st2 = curStatsIndex < NS3 ? arrayList3.get(curStatsIndex) : r15;
                if (st2 != null && st2.pid == pid) {
                    st2.added = z;
                    st2.working = z;
                    int curStatsIndex2 = curStatsIndex + 1;
                    if (st2.interesting) {
                        int i7 = i6;
                        long uptime2 = SystemClock.uptimeMillis();
                        long[] procStats = this.mProcessStatsData;
                        if (Process.readProcFile(st2.statFile.toString(), PROCESS_STATS_FORMAT, r15, procStats, r15)) {
                            long uptime3 = procStats[0];
                            long minfaults = procStats[1];
                            long utime2 = procStats[2] * this.mJiffyMillis;
                            long stime2 = this.mJiffyMillis * procStats[3];
                            if (utime2 == st2.base_utime && stime2 == st2.base_stime) {
                                st2.rel_utime = 0;
                                st2.rel_stime = 0;
                                st2.rel_minfaults = 0;
                                st2.rel_majfaults = 0;
                                if (!st2.active) {
                                    NS = NS3;
                                    pids2 = pids3;
                                    NP = NP2;
                                    i4 = i7;
                                } else {
                                    st2.active = false;
                                    NS = NS3;
                                    pids2 = pids3;
                                    NP = NP2;
                                    i4 = i7;
                                }
                            } else {
                                if (!st2.active) {
                                    st2.active = true;
                                }
                                if (i5 < 0) {
                                    getName(st2, st2.cmdlineFile);
                                    if (st2.threadStats != null) {
                                        st = st2;
                                        stime = stime2;
                                        utime = utime2;
                                        pids2 = pids3;
                                        NP = NP2;
                                        uptime = uptime2;
                                        majfaults = minfaults;
                                        i4 = i7;
                                        NS = NS3;
                                        this.mCurThreadPids = collectStats(st2.threadsDir, pid, false, this.mCurThreadPids, st2.threadStats);
                                    } else {
                                        st = st2;
                                        stime = stime2;
                                        utime = utime2;
                                        NS = NS3;
                                        NP = NP2;
                                        i4 = i7;
                                        majfaults = minfaults;
                                        pids2 = pids3;
                                        uptime = uptime2;
                                    }
                                } else {
                                    st = st2;
                                    stime = stime2;
                                    utime = utime2;
                                    NS = NS3;
                                    NP = NP2;
                                    i4 = i7;
                                    majfaults = minfaults;
                                    pids2 = pids3;
                                    uptime = uptime2;
                                }
                                Stats st3 = st;
                                st3.rel_uptime = uptime - st3.base_uptime;
                                st3.base_uptime = uptime;
                                st3.rel_utime = (int) (utime - st3.base_utime);
                                long stime3 = stime;
                                st3.rel_stime = (int) (stime3 - st3.base_stime);
                                st3.base_utime = utime;
                                st3.base_stime = stime3;
                                st3.rel_minfaults = (int) (uptime3 - st3.base_minfaults);
                                long stime4 = majfaults;
                                st3.rel_majfaults = (int) (stime4 - st3.base_majfaults);
                                st3.base_minfaults = uptime3;
                                st3.base_majfaults = stime4;
                                st3.working = true;
                                int denom = this.mRelUserTime + this.mRelSystemTime + this.mRelIrqTime + this.mRelIdleTime;
                                if (this.mProcessCpuTrackerExt != null) {
                                    this.mProcessCpuTrackerExt.updateMaxCpuInfo(st3, denom);
                                }
                            }
                        } else {
                            NS = NS3;
                            pids2 = pids3;
                            NP = NP2;
                            i4 = i7;
                        }
                    } else {
                        i4 = i6;
                        NS = NS3;
                        pids2 = pids3;
                        NP = NP2;
                    }
                    i = parentPid;
                    arrayList2 = allProcs;
                    NS3 = NS;
                    i3 = i4;
                    curStatsIndex = curStatsIndex2;
                    i2 = 1;
                } else {
                    int i8 = i6;
                    int NS4 = NS3;
                    pids2 = pids3;
                    NP = NP2;
                    if (st2 != null) {
                        if (st2.pid > pid) {
                            arrayList2 = allProcs;
                        } else {
                            st2.rel_utime = 0;
                            st2.rel_stime = 0;
                            st2.rel_minfaults = 0;
                            st2.rel_majfaults = 0;
                            st2.removed = true;
                            st2.working = true;
                            arrayList2 = allProcs;
                            arrayList2.remove(curStatsIndex);
                            NS3 = NS4 - 1;
                            i3 = i8 - 1;
                            i = parentPid;
                            i2 = 1;
                        }
                    } else {
                        arrayList2 = allProcs;
                    }
                    i = parentPid;
                    Stats st4 = new Stats(pid, i, this.mIncludeThreads);
                    arrayList2.add(curStatsIndex, st4);
                    int curStatsIndex3 = curStatsIndex + 1;
                    int NS5 = NS4 + 1;
                    String[] procStatsString = this.mProcessFullStatsStringData;
                    long[] procStats2 = this.mProcessFullStatsData;
                    st4.base_uptime = SystemClock.uptimeMillis();
                    String path = st4.statFile.toString();
                    if (!Process.readProcFile(path, PROCESS_FULL_STATS_FORMAT, procStatsString, procStats2, null)) {
                        Slog.w(TAG, "Skipping unknown process pid " + pid);
                        st4.baseName = "<unknown>";
                        st4.base_stime = 0L;
                        st4.base_utime = 0L;
                        st4.base_majfaults = 0L;
                        st4.base_minfaults = 0L;
                    } else {
                        st4.vsize = procStats2[5];
                        st4.interesting = true;
                        st4.baseName = procStatsString[0];
                        st4.base_minfaults = procStats2[1];
                        st4.base_majfaults = procStats2[2];
                        st4.base_utime = procStats2[3] * this.mJiffyMillis;
                        st4.base_stime = procStats2[4] * this.mJiffyMillis;
                        int denom2 = this.mRelUserTime + this.mRelSystemTime + this.mRelIrqTime + this.mRelIdleTime;
                        if (this.mProcessCpuTrackerExt != null) {
                            this.mProcessCpuTrackerExt.updateMaxCpuInfo(st4, denom2);
                        }
                    }
                    if (i < 0) {
                        getName(st4, st4.cmdlineFile);
                        if (st4.threadStats != null) {
                            this.mCurThreadPids = collectStats(st4.threadsDir, pid, true, this.mCurThreadPids, st4.threadStats);
                        }
                    } else if (st4.interesting) {
                        st4.name = st4.baseName;
                        st4.nameWidth = onMeasureProcessName(st4.name);
                    }
                    st4.rel_utime = 0;
                    st4.rel_stime = 0;
                    st4.rel_minfaults = 0;
                    st4.rel_majfaults = 0;
                    i2 = 1;
                    st4.added = true;
                    if (!first && st4.interesting) {
                        st4.working = true;
                    }
                    NS3 = NS5;
                    curStatsIndex = curStatsIndex3;
                    i3 = i8;
                }
                i6 = i3 + i2;
                pids3 = pids2;
                NP2 = NP;
                z = false;
                r15 = 0;
                int i9 = i;
                arrayList3 = arrayList2;
                i5 = i9;
            }
            while (curStatsIndex < NS3) {
                Stats st5 = arrayList.get(curStatsIndex);
                st5.rel_utime = 0;
                st5.rel_stime = 0;
                st5.rel_minfaults = 0;
                st5.rel_majfaults = 0;
                st5.removed = true;
                st5.working = true;
                arrayList.remove(curStatsIndex);
                NS3--;
            }
            return pids;
        } catch (NullPointerException e) {
            Slog.i(TAG, "collectStats(): allProcs is null!");
            return null;
        }
    }

    public long getCpuTimeForPid(int pid) {
        String statFile = "/proc/" + pid + "/stat";
        long[] statsData = new long[4];
        if (Process.readProcFile(statFile, PROCESS_STATS_FORMAT, null, statsData, null)) {
            long time = statsData[2] + statsData[3];
            return this.mJiffyMillis * time;
        }
        return 0L;
    }

    public long getCpuDelayTimeForPid(int pid) {
        String statFile = "/proc/" + pid + "/schedstat";
        long[] statsData = new long[4];
        if (Process.readProcFile(statFile, PROCESS_SCHEDSTATS_FORMAT, null, statsData, null)) {
            return statsData[1] / EventScheduler.NANOS_PER_MILLI;
        }
        return 0L;
    }

    public final int getLastUserTime() {
        return this.mRelUserTime;
    }

    public final int getLastSystemTime() {
        return this.mRelSystemTime;
    }

    public final int getLastIoWaitTime() {
        return this.mRelIoWaitTime;
    }

    public final int getLastIrqTime() {
        return this.mRelIrqTime;
    }

    public final int getLastSoftIrqTime() {
        return this.mRelSoftIrqTime;
    }

    public final int getLastIdleTime() {
        return this.mRelIdleTime;
    }

    public final boolean hasGoodLastStats() {
        return this.mRelStatsAreGood;
    }

    public final float getTotalCpuPercent() {
        int denom = this.mRelUserTime + this.mRelSystemTime + this.mRelIrqTime + this.mRelIdleTime;
        if (denom <= 0) {
            return 0.0f;
        }
        return (((this.mRelUserTime + this.mRelSystemTime) + this.mRelIrqTime) * 100.0f) / denom;
    }

    final void buildWorkingProcs() {
        if (!this.mWorkingProcsSorted) {
            this.mWorkingProcs.clear();
            int N = this.mProcStats.size();
            for (int i = 0; i < N; i++) {
                Stats stats = this.mProcStats.get(i);
                if (stats.working) {
                    this.mWorkingProcs.add(stats);
                    if (stats.threadStats != null && stats.threadStats.size() > 1) {
                        stats.workingThreads.clear();
                        int M = stats.threadStats.size();
                        for (int j = 0; j < M; j++) {
                            Stats tstats = stats.threadStats.get(j);
                            if (tstats.working) {
                                stats.workingThreads.add(tstats);
                            }
                        }
                        Collections.sort(stats.workingThreads, sLoadComparator);
                    }
                }
            }
            Collections.sort(this.mWorkingProcs, sLoadComparator);
            this.mWorkingProcsSorted = true;
        }
    }

    public final int countStats() {
        return this.mProcStats.size();
    }

    public final Stats getStats(int index) {
        return this.mProcStats.get(index);
    }

    public final List<Stats> getStats(FilterStats filter) {
        ArrayList<Stats> statses = new ArrayList<>(this.mProcStats.size());
        int N = this.mProcStats.size();
        for (int p = 0; p < N; p++) {
            Stats stats = this.mProcStats.get(p);
            if (filter.needed(stats)) {
                statses.add(stats);
            }
        }
        return statses;
    }

    public final int countWorkingStats() {
        buildWorkingProcs();
        return this.mWorkingProcs.size();
    }

    public final Stats getWorkingStats(int index) {
        return this.mWorkingProcs.get(index);
    }

    public final void dumpProto(FileDescriptor fd) {
        long now = SystemClock.uptimeMillis();
        ProtoOutputStream proto = new ProtoOutputStream(fd);
        long currentLoadToken = proto.start(1146756268033L);
        proto.write(1108101562369L, this.mLoad1);
        proto.write(1108101562370L, this.mLoad5);
        proto.write(1108101562371L, this.mLoad15);
        proto.end(currentLoadToken);
        buildWorkingProcs();
        proto.write(1112396529666L, now);
        proto.write(1112396529667L, this.mLastSampleTime);
        proto.write(1112396529668L, this.mCurrentSampleTime);
        proto.write(1112396529669L, this.mLastSampleRealTime);
        proto.write(1112396529670L, this.mCurrentSampleRealTime);
        proto.write(1112396529671L, this.mLastSampleWallTime);
        proto.write(1112396529672L, this.mCurrentSampleWallTime);
        proto.write(1120986464265L, this.mRelUserTime);
        proto.write(1120986464266L, this.mRelSystemTime);
        proto.write(1120986464267L, this.mRelIoWaitTime);
        proto.write(1120986464268L, this.mRelIrqTime);
        proto.write(1120986464269L, this.mRelSoftIrqTime);
        proto.write(1120986464270L, this.mRelIdleTime);
        int totalTime = this.mRelUserTime + this.mRelSystemTime + this.mRelIoWaitTime + this.mRelIrqTime + this.mRelSoftIrqTime + this.mRelIdleTime;
        proto.write(1120986464271L, totalTime);
        Iterator<Stats> it = this.mWorkingProcs.iterator();
        while (it.hasNext()) {
            Stats st = it.next();
            dumpProcessCpuProto(proto, st, null);
            if (!st.removed && st.workingThreads != null) {
                Iterator<Stats> it2 = st.workingThreads.iterator();
                while (it2.hasNext()) {
                    Stats tst = it2.next();
                    dumpProcessCpuProto(proto, tst, st);
                }
            }
        }
        proto.flush();
    }

    private static void dumpProcessCpuProto(ProtoOutputStream proto, Stats st, Stats proc) {
        long statToken = proto.start(2246267895824L);
        proto.write(1120986464257L, st.uid);
        proto.write(1120986464258L, st.pid);
        proto.write(1138166333443L, st.name);
        proto.write(1133871366148L, st.added);
        proto.write(1133871366149L, st.removed);
        proto.write(1120986464262L, st.rel_uptime);
        proto.write(1120986464263L, st.rel_utime);
        proto.write(1120986464264L, st.rel_stime);
        proto.write(1120986464265L, st.rel_minfaults);
        proto.write(1120986464266L, st.rel_majfaults);
        if (proc != null) {
            proto.write(1120986464267L, proc.pid);
        }
        proto.end(statToken);
    }

    public final String printCurrentLoad() {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new FastPrintWriter((Writer) sw, false, 128);
        pw.print("Load: ");
        pw.print(this.mLoad1);
        pw.print(" / ");
        pw.print(this.mLoad5);
        pw.print(" / ");
        pw.println(this.mLoad15);
        pw.flush();
        return sw.toString();
    }

    public final String printCurrentState(long now) {
        return printCurrentState(now, Integer.MAX_VALUE);
    }

    public final String printCurrentState(long now, int maxProcessesToDump) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        buildWorkingProcs();
        StringWriter sw = new StringWriter();
        PrintWriter pw = new FastPrintWriter((Writer) sw, false, 1024);
        pw.print("CPU usage from ");
        if (now > this.mLastSampleTime) {
            pw.print(now - this.mLastSampleTime);
            pw.print("ms to ");
            pw.print(now - this.mCurrentSampleTime);
            pw.print("ms ago");
        } else {
            pw.print(this.mLastSampleTime - now);
            pw.print("ms to ");
            pw.print(this.mCurrentSampleTime - now);
            pw.print("ms later");
        }
        pw.print(" (");
        pw.print(sdf.format(new Date(this.mLastSampleWallTime)));
        pw.print(" to ");
        pw.print(sdf.format(new Date(this.mCurrentSampleWallTime)));
        pw.print(")");
        long sampleTime = this.mCurrentSampleTime - this.mLastSampleTime;
        long sampleRealTime = this.mCurrentSampleRealTime - this.mLastSampleRealTime;
        long percAwake = sampleRealTime > 0 ? (sampleTime * 100) / sampleRealTime : 0L;
        if (percAwake != 100) {
            pw.print(" with ");
            pw.print(percAwake);
            pw.print("% awake");
        }
        pw.println(":");
        int totalTime = this.mRelUserTime + this.mRelSystemTime + this.mRelIoWaitTime + this.mRelIrqTime + this.mRelSoftIrqTime + this.mRelIdleTime;
        int dumpedProcessCount = Math.min(maxProcessesToDump, this.mWorkingProcs.size());
        int i = 0;
        while (i < dumpedProcessCount) {
            Stats st = this.mWorkingProcs.get(i);
            long percAwake2 = percAwake;
            int i2 = i;
            int dumpedProcessCount2 = dumpedProcessCount;
            PrintWriter pw2 = pw;
            printProcessCPU(pw, st.added ? " +" : st.removed ? " -" : "  ", st.pid, st.name, (int) st.rel_uptime, st.rel_utime, st.rel_stime, 0, 0, 0, st.rel_minfaults, st.rel_majfaults);
            Stats st2 = st;
            if (!st2.removed && st2.workingThreads != null) {
                int M = st2.workingThreads.size();
                int j = 0;
                while (j < M) {
                    Stats tst = st2.workingThreads.get(j);
                    printProcessCPU(pw2, tst.added ? "   +" : tst.removed ? "   -" : "    ", tst.pid, tst.name, (int) st2.rel_uptime, tst.rel_utime, tst.rel_stime, 0, 0, 0, 0, 0);
                    j++;
                    M = M;
                    st2 = st2;
                }
            }
            i = i2 + 1;
            percAwake = percAwake2;
            pw = pw2;
            dumpedProcessCount = dumpedProcessCount2;
        }
        PrintWriter pw3 = pw;
        printProcessCPU(pw3, "", -1, "TOTAL", totalTime, this.mRelUserTime, this.mRelSystemTime, this.mRelIoWaitTime, this.mRelIrqTime, this.mRelSoftIrqTime, 0, 0);
        pw3.flush();
        return sw.toString();
    }

    private void printRatio(PrintWriter pw, long numerator, long denominator) {
        long thousands = (1000 * numerator) / denominator;
        long hundreds = thousands / 10;
        pw.print(hundreds);
        if (hundreds < 10) {
            long remainder = thousands - (10 * hundreds);
            if (remainder != 0) {
                pw.print('.');
                pw.print(remainder);
            }
        }
    }

    private void printProcessCPU(PrintWriter pw, String prefix, int pid, String label, int totalTime, int user, int system2, int iowait, int irq, int softIrq, int minFaults, int majFaults) {
        String str;
        pw.print(prefix);
        int totalTime2 = totalTime == 0 ? 1 : totalTime;
        printRatio(pw, user + system2 + iowait + irq + softIrq, totalTime2);
        pw.print("% ");
        if (pid >= 0) {
            pw.print(pid);
            pw.print("/");
        }
        pw.print(label);
        pw.print(": ");
        printRatio(pw, user, totalTime2);
        pw.print("% user + ");
        printRatio(pw, system2, totalTime2);
        pw.print("% kernel");
        if (iowait <= 0) {
            str = " + ";
        } else {
            pw.print(" + ");
            str = " + ";
            printRatio(pw, iowait, totalTime2);
            pw.print("% iowait");
        }
        if (irq > 0) {
            pw.print(str);
            printRatio(pw, irq, totalTime2);
            pw.print("% irq");
        }
        if (softIrq > 0) {
            pw.print(str);
            printRatio(pw, softIrq, totalTime2);
            pw.print("% softirq");
        }
        if (minFaults > 0 || majFaults > 0) {
            pw.print(" / faults:");
            if (minFaults > 0) {
                pw.print(" ");
                pw.print(minFaults);
                pw.print(" minor");
            }
            if (majFaults > 0) {
                pw.print(" ");
                pw.print(majFaults);
                pw.print(" major");
            }
        }
        pw.println();
    }

    private void getName(Stats st, String cmdlineFile) {
        int i;
        String newName = st.name;
        if (st.name == null || st.name.equals("app_process") || st.name.equals("<pre-initialized>") || st.name.equals("usap32") || st.name.equals("usap64")) {
            String cmdName = ProcStatsUtil.readTerminatedProcFile(cmdlineFile, (byte) 0);
            if (cmdName != null && cmdName.length() > 1 && (i = (newName = cmdName).lastIndexOf("/")) > 0 && i < newName.length() - 1) {
                newName = newName.substring(i + 1);
            }
            if (newName == null) {
                newName = st.baseName;
            }
        }
        if (st.name == null || !newName.equals(st.name)) {
            st.name = newName;
            st.nameWidth = onMeasureProcessName(st.name);
        }
    }
}
