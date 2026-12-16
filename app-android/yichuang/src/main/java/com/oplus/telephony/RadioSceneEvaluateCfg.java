package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioSceneEvaluateCfg implements Parcelable {
    public static final Parcelable.Creator<RadioSceneEvaluateCfg> CREATOR = new Parcelable.Creator<RadioSceneEvaluateCfg>() { // from class: com.oplus.telephony.RadioSceneEvaluateCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSceneEvaluateCfg createFromParcel(Parcel in) {
            return new RadioSceneEvaluateCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSceneEvaluateCfg[] newArray(int size) {
            return new RadioSceneEvaluateCfg[size];
        }
    };
    public int mDetectWindow;
    public int mMonitorCount;
    public int mMonitorSuddenCount;
    public int mPowerEvaluateTime;
    public int mPowerFallbackThreshold;
    public int mPowerLackThreshold;

    public RadioSceneEvaluateCfg(int detectWindow, int powerLackThreshold, int powerFallbackThreshold, int powerEvalutateTime, int monitorCount, int monitorSuddenCount) {
        this.mDetectWindow = detectWindow;
        this.mPowerLackThreshold = powerLackThreshold;
        this.mPowerFallbackThreshold = powerFallbackThreshold;
        this.mPowerEvaluateTime = powerEvalutateTime;
        this.mMonitorCount = monitorCount;
        this.mMonitorSuddenCount = monitorSuddenCount;
    }

    protected RadioSceneEvaluateCfg(Parcel in) {
        this.mDetectWindow = in.readInt();
        this.mPowerLackThreshold = in.readInt();
        this.mPowerFallbackThreshold = in.readInt();
        this.mPowerEvaluateTime = in.readInt();
        this.mMonitorCount = in.readInt();
        this.mMonitorSuddenCount = in.readInt();
    }

    public String toString() {
        return "[" + this.mDetectWindow + " " + this.mPowerLackThreshold + " " + this.mPowerFallbackThreshold + " " + this.mPowerEvaluateTime + " " + this.mMonitorCount + " " + this.mMonitorSuddenCount + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDetectWindow);
        parcel.writeInt(this.mPowerLackThreshold);
        parcel.writeInt(this.mPowerFallbackThreshold);
        parcel.writeInt(this.mPowerEvaluateTime);
        parcel.writeInt(this.mMonitorCount);
        parcel.writeInt(this.mMonitorSuddenCount);
    }
}
