package com.oplus.view;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.oplus.android.internal.util.OplusFrameworkStatsLog;
import com.oplus.view.IJankManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JankManager implements IJankManager {
    private static final int DEFAULT_WINDOW_CODE = -999;
    private static final String FEATURE_PROP = "persist.sys.transition.enable";
    public static final int INVALID_SCENE_ID = -1;
    private static final int INVALID_TRANSIT_ID = -1;
    private static final long MAX_SCENE_IGNORE_TIME = 3000000000L;
    private static final int MAX_TRANSITION_THRESHOLD = 100;
    private static final int MIN_LATENCY_REPORT_THRESHOLD = 2;
    private static final int MS_TO_NS = 1000000;
    private static final String PKG_LAUNCHER = "com.android.launcher";
    private static final String REMOTE_DELEGATE_SCENE_DESCRIPTION = "start_to_remote_delegate";
    private static final long SLOW_LAUNCH_THRESHOLD = 800000000;
    public static final int STARTING_SURFACE_CODE = -2;
    public static final int STARTING_WINDOW_CODE = -1;
    private static final boolean USE_WM_SHELL = true;
    private static volatile JankManager sInstance = null;
    private String mLastTopActivityName;
    private String mLastTopPackageName;
    private String mStableLastTopActivity;
    private String mStableLastTopPkg;
    private String mStartingWindowPkg;
    private String mTopActivityName;
    private String mTopPackageName;
    private final IJankManager.SceneInfo mSceneInfo = new IJankManager.SceneInfo();
    private SparseArray<SsSceneInfo> mSsAnimSceneArrays = new SparseArray<>();
    private SparseArray<IJankManager.SceneInfo> mLatencySceneArrays = new SparseArray<>();
    private Object mLatencySceneLock = new Object();
    private AtomicBoolean mTransitionRecordEnable = new AtomicBoolean(SystemProperties.getBoolean(FEATURE_PROP, true));
    private HashMap<String, Integer> mSystemLatencyCostMap = new HashMap<>();
    private HashMap<String, HashMap<String, Integer>> mTransitionStageMap = new HashMap<>();
    private HashMap<Integer, Integer> mWindowReasonMap = new HashMap<>();
    private String mTransitionPkg = null;
    private int mTransitionCount = 0;
    private int mStartingWindowCount = 0;
    private long mStartActivityTime = 0;
    private long mAddWindowTime = 0;
    private long mFinishDrawingTime = 0;
    private long mOnTransitionReadyTime = 0;
    private int mNullRemoteTransitionId = 0;
    private long mNullRemoteTransitionSTime = 0;
    private int mLaunchWindowFailCode = DEFAULT_WINDOW_CODE;
    private int mTransitionType = -1;
    private int mLauncherAnimationScene = -1;
    private int mLauncherAnimationAction = -1;

    private JankManager() {
    }

    public static JankManager getInstance() {
        if (sInstance == null) {
            synchronized (JankManager.class) {
                if (sInstance == null) {
                    sInstance = new JankManager();
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplus.view.IJankManager
    public void updateAppSceneAndAction(String packageName, int scene, int action) {
        if ("com.android.launcher".equals(packageName)) {
            if (scene > 6 || scene < 1) {
                Log.e(IJankManager.NAME, "unkown scene " + scene);
                return;
            }
            if (action < 0 || action > 1) {
                Log.e(IJankManager.NAME, "unkown action " + action);
                return;
            }
            this.mLauncherAnimationScene = scene;
            this.mLauncherAnimationAction = action;
            if (action == 1) {
                gfxSceneBegin(null, scene, "launcher_anim", 0L);
            }
            if (action == 0) {
                gfxSceneEnd(null, scene);
            }
        }
    }

    @Override // com.oplus.view.IJankManager
    public int getAppScene(String packageName) {
        if ("com.android.launcher".equals(packageName)) {
            return this.mLauncherAnimationScene;
        }
        return -1;
    }

    @Override // com.oplus.view.IJankManager
    public int getAppAction(String packageName) {
        if ("com.android.launcher".equals(packageName)) {
            return this.mLauncherAnimationAction;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class SsSceneInfo {
        private long mAnimCostThreshold;
        private String mSceneDescription;
        private long mSsAnimJankCount;
        private long mSsAnimPreCount;

        SsSceneInfo(String sceneDescription, long animCostThreshold) {
            initSsAnimInfo(sceneDescription, animCostThreshold);
        }

        public void initSsAnimInfo(String sceneDescription, long animCostThreshold) {
            this.mSsAnimJankCount = 0L;
            this.mSsAnimPreCount++;
            this.mSceneDescription = sceneDescription;
            this.mAnimCostThreshold = animCostThreshold;
        }

        public void addSsAnimJankCount() {
            this.mSsAnimJankCount++;
        }

        public long getSsAnimJankCount() {
            return this.mSsAnimJankCount;
        }

        public long getSsAnimPreCount() {
            return this.mSsAnimPreCount;
        }

        public String getSceneDescription() {
            return this.mSceneDescription;
        }

        public long getAnimCostThreshold() {
            return this.mAnimCostThreshold;
        }

        public void resetPreCount() {
            this.mSsAnimPreCount = 0L;
        }

        public String toString() {
            return "SsSceneInfo{mSsAnimJankCount=" + this.mSsAnimJankCount + ", mSsAnimPreCount=" + this.mSsAnimPreCount + ", mAnimCostThreshold=" + this.mAnimCostThreshold + ", mSceneDescription='" + this.mSceneDescription + "'}";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static final class LatencySceneInfo {
        private long mLatencyPreCount;

        LatencySceneInfo() {
        }

        public void addLatencyPreCount() {
            this.mLatencyPreCount++;
        }

        public long getLatencyPreCount() {
            return this.mLatencyPreCount;
        }

        public void resetPreCount() {
            this.mLatencyPreCount = 0L;
        }

        public String toString() {
            return "LatencySceneInfo{mLatencyPreCount=" + this.mLatencyPreCount + '}';
        }
    }

    @Override // com.oplus.view.IJankManager
    public void startActivity(String pkgName, String activityName) {
        Trace.traceCounter(8L, "transition_t1:" + pkgName, 1);
        synchronized (this) {
            this.mStartActivityTime = System.currentTimeMillis();
            this.mTransitionPkg = pkgName;
            this.mAddWindowTime = 0L;
            this.mFinishDrawingTime = 0L;
            this.mOnTransitionReadyTime = 0L;
        }
    }

    @Override // com.oplus.view.IJankManager
    public void notifyAddStartingWindow(String packageName, String activityName, int reasonCode) {
        Trace.traceCounter(8L, "transition_t2:" + packageName + " reason:" + reasonCode, 1);
        synchronized (this) {
            if (reasonCode == -1 || reasonCode == -2) {
                this.mStartingWindowPkg = packageName;
            }
            this.mLaunchWindowFailCode = reasonCode;
            if (this.mTransitionPkg != null && this.mTransitionPkg.equals(packageName)) {
                this.mAddWindowTime = System.currentTimeMillis();
            }
            this.mFinishDrawingTime = 0L;
            this.mOnTransitionReadyTime = 0L;
        }
        if (this.mTransitionRecordEnable.get()) {
            recordNoWindowReason(reasonCode);
        }
    }

    private void recordNoWindowReason(int reasonCode) {
        if (this.mWindowReasonMap.containsKey(Integer.valueOf(reasonCode))) {
            this.mWindowReasonMap.put(Integer.valueOf(reasonCode), Integer.valueOf(this.mWindowReasonMap.get(Integer.valueOf(reasonCode)).intValue() + 1));
        } else {
            this.mWindowReasonMap.put(Integer.valueOf(reasonCode), 1);
        }
        this.mStartingWindowCount++;
        if (this.mStartingWindowCount > 100) {
            this.mStartingWindowCount = 0;
            StringBuilder builderOut = new StringBuilder();
            int countMapSize = this.mWindowReasonMap.size();
            int mapSize = 0;
            for (Map.Entry<Integer, Integer> entry : this.mWindowReasonMap.entrySet()) {
                builderOut.append(entry.getKey());
                builderOut.append(":");
                builderOut.append(entry.getValue());
                mapSize++;
                if (mapSize < countMapSize) {
                    builderOut.append(",");
                }
            }
            this.mWindowReasonMap.clear();
            OplusFrameworkStatsLog.write(100103, 2, 0L, builderOut.toString());
        }
    }

    @Override // com.oplus.view.IJankManager
    public void requestStartTransition(int type, int scene, String sceneDes, long latencyThresholdMs, int syncId, boolean hasRemoteTransition) {
        if (type >= 1 && type <= 4) {
            synchronized (this) {
                Trace.traceCounter(8L, "transition_t21:" + this.mTopPackageName, type + 1);
                this.mTransitionType = type;
                if (type == 1 && !hasRemoteTransition) {
                    this.mNullRemoteTransitionId = syncId;
                    this.mNullRemoteTransitionSTime = System.currentTimeMillis();
                }
            }
            if (!hasRemoteTransition) {
                IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
                sceneInfo.initBasicInfo(null, 0, scene, sceneDes);
                sceneInfo.setLatencyThresholdMs(latencyThresholdMs);
                sceneInfo.setTransitionSyncId(syncId);
                latencySceneBeginInner(null, sceneInfo);
            }
        }
    }

    @Override // com.oplus.view.IJankManager
    public void requestEndTransition(int syncId) {
        synchronized (this) {
            Trace.traceCounter(8L, "transition_t4:" + this.mTopPackageName, 1);
            this.mOnTransitionReadyTime = System.currentTimeMillis();
            if (this.mTransitionRecordEnable.get() && this.mNullRemoteTransitionId == syncId) {
                addTransitionStage(this.mNullRemoteTransitionSTime, System.currentTimeMillis(), TransitionStage.NULL_REMOTE_TRANSITION.mInfo);
            }
            this.mNullRemoteTransitionSTime = 0L;
            this.mNullRemoteTransitionId = 0;
        }
        ssLatencySceneEnd(syncId);
    }

    private void ssLatencySceneEnd(int syncId) {
        IJankManager.SceneInfo latencySceneInfo;
        synchronized (this.mLatencySceneLock) {
            int i = 0;
            while (true) {
                try {
                    try {
                        if (i < this.mLatencySceneArrays.size()) {
                            IJankManager.SceneInfo sceneInfo = this.mLatencySceneArrays.get(this.mLatencySceneArrays.keyAt(i));
                            if (sceneInfo.getTransitionSyncId() != syncId) {
                                i++;
                            } else {
                                latencySceneInfo = sceneInfo;
                                break;
                            }
                        } else {
                            latencySceneInfo = null;
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            }
            if (latencySceneInfo == null) {
                return;
            }
            long latencyTime = System.nanoTime() - latencySceneInfo.getSceneBeginTime();
            latencySceneInfo.addPreCount();
            if (latencyTime > latencySceneInfo.getLatencyThresholdNs() || latencySceneInfo.getPreCount() >= 2) {
                synchronized (this) {
                    OplusFrameworkStatsLog.write(100075, System.currentTimeMillis(), latencySceneInfo.getSceneDescription(), latencyTime, latencySceneInfo.getPreCount(), latencySceneInfo.getLatencyThresholdNs(), this.mLastTopPackageName, this.mLastTopActivityName, this.mTopPackageName, this.mTopActivityName, this.mStartingWindowPkg, this.mTransitionType, this.mLaunchWindowFailCode, (String) null);
                }
                latencySceneInfo.resetPreCount();
            }
            Trace.asyncTraceEnd(8L, "latencyScene_" + latencySceneInfo.getSceneDescription(), 1);
        }
    }

    @Override // com.oplus.view.IJankManager
    public void notifyActivityStarted(String packageName, String activityName) {
        Trace.traceCounter(8L, "transition_t22:" + packageName, 1);
        synchronized (this) {
            if (packageName != null) {
                if (packageName.equals(this.mTopPackageName) && activityName != null && activityName.equals(this.mTopActivityName)) {
                    return;
                }
            }
            this.mLastTopPackageName = this.mTopPackageName;
            this.mLastTopActivityName = this.mTopActivityName;
            this.mStableLastTopPkg = this.mTopPackageName;
            this.mStableLastTopActivity = this.mTopActivityName;
            this.mTopPackageName = packageName;
            this.mTopActivityName = activityName;
        }
    }

    @Override // com.oplus.view.IJankManager
    public void finishDrawing(String pkgName, String activityName) {
        Trace.traceCounter(8L, "transition_t3:" + pkgName, 1);
        synchronized (this) {
            if (this.mTransitionPkg != null && this.mTransitionPkg.equals(pkgName)) {
                this.mFinishDrawingTime = System.currentTimeMillis();
            }
        }
    }

    @Override // com.oplus.view.IJankManager
    public void startRemoteAnimation(String pkgName, String activityName) {
        Trace.traceCounter(8L, "transition_t5:" + pkgName, 1);
        if (!this.mTransitionRecordEnable.get()) {
            return;
        }
        long remoteDelegateTime = System.currentTimeMillis();
        synchronized (this) {
            if (this.mTransitionPkg != null && this.mTransitionPkg.equals(pkgName)) {
                long costTime = remoteDelegateTime - this.mStartActivityTime;
                String costInfo = getSsLatencyCostMs(costTime);
                if (this.mSystemLatencyCostMap.containsKey(costInfo)) {
                    this.mSystemLatencyCostMap.put(costInfo, Integer.valueOf(this.mSystemLatencyCostMap.get(costInfo).intValue() + 1));
                } else {
                    this.mSystemLatencyCostMap.put(costInfo, 1);
                }
                reportTransitionLatency(costTime * 1000000, SLOW_LAUNCH_THRESHOLD, remoteDelegateTime);
                this.mTransitionPkg = null;
                addTransitionStage(this.mStartActivityTime, this.mAddWindowTime, TransitionStage.START_ACTIVITY_TO_ADD_WINDOW.mInfo);
                addTransitionStage(this.mStartActivityTime, this.mFinishDrawingTime, TransitionStage.START_ACTIVITY_TO_FINISH_DRAW.mInfo);
                addTransitionStage(this.mAddWindowTime, this.mFinishDrawingTime, TransitionStage.ADD_WINDOW_TO_FINISH_DRAW.mInfo);
                addTransitionStage(this.mFinishDrawingTime, this.mOnTransitionReadyTime, TransitionStage.FINISH_DRAW_TO_READY.mInfo);
                addTransitionStage(this.mOnTransitionReadyTime, remoteDelegateTime, TransitionStage.READY_TO_REMOTE_DELEGATE.mInfo);
                this.mStartActivityTime = 0L;
                this.mAddWindowTime = 0L;
                this.mFinishDrawingTime = 0L;
                this.mOnTransitionReadyTime = 0L;
                this.mTransitionCount++;
                if (this.mTransitionCount > 100) {
                    this.mTransitionCount = 0;
                    StringBuilder builderOut = new StringBuilder();
                    int countMapSize = this.mSystemLatencyCostMap.size();
                    int mapSize = 0;
                    for (Map.Entry<String, Integer> entry : this.mSystemLatencyCostMap.entrySet()) {
                        builderOut.append(entry.getKey());
                        builderOut.append(":");
                        builderOut.append(entry.getValue());
                        mapSize++;
                        if (mapSize < countMapSize) {
                            builderOut.append(",");
                        }
                    }
                    OplusFrameworkStatsLog.write(100103, 3, 0L, builderOut.toString());
                    this.mSystemLatencyCostMap.clear();
                    OplusFrameworkStatsLog.write(100147, getLatencyInfo(TransitionStage.START_ACTIVITY_TO_ADD_WINDOW.mInfo), getLatencyInfo(TransitionStage.START_ACTIVITY_TO_FINISH_DRAW.mInfo), getLatencyInfo(TransitionStage.ADD_WINDOW_TO_FINISH_DRAW.mInfo), getLatencyInfo(TransitionStage.FINISH_DRAW_TO_READY.mInfo), getLatencyInfo(TransitionStage.READY_TO_REMOTE_DELEGATE.mInfo), getLatencyInfo(TransitionStage.NULL_REMOTE_TRANSITION.mInfo));
                    this.mTransitionStageMap.clear();
                    this.mTransitionRecordEnable.set(SystemProperties.getBoolean(FEATURE_PROP, true));
                }
            }
        }
    }

    private void addTransitionStage(long startTime, long endTime, String stage) {
        if (startTime == 0 || endTime == 0) {
            return;
        }
        long latency = endTime - startTime;
        if (latency > 0) {
            String costInfo = getStageLatencyCostMs(latency);
            if (this.mTransitionStageMap.containsKey(stage)) {
                HashMap<String, Integer> transitionStageMap = this.mTransitionStageMap.get(stage);
                if (transitionStageMap.containsKey(costInfo)) {
                    transitionStageMap.put(costInfo, Integer.valueOf(transitionStageMap.get(costInfo).intValue() + 1));
                    return;
                } else {
                    transitionStageMap.put(costInfo, 1);
                    return;
                }
            }
            HashMap<String, Integer> transitionStageMap2 = new HashMap<>();
            transitionStageMap2.put(costInfo, 1);
            this.mTransitionStageMap.put(stage, transitionStageMap2);
        }
    }

    private String getLatencyInfo(String stage) {
        HashMap<String, Integer> map = this.mTransitionStageMap.get(stage);
        if (map == null) {
            return null;
        }
        StringBuilder builderOut = new StringBuilder();
        int countMapSize = map.size();
        int mapSize = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            builderOut.append(entry.getKey());
            builderOut.append(":");
            builderOut.append(entry.getValue());
            mapSize++;
            if (mapSize < countMapSize) {
                builderOut.append(",");
            }
        }
        return builderOut.toString();
    }

    private void reportTransitionLatency(long latencyTime, long latencyThreshold, long remoteDelegateTime) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.mStartActivityTime).append(",").append(this.mAddWindowTime).append(",").append(this.mFinishDrawingTime).append(",").append(this.mOnTransitionReadyTime).append(",").append(remoteDelegateTime);
        OplusFrameworkStatsLog.write(100075, System.currentTimeMillis(), REMOTE_DELEGATE_SCENE_DESCRIPTION, latencyTime, 0L, latencyThreshold, this.mLastTopPackageName, this.mLastTopActivityName, this.mTopPackageName, this.mTopActivityName, this.mStartingWindowPkg, this.mTransitionType, this.mLaunchWindowFailCode, builder.toString());
        this.mStartingWindowPkg = null;
        this.mLaunchWindowFailCode = DEFAULT_WINDOW_CODE;
        this.mLastTopPackageName = null;
        this.mLastTopActivityName = null;
        Trace.traceCounter(8L, REMOTE_DELEGATE_SCENE_DESCRIPTION, (int) latencyTime);
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneBegin(Context context, int scene, String sceneDes, long latencyThresholdMs) {
        if (scene <= -1) {
            Log.e(IJankManager.NAME, "latencySceneBegin with invalid scene id");
            return;
        }
        if (TextUtils.isEmpty(sceneDes)) {
            Log.e(IJankManager.NAME, "latencySceneBegin must have sceneDes");
            return;
        }
        if (latencyThresholdMs <= 0) {
            Log.e(IJankManager.NAME, "latencyThresholdMs must more than 0");
            return;
        }
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 0, scene, sceneDes);
        sceneInfo.setLatencyThresholdMs(latencyThresholdMs);
        latencySceneBeginInner(context, sceneInfo);
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
        if (sceneInfo.getSceneType() != 0) {
            Log.e(IJankManager.NAME, "latencySceneBegin with error type");
            return;
        }
        if (sceneInfo.getScene() <= -1) {
            Log.e(IJankManager.NAME, "latencySceneBegin with invalid scene id");
            return;
        }
        if (TextUtils.isEmpty(sceneInfo.getSceneDescription())) {
            Log.e(IJankManager.NAME, "latencySceneBegin must have sceneDes");
        } else if (sceneInfo.getLatencyThresholdNs() <= 0) {
            Log.e(IJankManager.NAME, "latencyThresholdMs must more than 0");
        } else {
            latencySceneBeginInner(context, sceneInfo);
        }
    }

    @Override // com.oplus.view.IJankManager
    public void latencySceneEnd(Context context, int scene, ArrayList<String> latencyInfo) {
        appLatencySceneEnd(context, 0, scene, latencyInfo);
    }

    @Override // com.oplus.view.IJankManager
    public void ssAnimSceneBegin(Context context, int scene, String sceneDes, long animCostThreshold, int skippedAnimFrame) {
        if (Binder.getCallingUid() != 1000) {
            return;
        }
        if (IJankManager.SsAnimScene.isInvalidSsScene(scene)) {
            Log.e(IJankManager.NAME, "ssAnimSceneBegin with invalid scene id");
            return;
        }
        if (TextUtils.isEmpty(sceneDes)) {
            Log.e(IJankManager.NAME, "ssAnimSceneBegin must have sceneDes");
        } else if (animCostThreshold > 0 && skippedAnimFrame > 0) {
            Log.e(IJankManager.NAME, "There is only one standard");
        } else {
            IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo(1, scene, sceneDes, animCostThreshold, skippedAnimFrame);
            appSceneBegin(context, sceneInfo);
        }
    }

    @Override // com.oplus.view.IJankManager
    public void ssAnimSceneEnd(int scene) {
        if (Binder.getCallingUid() != 1000) {
            return;
        }
        if (IJankManager.SsAnimScene.isInvalidSsScene(scene)) {
            Log.e(IJankManager.NAME, "ssAnimSceneBegin with invalid scene id");
        } else {
            appSceneEnd(null, 1, scene, null);
        }
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneBegin(Context context, int scene, String sceneDes, long policy) {
        IJankManager.SceneInfo sceneInfo = new IJankManager.SceneInfo();
        sceneInfo.initBasicInfo(context, 2, scene, sceneDes);
        sceneInfo.setPolicy(policy);
        appSceneBegin(context, sceneInfo);
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
        if (sceneInfo.getSceneType() != 2) {
            Log.e(IJankManager.NAME, "gfxSceneBegin with error type");
        } else if (sceneInfo.getSkippedFrameThreshold() > 0 && sceneInfo.getSkippedFrame() > 0) {
            Log.e(IJankManager.NAME, "There is only one standard");
        } else {
            appSceneBegin(context, sceneInfo);
        }
    }

    @Override // com.oplus.view.IJankManager
    public void gfxSceneEnd(Context context, int scene) {
        appSceneEnd(context, 2, scene, null);
    }

    private void latencySceneBeginInner(Context context, IJankManager.SceneInfo sceneInfo) {
        synchronized (this.mLatencySceneLock) {
            IJankManager.SceneInfo latencySceneInfo = this.mLatencySceneArrays.get(sceneInfo.getScene());
            if (latencySceneInfo == null) {
                latencySceneInfo = new IJankManager.SceneInfo();
                this.mLatencySceneArrays.put(sceneInfo.getScene(), latencySceneInfo);
            }
            latencySceneInfo.initBasicInfo(context, sceneInfo.getSceneType(), sceneInfo.getScene(), sceneInfo.getSceneDescription());
            latencySceneInfo.updateThreshold(sceneInfo.getLatencyThresholdNs(), sceneInfo.getAnimCostThreshold(), sceneInfo.getSkippedAnimFrame(), sceneInfo.getSkippedFrameThreshold(), sceneInfo.getSkippedFrame(), sceneInfo.getScenePolicy());
            latencySceneInfo.setTransitionSyncId(sceneInfo.getTransitionSyncId());
            latencySceneInfo.updateSceneBeginTime();
        }
        Trace.asyncTraceBegin(8L, "latencyScene_" + sceneInfo.getSceneDescription(), 1);
    }

    private void appSceneBegin(Context context, IJankManager.SceneInfo sceneInfo) {
        synchronized (this) {
            try {
                try {
                    if (IJankManager.AppSceneType.isInvalidType(sceneInfo.getSceneType())) {
                        Log.e(IJankManager.NAME, "appSceneBegin with invalid sceneType id");
                        return;
                    }
                    if (sceneInfo.getScene() <= -1) {
                        Log.e(IJankManager.NAME, "appSceneBegin with invalid scene id");
                        return;
                    }
                    if ((this.mSceneInfo.getScenePolicy() & 256) == 256 && System.nanoTime() - this.mSceneInfo.getSceneBeginTime() < MAX_SCENE_IGNORE_TIME) {
                        Log.d(IJankManager.NAME, "appSceneBegin ignore scene override");
                        return;
                    }
                    if (sceneInfo.getSceneType() != 2 || sceneInfo.getScene() < IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue() || this.mSceneInfo.getSceneType() != 2 || this.mSceneInfo.getScene() >= IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue() || this.mSceneInfo.getScene() == -1) {
                        this.mSceneInfo.reset();
                        this.mSceneInfo.initBasicInfo(context, sceneInfo.getSceneType(), sceneInfo.getScene(), sceneInfo.getSceneDescription());
                        this.mSceneInfo.updateThreshold(sceneInfo.getLatencyThresholdNs(), sceneInfo.getAnimCostThreshold(), sceneInfo.getSkippedAnimFrame(), sceneInfo.getSkippedFrameThreshold(), sceneInfo.getSkippedFrame(), sceneInfo.getScenePolicy());
                        this.mSceneInfo.updateSceneBeginTime();
                        if (sceneInfo.getSceneType() == 1) {
                            initSsAnimInfo(sceneInfo.getScene(), sceneInfo.getSceneDescription(), sceneInfo.getAnimCostThreshold());
                        }
                        if (Trace.isTagEnabled(8L)) {
                            Trace.asyncTraceBegin(8L, "appSceneType_" + sceneInfo.getSceneType(), sceneInfo.getSceneType());
                            Trace.asyncTraceBegin(8L, "appScene_" + sceneInfo.getSceneDescription(), sceneInfo.getScene());
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    private void appLatencySceneEnd(Context context, int sceneType, int scene, ArrayList<String> latencyInfo) {
        synchronized (this.mLatencySceneLock) {
            try {
                try {
                    IJankManager.SceneInfo latencySceneInfo = this.mLatencySceneArrays.get(scene);
                    if (latencySceneInfo == null) {
                        return;
                    }
                    long latencyTime = System.nanoTime() - latencySceneInfo.getSceneBeginTime();
                    latencySceneInfo.addPreCount();
                    if (latencyTime > latencySceneInfo.getLatencyThresholdNs() || latencySceneInfo.getPreCount() >= 2) {
                        OplusFrameworkStatsLog.write(100180, System.currentTimeMillis(), true, latencySceneInfo.getScene(), latencySceneInfo.getSceneDescription(), latencyTime, latencySceneInfo.getPreCount(), latencySceneInfo.getLatencyThresholdNs(), latencySceneInfo.getPackageName());
                        latencySceneInfo.resetPreCount();
                    }
                    Trace.asyncTraceEnd(8L, "latencyScene_" + latencySceneInfo.getSceneDescription(), 1);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    private void appSceneEnd(Context context, int sceneType, int scene, ArrayList<String> sceneInfo) {
        synchronized (this) {
            if (this.mSceneInfo.getSceneType() != sceneType) {
                return;
            }
            if (this.mSceneInfo.getScene() != scene) {
                Log.e(IJankManager.NAME, "latencySceneEnd unknown scene " + scene + " mScene:" + this.mSceneInfo.getScene());
                return;
            }
            if (sceneType != 2 || scene < IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue() || this.mSceneInfo.getSceneType() != 2 || this.mSceneInfo.getScene() >= IJankManager.SceneIndex.LIST_VIEW_SLIDE.getValue() || this.mSceneInfo.getScene() == -1) {
                if (Trace.isTagEnabled(8L)) {
                    Trace.asyncTraceEnd(8L, "appSceneType_" + sceneType, sceneType);
                    Trace.asyncTraceEnd(8L, "appScene_" + getSceneDescription(), scene);
                }
                switch (sceneType) {
                    case 1:
                        sSAnimSceneSettle(scene);
                        reset();
                        break;
                    case 2:
                        gfxSceneSettle(scene);
                        reset();
                        break;
                }
            }
        }
    }

    @Override // com.oplus.view.IJankManager
    public void flushFrame(int scene, long frameIntervalNanos, long frameCostTime) {
        synchronized (this) {
            if (this.mSceneInfo.getSceneType() != 1) {
                return;
            }
            if (this.mSceneInfo.getScene() <= -1) {
                return;
            }
            if (this.mSceneInfo.getAnimCostThreshold() == 0) {
                this.mSceneInfo.setAnimCostThreshold(this.mSceneInfo.getSkippedAnimFrame() * frameIntervalNanos);
            }
            if (this.mSceneInfo.getAnimCostThreshold() <= 0) {
                Log.e(IJankManager.NAME, "Unable to determine the threshold for judging frame loss:" + scene);
            } else {
                if (frameCostTime >= this.mSceneInfo.getAnimCostThreshold()) {
                    addSsAnimJankCount(scene);
                }
            }
        }
    }

    @Override // com.oplus.view.IJankManager
    public int getSceneType() {
        int sceneType;
        synchronized (this) {
            sceneType = this.mSceneInfo.getSceneType();
        }
        return sceneType;
    }

    @Override // com.oplus.view.IJankManager
    public int getScene() {
        int scene;
        synchronized (this) {
            scene = this.mSceneInfo.getScene();
        }
        return scene;
    }

    @Override // com.oplus.view.IJankManager
    public long getSceneBeginTime() {
        long sceneBeginTime;
        synchronized (this) {
            sceneBeginTime = this.mSceneInfo.getSceneBeginTime();
        }
        return sceneBeginTime;
    }

    @Override // com.oplus.view.IJankManager
    public String getSceneDescription() {
        String sceneDescription;
        synchronized (this) {
            sceneDescription = this.mSceneInfo.getSceneDescription();
        }
        return sceneDescription;
    }

    @Override // com.oplus.view.IJankManager
    public long getLatencyThresholdNs() {
        long latencyThresholdNs;
        synchronized (this) {
            latencyThresholdNs = this.mSceneInfo.getLatencyThresholdNs();
        }
        return latencyThresholdNs;
    }

    @Override // com.oplus.view.IJankManager
    public long getAnimCostThreshold() {
        long animCostThreshold;
        synchronized (this) {
            animCostThreshold = this.mSceneInfo.getAnimCostThreshold();
        }
        return animCostThreshold;
    }

    @Override // com.oplus.view.IJankManager
    public int getSkippedAnimFrame() {
        int skippedAnimFrame;
        synchronized (this) {
            skippedAnimFrame = this.mSceneInfo.getSkippedAnimFrame();
        }
        return skippedAnimFrame;
    }

    @Override // com.oplus.view.IJankManager
    public long getSkippedFrameThreshold() {
        long skippedFrameThreshold;
        synchronized (this) {
            skippedFrameThreshold = this.mSceneInfo.getSkippedFrameThreshold();
        }
        return skippedFrameThreshold;
    }

    @Override // com.oplus.view.IJankManager
    public int getSkippedFrame() {
        int skippedFrame;
        synchronized (this) {
            skippedFrame = this.mSceneInfo.getSkippedFrame();
        }
        return skippedFrame;
    }

    @Override // com.oplus.view.IJankManager
    public long getScenePolicy() {
        long scenePolicy;
        synchronized (this) {
            scenePolicy = this.mSceneInfo.getScenePolicy();
        }
        return scenePolicy;
    }

    @Override // com.oplus.view.IJankManager
    public boolean isSceneEnabled(int sceneType, int scene) {
        boolean z;
        synchronized (this) {
            z = getSceneType() == sceneType && getScene() == scene;
        }
        return z;
    }

    private void reset() {
        synchronized (this) {
            this.mSceneInfo.reset();
        }
    }

    private void sSAnimSceneSettle(int scene) {
        SsSceneInfo sceneInfo = this.mSsAnimSceneArrays.get(scene);
        if (sceneInfo != null) {
            long count = sceneInfo.getSsAnimJankCount();
            Trace.traceCounter(8L, IJankManager.SsAnimScene.TASK_OPERATION_ANIMATION_DESC, ((int) count) + 1);
            if (count > 0) {
                OplusFrameworkStatsLog.write(100078, System.currentTimeMillis(), Process.myTid(), sceneInfo.getSceneDescription(), count, sceneInfo.getSsAnimPreCount(), sceneInfo.getAnimCostThreshold(), this.mStableLastTopPkg, this.mStableLastTopActivity, this.mTopPackageName, this.mTopActivityName);
                sceneInfo.resetPreCount();
            }
        }
        this.mStableLastTopPkg = null;
        this.mStableLastTopActivity = null;
    }

    private void addSsAnimJankCount(int scene) {
        SsSceneInfo sceneInfo = this.mSsAnimSceneArrays.get(scene);
        if (sceneInfo != null) {
            sceneInfo.addSsAnimJankCount();
        }
    }

    private void initSsAnimInfo(int scene, String sceneDescription, long animCostThreshold) {
        SsSceneInfo sceneInfo = this.mSsAnimSceneArrays.get(scene);
        if (sceneInfo == null) {
            this.mSsAnimSceneArrays.put(scene, new SsSceneInfo(sceneDescription, animCostThreshold));
        } else {
            sceneInfo.initSsAnimInfo(sceneDescription, animCostThreshold);
        }
    }

    private void gfxSceneSettle(int scene) {
    }

    private static String getSsLatencyCostMs(long latencyTime) {
        if (latencyTime <= CostValue.VALUE_50.mValue) {
            return StageInfo.STAGE_LESS_50.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_100.mValue) {
            return StageInfo.STAGE_50_100.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_200.mValue) {
            return StageInfo.STAGE_100_200.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_300.mValue) {
            return StageInfo.STAGE_200_300.mInfo;
        }
        return StageInfo.STAGE_MORE_300.mInfo;
    }

    private static String getStageLatencyCostMs(long latencyTime) {
        if (latencyTime <= CostValue.VALUE_20.mValue) {
            return StageInfo.STAGE_LESS_20.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_50.mValue) {
            return StageInfo.STAGE_20_50.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_100.mValue) {
            return StageInfo.STAGE_50_100.mInfo;
        }
        if (latencyTime <= CostValue.VALUE_300.mValue) {
            return StageInfo.STAGE_100_300.mInfo;
        }
        return StageInfo.STAGE_MORE_300.mInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum CostValue {
        VALUE_20(20),
        VALUE_50(50),
        VALUE_100(100),
        VALUE_200(200),
        VALUE_300(300);

        int mValue;

        CostValue(int value) {
            this.mValue = value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private enum TransitionStage {
        START_ACTIVITY_TO_ADD_WINDOW("start_activity_to_add_window"),
        START_ACTIVITY_TO_FINISH_DRAW("start_activity_to_finish_draw"),
        ADD_WINDOW_TO_FINISH_DRAW("add_window_to_finish_draw"),
        FINISH_DRAW_TO_READY("finish_draw_to_ready"),
        READY_TO_REMOTE_DELEGATE("ready_to_remote_delegate"),
        NULL_REMOTE_TRANSITION("null_remote_transition");

        String mInfo;

        TransitionStage(String info) {
            this.mInfo = info;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum StageInfo {
        STAGE_LESS_20("~20"),
        STAGE_LESS_50("~50"),
        STAGE_20_50("20~50"),
        STAGE_50_100("50~100"),
        STAGE_100_200("100~200"),
        STAGE_100_300("100~300"),
        STAGE_200_300("200~300"),
        STAGE_MORE_300("300~");

        String mInfo;

        StageInfo(String info) {
            this.mInfo = info;
        }
    }
}
