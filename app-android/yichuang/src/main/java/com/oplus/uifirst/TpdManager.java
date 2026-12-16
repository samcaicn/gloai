package com.oplus.uifirst;

import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IntArray;
import android.util.Log;
import android.util.Pair;
import com.oplus.filter.DynamicFilterManager;
import com.oplus.uifirst.ThreadSnooper;
import com.oplus.uifirst.Utils;
import com.oplus.util.OplusHoraeThermalHelper;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TpdManager {
    private static final String BAN_APP_TPD = "ban_app_tpd";
    private static final List<Utils.ThreadOp> EMPTY_TPD_THREAD_OP = new ArrayList(0);
    private static final int IM_FLAG_FORBID_SET_CPU_AFFINITY = 11;
    private static final int IM_FLAG_TPD_SET_CPU_AFFINITY = 16;
    private static final int INVALID_THERMAL_LEVEL = Integer.MIN_VALUE;
    private static final int INVALID_TPD = Integer.MIN_VALUE;
    private static final int MAX_CLUSTER_NUMBER = 4;
    private static final int MAX_CPU_NUMBER = 10;
    static final String SYSTEM = "system";
    static final String SYSTEM_SERVER = "system_server";
    private static final String TAG = "OplusUIFirst_TPD";
    private static final String TEMP_DECREASE = "de";
    private static final String TEMP_INCREASE = "in";
    private static final String TEMP_REACH_TO = "to";
    private static final int THERMAL_REGISTER_DELAY = 10000;
    private static final int THERMAL_REGISTER_RETRY = 3;
    private static final String THERMAL_TAG = "thermal ";
    private static ThreadSnooper mThreadSnooper = null;
    private static final String mTpdTag = "tpd ";
    private static final String mUtilClampTag = "uc ";
    private int mClusterNum;
    private int[] mCpuClusters;
    private int mCpuNum;
    private final Handler mHandler;
    private final OplusUIFirstManager mUifManager;
    private int mLastThermalLevel = Integer.MIN_VALUE;
    private boolean mThermalRegistered = false;
    private int mThermalRegisteredRetry = 0;
    private ArrayMap<App, TpdThreadStat> mTpdThreadStat = new ArrayMap<>();
    private ThreadSnooper.Listener mListener = new ThreadSnooper.Listener() { // from class: com.oplus.uifirst.TpdManager.2
        @Override // com.oplus.uifirst.ThreadSnooper.Listener
        public void onThreadMatched(int uid, int pid, int tid, String oldName, String newName, Object data, int matchState) {
            if (Utils.DEBUG) {
                Log.d(TpdManager.TAG, "onThreadMatched uid:" + uid + ", pid:" + pid + ", tid:" + tid + ", oldName:" + oldName + ", newName:" + newName + ", data:" + data + ", matchState:" + matchState);
            }
            Pair<String, Utils.ThreadOp> pair = (Pair) data;
            String packageName = (String) pair.first;
            Utils.ThreadOp op = (Utils.ThreadOp) pair.second;
            if (matchState == 1 || matchState == 2) {
                TpdManager.this.handleThreadMatched(packageName, op, uid, pid, tid, matchState);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public TpdManager(OplusUIFirstManager uifManager, Handler handler) {
        this.mClusterNum = 4;
        this.mCpuNum = 10;
        mThreadSnooper = ThreadSnooper.getInstance();
        this.mUifManager = uifManager;
        this.mHandler = handler;
        lambda$registerThermalListenerIfNeed$1(handler);
        this.mCpuClusters = new int[5];
        Process.getCpuClusters(this.mCpuClusters);
        int cpuNum = Process.getCpuNum();
        if (cpuNum > 0) {
            this.mCpuNum = cpuNum;
        }
        int clusterNum = 0;
        while (true) {
            if (clusterNum >= this.mCpuClusters.length) {
                break;
            }
            if (this.mCpuClusters[clusterNum] != -1) {
                clusterNum++;
            } else {
                this.mCpuClusters[clusterNum] = this.mCpuNum;
                break;
            }
        }
        if (clusterNum > 0) {
            this.mClusterNum = clusterNum;
        }
        if (Utils.DEBUG) {
            Log.d(TAG, "cpu clusters: " + Arrays.toString(this.mCpuClusters) + ", clusterNum: " + this.mClusterNum + ", cpuNum: " + this.mCpuNum);
        }
        handler.post(new Runnable() { // from class: com.oplus.uifirst.TpdManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TpdManager.this.lambda$new$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mUifManager.setImFlag(Process.myTid(), 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: registerThermalListenerIfNeed, reason: merged with bridge method [inline-methods] */
    public void lambda$registerThermalListenerIfNeed$1(final Handler handler) {
        if (this.mThermalRegistered) {
            return;
        }
        this.mThermalRegistered = OplusHoraeThermalHelper.getInstance().addHoraeThermalStatusListener((Executor) new HandlerExecutor(handler), new OplusHoraeThermalHelper.IThermalListener() { // from class: com.oplus.uifirst.TpdManager.1
            @Override // com.oplus.util.OplusHoraeThermalHelper.IThermalListener
            public void thermalLevel(int level) {
                if (TpdManager.this.mLastThermalLevel == Integer.MIN_VALUE) {
                    TpdManager.this.mLastThermalLevel = level;
                }
                if (level != TpdManager.this.mLastThermalLevel) {
                    int preLevel = TpdManager.this.mLastThermalLevel;
                    TpdManager.this.mLastThermalLevel = level;
                    TpdManager.this.handleThermalEvent(preLevel, level);
                }
            }

            @Override // com.oplus.util.OplusHoraeThermalHelper.IThermalListener
            public void notifyThermalBroadCast(int level, int temp) {
            }
        });
        if (!this.mThermalRegistered && this.mThermalRegisteredRetry <= 3) {
            this.mThermalRegisteredRetry++;
            handler.postDelayed(new Runnable() { // from class: com.oplus.uifirst.TpdManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TpdManager.this.lambda$registerThermalListenerIfNeed$1(handler);
                }
            }, this.mThermalRegisteredRetry * 2 * 10000);
        }
    }

    private void handleThreadOp(int pid, int tid, String op) {
        int[] utils;
        if (op.startsWith(mTpdTag)) {
            setTpd(pid, tid, op);
        } else if (op.startsWith(mUtilClampTag) && (utils = parseUtilClamp(op)) != null) {
            setUtilClamp(pid, tid, utils[0], utils[1]);
        }
    }

    private void cancelThreadOp(int pid, int tid, String op) {
        if (op.startsWith(mTpdTag)) {
            setTpd(pid, tid, -1);
        } else if (op.startsWith(mUtilClampTag)) {
            setUtilClamp(pid, tid, 0, 1024);
        }
    }

    private static int parseTpd(String op) {
        try {
            int value = Integer.parseInt(op.substring(mTpdTag.length()));
            if (value < -1 || value > 7) {
                return Integer.MIN_VALUE;
            }
            return value;
        } catch (NumberFormatException e) {
            return Integer.MIN_VALUE;
        }
    }

    private void setTpd(int pid, int tid, String op) {
        int value = parseTpd(op);
        if (value != Integer.MIN_VALUE) {
            setTpd(pid, tid, value);
        }
    }

    private static int[] parseUtilClamp(String op) {
        String utilRange = op.substring(mUtilClampTag.length());
        String[] utilSplit = utilRange.split("-");
        if (utilSplit.length != 2) {
            return null;
        }
        int[] utils = new int[2];
        for (int i = 0; i < 2; i++) {
            try {
                utils[i] = Integer.parseInt(utilSplit[i]);
                if (utils[i] < 0 || utils[i] > 1024) {
                    return null;
                }
            } catch (NumberFormatException e) {
                return null;
            }
        }
        if (utils[0] > utils[1]) {
            return null;
        }
        return utils;
    }

    private void setUtilClamp(int pid, int tid, int utilMin, int utilMax) {
        if (Utils.DEBUG) {
            Log.d(TAG, "setUtilClamp:  tid:" + tid + ", utilMin:" + utilMin + ", utilMax:" + utilMax);
        }
        OplusUIFirstManager.nativeSetThreadUclamp(tid, utilMin, utilMax);
    }

    private void setTpd(int pid, int tid, int decision) {
        BitSet cpuSet = new BitSet(this.mCpuNum);
        String socName = Utils.getSocName();
        if (this.mClusterNum == 4 && this.mCpuClusters[0] == 0 && this.mCpuClusters[1] == 2 && this.mCpuClusters[2] == 5 && this.mCpuClusters[3] == 7) {
            if (decision == 6) {
                cpuSet.set(2, this.mCpuNum, true);
            } else if (decision == 3) {
                cpuSet.set(0, 7, true);
            } else {
                if ((decision & 1) != 0) {
                    cpuSet.set(0, 2, true);
                    cpuSet.set(5, 7, true);
                }
                if ((decision & 2) != 0) {
                    cpuSet.set(2, 7, true);
                }
                if ((decision & 4) != 0) {
                    cpuSet.set(7, this.mCpuNum, true);
                }
            }
        } else if ("SM8750".equals(socName)) {
            if ((decision & 3) != 0) {
                cpuSet.set(0, 6, true);
            }
            if ((decision & 4) != 0) {
                cpuSet.set(6, this.mCpuNum, true);
            }
        } else {
            int clusterMask = 1;
            for (int i = 0; i < this.mClusterNum; i++) {
                if ((decision & clusterMask) != 0 && this.mCpuClusters[i] < this.mCpuClusters[i + 1]) {
                    cpuSet.set(this.mCpuClusters[i], this.mCpuClusters[i + 1], true);
                }
                clusterMask <<= 1;
            }
        }
        if (!cpuSet.isEmpty()) {
            Process.setThreadAffinity(tid, cpuSet.toByteArray());
        }
        if (Utils.DEBUG) {
            Log.d(TAG, "setTpd: " + decision + " tid:" + tid + " cpuset:" + cpuSet.toString());
        }
    }

    boolean checkThermalState(String state) {
        if (this.mLastThermalLevel != Integer.MIN_VALUE && state.startsWith(THERMAL_TAG)) {
            try {
                if (!state.regionMatches(THERMAL_TAG.length(), TEMP_INCREASE, 0, TEMP_INCREASE.length())) {
                    if (!state.regionMatches(THERMAL_TAG.length(), TEMP_DECREASE, 0, TEMP_DECREASE.length())) {
                        if (state.regionMatches(THERMAL_TAG.length(), TEMP_REACH_TO, 0, TEMP_REACH_TO.length())) {
                            int eventLevel = Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_REACH_TO.length()));
                            if (eventLevel == this.mLastThermalLevel) {
                                return true;
                            }
                        }
                    } else {
                        int eventLevel2 = Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_DECREASE.length()));
                        if (this.mLastThermalLevel <= eventLevel2) {
                            return true;
                        }
                    }
                } else {
                    int eventLevel3 = Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_INCREASE.length()));
                    if (this.mLastThermalLevel >= eventLevel3) {
                        return true;
                    }
                }
            } catch (NumberFormatException e) {
                Log.e(TAG, "Tpd thermal state error");
            }
        }
        return false;
    }

    synchronized void handleThermalEvent(int preLevel, int curLevel) {
        List<Utils.ThreadOp> ops;
        if (Utils.DEBUG) {
            Log.d(TAG, "Tpd Thermal level " + preLevel + " " + curLevel);
        }
        for (int i = 0; i < this.mTpdThreadStat.size(); i++) {
            App app = this.mTpdThreadStat.keyAt(i);
            TpdThreadStat stat = this.mTpdThreadStat.valueAt(i);
            if (Utils.DEBUG) {
                Log.d(TAG, "Tpd ThermalEvent: " + app + " " + stat);
            }
            if (stat != null && stat.mOps != EMPTY_TPD_THREAD_OP && (ops = getTpdThreadOps(stat, THERMAL_TAG, false)) != null) {
                for (Utils.ThreadOp op : ops) {
                    String event = op.mEvent;
                    try {
                        if (event.regionMatches(THERMAL_TAG.length(), TEMP_INCREASE, 0, TEMP_INCREASE.length())) {
                            if (curLevel > preLevel) {
                                int eventLevel = Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_INCREASE.length()));
                                if (preLevel < eventLevel && curLevel >= eventLevel) {
                                    handleThreadOp(app, op);
                                }
                            }
                        } else if (event.regionMatches(THERMAL_TAG.length(), TEMP_DECREASE, 0, TEMP_DECREASE.length())) {
                            if (curLevel < preLevel) {
                                int eventLevel2 = Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_DECREASE.length()));
                                if (preLevel > eventLevel2 && curLevel <= eventLevel2) {
                                    handleThreadOp(app, op);
                                }
                            }
                        } else if (event.regionMatches(THERMAL_TAG.length(), TEMP_REACH_TO, 0, TEMP_REACH_TO.length()) && Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_REACH_TO.length())) == curLevel) {
                            handleThreadOp(app, op);
                        }
                    } catch (NumberFormatException e) {
                        Log.e(TAG, "Tpd handle event error");
                    }
                }
            }
        }
        for (int i2 = 0; i2 < this.mTpdThreadStat.size(); i2++) {
            TpdThreadStat stat2 = this.mTpdThreadStat.valueAt(i2);
            for (int j = 0; j < stat2.mPidTidsMap.size(); j++) {
                int pid = stat2.mPidTidsMap.keyAt(j).intValue();
                ArraySet<Pair<Utils.ThreadOp, Integer>> set = stat2.mPidTidsMap.valueAt(j);
                for (int k = 0; k < set.size(); k++) {
                    Pair<Utils.ThreadOp, Integer> pair = set.valueAt(k);
                    Utils.ThreadOp op2 = (Utils.ThreadOp) pair.first;
                    int tid = ((Integer) pair.second).intValue();
                    if (checkThermalState(op2.mState)) {
                        handleThreadOp(pid, tid, op2.mOp);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void handleActivityEvent(int status, String packageName, int uid, String activityName) {
        String event;
        switch (status) {
            case 0:
                event = "start ";
                break;
            case 4:
                event = "resume ";
                break;
            default:
                return;
        }
        App app = App.obtain(packageName, uid);
        updateTpdConfigIfNeed(app);
        TpdThreadStat stat = this.mTpdThreadStat.get(app);
        if (stat != null && stat.mOps != EMPTY_TPD_THREAD_OP) {
            if (Utils.DEBUG) {
                Log.d(TAG, "Tpd start activity " + Arrays.toString(stat.mOps.toArray()));
            }
            String activityTag = event;
            List<Utils.ThreadOp> ops = getTpdThreadOps(stat, activityTag, true);
            if (ops == null) {
                return;
            }
            for (Utils.ThreadOp op : ops) {
                if (op.mEvent.regionMatches(activityTag.length(), activityName, 0, op.mEvent.length() - activityTag.length())) {
                    Message msg = Message.obtain();
                    msg.what = 7;
                    msg.obj = new Pair(app, op);
                    this.mHandler.sendMessageDelayed(msg, op.mDelay);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void handleProcessStart(String packageName, int uid, int pid, boolean isolated, String processName) {
        List<Utils.ThreadOp> ops;
        App app = App.obtain(packageName, uid);
        updateTpdConfigIfNeed(app);
        TpdThreadStat stat = this.mTpdThreadStat.get(app);
        if (stat == null || stat.mOps == EMPTY_TPD_THREAD_OP) {
            return;
        }
        if (pid <= 0) {
            return;
        }
        boolean newUid = false;
        if (!isolated) {
            if (stat.mPid.size() <= 0) {
                stat.mUid = uid;
                newUid = true;
            }
            stat.mPid.add(pid);
        } else {
            IntArray isolatedPid = stat.mIsolatedProc.get(Integer.valueOf(uid));
            if (isolatedPid == null) {
                isolatedPid = new IntArray();
                stat.mIsolatedProc.put(Integer.valueOf(uid), isolatedPid);
                newUid = true;
            }
            isolatedPid.add(pid);
        }
        if (newUid && stat.mUseThreadSnooper && (ops = getBpfTpdThreadOps(stat, "start_p")) != null) {
            for (Utils.ThreadOp op : ops) {
                Pair<String, Utils.ThreadOp> pair = new Pair<>(packageName, op);
                mThreadSnooper.registerListener(this.mListener, uid, op.mPattern, pair);
            }
        }
        List<Utils.ThreadOp> ops2 = getTpdThreadOps(stat, "start_p", true);
        if (ops2 == null) {
            return;
        }
        for (Utils.ThreadOp op2 : ops2) {
            if (op2.mOp.equals(BAN_APP_TPD)) {
                this.mUifManager.setImFlag(pid, 11);
            } else {
                Message msg = Message.obtain();
                msg.what = 6;
                msg.arg1 = pid;
                msg.obj = new Pair(app, op2);
                this.mHandler.sendMessageDelayed(msg, op2.mDelay);
            }
            if (Utils.DEBUG) {
                Log.d(TAG, "tpd op " + op2);
            }
        }
    }

    private synchronized void updateTpdConfigIfNeed(App app) {
        TpdThreadStat stat;
        TpdThreadStat stat2 = this.mTpdThreadStat.get(app);
        if (stat2 == null) {
            if (!this.mUifManager.inFilter(DynamicFilterManager.FILTER_TPD, app.mPackageName)) {
                return;
            }
            String config = this.mUifManager.getFilterConfig(DynamicFilterManager.FILTER_TPD, app.mPackageName);
            if (Utils.DEBUG) {
                Log.d(TAG, "Tpd config " + config);
            }
            if (TextUtils.isEmpty(config)) {
                stat = new TpdThreadStat(EMPTY_TPD_THREAD_OP);
            } else {
                List<Utils.ThreadOp> ops = Utils.parseThreadOp(config);
                if (ops != null) {
                    if (ops.size() > 0) {
                        ops = Utils.filterOutSoc(Utils.filterOutPrj(ops));
                    }
                    if (ops.size() > 1) {
                        ArrayList<Utils.ThreadOp> opsCopy = new ArrayList<>(ops);
                        Iterator<Utils.ThreadOp> it = opsCopy.iterator();
                        while (it.hasNext()) {
                            Utils.ThreadOp opCopy = it.next();
                            if (!opCopy.mPrjNum.isEmpty()) {
                                String event = opCopy.mEvent;
                                String pattern = opCopy.mPattern;
                                String mode = opCopy.mMode;
                                String state = opCopy.mState;
                                Iterator<Utils.ThreadOp> iterator = ops.iterator();
                                while (iterator.hasNext()) {
                                    Utils.ThreadOp op = iterator.next();
                                    if (op.mPrjNum.isEmpty() && op.mEvent.equals(event) && op.mPattern.equals(pattern) && op.mMode.equals(mode) && op.mState.equals(state)) {
                                        iterator.remove();
                                    }
                                }
                            }
                        }
                        if (ops.size() > 1) {
                            ArrayList<Utils.ThreadOp> opsCopy2 = new ArrayList<>(ops);
                            Iterator<Utils.ThreadOp> it2 = opsCopy2.iterator();
                            while (it2.hasNext()) {
                                Utils.ThreadOp opCopy2 = it2.next();
                                if (!opCopy2.mSocName.isEmpty()) {
                                    String event2 = opCopy2.mEvent;
                                    String pattern2 = opCopy2.mPattern;
                                    String mode2 = opCopy2.mMode;
                                    String state2 = opCopy2.mState;
                                    Iterator<Utils.ThreadOp> iterator2 = ops.iterator();
                                    while (iterator2.hasNext()) {
                                        Utils.ThreadOp op2 = iterator2.next();
                                        if (op2.mSocName.isEmpty() && op2.mEvent.equals(event2) && op2.mPattern.equals(pattern2) && op2.mMode.equals(mode2) && op2.mState.equals(state2)) {
                                            iterator2.remove();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (Utils.DEBUG) {
                    String info = ops == null ? "null" : Arrays.toString(ops.toArray());
                    Log.d(TAG, "Tpd thread ops " + info);
                }
                if (ops != null && !ops.isEmpty()) {
                    stat = new TpdThreadStat(ops);
                }
                stat = new TpdThreadStat(EMPTY_TPD_THREAD_OP);
            }
            this.mTpdThreadStat.put(app, stat);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void moveToFore(String packageName, int uid, int appPid) {
        App app = App.obtain(packageName, uid);
        TpdThreadStat stat = this.mTpdThreadStat.get(app);
        if (stat != null && stat.mOps != EMPTY_TPD_THREAD_OP) {
            List<Utils.ThreadOp> ops = getTpdThreadOps(stat, "to_fore", true);
            if (ops == null) {
                return;
            }
            for (Utils.ThreadOp op : ops) {
                Message msg = Message.obtain();
                msg.what = 6;
                msg.arg1 = appPid;
                msg.obj = new Pair(app, op);
                this.mHandler.sendMessageDelayed(msg, op.mDelay);
                if (Utils.DEBUG) {
                    Log.d(TAG, "tpd op " + op);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        r0 = new java.util.ArrayList<>();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    synchronized java.util.List<com.oplus.uifirst.Utils.ThreadOp> getTpdThreadOps(com.oplus.uifirst.TpdManager.TpdThreadStat r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.List<com.oplus.uifirst.Utils$ThreadOp> r0 = r6.mOps     // Catch: java.lang.Throwable -> L4f
            java.util.List<com.oplus.uifirst.Utils$ThreadOp> r1 = com.oplus.uifirst.TpdManager.EMPTY_TPD_THREAD_OP     // Catch: java.lang.Throwable -> L4f
            if (r0 != r1) goto La
            monitor-exit(r5)
            r0 = 0
            return r0
        La:
            r0 = 0
            java.util.List<com.oplus.uifirst.Utils$ThreadOp> r1 = r6.mOps     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4f
        L11:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4f
            com.oplus.uifirst.Utils$ThreadOp r2 = (com.oplus.uifirst.Utils.ThreadOp) r2     // Catch: java.lang.Throwable -> L4f
            java.lang.String r3 = r2.mEvent     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.startsWith(r7)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L4c
            java.lang.String r3 = r2.mMode     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = "always"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L4c
            if (r8 == 0) goto L41
            java.lang.String r3 = r2.mState     // Catch: java.lang.Throwable -> L4f
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L4f
            if (r3 != 0) goto L41
            java.lang.String r3 = r2.mState     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r5.checkThermalState(r3)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L11
        L41:
            if (r0 != 0) goto L49
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r3.<init>()     // Catch: java.lang.Throwable -> L4f
            r0 = r3
        L49:
            r0.add(r2)     // Catch: java.lang.Throwable -> L4f
        L4c:
            goto L11
        L4d:
            monitor-exit(r5)
            return r0
        L4f:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.TpdManager.getTpdThreadOps(com.oplus.uifirst.TpdManager$TpdThreadStat, java.lang.String, boolean):java.util.List");
    }

    synchronized List<Utils.ThreadOp> getBpfTpdThreadOps(TpdThreadStat stat, String... events) {
        if (stat.mOps == EMPTY_TPD_THREAD_OP) {
            return null;
        }
        ArrayList<Utils.ThreadOp> list = null;
        for (Utils.ThreadOp op : stat.mOps) {
            if (op.mMode.equals("always")) {
                int length = events.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String event = events[i];
                        if (!op.mEvent.startsWith(event)) {
                            i++;
                        } else {
                            if (list == null) {
                                list = new ArrayList<>();
                            }
                            list.add(op);
                        }
                    }
                }
            }
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleThreadOp(App app, final Utils.ThreadOp op) {
        TpdThreadStat stat;
        IntArray pidCloned;
        synchronized (this) {
            stat = this.mTpdThreadStat.get(app);
        }
        if (stat == null || stat.mOps == EMPTY_TPD_THREAD_OP) {
            return;
        }
        if (SYSTEM.equals(app.mPackageName)) {
            handleSystemTaskOp(stat, op);
            return;
        }
        if (SYSTEM_SERVER.equals(app.mPackageName)) {
            synchronized (this) {
                ArraySet<Task> tasks = stat.mCachedOpTask.get(op);
                boolean allMatched = false;
                if (tasks != null) {
                    allMatched = tasks.stream().allMatch(new Predicate() { // from class: com.oplus.uifirst.TpdManager$$ExternalSyntheticLambda2
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean isMatchedTask;
                            isMatchedTask = Utils.isMatchedTask(r2.mPid, ((Task) obj).mTid, Utils.ThreadOp.this.mPattern);
                            return isMatchedTask;
                        }
                    });
                }
                if (allMatched) {
                    tasks.forEach(new Consumer() { // from class: com.oplus.uifirst.TpdManager$$ExternalSyntheticLambda3
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            TpdManager.this.lambda$handleThreadOp$3(op, (Task) obj);
                        }
                    });
                    return;
                }
                stat.mCachedOpTask.remove(op);
            }
        }
        IntArray iolatedPidCloned = new IntArray();
        synchronized (this) {
            pidCloned = stat.mPid.clone();
            for (IntArray isolatePid : stat.mIsolatedProc.values()) {
                iolatedPidCloned.addAll(isolatePid);
            }
        }
        for (int i = 0; i < pidCloned.size(); i++) {
            IntArray tids = handleThreadOp(app, pidCloned.get(i), op);
            if (SYSTEM_SERVER.equals(app.mPackageName)) {
                cacheThreadOpTask(stat, op, pidCloned.get(i), tids);
            }
        }
        for (int i2 = 0; i2 < iolatedPidCloned.size(); i2++) {
            IntArray tids2 = handleThreadOp(app, iolatedPidCloned.get(i2), op);
            if (SYSTEM_SERVER.equals(app.mPackageName)) {
                cacheThreadOpTask(stat, op, iolatedPidCloned.get(i2), tids2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleThreadOp$3(Utils.ThreadOp op, Task task) {
        handleThreadOp(task.mPid, task.mTid, op.mOp);
    }

    synchronized void cacheThreadOpTask(TpdThreadStat stat, Utils.ThreadOp op, int pid, IntArray tids) {
        if (Utils.DEBUG) {
            Log.d(TAG, "cacheThreadOpTask " + op + ", tids: " + Arrays.toString(tids.toArray()));
        }
        if (tids.size() <= 0) {
            return;
        }
        ArraySet<Task> tasks = stat.mCachedOpTask.get(op);
        if (tasks == null) {
            tasks = new ArraySet<>();
            stat.mCachedOpTask.put(op, tasks);
        }
        for (int i = 0; i < tids.size(); i++) {
            Task task = new Task(pid, tids.get(i));
            tasks.add(task);
        }
    }

    void handleSystemTaskOp(TpdThreadStat stat, Utils.ThreadOp op) {
        int size;
        IntArray pids;
        synchronized (this) {
            size = stat.mPid.size();
        }
        if (size <= 0) {
            pids = Utils.findMatchedPids(op.mPattern, 0, 1000);
            synchronized (this) {
                stat.mPid.addAll(pids);
            }
        } else {
            synchronized (this) {
                pids = stat.mPid.clone();
            }
        }
        for (int i = 0; i < pids.size(); i++) {
            int pid = pids.get(i);
            handleThreadOp(pid, pid, op.mOp);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IntArray handleThreadOp(App app, int pid, Utils.ThreadOp op) {
        int[] utils;
        IntArray tids = Utils.findMatchedTids(pid, op.mPattern);
        if (Utils.DEBUG) {
            Log.d(TAG, "handleThreadOp " + op + ", find " + Arrays.toString(tids.toArray()));
        }
        if (tids.size() <= 0) {
            return tids;
        }
        if (op.mOp.startsWith(mTpdTag)) {
            int value = parseTpd(op.mOp);
            if (value != Integer.MIN_VALUE) {
                for (int i = 0; i < tids.size(); i++) {
                    int tid = tids.get(i);
                    setTpd(pid, tid, value);
                }
            }
        } else if (op.mOp.startsWith(mUtilClampTag) && (utils = parseUtilClamp(op.mOp)) != null) {
            for (int i2 = 0; i2 < tids.size(); i2++) {
                int tid2 = tids.get(i2);
                setUtilClamp(pid, tid2, utils[0], utils[1]);
            }
        }
        return tids;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void removeAppPid(String packageName, int uid, int pid) {
        App app = App.obtain(packageName, uid);
        if (Utils.DEBUG) {
            Log.d(TAG, "removeAppPid : " + app + ", pid:" + pid);
        }
        TpdThreadStat stat = this.mTpdThreadStat.get(app);
        if (stat != null && stat.mOps != EMPTY_TPD_THREAD_OP) {
            removePid(app, stat, uid, pid);
            stat.mPidTidsMap.remove(Integer.valueOf(pid));
        }
    }

    synchronized void removePid(App app, TpdThreadStat stat, int uid, int pid) {
        int index;
        if (uid == stat.mUid) {
            int index2 = stat.mPid.indexOf(pid);
            if (index2 != -1) {
                stat.mPid.remove(index2);
                if (stat.mPid.size() <= 0 && stat.mUseThreadSnooper) {
                    mThreadSnooper.unregisterListener(this.mListener, uid);
                }
            }
        } else {
            IntArray isolatedPid = stat.mIsolatedProc.get(Integer.valueOf(uid));
            if (isolatedPid != null && (index = isolatedPid.indexOf(pid)) != -1) {
                isolatedPid.remove(index);
                if (isolatedPid.size() <= 0) {
                    stat.mIsolatedProc.remove(Integer.valueOf(uid));
                    if (stat.mUseThreadSnooper) {
                        mThreadSnooper.unregisterListener(this.mListener, uid);
                    }
                }
            }
            if (stat.mPid.size() <= 0 && stat.mIsolatedProc.size() <= 0) {
                this.mTpdThreadStat.remove(app);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:119:0x044c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:123:0x0467. Please report as an issue. */
    public static String verifyConfig(ArrayList<String> tags, ArrayList<String> values) {
        Pattern pkgPn;
        String prefix;
        char c;
        List<Utils.ThreadOp> ops;
        ArraySet<String> patternSet;
        char c2;
        char c3;
        if (tags.size() != values.size()) {
            return "config tags and values size don't match";
        }
        Pattern pkgPn2 = Pattern.compile("^[a-zA-Z]+[0-9a-zA-Z_]*(\\.[a-zA-Z]+[0-9a-zA-Z_]*)*$");
        Iterator<String> it = tags.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (!pkgPn2.matcher(s).find()) {
                return s + " is invalid package name";
            }
        }
        for (int i = 0; i < tags.size(); i++) {
            for (int j = 0; j < tags.size(); j++) {
                if (i != j && tags.get(i).equals(tags.get(j))) {
                    return "duplicate package name: " + tags.get(i);
                }
            }
        }
        Iterator<String> it2 = values.iterator();
        while (it2.hasNext()) {
            String s2 = it2.next();
            if (!s2.startsWith("[{")) {
                return s2 + "\ndoesn't start with \"[{\"";
            }
            if (!s2.endsWith("}]")) {
                return s2 + "\ndoesn't end with \"}]\"";
            }
        }
        Pattern prjNumPn = Pattern.compile("^[0-9A-Z]+$");
        Pattern socNameSn = Pattern.compile("^[\\S]+$");
        Iterator<String> it3 = values.iterator();
        while (it3.hasNext()) {
            String s3 = it3.next();
            try {
                Pair<List<Utils.ThreadOp>, String> p = Utils.parseThreadOpRaw(s3);
                if (p.second != null) {
                    try {
                        return s3 + "\n" + ((String) p.second);
                    } catch (IOException e) {
                        ioe = e;
                        return s3 + "\n" + ioe.getMessage();
                    }
                }
                List<Utils.ThreadOp> ops2 = (List) p.first;
                ArraySet<String> patternSet2 = new ArraySet<>();
                for (Utils.ThreadOp op : ops2) {
                    if (!TextUtils.isEmpty(op.mSocName) && !TextUtils.isEmpty(op.mPrjNum)) {
                        String socName = op.mSocName.split("\\|")[0];
                        String projectNum = op.mPrjNum.split("\\|")[0];
                        return s3 + "\ncontain both soc and project is illegal: " + socName + " " + projectNum;
                    }
                    if (TextUtils.isEmpty(op.mSocName)) {
                        pkgPn = pkgPn2;
                    } else {
                        String[] socNames = op.mSocName.split("\\|");
                        int length = socNames.length;
                        int i2 = 0;
                        while (i2 < length) {
                            Pattern pkgPn3 = pkgPn2;
                            String socName2 = socNames[i2];
                            if (socNameSn.matcher(socName2).find()) {
                                i2++;
                                pkgPn2 = pkgPn3;
                            } else {
                                return s3 + "\ncontains illegal soc name: " + socName2;
                            }
                        }
                        pkgPn = pkgPn2;
                    }
                    if (!TextUtils.isEmpty(op.mPrjNum)) {
                        String[] projectNums = op.mPrjNum.split("\\|");
                        for (String prjNum : projectNums) {
                            if (!prjNumPn.matcher(prjNum).find()) {
                                return s3 + "\ncontains illegal project number: " + prjNum;
                            }
                        }
                    }
                    if (op.mOp.startsWith(mTpdTag)) {
                        int value = parseTpd(op.mOp);
                        if (value == Integer.MIN_VALUE) {
                            return s3 + "\ncontains illegal op: " + op.mOp;
                        }
                    } else if (!op.mOp.equals(BAN_APP_TPD)) {
                        if (op.mOp.startsWith(mUtilClampTag)) {
                            int[] utils = parseUtilClamp(op.mOp);
                            if (utils == null) {
                                return s3 + "\ncontains illegal utilclamp op: " + op.mOp;
                            }
                        } else {
                            return s3 + "\ncontains unknown op: " + op.mOp;
                        }
                    }
                    try {
                        byte[] data = op.mPattern.getBytes(StandardCharsets.UTF_8);
                        if (data.length >= 256) {
                            return s3 + "\npattern length longer than 256: " + op.mPattern;
                        }
                        Pattern.compile(op.mPattern);
                        if ("always".equals(op.mMode)) {
                            try {
                                String[] subPatterns = op.mPattern.split(Pattern.quote(")|("));
                                int length2 = subPatterns.length;
                                int i3 = 0;
                                while (i3 < length2) {
                                    String sp = subPatterns[i3];
                                    patternSet2.add(sp);
                                    i3++;
                                    data = data;
                                }
                                if (patternSet2.size() > 20) {
                                    return s3 + "\nexceeds 20 subpatterns";
                                }
                                for (int i4 = 0; i4 < subPatterns.length; i4++) {
                                    if (i4 == 0) {
                                        prefix = "(^";
                                    } else {
                                        prefix = "^";
                                    }
                                    if (!subPatterns[i4].startsWith(prefix)) {
                                        return s3 + "\n" + subPatterns[i4] + " doesn't start with '^'";
                                    }
                                }
                            } catch (Exception e2) {
                                return s3 + "\ncontains illegal pattern: " + op.mPattern;
                            }
                        }
                        String event = op.mEvent;
                        if (event.endsWith(" ")) {
                            return s3 + "\nevent ends with space";
                        }
                        switch (event.hashCode()) {
                            case -1897185325:
                                if (event.equals("start_p")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -1155036160:
                                if (event.equals("to_fore")) {
                                    c = 1;
                                    break;
                                }
                                break;
                        }
                        c = 65535;
                        Pattern prjNumPn2 = prjNumPn;
                        Pattern socNameSn2 = socNameSn;
                        Iterator<String> it4 = it3;
                        switch (c) {
                            case 0:
                            case 1:
                                ops = ops2;
                                patternSet = patternSet2;
                                break;
                            default:
                                if (event.startsWith(THERMAL_TAG)) {
                                    try {
                                        ops = ops2;
                                        try {
                                            patternSet = patternSet2;
                                            try {
                                                if (event.regionMatches(THERMAL_TAG.length(), TEMP_INCREASE, 0, TEMP_INCREASE.length())) {
                                                    Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_INCREASE.length()));
                                                } else if (event.regionMatches(THERMAL_TAG.length(), TEMP_DECREASE, 0, TEMP_DECREASE.length())) {
                                                    Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_DECREASE.length()));
                                                } else if (event.regionMatches(THERMAL_TAG.length(), TEMP_REACH_TO, 0, TEMP_REACH_TO.length())) {
                                                    Integer.parseInt(event.substring(THERMAL_TAG.length() + TEMP_REACH_TO.length()));
                                                } else {
                                                    return s3 + "\ncontains unknown thermal event: " + event;
                                                }
                                                break;
                                            } catch (NumberFormatException e3) {
                                                return s3 + "\ncontains invalid thermal level: " + event;
                                            }
                                        } catch (NumberFormatException e4) {
                                        }
                                    } catch (NumberFormatException e5) {
                                    }
                                } else {
                                    ops = ops2;
                                    patternSet = patternSet2;
                                    if (!event.startsWith("start ") && !event.startsWith("resume ")) {
                                        return s3 + "\ncontains unknown event: " + event;
                                    }
                                }
                                break;
                        }
                        String str = op.mMode;
                        switch (str.hashCode()) {
                            case -1414557169:
                                if (str.equals("always")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1320294816:
                                if (str.equals("oneshot")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case 1:
                                if (!op.mEvent.equals("start_p")) {
                                    return s3 + "\nalways mode only supports event of start_p";
                                }
                            case 0:
                                if (op.mDelay > 10000) {
                                    return s3 + "\ncontains too long delay: " + op.mDelay;
                                }
                                String state = op.mState;
                                if (state.endsWith(" ")) {
                                    return s3 + "\nstate ends with space";
                                }
                                switch (state.hashCode()) {
                                    case 0:
                                        if (state.equals("")) {
                                            c3 = 0;
                                            break;
                                        }
                                        break;
                                }
                                c3 = 65535;
                                switch (c3) {
                                    case 0:
                                        break;
                                    default:
                                        if (state.startsWith(THERMAL_TAG)) {
                                            try {
                                                if (state.regionMatches(THERMAL_TAG.length(), TEMP_INCREASE, 0, TEMP_INCREASE.length())) {
                                                    Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_INCREASE.length()));
                                                } else if (state.regionMatches(THERMAL_TAG.length(), TEMP_DECREASE, 0, TEMP_DECREASE.length())) {
                                                    Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_DECREASE.length()));
                                                } else if (state.regionMatches(THERMAL_TAG.length(), TEMP_REACH_TO, 0, TEMP_REACH_TO.length())) {
                                                    Integer.parseInt(state.substring(THERMAL_TAG.length() + TEMP_REACH_TO.length()));
                                                } else {
                                                    return s3 + "\ncontains unknown thermal state: " + op.mState;
                                                }
                                                break;
                                            } catch (NumberFormatException e6) {
                                                return s3 + "\ncontains invalid thermal level: " + op.mState;
                                            }
                                        } else {
                                            continue;
                                        }
                                }
                                pkgPn2 = pkgPn;
                                prjNumPn = prjNumPn2;
                                socNameSn = socNameSn2;
                                it3 = it4;
                                ops2 = ops;
                                patternSet2 = patternSet;
                            default:
                                return s3 + "\ncontains unknown mode: " + op.mMode;
                        }
                    } catch (Exception e7) {
                    }
                }
            } catch (IOException e8) {
                ioe = e8;
            }
        }
        return null;
    }

    private void addTid2Pid(TpdThreadStat stat, int pid, Utils.ThreadOp op, int tid) {
        ArraySet<Pair<Utils.ThreadOp, Integer>> tids = stat.mPidTidsMap.get(Integer.valueOf(pid));
        if (tids == null) {
            ArraySet<Pair<Utils.ThreadOp, Integer>> tids2 = new ArraySet<>();
            tids2.add(new Pair<>(op, Integer.valueOf(tid)));
            stat.mPidTidsMap.put(Integer.valueOf(pid), tids2);
            return;
        }
        tids.add(new Pair<>(op, Integer.valueOf(tid)));
    }

    private void removeTid4Pid(TpdThreadStat stat, int pid, Utils.ThreadOp op, int tid) {
        ArraySet<Pair<Utils.ThreadOp, Integer>> tids = stat.mPidTidsMap.get(Integer.valueOf(pid));
        if (tids != null) {
            tids.remove(new Pair(op, Integer.valueOf(tid)));
            if (tids.isEmpty()) {
                stat.mPidTidsMap.remove(Integer.valueOf(pid));
            }
        }
    }

    synchronized void handleThreadMatched(String packageName, Utils.ThreadOp op, int uid, int pid, int tid, int matchState) {
        App app = App.obtain(packageName, uid);
        if (Utils.DEBUG) {
            Log.d(TAG, "handleThreadMatched :" + app + ", op:" + op + ", uid: " + uid + ", pid: " + pid + ", tid:" + tid + ", matchState:" + matchState);
        }
        TpdThreadStat stat = this.mTpdThreadStat.get(app);
        if (stat != null && stat.mOps != EMPTY_TPD_THREAD_OP) {
            switch (matchState) {
                case 1:
                    if (TextUtils.isEmpty(op.mState)) {
                        handleThreadOp(pid, tid, op.mOp);
                        break;
                    } else {
                        if (checkThermalState(op.mState)) {
                            handleThreadOp(pid, tid, op.mOp);
                        }
                        addTid2Pid(stat, pid, op, tid);
                        break;
                    }
                case 2:
                    cancelThreadOp(pid, tid, op.mOp);
                    removeTid4Pid(stat, pid, op, tid);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class TpdThreadStat {
        List<Utils.ThreadOp> mOps;
        int mUid;
        boolean mUseThreadSnooper;
        IntArray mPid = new IntArray();
        ArrayMap<Integer, IntArray> mIsolatedProc = new ArrayMap<>();
        ArrayMap<Integer, ArraySet<Pair<Utils.ThreadOp, Integer>>> mPidTidsMap = new ArrayMap<>();
        ArrayMap<Utils.ThreadOp, ArraySet<Task>> mCachedOpTask = new ArrayMap<>();

        TpdThreadStat(List<Utils.ThreadOp> ops) {
            this.mUseThreadSnooper = false;
            this.mOps = ops;
            for (Utils.ThreadOp op : ops) {
                if (op.mMode.equals("always")) {
                    this.mUseThreadSnooper = true;
                    return;
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("uid: ").append(this.mUid).append("\n");
            sb.append("pid: ").append(Arrays.toString(this.mPid.toArray())).append("\n");
            sb.append("isolatedProc: ");
            if (this.mIsolatedProc == null) {
                sb.append(this.mIsolatedProc);
            } else {
                for (int i = 0; i < this.mIsolatedProc.size(); i++) {
                    Integer key = this.mIsolatedProc.keyAt(i);
                    IntArray value = this.mIsolatedProc.valueAt(i);
                    sb.append(key).append("=").append(Arrays.toString(value.toArray())).append(", ");
                }
            }
            sb.append("\n");
            sb.append("pid-tids: ").append(this.mPidTidsMap).append("\n");
            sb.append("ops: ").append(this.mOps).append("\n");
            sb.append("cached op-task: ").append(this.mCachedOpTask).append("\n");
            sb.append("use thread snooper: ").append(this.mUseThreadSnooper).append("\n");
            return sb.toString();
        }
    }
}
