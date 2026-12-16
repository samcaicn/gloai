package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NasDeviceConfigInfo implements Parcelable {
    public static final Parcelable.Creator<NasDeviceConfigInfo> CREATOR = new Parcelable.Creator<NasDeviceConfigInfo>() { // from class: com.oplus.telephony.NasDeviceConfigInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NasDeviceConfigInfo createFromParcel(Parcel in) {
            return new NasDeviceConfigInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NasDeviceConfigInfo[] newArray(int size) {
            return new NasDeviceConfigInfo[size];
        }
    };
    private int mForceHdrscpConfigAt;
    private int mRegForeignNid;
    private int mRegForeignSid;
    private int mRegHomeSid;
    private int mSci;
    private int mScm;

    public NasDeviceConfigInfo(int scm, int sci, int regHomeSid, int regForeignSid, int regForeignNid, int forceHdrscpConfigAt) {
        this.mScm = scm;
        this.mSci = sci;
        this.mRegHomeSid = regHomeSid;
        this.mRegForeignSid = regForeignSid;
        this.mRegForeignNid = regForeignNid;
        this.mForceHdrscpConfigAt = forceHdrscpConfigAt;
    }

    protected NasDeviceConfigInfo(Parcel in) {
        this.mScm = in.readInt();
        this.mSci = in.readInt();
        this.mRegHomeSid = in.readInt();
        this.mRegForeignSid = in.readInt();
        this.mRegForeignNid = in.readInt();
        this.mForceHdrscpConfigAt = in.readInt();
    }

    public int getScm() {
        return this.mScm;
    }

    public int getSci() {
        return this.mSci;
    }

    public int getRegHomeSid() {
        return this.mRegHomeSid;
    }

    public int getRegForeignSid() {
        return this.mRegForeignSid;
    }

    public int getRegForeignNid() {
        return this.mRegForeignNid;
    }

    public int getForceHdrscpConfigAt() {
        return this.mForceHdrscpConfigAt;
    }

    public String toString() {
        return "mScm: " + this.mScm + ", mSci: " + this.mSci + ", mRegHomeSid: " + this.mRegHomeSid + ", mRegForeignSid: " + this.mRegForeignSid + ", mRegForeignNid: " + this.mRegForeignNid + ", mForceHdrscpConfigAt: " + this.mForceHdrscpConfigAt;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mScm);
        parcel.writeInt(this.mSci);
        parcel.writeInt(this.mRegHomeSid);
        parcel.writeInt(this.mRegForeignSid);
        parcel.writeInt(this.mRegForeignNid);
        parcel.writeInt(this.mForceHdrscpConfigAt);
    }
}
