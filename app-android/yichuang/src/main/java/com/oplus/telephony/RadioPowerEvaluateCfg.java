package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPowerEvaluateCfg implements Parcelable {
    public static final Parcelable.Creator<RadioPowerEvaluateCfg> CREATOR = new Parcelable.Creator<RadioPowerEvaluateCfg>() { // from class: com.oplus.telephony.RadioPowerEvaluateCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPowerEvaluateCfg createFromParcel(Parcel in) {
            return new RadioPowerEvaluateCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPowerEvaluateCfg[] newArray(int size) {
            return new RadioPowerEvaluateCfg[size];
        }
    };
    public int mMtplOffset;
    public int mPathlossThreshold;

    public RadioPowerEvaluateCfg(int pathlossThreshold, int mtplOffset) {
        this.mPathlossThreshold = pathlossThreshold;
        this.mMtplOffset = mtplOffset;
    }

    protected RadioPowerEvaluateCfg(Parcel in) {
        this.mPathlossThreshold = in.readInt();
        this.mMtplOffset = in.readInt();
    }

    public String toString() {
        return "[" + this.mPathlossThreshold + " " + this.mMtplOffset + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mPathlossThreshold);
        parcel.writeInt(this.mMtplOffset);
    }
}
