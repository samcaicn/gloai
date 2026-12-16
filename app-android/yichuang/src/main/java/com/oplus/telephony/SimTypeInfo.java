package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SimTypeInfo implements Parcelable {
    public static final Parcelable.Creator<SimTypeInfo> CREATOR = new Parcelable.Creator() { // from class: com.oplus.telephony.SimTypeInfo.1
        @Override // android.os.Parcelable.Creator
        public SimTypeInfo createFromParcel(Parcel in) {
            return new SimTypeInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public SimTypeInfo[] newArray(int size) {
            return new SimTypeInfo[size];
        }
    };
    private static final String TAG = "SimTypeInfoInfo";
    private int mCurrentSimType;
    private int mSupportedSimType;

    public SimTypeInfo(int cSimType, int sSimType) {
        this.mCurrentSimType = cSimType;
        this.mSupportedSimType = sSimType;
    }

    public SimTypeInfo(Parcel in) {
        this.mCurrentSimType = in.readInt();
        this.mSupportedSimType = in.readInt();
    }

    public int getCurrentSimType() {
        return this.mCurrentSimType;
    }

    public int getSupportedSimType() {
        return this.mSupportedSimType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mCurrentSimType);
        out.writeInt(this.mSupportedSimType);
    }

    public String toString() {
        return "SimTypeInfoInfocurrent: " + getCurrentSimType() + "supported: " + getSupportedSimType();
    }
}
