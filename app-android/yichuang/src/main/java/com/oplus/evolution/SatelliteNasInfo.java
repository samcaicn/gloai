package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SatelliteNasInfo implements Parcelable {
    public static final Parcelable.Creator<SatelliteNasInfo> CREATOR = new Parcelable.Creator<SatelliteNasInfo>() { // from class: com.oplus.evolution.SatelliteNasInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteNasInfo createFromParcel(Parcel in) {
            return new SatelliteNasInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SatelliteNasInfo[] newArray(int size) {
            return new SatelliteNasInfo[size];
        }
    };
    public static final int NAS_INFO_TYPE_CALL = 1;
    public static final int NAS_INFO_TYPE_OOS = 3;
    public static final int NAS_INFO_TYPE_SMS = 2;
    public static final int NAS_INFO_TYPE_UNKNOWN = 0;
    private int mArg1;
    private int mArg2;
    private int mNasType;
    private String mProcessDesc;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public @interface SatelliteNasType {
    }

    public SatelliteNasInfo(int nasType, int arg1, int arg2, String processDesc) {
        this.mProcessDesc = "";
        this.mNasType = nasType;
        this.mArg1 = arg1;
        this.mArg2 = arg2;
        this.mProcessDesc = processDesc;
    }

    public SatelliteNasInfo(SatelliteNasInfo info) {
        this.mProcessDesc = "";
        this.mNasType = info.mNasType;
        this.mArg1 = info.mArg1;
        this.mArg2 = info.mArg2;
        this.mProcessDesc = info.mProcessDesc;
    }

    protected SatelliteNasInfo(Parcel in) {
        this.mProcessDesc = "";
        this.mNasType = in.readInt();
        this.mArg1 = in.readInt();
        this.mArg2 = in.readInt();
        this.mProcessDesc = in.readString();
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
        dest.writeInt(this.mNasType);
        dest.writeInt(this.mArg1);
        dest.writeInt(this.mArg2);
        dest.writeString(this.mProcessDesc);
    }

    public int getNasType() {
        return this.mNasType;
    }

    public int getArg1() {
        return this.mArg1;
    }

    public int getArg2() {
        return this.mArg2;
    }

    public String getProcessDesc() {
        return this.mProcessDesc;
    }

    public String toString() {
        return "SatelliteNasInfo [type=" + this.mNasType + ", arg1=" + this.mArg1 + ", arg2=" + this.mArg2 + ", desc=" + this.mProcessDesc + "]";
    }
}
