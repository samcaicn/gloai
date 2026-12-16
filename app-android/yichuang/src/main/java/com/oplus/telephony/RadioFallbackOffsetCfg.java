package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioFallbackOffsetCfg implements Parcelable {
    public static final Parcelable.Creator<RadioFallbackOffsetCfg> CREATOR = new Parcelable.Creator<RadioFallbackOffsetCfg>() { // from class: com.oplus.telephony.RadioFallbackOffsetCfg.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioFallbackOffsetCfg createFromParcel(Parcel in) {
            return new RadioFallbackOffsetCfg(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioFallbackOffsetCfg[] newArray(int size) {
            return new RadioFallbackOffsetCfg[size];
        }
    };
    public int mFallbackOffset;
    public int mFeatureEnable;

    public RadioFallbackOffsetCfg(int featureEnable, int mFallbackOffset) {
        this.mFeatureEnable = featureEnable;
        this.mFallbackOffset = mFallbackOffset;
    }

    protected RadioFallbackOffsetCfg(Parcel in) {
        this.mFeatureEnable = in.readInt();
        this.mFallbackOffset = in.readInt();
    }

    public String toString() {
        return "[" + this.mFeatureEnable + " " + this.mFallbackOffset + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mFeatureEnable);
        parcel.writeInt(this.mFallbackOffset);
    }
}
