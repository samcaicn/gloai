package com.oplus.uifirst;

import android.os.OplusPropertyList;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.autolayout.IOplusAutoLayoutManager;
import com.oplus.uifirst.FBProcessManager;
import com.oplus.uifirst.FBThreadManager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FBProcessInfo {
    private static final int FB_GRP_ID_START = 1;
    public static final int FLAG_KEEP_ANIMATION = 4;
    public static final int FLAG_REMOTE_ANIMATION = 1;
    public static final int FLAG_TRIGGER_FB = 2;
    private static final int INVALID_VALUE = -1;
    private static final int MAX_POOL_SIZE = 3;
    private static final String TAG = "FBProcessInfo";
    private FBThreadManager.FBPara mCurrentAppPara;
    private FBThreadManager mFBThreadMng;
    private FBProcessManager.FbgType mFbgType;
    private boolean mForPocketStudio;
    private ArrayMap<Integer, Boolean> mKeyTidList;
    private int mProcType;
    private int mRenderTid;
    private int mState;
    private int mUiTid;
    private int mUid;
    private static final boolean DEBUG = Utils.DEBUG;
    private static List<FBProcessInfo> sPool = new ArrayList(3);
    private static final Object mPoolLock = new Object();
    private String mPackageName = null;
    private int mFbgRate = 60;
    private int mFbgId = -1;
    private int mProcFlag = 0;
    private int mWindowMode = 1;
    private Object mLock = new Object();
    private final boolean KEY_THREADS_SET_TO_FB = true;
    private final boolean KEY_THREADS_UNSET_TO_FB = false;

    private FBProcessInfo() {
    }

    private static FBProcessInfo obtain() {
        synchronized (mPoolLock) {
            int poolSize = sPool.size();
            if (poolSize <= 0) {
                return new FBProcessInfo();
            }
            return sPool.remove(poolSize - 1);
        }
    }

    public static FBProcessInfo obtain(int pid, int renderTid, int state, int procType, int uid, String packageName, FBThreadManager fbThreadManager) {
        FBProcessInfo fbProc = obtain();
        fbProc.mUiTid = pid;
        fbProc.mRenderTid = renderTid;
        fbProc.mState = state;
        fbProc.mProcType = procType;
        fbProc.mUid = uid;
        fbProc.mPackageName = packageName;
        fbProc.mKeyTidList = new ArrayMap<>();
        fbProc.mFBThreadMng = fbThreadManager;
        return fbProc;
    }

    public void recycle() {
        this.mUiTid = -1;
        this.mRenderTid = -1;
        this.mState = -1;
        this.mProcType = -1;
        this.mPackageName = null;
        this.mProcFlag = 0;
        this.mKeyTidList.clear();
        this.mUid = -1;
        this.mFbgId = -1;
        this.mWindowMode = 1;
        this.mForPocketStudio = false;
        this.mCurrentAppPara = null;
        synchronized (mPoolLock) {
            if (sPool.size() < 3) {
                sPool.add(this);
            }
        }
    }

    public void addTidToList(int tid) {
        synchronized (this.mLock) {
            Boolean setFlag = this.mKeyTidList.get(Integer.valueOf(tid));
            if (setFlag == null) {
                this.mKeyTidList.put(Integer.valueOf(tid), false);
            } else if (setFlag.booleanValue()) {
                Log.d(TAG, "return directly. package name=" + this.mPackageName + ", tid=" + tid + ", flag=" + setFlag);
                return;
            }
            if (this.mFbgId < 1) {
                return;
            }
            for (int i = 0; i < this.mKeyTidList.size(); i++) {
                if (!this.mKeyTidList.valueAt(i).booleanValue()) {
                    int unsetTid = this.mKeyTidList.keyAt(i).intValue();
                    if (DEBUG) {
                        Log.d(TAG, "package name=" + this.mPackageName + ", tid=" + unsetTid + ", flag=" + this.mKeyTidList.valueAt(i));
                        Trace.traceBegin(64L, "nativeOfbCfgFrameTask add, pkgname=" + this.mPackageName + ",tid=" + unsetTid + " to " + this.mFbgId);
                    }
                    OplusUIFirstManager.getInstance();
                    OplusUIFirstManager.nativeOfbCfgFrameTask(unsetTid, unsetTid, 1, this.mFbgId, 0);
                    if (DEBUG) {
                        Trace.traceEnd(64L);
                    }
                    this.mKeyTidList.put(Integer.valueOf(unsetTid), true);
                }
            }
        }
    }

    public void removeTidFromList(int tid) {
        synchronized (this.mLock) {
            if (this.mFbgId < 1) {
                this.mKeyTidList.remove(Integer.valueOf(tid));
                return;
            }
            if (DEBUG) {
                Trace.traceBegin(64L, "nativeOfbCfgFrameTask remove, pkgname=" + this.mPackageName + ",tid=" + tid + " from " + this.mFbgId);
                Log.d(TAG, "removeTidFromList pid = " + this.mUiTid + ",tid = " + tid);
            }
            OplusUIFirstManager.getInstance();
            OplusUIFirstManager.nativeOfbCfgFrameTask(tid, tid, 0, this.mFbgId, 0);
            if (DEBUG) {
                Trace.traceEnd(64L);
            }
            this.mKeyTidList.remove(Integer.valueOf(tid));
        }
    }

    public void setFbProcFlags(int flags) {
        this.mProcFlag |= flags;
    }

    public void clearFbProcFlags(int flags) {
        this.mProcFlag &= ~flags;
    }

    public boolean hasFbProcFlag(int flag) {
        return (this.mProcFlag & flag) != 0;
    }

    public void setUiTid(int pid) {
        this.mUiTid = pid;
    }

    public int getUiTid() {
        return this.mUiTid;
    }

    public void setRenderTid(int renderTid) {
        this.mRenderTid = renderTid;
    }

    public int getRenderTid() {
        return this.mRenderTid;
    }

    public void setFbgType(FBProcessManager.FbgType fbgType) {
        this.mFbgType = fbgType;
    }

    public FBProcessManager.FbgType getFbgType() {
        return this.mFbgType;
    }

    public void setProcType(int procType) {
        this.mProcType = procType;
    }

    public int getProcType() {
        return this.mProcType;
    }

    public void setProcState(int state) {
        this.mState = state;
    }

    public int getProcState() {
        return this.mState;
    }

    public void setPkgNameOfProc(String packageName) {
        this.mPackageName = packageName;
    }

    public String getPkgName() {
        return this.mPackageName;
    }

    public void setFbgRate(int rate) {
        this.mFbgRate = rate;
    }

    public int getFbgRate() {
        return this.mFbgRate;
    }

    public void setProcUid(int uid) {
        this.mUid = uid;
    }

    public int getProcUid() {
        return this.mUid;
    }

    public void setWindowMode(int windowMode) {
        this.mWindowMode = windowMode;
    }

    public int getWindowMode() {
        return this.mWindowMode;
    }

    public void setForPocketStudio(boolean forPocketStudio) {
        this.mForPocketStudio = forPocketStudio;
    }

    public boolean getForPocketStudio() {
        return this.mForPocketStudio;
    }

    public void setFbgAttr() {
        FBThreadManager.FBPara appPara;
        if (this.mProcType == 3) {
            return;
        }
        if (this.mFbgType == FBProcessManager.FbgType.FBG_TYPE_VIP) {
            appPara = this.mFBThreadMng.getVipAppPara(this.mPackageName, this.mUid);
        } else if (this.mFbgType == FBProcessManager.FbgType.FBG_TYPE_TOP_TASK_KEY) {
            appPara = this.mFBThreadMng.getPreviousAppPara(this.mPackageName, this.mUid);
        } else {
            return;
        }
        setMfbAppPara(appPara);
    }

    private int getOfbBoostHintStage(int procType) {
        if (procType == 2) {
            return 400;
        }
        return 201;
    }

    public void setFbgThread() {
        int stage = getOfbBoostHintStage(this.mProcType);
        int ret = OplusUIFirstManager.getInstance().ofbBoostHint(this.mUiTid, this.mRenderTid, 0, 0, stage, this.mFbgId);
        if (this.mFbgId == -1 && ret >= 1) {
            this.mFbgId = ret;
        }
        if (DEBUG) {
            Log.d(TAG, "setFbgThread: pid=" + this.mUiTid + " renderThread=" + this.mRenderTid + " fbgId=" + this.mFbgId + " fbgType=" + this.mFbgType.getValue() + " keyTidList=" + this.mKeyTidList.toString());
        }
        Trace.asyncTraceForTrackEnd(64L, "FrameBoost " + this.mPackageName + " " + this.mUiTid, this.mUiTid);
        Trace.asyncTraceForTrackBegin(64L, "FrameBoost " + this.mPackageName + " " + this.mUiTid, "state=" + stateToString(this.mState) + ",flag=" + procFlagToString(this.mProcFlag) + ",group=" + this.mFbgId, this.mUiTid);
    }

    public void freeFbgId() {
        if (DEBUG) {
            Log.d(TAG, "freeFbgId: free fbg, fbgId=" + this.mFbgId);
        }
        Trace.asyncTraceForTrackEnd(64L, "FrameBoost " + this.mPackageName + " " + this.mUiTid, this.mUiTid);
        if (this.mFbgId >= 1) {
            int stage = getOfbBoostHintStage(this.mProcType);
            OplusUIFirstManager.getInstance().ofbBoostHint(-1, -1, 0, 0, stage, this.mFbgId);
            this.mFbgId = -1;
        }
    }

    public void setMfbAppPara(FBThreadManager.FBPara para) {
        if (this.mFbgId < 1) {
            if (DEBUG) {
                Log.d(TAG, "setMfbAppPara: frame boost group id is not allocated, pkgname=" + this.mPackageName);
            }
        } else {
            if (this.mCurrentAppPara != null && this.mCurrentAppPara.equals(para)) {
                if (DEBUG) {
                    Log.d(TAG, "setMfbAppPara: uid=" + this.mUid + " pkgname=" + this.mPackageName + ", the new app para is equal to current app para, don't set again.");
                    return;
                }
                return;
            }
            this.mCurrentAppPara = para;
            if (DEBUG) {
                Trace.traceBegin(64L, "setMfbAppPara, pkgname=" + this.mPackageName + ",fbgId=" + this.mFbgId);
            }
            OplusUIFirstManager.getInstance();
            OplusUIFirstManager.nativeOfbCfgAppFrameParam(this.mFbgId, para.boostFreq, para.boostMigr, para.vutilMargin, para.utilFrameRate, para.utilMinThreshold, para.utilMinObtainView, para.utilMinTimeout, para.edBoostMidDuration, para.edBoostMidUtil, para.edBoostMaxDuration, para.edBoostMaxUtil, para.edBoostTimeOutDuration, para.boostSfFreqNongpu, para.boostSfMigrNongpu, para.boostSfFreqGpu, para.boostSfMigrGpu);
            if (DEBUG) {
                Trace.traceEnd(64L);
            }
        }
    }

    private String stateToString(int state) {
        switch (state) {
            case 0:
                return OplusPropertyList.UNKNOWN;
            case 1:
                return "top";
            case 2:
                return "previous";
            case 3:
                return "cached";
            case 4:
                return "special_scene";
            case 5:
                return "visible";
            default:
                return "undefine";
        }
    }

    private String procTypeToString(int type) {
        switch (type) {
            case 1:
                return IOplusAutoLayoutManager.APP_POLICY_NAME;
            case 2:
                return "input method";
            case 3:
                return "app filtered";
            default:
                return "undefine";
        }
    }

    private String windowModeToString(int winMode) {
        switch (winMode) {
            case 1:
                return "full window";
            case 2:
                return "float winow";
            case 3:
                return "split screen";
            default:
                return "undefine";
        }
    }

    private String procFlagToString(int procFlag) {
        StringBuilder sb = new StringBuilder();
        if (hasFbProcFlag(1)) {
            sb.append("remote anim").append("|");
        }
        if (hasFbProcFlag(2)) {
            sb.append("tigger fb").append("|");
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("uid:").append(this.mUid).append("\n");
        sb.append(" pid:").append(this.mUiTid).append("\n");
        sb.append(" renderThread:").append(this.mRenderTid).append("\n");
        sb.append(" packageName:").append(this.mPackageName).append("\n");
        sb.append(" procType:").append(procTypeToString(this.mProcType)).append("\n");
        sb.append(" procState:").append(stateToString(this.mState)).append("\n");
        sb.append(" procFlag:").append(procFlagToString(this.mProcFlag)).append("\n");
        sb.append(" fbgId:").append(this.mFbgId).append("\n");
        if (this.mFbgType != null) {
            sb.append(" fbgType:").append(this.mFbgType.toString()).append("\n");
        } else {
            sb.append(" fbgType:not set").append("\n");
        }
        sb.append(" windowMode:").append(windowModeToString(this.mWindowMode)).append("\n");
        sb.append(" mForPocketStudio:").append(this.mForPocketStudio).append("\n");
        if (this.mCurrentAppPara != null) {
            sb.append(" mfbAppPara:").append(this.mCurrentAppPara.toString()).append("\n");
        } else {
            sb.append(" mfbAppPara:not set").append("\n");
        }
        sb.append(" ketTidList:").append("\n");
        synchronized (this.mLock) {
            for (int i = 0; i < this.mKeyTidList.size(); i++) {
                sb.append(" \t").append("tid=").append(this.mKeyTidList.keyAt(i));
                sb.append(", flag=").append(this.mKeyTidList.valueAt(i)).append("\n");
            }
        }
        sb.append("---------------------------------------------------").append("\n");
        return sb.toString();
    }
}
