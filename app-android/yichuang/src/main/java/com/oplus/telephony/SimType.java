package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SimType implements Parcelable {
    public static final Parcelable.Creator<SimType> CREATOR = new Parcelable.Creator() { // from class: com.oplus.telephony.SimType.1
        @Override // android.os.Parcelable.Creator
        public SimType createFromParcel(Parcel in) {
            return new SimType(in);
        }

        @Override // android.os.Parcelable.Creator
        public SimType[] newArray(int size) {
            return new SimType[size];
        }
    };
    public static final int SIM_TYPE_ESIM = 1;
    public static final int SIM_TYPE_ESIM_IUICC = 5;
    public static final int SIM_TYPE_INVALID = -1;
    public static final int SIM_TYPE_IUICC = 2;
    public static final int SIM_TYPE_PHYSICAL = 0;
    public static final int SIM_TYPE_PHYSICAL_ESIM = 3;
    public static final int SIM_TYPE_PHYSICAL_ESIM_IUICC = 6;
    public static final int SIM_TYPE_PHYSICAL_IUICC = 4;
    private static final String TAG = "SimType";
    private int mType;

    public SimType(int val) {
        this.mType = val;
    }

    public SimType(Parcel in) {
        this.mType = in.readInt();
    }

    public int get() {
        return this.mType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mType);
    }

    public String toString() {
        return "SimType: " + get();
    }
}
