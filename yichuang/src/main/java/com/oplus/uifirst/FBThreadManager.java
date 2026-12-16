package com.oplus.uifirst;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Trace;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.IntArray;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import android.util.Pair;
import com.oplus.uifirst.FBProcessManager;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.uifirst.ThreadSnooper;
import com.oplus.uifirst.Utils;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FBThreadManager {
    private static final int ACTIVITY_PARA_SWITCH = 1;
    private static final String ALL_PACKAGE_NAME = "*";
    private static final String APP_PARA_OP_TAG = "app_para ";
    private static final boolean DEBUG = Utils.DEBUG;
    private static final String DISABLED_OP = "disabled";
    private static final String FILTER_OFB = "ofb";
    private static final String FILTER_OFB_PARA = "ofb_app_para";
    private static final String FILTER_OFB_TASK_PARA = "ofb_task_para";
    private static final String PREVIOUS_PACKAGE_NAME = "mfb.previous.pkg";
    private static final String TAG = "OplusUIFirst_FB";
    private static final String TASK_PARA_OP_DEF = "def";
    private static final String TASK_PARA_OP_REMOVE = "remove";
    private static final String TASK_PARA_OP_TAG = "task_para ";
    private static final int TIMEOUT_FBG_PREVIOUS_VALID = 200;
    private static final int TOP_APP_PARA_SWITCH = 0;
    private static FBThreadManager mInstance;
    private static ThreadSnooper mThreadSnooper;
    private FBPara mActivityPara;
    private String mActivityPkgName;
    private FBPara mDefaultPara;
    private FBProcessManager mFBProcessManager;
    private boolean mFbFeatureDisabled;
    private final Handler mHandler;
    private boolean mIsDefaultPara;
    private boolean mIsMultiFbEnable;
    private FBPara mLastPara;
    private FBPara mMfbPreviousPara;
    private FBPara mTopAppPara;
    private final OplusUIFirstManager mUifManager;
    private final List<Utils.ThreadOp> EMPTY_FB_THREAD_OP = new ArrayList(0);
    private final List<Utils.ThreadOp> DISABLED_FB_OP = new ArrayList(1);
    private final ArrayMap<App, FbThreadStat> mAppThreadStat = new ArrayMap<>();
    private boolean mPkgFbFeatureDisabled = false;
    private String mCurFbPkgName = "";
    private ThreadSnooper.Listener mListener = new ThreadSnooper.Listener() { // from class: com.oplus.uifirst.FBThreadManager.1
        @Override // com.oplus.uifirst.ThreadSnooper.Listener
        public void onThreadMatched(int uid, int pid, int tid, String oldName, String newName, Object data, int matchState) {
            if (FBThreadManager.DEBUG) {
                Log.d(FBThreadManager.TAG, "onThreadMatched uid:" + uid + ", pid:" + pid + ", tid:" + tid + ", oldName:" + oldName + ", newName:" + newName + ", data:" + data + ", matchState:" + matchState);
            }
            Pair<String, Utils.ThreadOp> pair = (Pair) data;
            String packageName = (String) pair.first;
            Utils.ThreadOp op = (Utils.ThreadOp) pair.second;
            if (matchState == 1 || matchState == 2) {
                FBThreadManager.this.handleThreadMatched(packageName, op, uid, pid, tid, matchState);
            }
        }
    };

    public static void initialize(OplusUIFirstManager uifManager, Handler handler) {
        mInstance = new FBThreadManager(uifManager, handler);
        mThreadSnooper = ThreadSnooper.getInstance();
    }

    public static FBThreadManager getInstance() {
        return mInstance;
    }

    private FBThreadManager(OplusUIFirstManager uifManager, Handler handler) {
        List<Utils.ThreadOp> ops;
        this.mFbFeatureDisabled = false;
        this.mUifManager = uifManager;
        this.mHandler = handler;
        this.mIsMultiFbEnable = this.mUifManager.multiFrameBoostEnable();
        this.mFBProcessManager = new FBProcessManager(this, uifManager);
        Utils.ThreadOp disabledOp = new Utils.ThreadOp(DISABLED_OP);
        this.DISABLED_FB_OP.add(disabledOp);
        String config = this.mUifManager.getFilterConfig("ofb", ALL_PACKAGE_NAME);
        if (config != null && (ops = Utils.parseThreadOp(config)) != null && ops.size() > 0) {
            List<Utils.ThreadOp> ops2 = Utils.filterOutSoc(Utils.filterOutPrj(ops));
            if (ops2.size() > 0) {
                Optional<Utils.ThreadOp> resultPrj = ops2.stream().filter(new Predicate() { // from class: com.oplus.uifirst.FBThreadManager$$ExternalSyntheticLambda0
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return FBThreadManager.lambda$new$0((Utils.ThreadOp) obj);
                    }
                }).findFirst();
                Optional<Utils.ThreadOp> resultSoc = ops2.stream().filter(new Predicate() { // from class: com.oplus.uifirst.FBThreadManager$$ExternalSyntheticLambda1
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return FBThreadManager.lambda$new$1((Utils.ThreadOp) obj);
                    }
                }).findFirst();
                Utils.ThreadOp op = resultPrj.isPresent() ? resultPrj.get() : resultSoc.isPresent() ? resultSoc.get() : ops2.get(0);
                if (DISABLED_OP.equals(op.mOp)) {
                    this.mFbFeatureDisabled = true;
                    this.mIsMultiFbEnable = false;
                    OplusUIFirstManager.nativeOfbCfgEnabled(false);
                } else {
                    OplusUIFirstManager.nativeOfbCfgEnabled(true);
                    setUpDefaultPara(op);
                }
            }
        }
        if (this.mDefaultPara == null) {
            this.mDefaultPara = new FBPara();
        }
        parseAppParaForPrevious();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$new$0(Utils.ThreadOp op) {
        return !TextUtils.isEmpty(op.mPrjNum);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$new$1(Utils.ThreadOp op) {
        return !TextUtils.isEmpty(op.mSocName);
    }

    private void parseAppParaForPrevious() {
        List<Utils.ThreadOp> ops;
        String config = this.mUifManager.getFilterConfig("ofb", PREVIOUS_PACKAGE_NAME);
        if (config != null && (ops = Utils.parseThreadOp(config)) != null && ops.size() > 0) {
            if (DEBUG) {
                Utils.printThreadOps(TAG, ops);
            }
            Utils.ThreadOp op = ops.get(0);
            String opTag = op.mOp;
            if (opTag.startsWith(APP_PARA_OP_TAG)) {
                this.mMfbPreviousPara = fetchAppPara(opTag.substring(APP_PARA_OP_TAG.length()));
            }
            if (DEBUG) {
                Log.d(TAG, "previous op is:" + op.toString() + ", previous app para is: " + this.mMfbPreviousPara.toString());
            }
        }
        if (this.mMfbPreviousPara == null) {
            this.mMfbPreviousPara = new FBPara();
        }
    }

    public FBPara getVipAppPara(String packageName, int uid) {
        FBPara topAppPara = getFbAppPara(packageName, uid, "to_top");
        if (topAppPara == null) {
            topAppPara = this.mDefaultPara;
        }
        if (DEBUG) {
            Log.d(TAG, "getVipAppPara: packagename=" + packageName + ", app para=" + topAppPara.toString());
        }
        return topAppPara;
    }

    public FBPara getPreviousAppPara(String packageName, int uid) {
        if (DEBUG) {
            Log.d(TAG, "getPreviousAppPara: packagename=" + packageName + ", app para=" + this.mMfbPreviousPara.toString());
        }
        return this.mMfbPreviousPara;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
        if (this.mIsMultiFbEnable) {
            this.mFBProcessManager.setRenderThreadTid(packageName, pid, tid);
        }
    }

    synchronized FbThreadStat getFbThreadStatLocked(App app) {
        return this.mAppThreadStat.get(app);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void addGlThread(String packageName, int uid, int pid, final int tid) {
        if (this.mFbFeatureDisabled) {
            return;
        }
        App app = App.obtain(packageName, uid);
        if (DEBUG) {
            Log.d(TAG, "addGlThread " + app + ", pid: " + pid + ", tid=" + tid);
        }
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat != null && stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
            List<Utils.ThreadOp> ops = getFbThreadOps(stat, "add_gl");
            if (ops == null) {
                return;
            }
            Trace.traceBegin(64L, "addGlThread");
            boolean matched = ops.stream().anyMatch(new Predicate() { // from class: com.oplus.uifirst.FBThreadManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean isMatchedTid;
                    isMatchedTid = Utils.isMatchedTid(tid, ((Utils.ThreadOp) obj).mPattern);
                    return isMatchedTid;
                }
            });
            if (matched) {
                addTid2Pid(stat, pid, tid);
                addTaskToFbg(app.mPackageName, stat.mUid, pid, tid);
            }
            Trace.traceEnd(64L);
        }
    }

    synchronized void removeGlThread(App app, int pid, int tid) {
        if (this.mFbFeatureDisabled) {
            return;
        }
        if (DEBUG) {
            Log.d(TAG, "removeGlThread " + app + ",pid: " + pid + ",tid=" + tid);
        }
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat != null && stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
            Trace.traceBegin(64L, "removeGlThread");
            removeTid4Pid(stat, pid, tid);
            removeTaskFromFbg(app.mPackageName, stat.mUid, pid, tid);
            Trace.traceEnd(64L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void removeAppPid(String packageName, int uid, int pid) {
        App app = App.obtain(packageName, uid);
        if (DEBUG) {
            Log.d(TAG, "removeAppPid: " + app + ", pid:" + pid);
        }
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat != null && stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
            removePid(stat, app, uid, pid);
            stat.mPidTidsMap.remove(Integer.valueOf(pid));
            if (this.mIsMultiFbEnable) {
                this.mFBProcessManager.processDied(pid);
            }
        }
    }

    synchronized boolean appExists(App app) {
        return this.mAppThreadStat.containsKey(app);
    }

    synchronized List<Utils.ThreadOp> getFbThreadOps(FbThreadStat stat, final String event) {
        if (stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
            return (List) stat.mOps.stream().filter(new Predicate() { // from class: com.oplus.uifirst.FBThreadManager$$ExternalSyntheticLambda3
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return FBThreadManager.lambda$getFbThreadOps$3(event, (Utils.ThreadOp) obj);
                }
            }).collect(Collectors.toCollection(new Supplier() { // from class: com.oplus.uifirst.FBThreadManager$$ExternalSyntheticLambda4
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new ArrayList();
                }
            }));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$getFbThreadOps$3(String event, Utils.ThreadOp op) {
        return op.mEvent.startsWith(event) && !op.mMode.equals("always");
    }

    synchronized List<Utils.ThreadOp> getBpfFbThreadOps(FbThreadStat stat, String... events) {
        if (stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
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

    private void removePid(FbThreadStat stat, App app, int uid, int pid) {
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
        }
        if (stat.mPid.size() <= 0 && stat.mIsolatedProc.size() <= 0) {
            this.mAppThreadStat.remove(app);
        } else {
            stat.removeActivityFbTasksOfProc(pid);
        }
    }

    private void addTid2Pid(FbThreadStat stat, int pid, int tid) {
        ArraySet<Integer> tids = stat.mPidTidsMap.get(Integer.valueOf(pid));
        if (tids == null) {
            ArraySet<Integer> tids2 = new ArraySet<>();
            tids2.add(Integer.valueOf(tid));
            stat.mPidTidsMap.put(Integer.valueOf(pid), tids2);
            return;
        }
        tids.add(Integer.valueOf(tid));
    }

    private void removeTid4Pid(FbThreadStat stat, int pid, int tid) {
        ArraySet<Integer> tids = stat.mPidTidsMap.get(Integer.valueOf(pid));
        if (tids != null) {
            tids.remove(Integer.valueOf(tid));
            if (tids.isEmpty()) {
                stat.mPidTidsMap.remove(Integer.valueOf(pid));
            }
        }
    }

    private FBPara getFbAppPara(String packageName, int uid, String event) {
        FbThreadStat stat;
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        App app = App.obtain(packageName, uid);
        synchronized (this) {
            stat = this.mAppThreadStat.get(app);
        }
        if (stat == null) {
            return null;
        }
        List<Utils.ThreadOp> ops = getFbThreadOps(stat, event);
        if (DEBUG) {
            Log.d(TAG, packageName + " getFbAppPara: thread ops = " + ops + ",event=" + event);
            Utils.printThreadOps(TAG, ops);
        }
        if (ops == null || ops == this.EMPTY_FB_THREAD_OP || ops == this.DISABLED_FB_OP) {
            return null;
        }
        for (Utils.ThreadOp op : ops) {
            String opTag = op.mOp;
            if (opTag.startsWith(APP_PARA_OP_TAG)) {
                FBPara appPara = fetchAppPara(opTag.substring(APP_PARA_OP_TAG.length()));
                return appPara;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void moveToTop(OplusUIFirstManager.AppInfo info) {
        FBPara topAppPara;
        if (this.mFbFeatureDisabled) {
            return;
        }
        Trace.traceBegin(64L, "moveToTop");
        String packageName = info.mPackageName;
        App app = App.obtain(packageName, info.mUid);
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat == null) {
            return;
        }
        if (stat.mOps == this.DISABLED_FB_OP && !this.mIsMultiFbEnable) {
            this.mPkgFbFeatureDisabled = true;
            OplusUIFirstManager.nativeOfbCfgEnabled(false);
            this.mCurFbPkgName = "";
        } else {
            if (this.mPkgFbFeatureDisabled) {
                this.mPkgFbFeatureDisabled = false;
                OplusUIFirstManager.nativeOfbCfgEnabled(true);
            }
            int hwuitask0 = 0;
            int hwuitask1 = 0;
            if (!info.mInputMethodRtg && info.mHwuiTasks != null && info.mHwuiTasks.size() >= 2) {
                hwuitask0 = info.mHwuiTasks.get(0);
                hwuitask1 = info.mHwuiTasks.get(1);
            }
            this.mCurFbPkgName = packageName;
            if (this.mIsMultiFbEnable) {
                this.mFBProcessManager.moveToTop(info, stat.mOps == this.DISABLED_FB_OP);
            } else {
                this.mUifManager.ofbBoostHint(info.mAppPid, info.mRenderThreadTid, hwuitask0, hwuitask1, info.mInputMethodRtg ? 400 : 201, 0);
            }
            if (DEBUG) {
                Log.d(TAG, packageName + " boost hint: " + info.mAppPid);
            }
        }
        if (!this.mIsMultiFbEnable) {
            List<Utils.ThreadOp> ops = getFbThreadOps(stat, "to_top");
            if (DEBUG) {
                Log.d(TAG, packageName + " moveToTop:" + ops);
                Utils.printThreadOps(TAG, ops);
            }
            if (ops != null) {
                for (Utils.ThreadOp op : ops) {
                    String opTag = op.mOp;
                    if (opTag.startsWith(APP_PARA_OP_TAG)) {
                        FBPara topAppPara2 = fetchAppPara(opTag.substring(APP_PARA_OP_TAG.length()));
                        topAppPara = topAppPara2;
                        break;
                    }
                }
            }
            topAppPara = null;
            handleParaSwitch(-1, packageName, topAppPara, null, 0);
        }
        for (int i = 0; i < stat.mPidTidsMap.size(); i++) {
            Integer pid = stat.mPidTidsMap.keyAt(i);
            ArraySet<Integer> tids = stat.mPidTidsMap.valueAt(i);
            Iterator<Integer> it = tids.iterator();
            while (it.hasNext()) {
                int tid = it.next().intValue();
                if (DEBUG) {
                    Log.d(TAG, packageName + " boost task: " + pid + " " + tid);
                }
                addTaskToFbg(packageName, info.mUid, pid.intValue(), tid);
            }
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void moveToBack(String packageName, int uid, int appPid) {
        if (this.mFbFeatureDisabled) {
            return;
        }
        Trace.traceBegin(64L, "moveToBack");
        if (this.mIsMultiFbEnable) {
            this.mFBProcessManager.moveToBack(packageName, appPid);
        }
        if (DEBUG) {
            Log.d(TAG, packageName + " moveToBack " + appPid);
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void moveToFore(String packageName, int appPid, int uid, int renderThreadTid) {
        if (this.mFbFeatureDisabled) {
            return;
        }
        Trace.traceBegin(64L, "moveToFore");
        App app = App.obtain(packageName, uid);
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat == null) {
            return;
        }
        List<Utils.ThreadOp> toForeOps = getFbThreadOps(stat, "to_fore");
        if (DEBUG) {
            Log.d(TAG, packageName + " toForeOps: " + toForeOps);
            Utils.printThreadOps(TAG, toForeOps);
        }
        if (toForeOps != null) {
            Iterator<Utils.ThreadOp> it = toForeOps.iterator();
            while (true) {
                char c = 1;
                if (it.hasNext()) {
                    Utils.ThreadOp op = it.next();
                    if (op.mMode != null) {
                        String str = op.mMode;
                        switch (str.hashCode()) {
                            case -1320294816:
                                if (str.equals("oneshot")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case -934531685:
                                if (str.equals("repeat")) {
                                    break;
                                }
                                break;
                        }
                        c = 65535;
                        switch (c) {
                            case 0:
                                if (stat.mHasChecked) {
                                    break;
                                }
                                break;
                            case 1:
                                break;
                            default:
                                continue;
                        }
                        Message msg = Message.obtain();
                        msg.what = 9;
                        msg.obj = new Pair(app, op);
                        this.mHandler.sendMessageDelayed(msg, op.mDelay);
                        if (DEBUG) {
                            Log.d(TAG, "handle " + op);
                        }
                    }
                } else {
                    stat.mHasChecked = true;
                }
            }
        }
        if (this.mIsMultiFbEnable) {
            if (DEBUG) {
                Log.d(TAG, "moveToFore,packageName=" + packageName + " ,appPid: " + appPid);
            }
            this.mFBProcessManager.moveToFore(packageName, appPid, uid, renderThreadTid, shouldFilterApp(app));
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleFbProcAnimation(String packageName, int appPid, int uid, int renderThreadTid, boolean isRemoteAnimation) {
        Trace.traceBegin(64L, "handleFbProcAnimation");
        App app = App.obtain(packageName, uid);
        if (this.mIsMultiFbEnable && !shouldFilterApp(app)) {
            this.mFBProcessManager.handleFbProcAnimation(packageName, appPid, uid, renderThreadTid, isRemoteAnimation);
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void handleActivityEvent(int status, String packageName, int uid, String activityName) {
        String event;
        if (this.mFbFeatureDisabled) {
            return;
        }
        App app = App.obtain(packageName, uid);
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat == null || stat.mOps == this.EMPTY_FB_THREAD_OP || stat.mOps == this.DISABLED_FB_OP) {
            return;
        }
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
        Trace.traceBegin(64L, "handleActivityEvent");
        if (stat.mUseThreadSnooper) {
            stat.onActivityChanged(packageName, activityName, status);
        }
        List<Utils.ThreadOp> ops = getFbThreadOps(stat, event);
        if (DEBUG) {
            Log.d(TAG, packageName + ", activity event: " + ops);
            Utils.printThreadOps(TAG, ops);
        }
        if (ops == null) {
            if (4 == status) {
                handleParaSwitch(uid, packageName, null, null, 1);
            }
            Trace.traceEnd(64L);
            return;
        }
        String activityTag = event;
        FBPara activityPara = null;
        for (Utils.ThreadOp op : ops) {
            if (op.mEvent != null && op.mEvent.startsWith(activityTag)) {
                if (op.mEvent.regionMatches(activityTag.length(), activityName, 0, op.mEvent.length() - activityTag.length())) {
                    String opTag = op.mOp;
                    if (opTag.startsWith(APP_PARA_OP_TAG)) {
                        activityPara = fetchAppPara(opTag.substring(APP_PARA_OP_TAG.length()));
                    } else if (opTag.startsWith(TASK_PARA_OP_TAG)) {
                        Message msg = Message.obtain();
                        msg.what = 9;
                        msg.obj = new Pair(app, op);
                        this.mHandler.sendMessageDelayed(msg, op.mDelay);
                    }
                }
            }
        }
        if (4 == status) {
            handleParaSwitch(uid, packageName, null, activityPara, 1);
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleFbThreadOp(App app, Utils.ThreadOp op) {
        IntArray pidCloned;
        FbThreadStat stat = getFbThreadStatLocked(app);
        if (stat == null || stat.mOps == this.EMPTY_FB_THREAD_OP || stat.mOps == this.DISABLED_FB_OP) {
            return;
        }
        Trace.traceBegin(64L, "handleFbThreadOp");
        IntArray iolatedPidCloned = new IntArray();
        synchronized (this) {
            pidCloned = stat.mPid.clone();
            for (IntArray isolatePid : stat.mIsolatedProc.values()) {
                iolatedPidCloned.addAll(isolatePid);
            }
        }
        for (int i = 0; i < pidCloned.size(); i++) {
            handleFbThreadOp(app, pidCloned.get(i), op);
        }
        for (int i2 = 0; i2 < iolatedPidCloned.size(); i2++) {
            handleFbThreadOp(app, iolatedPidCloned.get(i2), op);
        }
        Trace.traceEnd(64L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleFbThreadOp(App app, int pid, Utils.ThreadOp op) {
        FbThreadStat stat = getFbThreadStatLocked(app);
        if (stat == null || stat.mOps == this.EMPTY_FB_THREAD_OP || stat.mOps == this.DISABLED_FB_OP) {
            return;
        }
        IntArray tids = Utils.findMatchedTids(pid, op.mPattern);
        if (DEBUG) {
            Log.d(TAG, "handleFbThreadOp: " + op + ", find: " + Arrays.toString(tids.toArray()));
        }
        if (tids.size() <= 0) {
            return;
        }
        String[] section = op.mOp.split("\\s", 2);
        if (section.length >= 2) {
            String taskOp = section[1];
            Trace.traceBegin(64L, "handleFbThreadOp2");
            if (taskOp.equals(TASK_PARA_OP_DEF)) {
                for (int i = 0; i < tids.size(); i++) {
                    int tid = tids.get(i);
                    synchronized (this) {
                        addTid2Pid(stat, pid, tid);
                    }
                    addTaskToFbg(app.mPackageName, stat.mUid, pid, tid);
                }
            } else if (taskOp.equals("remove")) {
                for (int i2 = 0; i2 < tids.size(); i2++) {
                    int tid2 = tids.get(i2);
                    synchronized (this) {
                        removeTid4Pid(stat, pid, tid2);
                    }
                    removeTaskFromFbg(app.mPackageName, stat.mUid, pid, tid2);
                }
            }
            Trace.traceEnd(64L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void handleProcessStart(String packageName, int uid, int pid, boolean isolated, String processName) {
        List<Utils.ThreadOp> ops;
        FbThreadStat stat;
        FbThreadStat stat2;
        ArrayList<Utils.ThreadOp> opsCopy;
        Iterator<Utils.ThreadOp> it;
        FbThreadStat stat3;
        String config;
        if (this.mFbFeatureDisabled) {
            return;
        }
        Trace.traceBegin(64L, "handleProcessStart");
        App app = App.obtain(packageName, uid);
        if (DEBUG) {
            Log.d(TAG, "handleProcessStart" + app + " " + pid + " " + isolated + " " + processName);
        }
        if (!appExists(app)) {
            FbThreadStat stat4 = null;
            String config2 = this.mUifManager.getFilterConfig("ofb", packageName);
            if (DEBUG) {
                Log.d(TAG, packageName + " config: " + config2);
            }
            if (config2 == null) {
                stat = new FbThreadStat(this.EMPTY_FB_THREAD_OP);
            } else {
                List<Utils.ThreadOp> ops2 = Utils.parseThreadOp(config2);
                if (ops2 != null && ops2.size() > 0) {
                    ops2 = Utils.filterOutSoc(Utils.filterOutPrj(ops2));
                }
                if (ops2 != null && !ops2.isEmpty()) {
                    boolean disabled = false;
                    if (ops2.size() <= 1) {
                        stat2 = null;
                    } else {
                        Iterator<Utils.ThreadOp> it2 = new ArrayList<>(ops2).iterator();
                        while (it2.hasNext()) {
                            Utils.ThreadOp opCopy = it2.next();
                            if (opCopy.mPrjNum.isEmpty()) {
                                stat3 = stat4;
                                config = config2;
                            } else {
                                String event = opCopy.mEvent;
                                String pattern = opCopy.mPattern;
                                stat3 = stat4;
                                String mode = opCopy.mMode;
                                config = config2;
                                String config3 = opCopy.mState;
                                Iterator<Utils.ThreadOp> iterator = ops2.iterator();
                                while (iterator.hasNext()) {
                                    Utils.ThreadOp op = iterator.next();
                                    Utils.ThreadOp opCopy2 = opCopy;
                                    if (op.mPrjNum.isEmpty() && op.mEvent.equals(event) && op.mPattern.equals(pattern) && op.mMode.equals(mode) && op.mState.equals(config3)) {
                                        iterator.remove();
                                    }
                                    opCopy = opCopy2;
                                }
                            }
                            stat4 = stat3;
                            config2 = config;
                        }
                        stat2 = stat4;
                        if (ops2.size() > 1) {
                            ArrayList<Utils.ThreadOp> opsCopy2 = new ArrayList<>(ops2);
                            Iterator<Utils.ThreadOp> it3 = opsCopy2.iterator();
                            while (it3.hasNext()) {
                                Utils.ThreadOp opCopy3 = it3.next();
                                if (opCopy3.mSocName.isEmpty()) {
                                    opsCopy = opsCopy2;
                                    it = it3;
                                } else {
                                    String event2 = opCopy3.mEvent;
                                    String pattern2 = opCopy3.mPattern;
                                    String mode2 = opCopy3.mMode;
                                    String state = opCopy3.mState;
                                    Iterator<Utils.ThreadOp> iterator2 = ops2.iterator();
                                    while (iterator2.hasNext()) {
                                        Utils.ThreadOp op2 = iterator2.next();
                                        ArrayList<Utils.ThreadOp> opsCopy3 = opsCopy2;
                                        Iterator<Utils.ThreadOp> it4 = it3;
                                        if (op2.mSocName.isEmpty() && op2.mEvent.equals(event2) && op2.mPattern.equals(pattern2) && op2.mMode.equals(mode2) && op2.mState.equals(state)) {
                                            iterator2.remove();
                                        }
                                        opsCopy2 = opsCopy3;
                                        it3 = it4;
                                    }
                                    opsCopy = opsCopy2;
                                    it = it3;
                                }
                                opsCopy2 = opsCopy;
                                it3 = it;
                            }
                        }
                    }
                    Iterator<Utils.ThreadOp> it5 = ops2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            stat = stat2;
                            break;
                        } else if (DISABLED_OP.equals(it5.next().mOp)) {
                            stat = new FbThreadStat(this.DISABLED_FB_OP);
                            disabled = true;
                            break;
                        }
                    }
                    if (!disabled) {
                        stat = new FbThreadStat(ops2);
                    }
                }
                stat = new FbThreadStat(this.EMPTY_FB_THREAD_OP);
            }
            this.mAppThreadStat.put(app, stat);
        }
        FbThreadStat stat5 = this.mAppThreadStat.get(app);
        if (stat5 != null && !isolated) {
            stat5.mUid = uid;
        }
        if (stat5 != null && stat5.mOps != this.EMPTY_FB_THREAD_OP && stat5.mOps != this.DISABLED_FB_OP) {
            boolean newUid = false;
            if (!isolated) {
                if (stat5.mPid.size() <= 0) {
                    newUid = true;
                }
                stat5.mPid.add(pid);
            } else {
                IntArray isolatedPid = stat5.mIsolatedProc.get(Integer.valueOf(uid));
                if (isolatedPid == null) {
                    isolatedPid = new IntArray();
                    stat5.mIsolatedProc.put(Integer.valueOf(uid), isolatedPid);
                    newUid = true;
                }
                isolatedPid.add(pid);
            }
            stat5.mHasChecked = false;
            if (newUid && stat5.mUseThreadSnooper && (ops = getBpfFbThreadOps(stat5, "start_p", "resume ", "pause ")) != null) {
                for (Utils.ThreadOp op3 : ops) {
                    Pair<String, Utils.ThreadOp> pair = new Pair<>(packageName, op3);
                    mThreadSnooper.registerListener(this.mListener, uid, op3.mPattern, pair);
                }
            }
            List<Utils.ThreadOp> ops3 = getFbThreadOps(stat5, "start_p");
            if (DEBUG) {
                Log.d(TAG, packageName + " start process: " + ops3);
                Utils.printThreadOps(TAG, ops3);
            }
            if (ops3 == null) {
                Trace.traceEnd(64L);
                return;
            }
            for (Utils.ThreadOp op4 : ops3) {
                Message msg = Message.obtain();
                msg.what = 8;
                msg.arg1 = pid;
                msg.obj = new Pair(app, op4);
                this.mHandler.sendMessageDelayed(msg, op4.mDelay);
                if (DEBUG) {
                    Log.d(TAG, "handleProcessStart " + op4);
                }
            }
            Trace.traceEnd(64L);
            return;
        }
        Trace.traceEnd(64L);
    }

    synchronized void setUpDefaultPara(Utils.ThreadOp op) {
        if (DEBUG) {
            Log.d(TAG, "handleDefaultPara " + op);
        }
        String opTag = op.mOp;
        if (opTag.startsWith(APP_PARA_OP_TAG)) {
            this.mDefaultPara = fetchAppPara(opTag.substring(APP_PARA_OP_TAG.length()));
        }
        restoreDefaultPara();
    }

    synchronized void handleParaSwitch(int uid, String packageName, FBPara topPara, FBPara activityPara, int paraSwitch) {
        App app = App.obtain(packageName, uid);
        Trace.traceBegin(64L, "handleParaSwitch");
        if (DEBUG) {
            Log.d(TAG, "handleParaSwitch uid: " + uid + " " + packageName + " " + topPara + " " + activityPara + " " + paraSwitch);
        }
        boolean isActivity = true;
        if (paraSwitch == 0) {
            this.mTopAppPara = topPara;
            if ("com.android.systemui".equals(packageName)) {
                isActivity = false;
            } else if (this.mActivityPara != null && packageName != null && !packageName.equals(this.mActivityPkgName)) {
                this.mActivityPkgName = null;
                this.mActivityPara = null;
            }
        } else if (paraSwitch == 1) {
            boolean isSamePkg = Objects.equals(this.mActivityPkgName, packageName);
            this.mActivityPara = activityPara;
            this.mActivityPkgName = packageName;
            if (!isSamePkg && this.mActivityPara == null) {
                Trace.traceEnd(64L);
                return;
            }
        } else {
            Trace.traceEnd(64L);
            return;
        }
        if (this.mIsMultiFbEnable) {
            if (packageName != null && !shouldFilterApp(app)) {
                if (isActivity && this.mActivityPara != null) {
                    this.mFBProcessManager.setMfbAppParaForActivity(uid, packageName, this.mActivityPara);
                } else {
                    this.mFBProcessManager.restoreMfbAppParaToDefault(uid, packageName);
                }
            }
        } else if (isActivity && this.mActivityPara != null) {
            setUpPara(this.mActivityPara);
        } else if (this.mTopAppPara != null) {
            setUpPara(this.mTopAppPara);
        } else {
            restoreDefaultPara();
        }
        Trace.traceEnd(64L);
    }

    private FBPara fetchAppPara(String paraCfg) {
        Trace.traceBegin(64L, "fetchAppPara");
        String config = this.mUifManager.getFilterConfig("ofb_app_para", paraCfg);
        if (DEBUG) {
            Log.d(TAG, "handlePara " + paraCfg + " " + config);
        }
        FBPara para = null;
        if (config != null) {
            para = parseAppPara(config);
        }
        Trace.traceEnd(64L);
        return para;
    }

    private static Pair<FBPara, String> parseAppParaRaw(String config, FBPara defPara) throws IOException {
        char c;
        FBPara para = new FBPara(defPara);
        String info = null;
        JsonReader reader = new JsonReader(new StringReader(config));
        reader.beginObject();
        while (reader.peek() == JsonToken.NAME) {
            String jsonName = reader.nextName();
            switch (jsonName.hashCode()) {
                case -1569694451:
                    if (jsonName.equals("ed_boost_max_d")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1569475343:
                    if (jsonName.equals("ed_boost_mid_d")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1225337771:
                    if (jsonName.equals("ed_boost_mid_util")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1035421231:
                    if (jsonName.equals("util_min_ov")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1035421090:
                    if (jsonName.equals("util_min_th")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1035421083:
                    if (jsonName.equals("util_min_to")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1020245412:
                    if (jsonName.equals("ed_boost_to_d")) {
                        c = 11;
                        break;
                    }
                    break;
                case -521578400:
                    if (jsonName.equals("sf_migr_gpu")) {
                        c = 15;
                        break;
                    }
                    break;
                case -496932143:
                    if (jsonName.equals("sf_freq_gpu")) {
                        c = 14;
                        break;
                    }
                    break;
                case -114988503:
                    if (jsonName.equals("util_fr")) {
                        c = 3;
                        break;
                    }
                    break;
                case 837150393:
                    if (jsonName.equals("ed_boost_max_util")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1304176213:
                    if (jsonName.equals("vutil_margin")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1731557780:
                    if (jsonName.equals("boost_freq")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1731757731:
                    if (jsonName.equals("boost_migr")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1994767588:
                    if (jsonName.equals("sf_freq")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1994967539:
                    if (jsonName.equals("sf_migr")) {
                        c = '\r';
                        break;
                    }
                    break;
            }
            c = 65535;
            switch (c) {
                case 0:
                    para.boostFreq = reader.nextInt();
                    break;
                case 1:
                    para.boostMigr = reader.nextInt();
                    break;
                case 2:
                    para.vutilMargin = reader.nextInt();
                    break;
                case 3:
                    para.utilFrameRate = reader.nextInt();
                    break;
                case 4:
                    para.utilMinThreshold = reader.nextInt();
                    break;
                case 5:
                    para.utilMinObtainView = reader.nextInt();
                    break;
                case 6:
                    para.utilMinTimeout = reader.nextInt();
                    break;
                case 7:
                    para.edBoostMidDuration = reader.nextInt();
                    break;
                case '\b':
                    para.edBoostMidUtil = reader.nextInt();
                    break;
                case '\t':
                    para.edBoostMaxDuration = reader.nextInt();
                    break;
                case '\n':
                    para.edBoostMaxUtil = reader.nextInt();
                    break;
                case 11:
                    para.edBoostTimeOutDuration = reader.nextInt();
                    break;
                case '\f':
                    para.boostSfFreqNongpu = reader.nextInt();
                    break;
                case '\r':
                    para.boostSfMigrNongpu = reader.nextInt();
                    break;
                case 14:
                    para.boostSfFreqGpu = reader.nextInt();
                    break;
                case 15:
                    para.boostSfMigrGpu = reader.nextInt();
                    break;
                default:
                    reader.skipValue();
                    info = "unknown para: " + jsonName;
                    break;
            }
        }
        reader.endObject();
        return new Pair<>(para, info);
    }

    private FBPara parseAppPara(String config) {
        try {
            Pair<FBPara, String> p = parseAppParaRaw(config, this.mDefaultPara);
            return (FBPara) p.first;
        } catch (Exception e) {
            Log.e(TAG, "para json config error:" + config);
            return null;
        }
    }

    private TaskPara fetchTaskPara(String paraCfg) {
        String config = this.mUifManager.getFilterConfig("ofb_task_para", paraCfg);
        if (DEBUG) {
            Log.d(TAG, "handlePara " + paraCfg + " " + config);
        }
        if (config == null) {
            return null;
        }
        TaskPara para = parseTaskPara(config);
        return para;
    }

    private TaskPara parseTaskPara(String config) {
        char c;
        TaskPara para = new TaskPara();
        try {
            JsonReader reader = new JsonReader(new StringReader(config));
            try {
                reader.beginObject();
                while (reader.peek() == JsonToken.NAME) {
                    String jsonName = reader.nextName();
                    switch (jsonName.hashCode()) {
                        case 95472323:
                            if (jsonName.equals("depth")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 113126854:
                            if (jsonName.equals("width")) {
                                c = 1;
                                break;
                            }
                            break;
                    }
                    c = 65535;
                    switch (c) {
                        case 0:
                            para.depth = reader.nextInt();
                            break;
                        case 1:
                            para.width = reader.nextInt();
                            break;
                        default:
                            reader.skipValue();
                            Log.w(TAG, "unknown para: " + jsonName);
                            break;
                    }
                }
                reader.endObject();
                reader.close();
                return para;
            } finally {
            }
        } catch (Exception e) {
            Log.e(TAG, "para json config error:" + config);
            return null;
        }
    }

    private void setUpPara(FBPara para) {
        if (para == null) {
            return;
        }
        if (para != this.mDefaultPara) {
            this.mIsDefaultPara = false;
        }
        if (para.equals(this.mLastPara)) {
            return;
        }
        Trace.traceBegin(64L, "setUpPara");
        this.mLastPara = para;
        OplusUIFirstManager.nativeOfbCfgAppFrameParam(0, para.boostFreq, para.boostMigr, para.vutilMargin, para.utilFrameRate, para.utilMinThreshold, para.utilMinObtainView, para.utilMinTimeout, para.edBoostMidDuration, para.edBoostMidUtil, para.edBoostMaxDuration, para.edBoostMaxUtil, para.edBoostTimeOutDuration, para.boostSfFreqNongpu, para.boostSfMigrNongpu, para.boostSfFreqGpu, para.boostSfMigrGpu);
        Trace.traceEnd(64L);
    }

    private void restoreDefaultPara() {
        if (!this.mIsDefaultPara) {
            setUpPara(this.mDefaultPara);
            this.mIsDefaultPara = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0439, code lost:
    
        if (r3.equals("oneshot") != false) goto L195;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:119:0x0384. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:141:0x0447. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String verifyConfig(java.util.ArrayList<java.lang.String> r26, java.util.ArrayList<java.lang.String> r27, java.util.ArrayList<java.lang.String> r28, java.util.ArrayList<java.lang.String> r29, java.util.ArrayList<java.lang.String> r30, java.util.ArrayList<java.lang.String> r31) {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.FBThreadManager.verifyConfig(java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList, java.util.ArrayList):java.lang.String");
    }

    static String verifyAppParaConfig(ArrayList<String> tags, ArrayList<String> values) {
        if (tags.size() != values.size()) {
            return "config tags and values size don't match";
        }
        Pattern paraNamePn = Pattern.compile("^[A-Za-z0-9_]+$");
        Iterator<String> it = tags.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (!paraNamePn.matcher(s).find()) {
                return s + " is invalid para name";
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
            if (!s2.startsWith("{")) {
                return s2 + "\ndoesn't start with \"{\"";
            }
            if (!s2.endsWith("}")) {
                return s2 + "\ndoesn't end with \"}\"";
            }
        }
        Iterator<String> it3 = values.iterator();
        while (it3.hasNext()) {
            String s3 = it3.next();
            try {
                Pair<FBPara, String> p = parseAppParaRaw(s3, null);
                if (p.second != null) {
                    return s3 + "\n" + ((String) p.second);
                }
            } catch (IOException ioe) {
                return s3 + "\n" + ioe.getMessage();
            }
        }
        return null;
    }

    public void sendResetPreviousFbMessage() {
        this.mHandler.removeMessages(10);
        this.mHandler.sendEmptyMessageDelayed(10, 200L);
    }

    public void handleResetPreviousFbFrame() {
        this.mFBProcessManager.stopPreviousFbFrame(true);
    }

    public void removeHandlerMessage(int what) {
        this.mHandler.removeMessages(what);
    }

    public void notifyFpsChanged(int rate) {
        Message msg = this.mHandler.obtainMessage(11, rate, 0);
        this.mHandler.removeMessages(11);
        this.mHandler.sendMessage(msg);
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public void handleFpsChanged(int rate) {
        this.mFBProcessManager.onFpsChanged(rate);
    }

    public void notifyScreenStateChanged(boolean screenOn) {
        Trace.traceBegin(64L, "notifyScreenStateChanged");
        if (this.mIsMultiFbEnable) {
            this.mFBProcessManager.onScreenStateChanged(screenOn);
        }
        Trace.traceEnd(64L);
    }

    public void processMultiWindow(List<Bundle> windowInfos) {
        Trace.traceBegin(64L, "onWindowStatusChanged");
        if (this.mIsMultiFbEnable) {
            for (Bundle bundle : windowInfos) {
                String pkgName = bundle.getString("pkgName");
                int uid = bundle.getInt("uid");
                if (shouldFilterApp(App.obtain(pkgName, uid))) {
                    bundle.putBoolean(FBProcessManager.KEY_SHOULD_FILTER, true);
                }
            }
            this.mFBProcessManager.onWindowStatusChanged(windowInfos);
        }
        Trace.traceEnd(64L);
    }

    public void requestFbForScene(int uid, String packageName, int pid, int renderTid, int[] tids, int priority, boolean enable) {
        FbThreadStat stat;
        int uid2 = uid;
        Trace.traceBegin(64L, "requestFbForScene");
        App app = App.obtain(packageName, uid2);
        if (this.mIsMultiFbEnable && !shouldFilterApp(app)) {
            if (uid2 == 0) {
                synchronized (this) {
                    stat = this.mAppThreadStat.get(app);
                }
                if (stat != null && stat.mUid != 0) {
                    uid2 = stat.mUid;
                }
            }
            this.mFBProcessManager.requestFbForScene(uid2, packageName, pid, renderTid, tids, priority, enable);
        }
        Trace.traceEnd(64L);
    }

    private boolean shouldFilterApp(App app) {
        FbThreadStat stat;
        if (TextUtils.isEmpty(app.mPackageName)) {
            return false;
        }
        synchronized (this) {
            stat = this.mAppThreadStat.get(app);
        }
        return stat == null || stat.mOps == this.DISABLED_FB_OP;
    }

    public void dump(PrintWriter pw, String[] args) {
        FBProcessManager.FbgType fbgType;
        if (args.length > 2) {
            if (!"fb".equals(args[1])) {
                pw.println("invalid args");
                return;
            }
            try {
                if ("proc_infos".equals(args[2])) {
                    this.mFBProcessManager.dumpFbProcInfos(pw, args);
                }
                if ("mfb_enable".equals(args[2])) {
                    boolean mfbEnable = Boolean.parseBoolean(args[3]);
                    this.mUifManager.setMultiFrameBoostEnable(mfbEnable);
                    this.mIsMultiFbEnable = mfbEnable;
                    this.mFBProcessManager.clearAllFbProcs();
                }
                if ("create_proc_and_set".equals(args[2])) {
                    if (args.length < 10) {
                        pw.println("invalid args");
                        return;
                    }
                    int pid = Integer.parseInt(args[3]);
                    int renderTid = Integer.parseInt(args[4]);
                    int state = Integer.parseInt(args[5]);
                    int procType = Integer.parseInt(args[6]);
                    int uid = Integer.parseInt(args[7]);
                    String pkgName = args[8];
                    int fbgTypeFlag = Integer.parseInt(args[9]);
                    if (fbgTypeFlag == FBProcessManager.FbgType.FBG_TYPE_VIP.getValue()) {
                        fbgType = FBProcessManager.FbgType.FBG_TYPE_VIP;
                    } else {
                        FBProcessManager.FbgType fbgType2 = FBProcessManager.FbgType.FBG_TYPE_TOP_TASK_KEY;
                        if (fbgTypeFlag == fbgType2.getValue()) {
                            fbgType = FBProcessManager.FbgType.FBG_TYPE_TOP_TASK_KEY;
                        } else {
                            pw.println("fbgType is wrong!");
                            return;
                        }
                    }
                    FBProcessInfo processInfo = this.mFBProcessManager.addFbProc(pid, renderTid, state, procType, uid, pkgName);
                    if (processInfo == null) {
                        pw.println("add fb proc failed!");
                        return;
                    } else {
                        processInfo.setFbgType(fbgType);
                        this.mFBProcessManager.enableFbProc(processInfo);
                    }
                }
                if ("clear_all_procs".equals(args[2])) {
                    this.mFBProcessManager.clearAllFbProcs();
                }
            } catch (Exception e) {
            }
        }
    }

    synchronized void handleThreadMatched(String packageName, Utils.ThreadOp op, int uid, int pid, int tid, int matchState) {
        App app = App.obtain(packageName, uid);
        if (DEBUG) {
            Log.d(TAG, "handleThreadMatched " + app + ", op:" + op + ", uid: " + uid + ", pid: " + pid + ", tid:" + tid + ", matchState:" + matchState);
        }
        FbThreadStat stat = this.mAppThreadStat.get(app);
        if (stat != null && stat.mOps != this.EMPTY_FB_THREAD_OP && stat.mOps != this.DISABLED_FB_OP) {
            if (!op.mEvent.startsWith("pause ") && !op.mEvent.startsWith("resume ")) {
                switch (matchState) {
                    case 1:
                        addTid2Pid(stat, pid, tid);
                        addTaskToFbg(packageName, uid, pid, tid);
                        break;
                    case 2:
                        removeTid4Pid(stat, pid, tid);
                        removeTaskFromFbg(packageName, uid, pid, tid);
                        break;
                }
            }
            stat.onActivityMatchedTaskChanged(packageName, op.mEvent, uid, pid, tid, matchState);
        }
    }

    void addTaskToFbg(String packageName, int uid, int pid, int tid) {
        if (this.mIsMultiFbEnable) {
            this.mFBProcessManager.addTidForProc(uid, packageName, pid, tid);
        } else if (this.mCurFbPkgName.equals(packageName)) {
            OplusUIFirstManager.nativeOfbCfgFrameTask(pid, tid, 1, 0, 0);
        }
    }

    void removeTaskFromFbg(String packageName, int uid, int pid, int tid) {
        if (this.mIsMultiFbEnable) {
            this.mFBProcessManager.removeTidForProc(uid, packageName, pid, tid);
        } else if (this.mCurFbPkgName.equals(packageName)) {
            OplusUIFirstManager.nativeOfbCfgFrameTask(pid, tid, 0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FBPara {
        int boostFreq;
        int boostMigr;
        int boostSfFreqGpu;
        int boostSfFreqNongpu;
        int boostSfMigrGpu;
        int boostSfMigrNongpu;
        int edBoostMaxDuration;
        int edBoostMaxUtil;
        int edBoostMidDuration;
        int edBoostMidUtil;
        int edBoostTimeOutDuration;
        int utilFrameRate;
        int utilMinObtainView;
        int utilMinThreshold;
        int utilMinTimeout;
        int vutilMargin;

        FBPara() {
            this.boostFreq = 0;
            this.boostMigr = 0;
            this.vutilMargin = 0;
            this.utilFrameRate = 90;
            this.utilMinThreshold = 205;
            this.utilMinObtainView = 600;
            this.utilMinTimeout = 500;
            this.edBoostMidDuration = 60;
            this.edBoostMidUtil = 600;
            this.edBoostMaxDuration = 80;
            this.edBoostMaxUtil = 900;
            this.edBoostTimeOutDuration = 200;
            this.boostSfFreqNongpu = 0;
            this.boostSfMigrNongpu = 0;
            if (Utils.getVendorPlatform() == Platform.MTK) {
                this.boostSfFreqGpu = 60;
                this.boostSfMigrGpu = 60;
            } else {
                this.boostSfFreqGpu = 30;
                this.boostSfMigrGpu = 30;
            }
        }

        FBPara(FBPara para) {
            this();
            if (para != null) {
                this.boostFreq = para.boostFreq;
                this.boostMigr = para.boostMigr;
                this.vutilMargin = para.vutilMargin;
                this.utilFrameRate = para.utilFrameRate;
                this.utilMinThreshold = para.utilMinThreshold;
                this.utilMinObtainView = para.utilMinObtainView;
                this.utilMinTimeout = para.utilMinTimeout;
                this.edBoostMidDuration = para.edBoostMidDuration;
                this.edBoostMidUtil = para.edBoostMidUtil;
                this.edBoostMaxDuration = para.edBoostMaxDuration;
                this.edBoostMaxUtil = para.edBoostMaxUtil;
                this.edBoostTimeOutDuration = para.edBoostTimeOutDuration;
                this.boostSfFreqNongpu = para.boostSfFreqNongpu;
                this.boostSfMigrNongpu = para.boostSfMigrNongpu;
                this.boostSfFreqGpu = para.boostSfFreqGpu;
                this.boostSfMigrGpu = para.boostSfMigrGpu;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FBPara)) {
                return false;
            }
            FBPara para = (FBPara) obj;
            return para.boostFreq == this.boostFreq && para.boostMigr == this.boostMigr && para.vutilMargin == this.vutilMargin && para.utilFrameRate == this.utilFrameRate && para.utilMinThreshold == this.utilMinThreshold && para.utilMinObtainView == this.utilMinObtainView && para.utilMinTimeout == this.utilMinTimeout && para.edBoostMidDuration == this.edBoostMidDuration && para.edBoostMidUtil == this.edBoostMidUtil && para.edBoostMaxDuration == this.edBoostMaxDuration && para.edBoostMaxUtil == this.edBoostMaxUtil && para.edBoostTimeOutDuration == this.edBoostTimeOutDuration && para.boostSfFreqNongpu == this.boostSfFreqNongpu && para.boostSfMigrNongpu == this.boostSfMigrNongpu && para.boostSfFreqGpu == this.boostSfFreqGpu && para.boostSfMigrGpu == this.boostSfMigrGpu;
        }

        public int hashCode() {
            return this.boostFreq | (this.boostMigr << 8) | (this.vutilMargin << 16) | (((((((((((((this.utilFrameRate ^ this.utilMinThreshold) ^ this.utilMinObtainView) ^ this.utilMinTimeout) ^ this.edBoostMidDuration) ^ this.edBoostMidUtil) ^ this.edBoostMaxDuration) ^ this.edBoostMaxUtil) ^ this.edBoostTimeOutDuration) ^ this.boostSfFreqNongpu) ^ this.boostSfMigrNongpu) ^ this.boostSfFreqGpu) ^ this.boostSfMigrGpu) << 24);
        }

        public String toString() {
            return "FBPara: boostFreq:" + this.boostFreq + ", boostMigr:" + this.boostMigr + ", vutilMargin:" + this.vutilMargin + ", utilFrameRate:" + this.utilFrameRate + ", utilMinThreshold:" + this.utilMinThreshold + ", utilMinObtainView:" + this.utilMinObtainView + ", utilMinTimeout:" + this.utilMinTimeout + ", edBoostMidDuration:" + this.edBoostMidDuration + ", edBoostMidUtil:" + this.edBoostMidUtil + ", edBoostMaxDuration:" + this.edBoostMaxDuration + ", edBoostMaxUtil:" + this.edBoostMaxUtil + ", edBoostTimeOutDuration:" + this.edBoostTimeOutDuration + ", boostSfFreqNongpu:" + this.boostSfFreqNongpu + ", boostSfMigrNongpu:" + this.boostSfMigrNongpu + ", boostSfFreqGpu:" + this.boostSfFreqGpu + ", boostSfMigrGpu:" + this.boostSfMigrGpu;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class TaskPara {
        int depth;
        int width;

        TaskPara() {
        }

        public String toString() {
            return "TaskPara: depth:" + this.depth + ", width:" + this.width;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FbThreadStat {
        String mFbActivity;
        boolean mHasChecked;
        List<Utils.ThreadOp> mOps;
        ArrayMap<String, ArraySet<Task>> mPausedActivityNonFbTasks;
        ArrayMap<String, ArraySet<Task>> mResumedActivityFbTasks;
        int mUid;
        boolean mUseThreadSnooper;
        ArrayMap<Integer, IntArray> mIsolatedProc = new ArrayMap<>();
        IntArray mPid = new IntArray();
        ArrayMap<Integer, ArraySet<Integer>> mPidTidsMap = new ArrayMap<>();

        FbThreadStat(List<Utils.ThreadOp> ops) {
            this.mUseThreadSnooper = false;
            this.mOps = ops;
            for (Utils.ThreadOp op : ops) {
                if (op.mMode.equals("always")) {
                    this.mUseThreadSnooper = true;
                    if (op.mEvent.startsWith("resume ")) {
                        String[] parts = op.mEvent.split("\\s+");
                        String activity = parts[parts.length - 1];
                        if (this.mResumedActivityFbTasks == null) {
                            this.mResumedActivityFbTasks = new ArrayMap<>();
                        }
                        this.mResumedActivityFbTasks.put(activity, new ArraySet<>());
                    } else if (op.mEvent.startsWith("pause ")) {
                        String[] parts2 = op.mEvent.split("\\s+");
                        String activity2 = parts2[parts2.length - 1];
                        if (this.mPausedActivityNonFbTasks == null) {
                            this.mPausedActivityNonFbTasks = new ArrayMap<>();
                        }
                        this.mPausedActivityNonFbTasks.put(activity2, new ArraySet<>());
                    }
                }
            }
        }

        void onActivityMatchedTaskChanged(String packageName, String event, int uid, int pid, int tid, int matchState) {
            ArraySet<Task> tasks;
            ArraySet<Task> tasks2;
            String[] parts = event.split("\\s+");
            String activity = parts[parts.length - 1];
            if (event.startsWith("resume ")) {
                if (this.mResumedActivityFbTasks == null || (tasks2 = this.mResumedActivityFbTasks.get(activity)) == null) {
                    return;
                }
                switch (matchState) {
                    case 1:
                        tasks2.add(new Task(pid, tid));
                        if (this.mFbActivity != null && this.mFbActivity.equals(activity)) {
                            FBThreadManager.mInstance.addTaskToFbg(packageName, uid, pid, tid);
                            return;
                        }
                        return;
                    case 2:
                        tasks2.remove(new Task(pid, tid));
                        if (this.mFbActivity != null && this.mFbActivity.equals(activity)) {
                            FBThreadManager.mInstance.removeTaskFromFbg(packageName, uid, pid, tid);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
            if (!event.startsWith("pause ") || this.mPausedActivityNonFbTasks == null || (tasks = this.mPausedActivityNonFbTasks.get(activity)) == null) {
                return;
            }
            switch (matchState) {
                case 1:
                    tasks.add(new Task(pid, tid));
                    return;
                case 2:
                    tasks.remove(new Task(pid, tid));
                    return;
                default:
                    return;
            }
        }

        void onActivityChanged(String packageName, String activity, int state) {
            ArraySet<Task> tasks;
            ArraySet<Task> tasks2;
            if (state == 4) {
                if (this.mResumedActivityFbTasks == null) {
                    return;
                }
                if ((this.mFbActivity != null && this.mFbActivity.equals(activity)) || (tasks2 = this.mResumedActivityFbTasks.get(activity)) == null) {
                    return;
                }
                this.mFbActivity = activity;
                Iterator<Task> it = tasks2.iterator();
                while (it.hasNext()) {
                    Task p = it.next();
                    int pid = p.mPid;
                    int tid = p.mTid;
                    FBThreadManager.mInstance.addTaskToFbg(packageName, this.mUid, pid, tid);
                }
                return;
            }
            if (state == 6) {
                if (this.mFbActivity != null) {
                    this.mFbActivity = null;
                }
                if (this.mPausedActivityNonFbTasks == null || (tasks = this.mPausedActivityNonFbTasks.get(activity)) == null) {
                    return;
                }
                Iterator<Task> it2 = tasks.iterator();
                while (it2.hasNext()) {
                    Task p2 = it2.next();
                    int pid2 = p2.mPid;
                    int tid2 = p2.mTid;
                    FBThreadManager.mInstance.removeTaskFromFbg(packageName, this.mUid, pid2, tid2);
                }
            }
        }

        void removeActivityFbTasksOfProc(int pid) {
            if (this.mResumedActivityFbTasks != null) {
                removeActivityFbTasksOfProc(pid, this.mResumedActivityFbTasks);
            }
            if (this.mPausedActivityNonFbTasks != null) {
                removeActivityFbTasksOfProc(pid, this.mPausedActivityNonFbTasks);
            }
        }

        private void removeActivityFbTasksOfProc(int pid, ArrayMap<String, ArraySet<Task>> activityTasks) {
            for (int i = 0; i < activityTasks.size(); i++) {
                ArraySet<Task> tasks = activityTasks.valueAt(i);
                Iterator<Task> iterator = tasks.iterator();
                while (iterator.hasNext()) {
                    Task task = iterator.next();
                    int pid_ = task.mPid;
                    if (pid_ == pid) {
                        iterator.remove();
                    }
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
            sb.append("fb activity: ").append(this.mFbActivity).append("\n");
            sb.append("resumed activity fb tasks: ").append(this.mResumedActivityFbTasks).append("\n");
            sb.append("paused activity fb tasks: ").append(this.mPausedActivityNonFbTasks).append("\n");
            sb.append("ops: ").append(this.mOps).append("\n");
            sb.append("use thread snooper: ").append(this.mUseThreadSnooper).append("\n");
            return sb.toString();
        }
    }
}
