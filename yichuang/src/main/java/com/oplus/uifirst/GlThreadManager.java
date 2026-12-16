package com.oplus.uifirst;

import android.os.Handler;
import android.os.Message;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IntArray;
import android.util.Log;
import android.util.Pair;
import android.view.OplusKeyEvent;
import com.oplus.osense.OsenseResManager;
import com.oplus.uifirst.ThreadSnooper;
import com.oplus.uifirst.Utils;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class GlThreadManager {
    private static final int AUXILIARY_UX_MASK = 262144;
    private static final List<Utils.ThreadOp> EMPTY_GL_THREAD_OP = new ArrayList(0);
    private static int GLTHREAD_UX_CLEAR = 0;
    private static final String IND_UX_OP = "ind_ux";
    private static final int MAX_HOOK_GL_THREADS = 4;
    private static final String NON_UX_OP = "non_ux";
    private static final String SUB_UX_OP = "sub_ux";
    private static final String TAG = "OplusUIFirst_GL";
    private static final String UX_OP = "ux";
    private static GlThreadManager mInstance;
    private static KeyThreadManager mKeyThreadManager;
    private static ThreadSnooper mThreadSnooper;
    private static boolean sIsUADMode;
    private final Handler mHandler;
    private final OplusUIFirstManager mUifManager;
    private final ArrayMap<App, GlThreadStat> mAppUxMap = new ArrayMap<>();
    private ThreadSnooper.Listener mListener = new ThreadSnooper.Listener() { // from class: com.oplus.uifirst.GlThreadManager.1
        @Override // com.oplus.uifirst.ThreadSnooper.Listener
        public void onThreadMatched(int uid, int pid, int tid, String oldName, String newName, Object data, int matchState) {
            if (Utils.DEBUG) {
                Log.d(GlThreadManager.TAG, "onThreadMatched uid:" + uid + ", pid:" + pid + ", tid:" + tid + ", oldName:" + oldName + ", newName:" + newName + ", data:" + data + ", matchState:" + matchState);
            }
            Pair<String, Utils.ThreadOp> pair = (Pair) data;
            String packageName = (String) pair.first;
            Utils.ThreadOp op = (Utils.ThreadOp) pair.second;
            if (matchState == 1 || matchState == 2) {
                GlThreadManager.this.handleThreadMatched(packageName, op, uid, pid, tid, matchState);
            }
        }
    };

    public static void initialize(OplusUIFirstManager uifManager, Handler handler) {
        mInstance = new GlThreadManager(uifManager, handler);
        mThreadSnooper = ThreadSnooper.getInstance();
        KeyThreadManager.initialize(uifManager);
        mKeyThreadManager = KeyThreadManager.getInstance();
        sIsUADMode = OsenseResManager.getInstance().isUafKeyThreadEnabled();
        if (sIsUADMode) {
            GLTHREAD_UX_CLEAR = OplusKeyEvent.SPRUCE_PRESS_LONG_KEYCODE;
        } else {
            GLTHREAD_UX_CLEAR = 0;
        }
    }

    public static GlThreadManager getInstance() {
        return mInstance;
    }

    private GlThreadManager(OplusUIFirstManager uifManager, Handler handler) {
        this.mUifManager = uifManager;
        this.mHandler = handler;
    }

    synchronized GlThreadStat getGlThreadStat(App app) {
        return this.mAppUxMap.get(app);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void addGlThread(String packageName, int uid, int pid, int tid) {
        addHookGlThread(packageName, uid, pid, tid, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setHookKeyThread(String packageName, int uid, int op, int pid, int[] tids) {
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat == null) {
            return;
        }
        if (Utils.DEBUG) {
            Log.d(TAG, "setHookKeyThread: " + app + ", op:" + op + ", pid:" + pid + ", tids:" + Arrays.toString(tids));
        }
        boolean isAdd = op > 0;
        List<Utils.ThreadOp> addGlOp = null;
        if (isAdd) {
            addGlOp = getGlThreadOps(stat, "add_gl");
        }
        for (final int tid : tids) {
            Task task = new Task(pid, tid);
            if (isAdd) {
                if (!stat.mHookKeyThreads.contains(task)) {
                    if (addGlOp != null) {
                        boolean matched = addGlOp.stream().anyMatch(new Predicate() { // from class: com.oplus.uifirst.GlThreadManager$$ExternalSyntheticLambda0
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return GlThreadManager.lambda$setHookKeyThread$0(tid, (Utils.ThreadOp) obj);
                            }
                        });
                        if (matched) {
                        }
                    }
                    stat.mHookKeyThreads.add(task);
                    int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
                    if (index >= 0) {
                        Utils.forceUxThreadValue(pid, tid, stat.mPidUx.valueAt(index).intValue() & (-262145));
                    }
                }
            } else {
                stat.mHookKeyThreads.remove(task);
                Integer uxValue = stat.mPidUx.get(Integer.valueOf(pid));
                if (uxValue != null && uxValue.intValue() > GLTHREAD_UX_CLEAR) {
                    Utils.forceUxThreadValue(pid, tid, GLTHREAD_UX_CLEAR);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$setHookKeyThread$0(int tid, Utils.ThreadOp tOp) {
        return tOp.mOp.equals(NON_UX_OP) && Utils.isMatchedTid(tid, tOp.mPattern);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x006f. Please report as an issue. */
    synchronized void addHookGlThread(String packageName, int uid, int pid, int tid, boolean needFilter) {
        Integer uxValue;
        List<Utils.ThreadOp> addGlOp;
        char c;
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat != null && stat.mOps != null) {
            if (Utils.DEBUG) {
                Log.d(TAG, "addHookGlThread: " + app + ", uid:" + uid + ", pid:" + pid + ", tid:" + tid);
            }
            if (needFilter && (addGlOp = getGlThreadOps(stat, "add_gl")) != null) {
                for (Utils.ThreadOp op : addGlOp) {
                    String str = op.mOp;
                    switch (str.hashCode()) {
                        case -1039877803:
                            if (str.equals(NON_UX_OP)) {
                                c = 0;
                                break;
                            }
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                            if (!Utils.isMatchedTid(tid, op.mPattern)) {
                                break;
                            } else {
                                return;
                            }
                    }
                }
            }
            Task thread = new Task(pid, tid);
            if (stat.mHookThreads.contains(thread)) {
                return;
            }
            if (mKeyThreadManager.containsKeyThread(app, pid, tid)) {
                return;
            }
            if (stat.mHookKeyThreads.contains(thread)) {
                return;
            }
            for (int i = 0; i < stat.mPidTidsMap.size(); i++) {
                ArraySet<Task> tasks = stat.mPidTidsMap.valueAt(i);
                if (tasks.contains(thread)) {
                    return;
                }
            }
            if (stat.mHookThreads.size() >= 4) {
                Task last = stat.mHookThreads.pollLast();
                int pidLast = last.mPid;
                int tidLast = last.mTid;
                boolean isGl = false;
                for (int i2 = 0; i2 < stat.mPidTidsMap.size(); i2++) {
                    ArraySet<Task> tasks2 = stat.mPidTidsMap.valueAt(i2);
                    isGl = tasks2.contains(last);
                    if (isGl) {
                        if (!isGl && !stat.mHookKeyThreads.contains(Integer.valueOf(tidLast)) && !mKeyThreadManager.containsKeyThread(app, pidLast, tidLast) && (uxValue = stat.mPidUx.get(Integer.valueOf(pidLast))) != null && uxValue.intValue() > GLTHREAD_UX_CLEAR) {
                            Utils.forceUxThreadValue(pidLast, tidLast, GLTHREAD_UX_CLEAR);
                        }
                    }
                }
                if (!isGl) {
                    Utils.forceUxThreadValue(pidLast, tidLast, GLTHREAD_UX_CLEAR);
                }
            }
            stat.mHookThreads.addFirst(thread);
            int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
            if (index >= 0) {
                int uxValue2 = stat.mPidUx.valueAt(index).intValue();
                Utils.forceUxThreadValue(pid, tid, uxValue2 & (-262145));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    synchronized void setUxForGlThread(GlThreadStat stat, int pid, int tid, String op) {
        char c;
        int uxState = GLTHREAD_UX_CLEAR;
        switch (op.hashCode()) {
            case -891548414:
                if (op.equals(SUB_UX_OP)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 3747:
                if (op.equals(UX_OP)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                uxState = getAppUxState(stat);
                break;
            case 1:
                Integer pidUx = stat.mPidUx.get(Integer.valueOf(pid));
                if (pidUx != null) {
                    uxState = pidUx.intValue();
                    break;
                }
                break;
        }
        if (uxState > GLTHREAD_UX_CLEAR) {
            Utils.forceUxThreadValue(pid, tid, uxState);
        }
    }

    synchronized void addGlThread(GlThreadStat stat, int pid, int tid, String op) {
        addTid2Pid(stat, pid, tid, op);
        if (!sIsUADMode) {
            int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
            if (index >= 0) {
                int uxValue = stat.mPidUx.valueAt(index).intValue();
                Utils.setUxThreadValueByFile(pid, tid, uxValue & (-262145));
            }
        } else {
            setUxForGlThread(stat, pid, tid, op);
        }
    }

    synchronized void removeGlThread(String packageName, int uid, int pid, int tid) {
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat != null && stat.mOps != null) {
            removeGlThread(stat, pid, tid);
        }
    }

    synchronized void removeGlThread(GlThreadStat stat, int pid, int tid) {
        removeTid4Pid(stat, pid, tid);
        if (stat.mPidUx.containsKey(Integer.valueOf(pid))) {
            Utils.forceUxThreadValue(pid, tid, GLTHREAD_UX_CLEAR);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void addKeyThread(App app, int pid, int tid, int uid) {
        int uxState;
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat != null && (uxState = getAppUxState(stat)) > GLTHREAD_UX_CLEAR) {
            Utils.forceUxThreadValue(pid, tid, uxState);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void removeKeyThread(App app, int pid, int tid) {
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat != null) {
            int uxState = getAppUxState(stat);
            if (uxState > GLTHREAD_UX_CLEAR) {
                Utils.forceUxThreadValue(pid, tid, GLTHREAD_UX_CLEAR);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void removeAppPid(String packageName, int uid, int pid) {
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat == null) {
            return;
        }
        removePid(app, stat, uid, pid);
        for (int i = 0; i < stat.mPidTidsMap.size(); i++) {
            ArraySet<Task> tasks = stat.mPidTidsMap.valueAt(i);
            removeTasksOfProc(pid, tasks);
        }
        mKeyThreadManager.removePid(app, uid, pid);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void addHwuiTaskThread(String packageName, int uid, int pid, int tid) {
        GlThreadStat stat = this.mAppUxMap.get(App.obtain(packageName, uid));
        if (stat == null) {
            return;
        }
        int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
        if (index >= 0) {
            int uxValue = stat.mPidUx.valueAt(index).intValue();
            Utils.setUxThreadValueByFile(pid, tid, ((-262147) & uxValue) | 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
        GlThreadStat stat = this.mAppUxMap.get(App.obtain(packageName, uid));
        if (stat == null) {
            return;
        }
        int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
        if (index >= 0) {
            int uxValue = stat.mPidUx.valueAt(index).intValue();
            Utils.setUxThreadValueByFile(pid, tid, uxValue & (-262145));
        }
        Task task = new Task(pid, tid);
        removeTid4Pid(stat, pid, tid);
        stat.mHookThreads.remove(task);
        stat.mHookKeyThreads.remove(task);
    }

    synchronized boolean appExists(App app) {
        return this.mAppUxMap.containsKey(app);
    }

    synchronized int getGlThreadValue(GlThreadStat stat, int pid) {
        int index = stat.mPidUx.indexOfKey(Integer.valueOf(pid));
        if (index >= 0) {
            int uxValue = stat.mPidUx.valueAt(index).intValue();
            return (-262145) & uxValue;
        }
        int uxValue2 = GLTHREAD_UX_CLEAR;
        return uxValue2;
    }

    synchronized List<Utils.ThreadOp> getGlThreadOps(GlThreadStat stat, String event) {
        if (stat.mOps != null && stat.mOps != EMPTY_GL_THREAD_OP) {
            ArrayList<Utils.ThreadOp> list = null;
            for (Utils.ThreadOp op : stat.mOps) {
                if (op.mEvent.startsWith(event) && !op.mMode.equals("always")) {
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    list.add(op);
                }
            }
            return list;
        }
        return null;
    }

    synchronized List<Utils.ThreadOp> getBpfGlThreadOps(GlThreadStat stat, String... events) {
        if (stat.mOps != null && stat.mOps != EMPTY_GL_THREAD_OP) {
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
        return null;
    }

    private void removePid(App app, GlThreadStat stat, int uid, int pid) {
        int index;
        if (uid == stat.mUid) {
            int index2 = stat.mPid.indexOf(pid);
            if (index2 != -1) {
                stat.mPid.remove(index2);
                if (stat.mPid.size() <= 0) {
                    mKeyThreadManager.removeUid(app, uid);
                    if (stat.mUseThreadSnooper) {
                        mThreadSnooper.unregisterListener(this.mListener, uid);
                    }
                }
            }
        } else {
            IntArray isolatedPid = stat.mIsolatedProc.get(Integer.valueOf(uid));
            if (isolatedPid != null && (index = isolatedPid.indexOf(pid)) != -1) {
                isolatedPid.remove(index);
                if (isolatedPid.size() <= 0) {
                    mKeyThreadManager.removeUid(app, uid);
                    stat.mIsolatedProc.remove(Integer.valueOf(uid));
                    if (stat.mUseThreadSnooper) {
                        mThreadSnooper.unregisterListener(this.mListener, uid);
                    }
                }
            }
        }
        int index3 = stat.mAllPids.indexOf(pid);
        if (index3 != -1) {
            stat.mAllPids.remove(index3);
            if (stat.mAllPids.size() <= 0) {
                this.mAppUxMap.remove(app);
                mKeyThreadManager.removeApp(app);
                return;
            }
        }
        stat.mPidUx.remove(Integer.valueOf(pid));
        stat.removeActivityUxTasksOfProc(pid);
    }

    private void addTid2Pid(GlThreadStat stat, int pid, int tid, String op) {
        ArraySet<Task> tasks = stat.mPidTidsMap.get(op);
        Task task = new Task(pid, tid);
        if (tasks == null) {
            ArraySet<Task> tasks2 = new ArraySet<>();
            tasks2.add(task);
            stat.mPidTidsMap.put(op, tasks2);
            return;
        }
        tasks.add(task);
    }

    private void removeTid4Pid(GlThreadStat stat, int pid, int tid) {
        Task task = new Task(pid, tid);
        for (int i = 0; i < stat.mPidTidsMap.size(); i++) {
            ArraySet<Task> tasks = stat.mPidTidsMap.valueAt(i);
            tasks.remove(task);
        }
    }

    public synchronized void updateGlThreadUx(String packageName, int uid, int pid, int ux) {
        if (sIsUADMode) {
            App app = App.obtain(packageName, uid);
            GlThreadStat stat = this.mAppUxMap.get(app);
            if (stat == null) {
                return;
            }
            stat.mPidUx.put(Integer.valueOf(pid), Integer.valueOf(ux));
            int uxStateOfApp = getAppUxState(stat);
            if (Utils.DEBUG) {
                Log.d(TAG, "updateGlThreadUx:" + app + ", uid:" + uid + ", pid:" + pid + ", ux:" + ux + ", appux:" + uxStateOfApp);
            }
            Iterator<Task> it = stat.mHookThreads.iterator();
            while (it.hasNext()) {
                Task task = it.next();
                if (task.mPid == pid) {
                    this.mUifManager.ctrlUxThreadValueByFile(pid, task.mTid, ux);
                }
            }
            mKeyThreadManager.setUxForKeyThreadOfApp(app, uxStateOfApp);
            Iterator<Task> it2 = stat.mHookKeyThreads.iterator();
            while (it2.hasNext()) {
                Task task2 = it2.next();
                if (task2.mPid == pid) {
                    this.mUifManager.ctrlUxThreadValueByFile(pid, task2.mTid, ux);
                }
            }
            ArraySet<Task> tasks = stat.mPidTidsMap.get(UX_OP);
            if (tasks != null) {
                Iterator<Task> it3 = tasks.iterator();
                while (it3.hasNext()) {
                    Task task3 = it3.next();
                    this.mUifManager.ctrlUxThreadValueByFile(task3.mPid, task3.mTid, uxStateOfApp);
                }
            }
            ArraySet<Task> tasks2 = stat.mPidTidsMap.get(SUB_UX_OP);
            if (tasks2 != null) {
                Iterator<Task> it4 = tasks2.iterator();
                while (it4.hasNext()) {
                    Task task4 = it4.next();
                    if (task4.mPid == pid) {
                        this.mUifManager.ctrlUxThreadValueByFile(pid, task4.mTid, ux);
                    }
                }
            }
            stat.updateActivityTaskUx();
        }
    }

    public synchronized void updateUxForPkg(String packageName, int uid, int pid, int ux) {
        int preUx;
        int uxStateOfMainPid;
        if (sIsUADMode) {
            return;
        }
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat == null) {
            return;
        }
        if (Utils.DEBUG) {
            Log.d(TAG, "updateUxForPkg:" + app + ", uid:" + uid + ", pid:" + pid + ", ux:" + ux);
        }
        Integer pidUx = stat.mPidUx.get(Integer.valueOf(pid));
        if (pidUx == null) {
            preUx = GLTHREAD_UX_CLEAR;
        } else {
            int preUx2 = pidUx.intValue();
            preUx = preUx2;
        }
        if (stat.mAllPids.size() <= 1) {
            if (ux == GLTHREAD_UX_CLEAR) {
                stat.mPidUx.remove(Integer.valueOf(pid));
            } else {
                stat.mPidUx.put(Integer.valueOf(pid), Integer.valueOf(ux));
            }
            setPidUxForTids(app, stat, pid, preUx, ux);
            return;
        }
        if (ux == GLTHREAD_UX_CLEAR) {
            stat.mPidUx.put(Integer.valueOf(pid), Integer.valueOf(preUx | 262144));
        } else {
            stat.mPidUx.put(Integer.valueOf(pid), Integer.valueOf(ux));
            setPidUxForTids(app, stat, pid, preUx, ux);
        }
        int uxStateOfMainPid2 = -1;
        for (int i = 0; i < stat.mPidUx.size(); i++) {
            int uxPid = stat.mPidUx.keyAt(i).intValue();
            int uxValue = stat.mPidUx.valueAt(i).intValue();
            if (stat.mPid.indexOf(uxPid) != -1 && (uxValue & 262144) == 0 && uxValue > uxStateOfMainPid2) {
                if (Utils.DEBUG) {
                    Log.d(TAG, "updateUxForPkg:  ux:" + uxValue);
                }
                uxStateOfMainPid2 = uxValue;
            }
        }
        Iterator<Map.Entry<Integer, Integer>> iterator = stat.mPidUx.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<Integer, Integer> entry = iterator.next();
            int auxiliaryPid = entry.getKey().intValue();
            int uxValue2 = entry.getValue().intValue();
            if ((uxValue2 & 262144) == 0) {
                uxStateOfMainPid = uxStateOfMainPid2;
            } else if (uxStateOfMainPid2 <= GLTHREAD_UX_CLEAR) {
                iterator.remove();
                setPidUxForTids(app, stat, auxiliaryPid, uxValue2, GLTHREAD_UX_CLEAR);
                uxStateOfMainPid = uxStateOfMainPid2;
            } else {
                stat.mPidUx.put(Integer.valueOf(auxiliaryPid), Integer.valueOf(uxStateOfMainPid2 | 262144));
                uxStateOfMainPid = uxStateOfMainPid2;
                setPidUxForTids(app, stat, auxiliaryPid, uxValue2, uxStateOfMainPid2);
            }
            uxStateOfMainPid2 = uxStateOfMainPid;
        }
    }

    private void setPidUxForTids(App app, GlThreadStat stat, int pid, int preUx, int ux) {
        if (((-262145) & preUx) == ux) {
            return;
        }
        Iterator<Task> it = stat.mHookThreads.iterator();
        while (it.hasNext()) {
            Task task = it.next();
            if (task.mPid == pid) {
                Utils.setUxThreadValueByFile(pid, task.mTid, ux);
            }
        }
        mKeyThreadManager.setUxForKeyThread(app, pid, ux);
        Iterator<Task> it2 = stat.mHookKeyThreads.iterator();
        while (it2.hasNext()) {
            Task task2 = it2.next();
            if (task2.mPid == pid) {
                Utils.setUxThreadValueByFile(pid, task2.mTid, ux);
            }
        }
        for (int i = 0; i < stat.mPidTidsMap.size(); i++) {
            ArraySet<Task> tasks = stat.mPidTidsMap.valueAt(i);
            Iterator<Task> it3 = tasks.iterator();
            while (it3.hasNext()) {
                Task task3 = it3.next();
                if (task3.mPid == pid) {
                    Utils.setUxThreadValueByFile(pid, task3.mTid, ux);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void moveToBack(String packageName, int uid, int appPid) {
        if (Utils.DEBUG) {
            Log.d(TAG, "moveToBack " + packageName);
        }
        updateUxForPkg(packageName, uid, appPid, GLTHREAD_UX_CLEAR);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r6.equals("repeat") != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void moveToFore(java.lang.String r10, int r11, int r12) {
        /*
            r9 = this;
            com.oplus.uifirst.App r0 = com.oplus.uifirst.App.obtain(r10, r11)
            com.oplus.uifirst.GlThreadManager$GlThreadStat r0 = r9.getGlThreadStat(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            r1 = 167772802(0xa000282, float:6.1634475E-33)
            r9.updateUxForPkg(r10, r11, r12, r1)
            java.lang.String r1 = "to_fore"
            java.util.List r1 = r9.getGlThreadOps(r0, r1)
            boolean r2 = com.oplus.uifirst.Utils.DEBUG
            java.lang.String r3 = "OplusUIFirst_GL"
            if (r2 == 0) goto L35
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "to_fore_ops "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r3, r2)
        L35:
            if (r1 == 0) goto Lac
            java.util.Iterator r2 = r1.iterator()
        L3b:
            boolean r4 = r2.hasNext()
            r5 = 1
            if (r4 == 0) goto Laa
            java.lang.Object r4 = r2.next()
            com.oplus.uifirst.Utils$ThreadOp r4 = (com.oplus.uifirst.Utils.ThreadOp) r4
            java.lang.String r6 = r4.mMode
            if (r6 == 0) goto La9
            java.lang.String r6 = r4.mMode
            int r7 = r6.hashCode()
            switch(r7) {
                case -1320294816: goto L60;
                case -934531685: goto L56;
                default: goto L55;
            }
        L55:
            goto L6b
        L56:
            java.lang.String r7 = "repeat"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L55
            goto L6c
        L60:
            java.lang.String r5 = "oneshot"
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L55
            r5 = 0
            goto L6c
        L6b:
            r5 = -1
        L6c:
            switch(r5) {
                case 0: goto L70;
                case 1: goto L75;
                default: goto L6f;
            }
        L6f:
            goto La9
        L70:
            boolean r5 = r0.mHasChecked
            if (r5 == 0) goto L75
            goto La9
        L75:
            android.os.Message r5 = android.os.Message.obtain()
            r6 = 5
            r5.what = r6
            android.util.Pair r6 = new android.util.Pair
            com.oplus.uifirst.App r7 = com.oplus.uifirst.App.obtain(r10, r11)
            r6.<init>(r7, r4)
            r5.obj = r6
            android.os.Handler r6 = r9.mHandler
            int r7 = r4.mDelay
            long r7 = (long) r7
            r6.sendMessageDelayed(r5, r7)
            boolean r6 = com.oplus.uifirst.Utils.DEBUG
            if (r6 == 0) goto La9
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "handle "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r6 = r6.toString()
            android.util.Log.d(r3, r6)
        La9:
            goto L3b
        Laa:
            r0.mHasChecked = r5
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.GlThreadManager.moveToFore(java.lang.String, int, int):void");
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
            case 6:
                event = "pause ";
                break;
            default:
                return;
        }
        App app = App.obtain(packageName, uid);
        GlThreadStat stat = this.mAppUxMap.get(app);
        if (stat == null) {
            return;
        }
        if (stat.mUseThreadSnooper) {
            stat.onActivityChanged(activityName, status);
        }
        List<Utils.ThreadOp> ops = getGlThreadOps(stat, event);
        if (Utils.DEBUG) {
            Log.d(TAG, "glThreadStartActivity " + ops);
        }
        if (ops == null) {
            return;
        }
        String activityTag = event;
        for (Utils.ThreadOp op : ops) {
            if (op.mEvent != null && op.mEvent.startsWith(activityTag) && op.mEvent.regionMatches(activityTag.length(), activityName, 0, op.mEvent.length() - activityTag.length())) {
                Message msg = Message.obtain();
                msg.what = 5;
                msg.obj = new Pair(app, op);
                this.mHandler.sendMessageDelayed(msg, op.mDelay);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleGlThreadOp(App app, Utils.ThreadOp op) {
        IntArray pidCloned;
        GlThreadStat stat = getGlThreadStat(app);
        if (stat == null || stat.mOps == null) {
            return;
        }
        IntArray iolatedPidCloned = new IntArray();
        synchronized (this) {
            pidCloned = stat.mPid.clone();
            for (IntArray isolatePid : stat.mIsolatedProc.values()) {
                iolatedPidCloned.addAll(isolatePid);
            }
        }
        for (int i = 0; i < pidCloned.size(); i++) {
            handleGlThreadOp(app, pidCloned.get(i), op);
        }
        for (int i2 = 0; i2 < iolatedPidCloned.size(); i2++) {
            handleGlThreadOp(app, iolatedPidCloned.get(i2), op);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleGlThreadOp(App app, int pid, Utils.ThreadOp op) {
        char c;
        GlThreadStat stat = getGlThreadStat(app);
        if (stat == null || stat.mOps == null) {
            return;
        }
        IntArray tids = Utils.findMatchedTids(pid, op.mPattern);
        if (Utils.DEBUG) {
            Log.d(TAG, "handleGlThreadOp: " + op + ", find: " + Arrays.toString(tids.toArray()));
        }
        if (tids.size() <= 0) {
            return;
        }
        String[] subOps = op.mOp.split("\\+");
        for (String subOp : subOps) {
            switch (subOp.hashCode()) {
                case -1039877803:
                    if (subOp.equals(NON_UX_OP)) {
                        c = 2;
                        break;
                    }
                    break;
                case -891548414:
                    if (subOp.equals(SUB_UX_OP)) {
                        c = 1;
                        break;
                    }
                    break;
                case 3747:
                    if (subOp.equals(UX_OP)) {
                        c = 0;
                        break;
                    }
                    break;
            }
            c = 65535;
            switch (c) {
                case 0:
                case 1:
                    for (int i = 0; i < tids.size(); i++) {
                        int tid = tids.get(i);
                        addGlThread(stat, pid, tid, subOp);
                    }
                    break;
                case 2:
                    for (int i2 = 0; i2 < tids.size(); i2++) {
                        int tid2 = tids.get(i2);
                        removeGlThread(stat, pid, tid2);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c A[Catch: all -> 0x0182, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0015, B:7:0x001f, B:8:0x00a6, B:9:0x0027, B:11:0x0033, B:13:0x004d, B:14:0x0056, B:16:0x005c, B:18:0x0062, B:20:0x006d, B:22:0x0074, B:25:0x007b, B:26:0x0088, B:28:0x008c, B:30:0x0081, B:31:0x00ad, B:37:0x00bb, B:38:0x00bd, B:40:0x00c5, B:43:0x00ce, B:44:0x00f5, B:46:0x00fa, B:48:0x00fe, B:50:0x0111, B:51:0x0115, B:53:0x011b, B:55:0x0130, B:59:0x013b, B:60:0x013f, B:62:0x0145, B:65:0x0167, B:73:0x00d4, B:75:0x00e2, B:76:0x00f2), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void handleProcessStart(java.lang.String r11, int r12, int r13, boolean r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.GlThreadManager.handleProcessStart(java.lang.String, int, int, boolean, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:135:0x032f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:157:0x03e0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String verifyConfig(java.util.ArrayList<java.lang.String> r26, java.util.ArrayList<java.lang.String> r27) {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.GlThreadManager.verifyConfig(java.util.ArrayList, java.util.ArrayList):java.lang.String");
    }

    synchronized void handleThreadMatched(String packageName, Utils.ThreadOp op, int uid, int pid, int tid, int matchState) {
        if (Utils.DEBUG) {
            Log.d(TAG, "handleThreadMatched packageName:" + packageName + ", op:" + op + ", uid: " + uid + ", pid: " + pid + ", tid:" + tid + ", matchState:" + matchState);
        }
        GlThreadStat stat = this.mAppUxMap.get(App.obtain(packageName, uid));
        if (stat != null && stat.mOps != null) {
            if (!op.mEvent.startsWith("pause ") && !op.mEvent.startsWith("resume ")) {
                switch (matchState) {
                    case 1:
                        addGlThread(stat, pid, tid, op.mOp);
                        break;
                    case 2:
                        removeGlThread(stat, pid, tid);
                        break;
                }
            }
            stat.onActivityMatchedTaskChanged(packageName, op.mEvent, pid, tid, op.mOp, matchState);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized App getAppByUid(int uid) {
        for (int i = 0; i < this.mAppUxMap.size(); i++) {
            App app = this.mAppUxMap.keyAt(i);
            GlThreadStat stat = this.mAppUxMap.valueAt(i);
            if (stat.mUid == uid || stat.mIsolatedProc.get(Integer.valueOf(uid)) != null) {
                return app;
            }
        }
        return null;
    }

    synchronized int getAppUxState(GlThreadStat stat) {
        int uxStateOfMainPid;
        uxStateOfMainPid = GLTHREAD_UX_CLEAR;
        for (int i = 0; i < stat.mPidUx.size(); i++) {
            int uxPid = stat.mPidUx.keyAt(i).intValue();
            int uxValue = stat.mPidUx.valueAt(i).intValue();
            if (stat.mPid.indexOf(uxPid) != -1 && (262144 & uxValue) == 0 && uxValue > uxStateOfMainPid) {
                uxStateOfMainPid = uxValue;
            }
        }
        return uxStateOfMainPid;
    }

    static void removeTasksOfProc(int pid, ArraySet<Task> tasks) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task task = iterator.next();
            if (task.mPid == pid) {
                iterator.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class GlThreadStat {
        boolean mHasChecked;
        List<Utils.ThreadOp> mOps;
        String mPackageName;
        ArrayMap<String, ArraySet<Task>> mPausedActivityNonUxTasks;
        ArrayMap<String, ArrayMap<String, ArraySet<Task>>> mResumedActivityUxTasks;
        int mUid;
        boolean mUseThreadSnooper;
        String mUxActivity;
        ArrayMap<Integer, IntArray> mIsolatedProc = new ArrayMap<>();
        IntArray mAllPids = new IntArray();
        IntArray mPid = new IntArray();
        ArrayMap<Integer, Integer> mPidUx = new ArrayMap<>();
        ArrayDeque<Task> mHookThreads = new ArrayDeque<>(4);
        ArraySet<Task> mHookKeyThreads = new ArraySet<>();
        ArrayMap<String, ArraySet<Task>> mPidTidsMap = new ArrayMap<>();

        GlThreadStat(List<Utils.ThreadOp> ops) {
            this.mUseThreadSnooper = false;
            this.mOps = ops;
            if (ops == null) {
                return;
            }
            for (Utils.ThreadOp op : ops) {
                if (op.mMode.equals("always")) {
                    this.mUseThreadSnooper = true;
                    if (op.mEvent.startsWith("resume ")) {
                        String[] parts = op.mEvent.split("\\s+");
                        String activity = parts[parts.length - 1];
                        if (this.mResumedActivityUxTasks == null) {
                            this.mResumedActivityUxTasks = new ArrayMap<>();
                        }
                        ArrayMap<String, ArraySet<Task>> opTaskMap = this.mResumedActivityUxTasks.get(activity);
                        if (opTaskMap == null) {
                            opTaskMap = new ArrayMap<>();
                            this.mResumedActivityUxTasks.put(activity, opTaskMap);
                        }
                        if (!opTaskMap.containsKey(op.mOp)) {
                            opTaskMap.put(op.mOp, new ArraySet<>());
                        }
                    } else if (op.mEvent.startsWith("pause ")) {
                        String[] parts2 = op.mEvent.split("\\s+");
                        String activity2 = parts2[parts2.length - 1];
                        if (this.mPausedActivityNonUxTasks == null) {
                            this.mPausedActivityNonUxTasks = new ArrayMap<>();
                        }
                        if (!this.mPausedActivityNonUxTasks.containsKey(activity2)) {
                            this.mPausedActivityNonUxTasks.put(activity2, new ArraySet<>());
                        }
                    }
                }
            }
        }

        synchronized void onActivityMatchedTaskChanged(String packageName, String event, int pid, int tid, String op, int matchState) {
            String[] parts = event.split("\\s+");
            String activity = parts[parts.length - 1];
            if (event.startsWith("resume ")) {
                if (this.mResumedActivityUxTasks != null) {
                    ArrayMap<String, ArraySet<Task>> opTaskMap = this.mResumedActivityUxTasks.get(activity);
                    if (opTaskMap != null) {
                        ArraySet<Task> tasks = opTaskMap.get(op);
                        if (tasks != null) {
                            switch (matchState) {
                                case 1:
                                    tasks.add(new Task(pid, tid));
                                    if (this.mUxActivity != null && this.mUxActivity.equals(activity)) {
                                        GlThreadManager.mInstance.setUxForGlThread(this, pid, tid, op);
                                        break;
                                    }
                                    break;
                                case 2:
                                    tasks.remove(new Task(pid, tid));
                                    if (this.mUxActivity != null && this.mUxActivity.equals(activity)) {
                                        Utils.forceUxThreadValue(pid, tid, GlThreadManager.GLTHREAD_UX_CLEAR);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }
                }
            } else if (event.startsWith("pause ")) {
                if (this.mPausedActivityNonUxTasks != null) {
                    ArraySet<Task> tasks2 = this.mPausedActivityNonUxTasks.get(activity);
                    if (tasks2 != null) {
                        switch (matchState) {
                            case 1:
                                tasks2.add(new Task(pid, tid));
                                break;
                            case 2:
                                tasks2.remove(new Task(pid, tid));
                                break;
                        }
                    }
                }
            }
        }

        synchronized void updateActivityTaskUx() {
            if (this.mUxActivity != null && this.mResumedActivityUxTasks != null) {
                ArrayMap<String, ArraySet<Task>> opTaskMap = this.mResumedActivityUxTasks.get(this.mUxActivity);
                if (opTaskMap == null) {
                    return;
                }
                for (int i = 0; i < opTaskMap.size(); i++) {
                    String op = opTaskMap.keyAt(i);
                    ArraySet<Task> tasks = opTaskMap.valueAt(i);
                    Iterator<Task> it = tasks.iterator();
                    while (it.hasNext()) {
                        Task p = it.next();
                        int pid = p.mPid;
                        int tid = p.mTid;
                        GlThreadManager.mInstance.setUxForGlThread(this, pid, tid, op);
                    }
                }
            }
        }

        synchronized void onActivityChanged(String activity, int state) {
            try {
                if (state == 4) {
                    if (this.mResumedActivityUxTasks == null) {
                        return;
                    }
                    if (this.mUxActivity != null && this.mUxActivity.equals(activity)) {
                        return;
                    }
                    ArrayMap<String, ArraySet<Task>> opTaskMap = this.mResumedActivityUxTasks.get(activity);
                    if (opTaskMap == null) {
                        return;
                    }
                    this.mUxActivity = activity;
                    for (int i = 0; i < opTaskMap.size(); i++) {
                        String op = opTaskMap.keyAt(i);
                        Iterator<Task> it = opTaskMap.valueAt(i).iterator();
                        while (it.hasNext()) {
                            Task p = it.next();
                            int pid = p.mPid;
                            int tid = p.mTid;
                            GlThreadManager.mInstance.setUxForGlThread(this, pid, tid, op);
                        }
                    }
                } else if (state == 6) {
                    if (this.mUxActivity != null) {
                        this.mUxActivity = null;
                    }
                    if (this.mPausedActivityNonUxTasks == null) {
                        return;
                    }
                    ArraySet<Task> tasks = this.mPausedActivityNonUxTasks.get(activity);
                    if (tasks == null) {
                        return;
                    }
                    Iterator<Task> it2 = tasks.iterator();
                    while (it2.hasNext()) {
                        Task p2 = it2.next();
                        int pid2 = p2.mPid;
                        int tid2 = p2.mTid;
                        Utils.forceUxThreadValue(pid2, tid2, GlThreadManager.GLTHREAD_UX_CLEAR);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void removeActivityUxTasksOfProc(int pid) {
            if (this.mResumedActivityUxTasks != null) {
                for (int i = 0; i < this.mResumedActivityUxTasks.size(); i++) {
                    ArrayMap<String, ArraySet<Task>> opTaskMap = this.mResumedActivityUxTasks.valueAt(i);
                    for (int j = 0; j < opTaskMap.size(); j++) {
                        GlThreadManager.removeTasksOfProc(pid, opTaskMap.valueAt(j));
                    }
                }
            }
            if (this.mPausedActivityNonUxTasks != null) {
                for (int i2 = 0; i2 < this.mPausedActivityNonUxTasks.size(); i2++) {
                    ArraySet<Task> tasks = this.mPausedActivityNonUxTasks.valueAt(i2);
                    GlThreadManager.removeTasksOfProc(pid, tasks);
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("package: ").append(this.mPackageName).append("\n");
            sb.append("uid: ").append(this.mUid).append("\n");
            sb.append("all pids: ").append(Arrays.toString(this.mAllPids.toArray())).append("\n");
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
            sb.append("pid-ux: ").append(this.mPidUx).append("\n");
            sb.append("hook_gl_threads: ").append(this.mHookThreads).append("\n");
            sb.append("hook_key_threads: ").append(this.mHookKeyThreads).append("\n");
            sb.append("op-tasks: ").append(this.mPidTidsMap).append("\n");
            sb.append("ux activity: ").append(this.mUxActivity).append("\n");
            sb.append("resumed activity ux tasks: ").append(this.mResumedActivityUxTasks).append("\n");
            sb.append("paused activity ux tasks: ").append(this.mPausedActivityNonUxTasks).append("\n");
            sb.append("ops: ").append(this.mOps).append("\n");
            sb.append("use thread snooper: ").append(this.mUseThreadSnooper).append("\n");
            return sb.toString();
        }
    }

    public synchronized void dump(PrintWriter pw, String[] args) {
        pw.println("# GLThread Manager:");
        for (int i = 0; i < this.mAppUxMap.size(); i++) {
            GlThreadStat stat = this.mAppUxMap.valueAt(i);
            pw.println(stat);
        }
    }
}
