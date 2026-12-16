package com.mediatek.boostfwk.scenario.frame;

import android.graphics.BLASTBufferQueue;
import android.view.Choreographer;
import android.view.ThreadedRenderer;
import com.mediatek.boostfwk.scenario.BasicScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class FrameScenario extends BasicScenario {
    private int mBoostStatus;
    private Choreographer mChoreographer;
    private Choreographer.FrameData mFrameData;
    private long mFrameId;
    private int mFrameStep;
    private long mFrameTimeResult;
    private boolean mIsPreAnimEnable;
    private boolean mIsSFPEnable;
    private long mOrigFrameTimeNano;
    protected int mScenarioAction;
    private BLASTBufferQueue mViewBufferQueue;
    private long mVsyncDeadlineNanos;
    private long mVsyncWakeupTimeNanos;
    private int mRenderThreadTid = Integer.MIN_VALUE;
    private boolean mIsListenFrameHint = true;
    private ThreadedRenderer mThreadedRenderer = null;
    private boolean mIsDebug = false;
    private boolean mIsFling = false;
    private boolean mIsPreAnim = false;
    private int mTraversalCallbackCount = 0;
    private String mPacakgeName = "";
    private float mCheckPoint = 0.0f;
    private int mObjectHash = 0;
    private String mAnimType = "";

    public FrameScenario() {
        this.mScenario = 2;
    }

    public FrameScenario(int scenario, int action) {
        this.mScenario = scenario;
        this.mScenarioAction = action;
    }

    public FrameScenario(int scenario, int action, int boostStatus, long frameId) {
        this.mScenario = scenario;
        this.mScenarioAction = action;
        this.mBoostStatus = boostStatus;
        this.mFrameStep = -1;
        this.mFrameId = frameId;
    }

    public FrameScenario(int scenario, int action, int boostStatus, long frameId, long lastTimeStampNanos, long vsyncDeadlineNanos) {
        this.mScenario = scenario;
        this.mScenarioAction = action;
        this.mBoostStatus = boostStatus;
        this.mFrameStep = -1;
        this.mFrameId = frameId;
        this.mVsyncWakeupTimeNanos = lastTimeStampNanos;
        this.mVsyncDeadlineNanos = vsyncDeadlineNanos;
    }

    public FrameScenario(int scenario, int action, int boostStatus, int frameStep) {
        this.mScenario = scenario;
        this.mScenarioAction = action;
        this.mBoostStatus = boostStatus;
        this.mFrameStep = frameStep;
    }

    public FrameScenario setAction(int action) {
        this.mScenarioAction = action;
        return this;
    }

    public FrameScenario setBoostStatus(int boostStatus) {
        this.mBoostStatus = boostStatus;
        return this;
    }

    public FrameScenario setFrameStep(int frameStep) {
        this.mFrameStep = frameStep;
        return this;
    }

    public FrameScenario setFrameId(long frameId) {
        this.mFrameId = frameId;
        return this;
    }

    public FrameScenario setVsyncWakeupTime(long vsyncWakeupTimeNanos) {
        this.mVsyncWakeupTimeNanos = vsyncWakeupTimeNanos;
        return this;
    }

    public FrameScenario setVsyncDeadline(long vsyncDeadlineNanos) {
        this.mVsyncDeadlineNanos = vsyncDeadlineNanos;
        return this;
    }

    public FrameScenario setRenderThreadId(int renderThreadTid) {
        this.mRenderThreadTid = renderThreadTid;
        return this;
    }

    public FrameScenario setThreadedRenderer(ThreadedRenderer render) {
        this.mThreadedRenderer = render;
        return this;
    }

    public BLASTBufferQueue getViewBufferQueueAndClear() {
        BLASTBufferQueue queue = this.mViewBufferQueue;
        this.mViewBufferQueue = null;
        return queue;
    }

    public boolean canInitRenderThreadId() {
        return this.mRenderThreadTid != Integer.MIN_VALUE;
    }

    public void setIsListenFrameHint(boolean listen) {
        if (listen != this.mIsListenFrameHint) {
            this.mIsListenFrameHint = listen;
        }
    }

    public void resetTraversalCallbackCount() {
        this.mTraversalCallbackCount = 0;
    }

    public FrameScenario setFling(boolean isFling) {
        this.mIsFling = isFling;
        return this;
    }

    public FrameScenario setChoreographer(Choreographer choreographer) {
        this.mChoreographer = choreographer;
        return this;
    }

    public FrameScenario setFrameData(Choreographer.FrameData frameData) {
        this.mFrameData = frameData;
        return this;
    }

    public FrameScenario setOrigFrameTimeNano(long origFrameTimeNano) {
        this.mOrigFrameTimeNano = origFrameTimeNano;
        return this;
    }

    public FrameScenario setFrameTimeResult(long frameTimeResult) {
        this.mFrameTimeResult = frameTimeResult;
        return this;
    }

    public FrameScenario setPreAnim(boolean isPreAnim) {
        this.mIsPreAnim = isPreAnim;
        return this;
    }

    public FrameScenario setSFPEnable(boolean enabled) {
        this.mIsSFPEnable = enabled;
        return this;
    }

    public FrameScenario setIsDebug(boolean debug) {
        this.mIsDebug = debug;
        return this;
    }

    public FrameScenario setPreAnimEnable(boolean enabled) {
        this.mIsPreAnimEnable = enabled;
        return this;
    }

    public FrameScenario setPackageName(String pacakgeName) {
        this.mPacakgeName = pacakgeName;
        return this;
    }

    public FrameScenario setCheckPiont(float checkPoint) {
        this.mCheckPoint = checkPoint;
        return this;
    }

    public float getCheckPoint() {
        return this.mCheckPoint;
    }

    public FrameScenario setObjectHash(int hash) {
        this.mObjectHash = hash;
        return this;
    }

    public Integer getObjectHash() {
        return Integer.valueOf(this.mObjectHash);
    }

    public FrameScenario setAnimType(String type) {
        this.mAnimType = type;
        return this;
    }

    public String getAnimType() {
        return this.mAnimType;
    }

    public String getPackageName() {
        return this.mPacakgeName;
    }

    public boolean isListenFrameHint() {
        return this.mIsListenFrameHint;
    }

    public int getScenarioAction() {
        return this.mScenarioAction;
    }

    public int getBoostStatus() {
        return this.mBoostStatus;
    }

    public int getFrameStep() {
        return this.mFrameStep;
    }

    public long getFrameId() {
        return this.mFrameId;
    }

    public int getRenderThreadTid() {
        return this.mRenderThreadTid;
    }

    public int getTraversalCallbackCount() {
        return this.mTraversalCallbackCount;
    }

    public long getVsyncWakeupTimeNanos() {
        return this.mVsyncWakeupTimeNanos;
    }

    public long getVsyncDeadlineNanos() {
        return this.mVsyncDeadlineNanos;
    }

    public ThreadedRenderer getThreadedRendererAndClear() {
        ThreadedRenderer render = this.mThreadedRenderer;
        this.mThreadedRenderer = null;
        return render;
    }

    public boolean isFling() {
        return this.mIsFling;
    }

    public Choreographer getChoreographer() {
        Choreographer tmpChoreographer = this.mChoreographer;
        this.mChoreographer = null;
        return tmpChoreographer;
    }

    public Choreographer.FrameData getFrameData() {
        return this.mFrameData;
    }

    public long getOrigFrameTime() {
        return this.mOrigFrameTimeNano;
    }

    public long getFrameTimeResult() {
        return this.mFrameTimeResult;
    }

    public boolean isPreAnim() {
        return this.mIsPreAnim;
    }

    public boolean isSFPEnable() {
        return this.mIsSFPEnable;
    }

    public boolean isPreAnimEnable() {
        return this.mIsPreAnimEnable;
    }

    public boolean isDebug() {
        return this.mIsDebug;
    }
}
