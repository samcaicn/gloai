package com.oplus.uifirst;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.system.ErrnoException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import com.android.server.LocalServices;
import com.oplus.obpf.IBpfMap;
import com.oplus.obpf.OBpfConnection;
import com.oplus.obpf.OBpfSystemServiceInternal;
import com.oplus.obpf.Struct;
import com.oplus.uifirst.ThreadSnooper;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ThreadSnooper {
    private static final int BAN_ANY = 0;
    private static final int BAN_GENERAL_APPLICATION_UID = 1000000;
    private static final String BAN_SNOOP_UID_MAP = "map_oplus_bpf_sched_ban_snoop_uid";
    private static final String BPF_BIN_MSG = "/system_ext/bin/ocvt/oplus_sched_rename";
    public static final int CHANGED_REMAIN_MATCH_STATE = 3;
    public static final int GENERAL_APPLICATION_UID = 1000000;
    private static final String KERNEL_UID_PATTERN = "map_oplus_bpf_sched_kernel_uid_pattern";
    public static final int MAX_KERENL_G_UID_PATTERN_NUM = 15;
    static final int MAX_KERNEL_PATTERN_LENGTH = 17;
    public static final int MAX_KERNL_UID_PATTERN_NUM = 20;
    static final int MAX_PATTERN_LENGTH = 256;
    private static final int MESSAGE_FIRST_READY = 3;
    private static final int MESSAGE_NOTIFY_TASK_INFO = 2;
    private static final int MESSAGE_RECONNECT = 1;
    public static final int NEW_MATCH_STATE = 1;
    public static final int NO_LONGER_MATCH_STATE = 2;
    private static final String OBPF_MAP_PATH = "/sys/fs/bpf/oplusbpf/";
    private static final byte PATTERN_MULTI_DIGIT = 4;
    private static final byte PATTERN_PADDING = 1;
    private static final byte PATTERN_STRING_END = 2;
    private static final String PROG_TASK_NEWTASK = "prog_oplus_bpf_sched_tracepoint_task_task_newtask";
    private static final String PROG_TASK_RENAME = "prog_oplus_bpf_sched_tracepoint_task_task_rename";
    private static final int P_BACK_SLASH = 32;
    private static final int P_BEGIN = 1;
    private static final int P_CONTINUOUS = 16;
    private static final int P_DEFAULT = 0;
    private static final int P_DIGIT = 4;
    private static final int P_END = 2;
    private static final String TAG = "OplusUIFirst_TS";
    static final int TASK_COMM_LEN = 16;
    private static final String TASK_NAME_PATTERN_MAP = "map_oplus_bpf_sched_uid_pattern";
    private static final String UID_VERSION_MAP = "map_oplus_bpf_sched_uid_version";
    private static ThreadSnooper mInstance;
    private Handler mHandler;
    private final boolean mIsOcvtEnabled;
    private Looper mLooper;
    private OBpfConnection mOBpfConnection;
    private IBpfMap<Struct.U32, Struct.U32> mUidVersionMap = new FakeBpfMap();
    private IBpfMap<Struct.U64, NamePattern> mNamePatternMap = new FakeBpfMap();
    private IBpfMap<Struct.U64, KernelPattern> mKernelPatternMap = new FakeBpfMap();
    private IBpfMap<Struct.U32, Struct.S32> mBanSnoopUidMap = new FakeBpfMap();
    private ArraySet<SnooperReadyListener> mSnooperReadyListeners = new ArraySet<>();
    private ArrayMap<Long, ArraySet<Pair<Listener, Object>>> mListeners = new ArrayMap<>();
    private ArrayMap<Integer, ArraySet<String>> mUidPatterns = new ArrayMap<>();
    private AtomicInteger mVersionId = new AtomicInteger(0);
    private boolean mIsReady = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface Listener {
        void onThreadMatched(int i, int i2, int i3, String str, String str2, Object obj, int i4);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface SnooperReadyListener {
        void onFirstSnooperReady();
    }

    private native int nativeSetUpTracePoint(String str, String str2, String str3);

    private ThreadSnooper(Looper looper) {
        int[] linuxVersion = Utils.getLinuxVersion();
        long totalMemory = Process.getTotalMemory();
        if (linuxVersion[0] < 5 || totalMemory < 0) {
            this.mIsOcvtEnabled = false;
            return;
        }
        this.mIsOcvtEnabled = true;
        this.mLooper = looper;
        this.mHandler = new Handler(looper) { // from class: com.oplus.uifirst.ThreadSnooper.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                ArraySet<SnooperReadyListener> srl;
                switch (msg.what) {
                    case 1:
                        ThreadSnooper.this.connect();
                        return;
                    case 2:
                    default:
                        return;
                    case 3:
                        synchronized (ThreadSnooper.this) {
                            srl = new ArraySet<>((ArraySet<SnooperReadyListener>) ThreadSnooper.this.mSnooperReadyListeners);
                        }
                        Iterator<SnooperReadyListener> it = srl.iterator();
                        while (it.hasNext()) {
                            SnooperReadyListener l = it.next();
                            l.onFirstSnooperReady();
                        }
                        return;
                }
            }
        };
    }

    private synchronized void initializeMap() {
        if (this.mIsReady) {
            return;
        }
        OBpfSystemServiceInternal OBpfSSInternal = (OBpfSystemServiceInternal) LocalServices.getService(OBpfSystemServiceInternal.class);
        if (OBpfSSInternal == null) {
            Log.e(TAG, "OBpfSystemServiceInternal is null");
            return;
        }
        final IBpfMap<Struct.U32, Struct.U32> uidVersionMap = OBpfSSInternal.getBpfMap("/sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_uid_version", 0, Struct.U32.class, Struct.U32.class, false);
        if (uidVersionMap == null) {
            Log.e(TAG, "Map is null: /sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_uid_version");
            return;
        }
        final IBpfMap<Struct.U64, NamePattern> namePatternMap = OBpfSSInternal.getBpfMap("/sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_uid_pattern", 0, Struct.U64.class, NamePattern.class, false);
        if (namePatternMap == null) {
            Log.e(TAG, "Map is null: /sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_uid_pattern");
            return;
        }
        final IBpfMap<Struct.U64, KernelPattern> kernelPatternMap = OBpfSSInternal.getBpfMap("/sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_kernel_uid_pattern", 0, Struct.U64.class, KernelPattern.class, false);
        if (kernelPatternMap == null) {
            Log.e(TAG, "Map is null: /sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_kernel_uid_pattern");
            return;
        }
        final IBpfMap<Struct.U32, Struct.S32> banSnoopUidMap = OBpfSSInternal.getBpfMap("/sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_ban_snoop_uid", 0, Struct.U32.class, Struct.S32.class, false);
        if (banSnoopUidMap == null) {
            Log.e(TAG, "Map is null: /sys/fs/bpf/oplusbpf/map_oplus_bpf_sched_ban_snoop_uid");
            return;
        }
        int ret = nativeSetUpTracePoint("/sys/fs/bpf/oplusbpf/prog_oplus_bpf_sched_tracepoint_task_task_rename", "task", "task_rename");
        if (ret >= 0) {
            ret = nativeSetUpTracePoint("/sys/fs/bpf/oplusbpf/prog_oplus_bpf_sched_tracepoint_task_task_newtask", "task", "task_newtask");
        }
        if (Utils.DEBUG) {
            Log.d(TAG, "SetUpTracePoint: " + ret);
        }
        if (ret < 0) {
            Log.e(TAG, "Failed to setup tracepoint: " + ret);
            return;
        }
        try {
            if (!uidVersionMap.isEmpty()) {
                uidVersionMap.clear();
            }
            if (!namePatternMap.isEmpty()) {
                namePatternMap.clear();
            }
            if (!kernelPatternMap.isEmpty()) {
                kernelPatternMap.clear();
            }
            if (!banSnoopUidMap.isEmpty()) {
                banSnoopUidMap.clear();
            }
        } catch (ErrnoException e) {
        }
        try {
            this.mUidVersionMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda0
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    IBpfMap.this.updateEntry((Struct.U32) obj, (Struct.U32) obj2);
                }
            });
            this.mNamePatternMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda1
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    IBpfMap.this.updateEntry((Struct.U64) obj, (ThreadSnooper.NamePattern) obj2);
                }
            });
            this.mKernelPatternMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda2
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    IBpfMap.this.updateEntry((Struct.U64) obj, (ThreadSnooper.KernelPattern) obj2);
                }
            });
            this.mBanSnoopUidMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda3
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    IBpfMap.this.updateEntry((Struct.U32) obj, (Struct.S32) obj2);
                }
            });
        } catch (ErrnoException e2) {
        }
        this.mUidVersionMap = uidVersionMap;
        this.mNamePatternMap = namePatternMap;
        this.mKernelPatternMap = kernelPatternMap;
        this.mBanSnoopUidMap = banSnoopUidMap;
        this.mIsReady = true;
        Message msg = this.mHandler.obtainMessage(3);
        this.mHandler.sendMessageAtFrontOfQueue(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void connect() {
        if (this.mOBpfConnection == null) {
            OBpfConnection connection = new OBpfConnection(new OBpfConnection.BpfConnectionListener() { // from class: com.oplus.uifirst.ThreadSnooper.2
                @Override // com.oplus.obpf.OBpfConnection.BpfConnectionListener
                public void onDisconnect() {
                    Log.e(ThreadSnooper.TAG, "Lost connection to bpf");
                    ThreadSnooper.this.mOBpfConnection = null;
                }

                @Override // com.oplus.obpf.OBpfConnection.BpfConnectionListener
                public void onBpfDataArrived(int dispatchFlag, short dataType, byte[] bpfData) {
                    if (Utils.DEBUG) {
                        Log.d(ThreadSnooper.TAG, "onBpfDataArrived dispatchFlag: " + dispatchFlag + ", dataType: " + ((int) dataType) + ", dataLen: " + bpfData.length);
                    }
                    ThreadSnooper.this.notifyTaskInfo(bpfData);
                }
            }, this.mLooper, "ThreadSnooperConnetion");
            int fd = connection.connect(BPF_BIN_MSG, (short) 1, 1);
            if (fd < 0) {
                Log.e(TAG, "Failed to connect bpf bin: " + fd);
            } else {
                this.mOBpfConnection = connection;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void initialize(Looper looper) {
        if (mInstance == null) {
            mInstance = new ThreadSnooper(looper);
        }
    }

    public static ThreadSnooper getInstance() {
        return mInstance;
    }

    public static boolean isEnabled() {
        return (mInstance == null || !mInstance.mIsReady || mInstance.mOBpfConnection == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void reconnectIfNeed() {
        if (this.mIsOcvtEnabled) {
            if (this.mOBpfConnection == null) {
                this.mHandler.sendEmptyMessage(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void banSnoopOnUid(int uid) {
        int banType;
        boolean hasRegistered = this.mUidPatterns.containsKey(Integer.valueOf(uid));
        if (hasRegistered) {
            banType = 1000000;
        } else {
            banType = 0;
        }
        try {
            this.mBanSnoopUidMap.updateEntry(new Struct.U32(uid), new Struct.S32(banType));
        } catch (ErrnoException e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void unbanSnoopOnUid(int uid) {
        try {
            try {
                this.mBanSnoopUidMap.deleteEntry(new Struct.U32(uid));
            } catch (ErrnoException e) {
            }
        } catch (ErrnoException e2) {
        }
    }

    private synchronized void updateBanSnoopOnUid(int uid) {
        int banType;
        boolean hasRegistered = this.mUidPatterns.containsKey(Integer.valueOf(uid));
        if (hasRegistered) {
            banType = 1000000;
        } else {
            banType = 0;
        }
        try {
            Struct.U32 key = new Struct.U32(uid);
            Struct.S32 value = this.mBanSnoopUidMap.getValue(key);
            if (value != null && value.val != banType) {
                this.mBanSnoopUidMap.replaceEntry(key, new Struct.S32(banType));
            }
        } catch (ErrnoException | NoSuchElementException e) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0120, code lost:
    
        if (com.oplus.uifirst.Utils.DEBUG == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0122, code lost:
    
        r8 = new java.lang.StringBuilder().append("notifyTaskInfo to listeners: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0130, code lost:
    
        if (r19 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0132, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013d, code lost:
    
        android.util.Log.d(com.oplus.uifirst.ThreadSnooper.TAG, r8.append(r9).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0135, code lost:
    
        r9 = java.util.Arrays.toString(r19.toArray());
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0148, code lost:
    
        if (r19 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x014a, code lost:
    
        r0 = r19.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0152, code lost:
    
        if (r0.hasNext() == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0154, code lost:
    
        r8 = r0.next();
        r8 = (com.oplus.uifirst.ThreadSnooper.Listener) r8.first;
        r14 = r8.second;
        r21 = r10;
        r22 = r4;
        r4 = r11;
        r11 = r12;
        r8.onThreadMatched(r15, r13, r11, r3, r21, r14, r7);
        r11 = r4;
        r10 = r21;
        r4 = r22;
        r12 = r12;
        r13 = r13;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0184, code lost:
    
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0190, code lost:
    
        r4 = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void notifyTaskInfo(byte[] r27) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.ThreadSnooper.notifyTaskInfo(byte[]):void");
    }

    synchronized void resetKernelPattern(int uid) {
        boolean modified;
        int index = 0;
        do {
            try {
                long key = toKey(uid, index);
                index++;
                try {
                    modified = this.mKernelPatternMap.deleteEntry(new Struct.U64(BigInteger.valueOf(key)));
                } catch (ErrnoException e) {
                }
            } catch (ErrnoException e2) {
            }
        } while (modified);
    }

    synchronized int addKernelPattern(int uid, int index, String pattern, boolean needUpdate) {
        if (pattern.startsWith("(")) {
            pattern = pattern.substring(1);
        }
        if (pattern.endsWith(")")) {
            pattern = pattern.substring(0, pattern.length() - 1);
        }
        String[] subPatterns = pattern.split(Pattern.quote(")|("));
        try {
            for (String p : subPatterns) {
                if (!TextUtils.isEmpty(p)) {
                    if (needUpdate) {
                        long key = toKey(uid, index);
                        byte[] kPattern = toKernelPattern(p);
                        this.mKernelPatternMap.updateEntry(new Struct.U64(BigInteger.valueOf(key)), new KernelPattern(kPattern));
                    }
                    index++;
                }
            }
        } catch (ErrnoException e) {
        }
        return index;
    }

    synchronized void addNewPattern(int uid, int index, String pattern) {
        try {
            long key = toKey(uid, index);
            this.mNamePatternMap.updateEntry(new Struct.U64(BigInteger.valueOf(key)), new NamePattern(pattern));
            int versionId = this.mVersionId.getAndIncrement();
            this.mUidVersionMap.updateEntry(new Struct.U32(uid), new Struct.U32(versionId));
        } catch (ErrnoException e) {
            Log.d(TAG, "Failed to add new pattern " + e);
        }
    }

    long toKey(int uid, int id) {
        long result = (uid << 32) | (id & 4294967295L);
        return result;
    }

    synchronized void iterateMap() {
        try {
            this.mUidVersionMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda4
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    Log.d(ThreadSnooper.TAG, "mUidVersionMap:" + ((Struct.U32) obj) + ", " + ((Struct.U32) obj2));
                }
            });
            this.mNamePatternMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda5
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    Log.d(ThreadSnooper.TAG, "mNamePatternMap:" + ((Struct.U64) obj) + ", " + ((ThreadSnooper.NamePattern) obj2));
                }
            });
            this.mBanSnoopUidMap.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: com.oplus.uifirst.ThreadSnooper$$ExternalSyntheticLambda6
                @Override // com.oplus.obpf.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    Log.d(ThreadSnooper.TAG, "mBanSnoopUidMap:" + ((Struct.U32) obj) + ", " + ((Struct.S32) obj2));
                }
            });
        } catch (ErrnoException e) {
            Log.d(TAG, "iterateMap " + e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0087 A[LOOP:1: B:22:0x0085->B:23:0x0087, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    byte[] toKernelPattern(java.lang.String r10) {
        /*
            r9 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            int r3 = r10.length()
            r4 = 17
            byte[] r5 = new byte[r4]
        Lb:
            int r6 = r3 + (-1)
            if (r0 >= r6) goto L85
            r6 = 0
            int r0 = r0 + 1
            if (r0 != 0) goto L1f
            r7 = 0
            char r7 = r10.charAt(r7)
            r8 = 94
            if (r7 != r8) goto L1f
            r2 = 1
            goto Lb
        L1f:
            char r7 = r10.charAt(r0)
            r8 = 92
            if (r7 != r8) goto L33
            r7 = r2 & 32
            if (r7 != 0) goto L2e
            r2 = r2 | 32
            goto Lb
        L2e:
            char r6 = r10.charAt(r0)
            goto L6b
        L33:
            r7 = r2 & 32
            r8 = 32
            if (r7 != r8) goto L5d
            r2 = r2 & (-33)
            char r7 = r10.charAt(r0)
            switch(r7) {
                case 100: goto L47;
                default: goto L42;
            }
        L42:
            char r6 = r10.charAt(r0)
            goto L4a
        L47:
            r2 = r2 | 4
        L4a:
            int r7 = r0 + 1
            if (r7 >= r3) goto L6b
            int r7 = r0 + 1
            char r7 = r10.charAt(r7)
            r8 = 43
            if (r7 != r8) goto L6b
            r2 = r2 | 16
            int r0 = r0 + 1
            goto L6b
        L5d:
            char r7 = r10.charAt(r0)
            r8 = 36
            if (r7 != r8) goto L67
            r2 = 2
            goto L6b
        L67:
            char r6 = r10.charAt(r0)
        L6b:
            r7 = 2
            if (r2 != r7) goto L71
            r5[r1] = r7
            goto L7e
        L71:
            r7 = r2 & 4
            r8 = 4
            if (r7 != r8) goto L79
            r5[r1] = r8
            goto L7e
        L79:
            r7 = r6 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r5[r1] = r7
        L7e:
            int r1 = r1 + 1
            r2 = 0
            if (r1 < r4) goto L84
            goto L85
        L84:
            goto Lb
        L85:
            if (r1 >= r4) goto L8d
            r6 = 1
            r5[r1] = r6
            int r1 = r1 + 1
            goto L85
        L8d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.ThreadSnooper.toKernelPattern(java.lang.String):byte[]");
    }

    public synchronized void registerListener(Listener listener, int uid, String pattern, Object data) {
        if (Utils.DEBUG) {
            Log.d(TAG, "registerListener: " + listener + ", uid: " + uid + ", pattern: " + pattern + ", data: " + data);
        }
        if (TextUtils.isEmpty(pattern)) {
            return;
        }
        long key = toKey(uid, pattern.hashCode());
        ArraySet<Pair<Listener, Object>> listeners = this.mListeners.get(Long.valueOf(key));
        if (listeners == null) {
            listeners = new ArraySet<>();
            this.mListeners.put(Long.valueOf(key), listeners);
        }
        Pair<Listener, Object> pair = new Pair<>(listener, data);
        listeners.add(pair);
        ArraySet<String> patterns = this.mUidPatterns.get(Integer.valueOf(uid));
        if (patterns == null) {
            patterns = new ArraySet<>();
            this.mUidPatterns.put(Integer.valueOf(uid), patterns);
        }
        if (!patterns.contains(pattern)) {
            addNewPattern(uid, patterns.size(), pattern);
            int index = 0;
            Iterator<String> it = patterns.iterator();
            while (it.hasNext()) {
                String p = it.next();
                index = addKernelPattern(uid, index, p, false);
            }
            addKernelPattern(uid, index, pattern, true);
            patterns.add(pattern);
        }
        updateBanSnoopOnUid(uid);
    }

    void updatePatternMap(int uid, ArraySet<String> patterns) {
        boolean modified;
        boolean modified2;
        try {
            if (patterns.size() == 0) {
                this.mUidVersionMap.deleteEntry(new Struct.U32(uid));
                int index = 0;
                do {
                    long key = toKey(uid, index);
                    index++;
                    modified2 = this.mNamePatternMap.deleteEntry(new Struct.U64(BigInteger.valueOf(key)));
                } while (modified2);
                return;
            }
            int index2 = 0;
            Iterator<String> it = patterns.iterator();
            while (it.hasNext()) {
                String pattern = it.next();
                long key2 = toKey(uid, index2);
                index2++;
                this.mNamePatternMap.updateEntry(new Struct.U64(BigInteger.valueOf(key2)), new NamePattern(pattern));
            }
            do {
                long key3 = toKey(uid, index2);
                index2++;
                modified = this.mNamePatternMap.deleteEntry(new Struct.U64(BigInteger.valueOf(key3)));
            } while (modified);
            int versionId = this.mVersionId.getAndIncrement();
            this.mUidVersionMap.updateEntry(new Struct.U32(uid), new Struct.U32(versionId));
        } catch (ErrnoException e) {
            Log.d(TAG, "Failed to update pattern " + e);
        }
    }

    public synchronized void unregisterListener(Listener listener, int uid, String pattern, Object data) {
        if (Utils.DEBUG) {
            Log.d(TAG, "unregisterListener: " + listener + ", uid: " + uid + ", pattern: " + pattern + ", data: " + data);
        }
        ArraySet<String> patterns = this.mUidPatterns.get(Integer.valueOf(uid));
        if (patterns == null) {
            return;
        }
        int size = patterns.size();
        long key = toKey(uid, pattern.hashCode());
        ArraySet<Pair<Listener, Object>> listeners = this.mListeners.get(Long.valueOf(key));
        if (listeners == null) {
            patterns.remove(pattern);
        } else {
            Pair<Listener, Object> pair = new Pair<>(listener, data);
            listeners.remove(pair);
            if (listeners.isEmpty()) {
                this.mListeners.remove(Long.valueOf(key));
                patterns.remove(pattern);
            }
        }
        if (patterns.isEmpty()) {
            this.mUidPatterns.remove(Integer.valueOf(uid));
        }
        if (size != patterns.size()) {
            updatePatternMap(uid, patterns);
            resetKernelPattern(uid);
            int index = 0;
            Iterator<String> it = patterns.iterator();
            while (it.hasNext()) {
                String p = it.next();
                index = addKernelPattern(uid, index, p, true);
            }
        }
        updateBanSnoopOnUid(uid);
    }

    public synchronized void unregisterListener(Listener listener, int uid) {
        if (Utils.DEBUG) {
            Log.d(TAG, "unregisterListener: " + listener + ", uid: " + uid);
        }
        ArraySet<String> patterns = this.mUidPatterns.get(Integer.valueOf(uid));
        if (patterns == null) {
            return;
        }
        int size = patterns.size();
        Iterator<String> iterator = patterns.iterator();
        while (iterator.hasNext()) {
            String pattern = iterator.next();
            long key = toKey(uid, pattern.hashCode());
            ArraySet<Pair<Listener, Object>> listeners = this.mListeners.get(Long.valueOf(key));
            Iterator<Pair<Listener, Object>> innerIt = listeners.iterator();
            while (innerIt.hasNext()) {
                Pair<Listener, Object> pair = innerIt.next();
                if (pair.first == listener) {
                    innerIt.remove();
                }
            }
            if (listeners.isEmpty()) {
                this.mListeners.remove(Long.valueOf(key));
                iterator.remove();
            }
        }
        if (patterns.isEmpty()) {
            this.mUidPatterns.remove(Integer.valueOf(uid));
        }
        if (size != patterns.size()) {
            updatePatternMap(uid, patterns);
        }
        resetKernelPattern(uid);
        updateBanSnoopOnUid(uid);
    }

    public synchronized void registerSnooperReadyListener(SnooperReadyListener listener) {
        this.mSnooperReadyListeners.add(listener);
    }

    public synchronized void unregisterSnooperReadyListener(SnooperReadyListener listener) {
        this.mSnooperReadyListeners.remove(listener);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class NamePattern extends Struct {

        @Struct.Field(order = 1, type = Struct.Type.S32)
        public final int mId;

        @Struct.Field(arraysize = 256, order = 0, type = Struct.Type.ByteArray)
        public final byte[] mPattern;

        public NamePattern(byte[] pattern, int id) {
            this.mPattern = pattern;
            this.mId = id;
        }

        public NamePattern(String pattern) {
            byte[] data = pattern.getBytes(StandardCharsets.UTF_8);
            this.mPattern = Arrays.copyOf(data, 256);
            this.mPattern[255] = 0;
            this.mId = pattern.hashCode();
        }

        @Override // com.oplus.obpf.Struct
        public String toString() {
            int index = 256;
            int i = 0;
            while (true) {
                if (i >= 256) {
                    break;
                }
                if (this.mPattern[i] != 0) {
                    i++;
                } else {
                    index = i;
                    break;
                }
            }
            return "{mPattern=" + new String(this.mPattern, 0, index) + ", mId=" + this.mId + '}';
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class KernelPattern extends Struct {

        @Struct.Field(arraysize = 17, order = 0, type = Struct.Type.ByteArray)
        public final byte[] mPattern;

        public KernelPattern(byte[] pattern) {
            this.mPattern = pattern;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class FakeBpfMap<K extends Struct, V extends Struct> implements IBpfMap<K, V> {
        private final ConcurrentHashMap<K, V> mMap = new ConcurrentHashMap<>();

        public FakeBpfMap() {
        }

        @Override // com.oplus.obpf.IBpfMap
        public void forEach(IBpfMap.ThrowingBiConsumer<K, V> action) throws ErrnoException {
            for (Map.Entry<K, V> entry : this.mMap.entrySet()) {
                action.accept(entry.getKey(), entry.getValue());
            }
        }

        @Override // com.oplus.obpf.IBpfMap
        public void updateEntry(K key, V value) throws ErrnoException {
            this.mMap.put(key, value);
        }

        @Override // com.oplus.obpf.IBpfMap
        public void insertEntry(K key, V value) throws ErrnoException, IllegalArgumentException {
            if (this.mMap.get(key) != null) {
                throw new IllegalArgumentException(key + " already exist");
            }
            this.mMap.put(key, value);
        }

        @Override // com.oplus.obpf.IBpfMap
        public void replaceEntry(K key, V value) throws ErrnoException, NoSuchElementException {
            if (!this.mMap.containsKey(key)) {
                throw new NoSuchElementException();
            }
            this.mMap.put(key, value);
        }

        @Override // com.oplus.obpf.IBpfMap
        public boolean insertOrReplaceEntry(K key, V value) throws ErrnoException {
            boolean ret = !this.mMap.containsKey(key);
            this.mMap.put(key, value);
            return ret;
        }

        @Override // com.oplus.obpf.IBpfMap
        public boolean deleteEntry(Struct key) throws ErrnoException {
            return this.mMap.remove(key) != null;
        }

        @Override // com.oplus.obpf.IBpfMap
        public boolean isEmpty() throws ErrnoException {
            return this.mMap.isEmpty();
        }

        @Override // com.oplus.obpf.IBpfMap
        public K getNextKey(K key) {
            Iterator<K> it = this.mMap.keySet().iterator();
            while (it.hasNext()) {
                if (Objects.equals(it.next(), key)) {
                    if (it.hasNext()) {
                        return it.next();
                    }
                    return null;
                }
            }
            return null;
        }

        @Override // com.oplus.obpf.IBpfMap
        public K getFirstKey() {
            Iterator<K> it = this.mMap.keySet().iterator();
            if (it.hasNext()) {
                K key = it.next();
                return key;
            }
            return null;
        }

        @Override // com.oplus.obpf.IBpfMap
        public boolean containsKey(K key) throws ErrnoException {
            return this.mMap.containsKey(key);
        }

        @Override // com.oplus.obpf.IBpfMap
        public V getValue(K key) throws ErrnoException {
            return this.mMap.get(key);
        }

        @Override // com.oplus.obpf.IBpfMap
        public void clear() throws ErrnoException {
            this.mMap.clear();
        }

        @Override // com.oplus.obpf.IBpfMap, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.oplus.obpf.IBpfMap
        public void releaseBpfMap() {
        }
    }
}
