package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteSignalThresholdInfo implements Parcelable {
    public static final String TT_THRESHOLDS_PROPERTY = "persist.radio.satellite_tt_thresholds";
    public static final String TT_THRESHOLDS_PROP_DEF = "-121, -124, -126, -127, -127";
    int mDelta;
    int mThresh;
    int mThresh2;
    int mThresh3;
    int mThresh4;
    int mThresh5;
    public static final int[] TT_THRESHOLDS_INT_DEF = {-121, -124, -126, -127, -127};
    public static final Parcelable.Creator<SatelliteSignalThresholdInfo> CREATOR = new Parcelable.Creator<SatelliteSignalThresholdInfo>() { // from class: com.oplus.evolution.SatelliteSignalThresholdInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteSignalThresholdInfo createFromParcel(Parcel in) {
            return new SatelliteSignalThresholdInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteSignalThresholdInfo[] newArray(int size) {
            return new SatelliteSignalThresholdInfo[size];
        }
    };

    public SatelliteSignalThresholdInfo(int mDelta, int mThresh, int mThresh2, int mThresh3, int mThresh4, int mThresh5) {
        this.mDelta = mDelta;
        this.mThresh = mThresh;
        this.mThresh2 = mThresh2;
        this.mThresh3 = mThresh3;
        this.mThresh4 = mThresh4;
        this.mThresh5 = mThresh5;
    }

    public SatelliteSignalThresholdInfo(SatelliteSignalThresholdInfo info) {
        this.mDelta = info.mDelta;
        this.mThresh = info.mThresh;
        this.mThresh2 = info.mThresh2;
        this.mThresh3 = info.mThresh3;
        this.mThresh4 = info.mThresh4;
        this.mThresh5 = info.mThresh5;
    }

    protected SatelliteSignalThresholdInfo(Parcel in) {
        this.mDelta = in.readInt();
        this.mThresh = in.readInt();
        this.mThresh2 = in.readInt();
        this.mThresh3 = in.readInt();
        this.mThresh4 = in.readInt();
        this.mThresh5 = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getStability() {
        return super.getStability();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mDelta);
        dest.writeInt(this.mThresh);
        dest.writeInt(this.mThresh2);
        dest.writeInt(this.mThresh3);
        dest.writeInt(this.mThresh4);
        dest.writeInt(this.mThresh5);
    }

    public String toString() {
        return new StringBuffer("SatelliteSignalThresholdInfo").append("mDelta=").append(this.mDelta).append(", mThresh=").append(this.mThresh).append(", mThresh2=").append(this.mThresh2).append(", mThresh3=").append(this.mThresh3).append(", mThresh4=").append(this.mThresh4).append(", mThresh5=").append(this.mThresh5).toString();
    }

    public int getDelta() {
        return this.mDelta;
    }

    public int getThresh() {
        return this.mThresh;
    }

    public int getThresh2() {
        return this.mThresh2;
    }

    public int getThresh3() {
        return this.mThresh3;
    }

    public int getThresh4() {
        return this.mThresh4;
    }

    public int getThresh5() {
        return this.mThresh5;
    }
}
