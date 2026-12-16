package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioSimOverdueInfo implements Parcelable {
    public static final Parcelable.Creator<RadioSimOverdueInfo> CREATOR = new Parcelable.Creator<RadioSimOverdueInfo>() { // from class: com.oplus.telephony.RadioSimOverdueInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSimOverdueInfo createFromParcel(Parcel in) {
            return new RadioSimOverdueInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioSimOverdueInfo[] newArray(int size) {
            return new RadioSimOverdueInfo[size];
        }
    };
    int overdueApn;
    int overdueStatus;
    int overdueType;

    public RadioSimOverdueInfo() {
    }

    public RadioSimOverdueInfo(Parcel in) {
        this.overdueStatus = in.readInt();
        this.overdueType = in.readInt();
        this.overdueApn = in.readInt();
    }

    public RadioSimOverdueInfo(int overdueStatus, int overdueType, int overdueApn) {
        this.overdueStatus = overdueStatus;
        this.overdueType = overdueType;
        this.overdueApn = overdueApn;
    }

    public int getOverdueStatus() {
        return this.overdueStatus;
    }

    public void setOverdueStatus(int overdueStatus) {
        this.overdueStatus = overdueStatus;
    }

    public int getOverdueType() {
        return this.overdueType;
    }

    public void setOverdueType(int overdueType) {
        this.overdueType = overdueType;
    }

    public int getOverdueApn() {
        return this.overdueApn;
    }

    public void setOverdueApn(int overdueApn) {
        this.overdueApn = overdueApn;
    }

    public RadioSimOverdueInfo overdueStatus(int overdueStatus) {
        setOverdueStatus(overdueStatus);
        return this;
    }

    public RadioSimOverdueInfo overdueType(int overdueType) {
        setOverdueType(overdueType);
        return this;
    }

    public RadioSimOverdueInfo overdueApn(int overdueApn) {
        setOverdueApn(overdueApn);
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RadioSimOverdueInfo)) {
            return false;
        }
        RadioSimOverdueInfo radioSimOverdueInfo = (RadioSimOverdueInfo) o;
        return this.overdueStatus == radioSimOverdueInfo.overdueStatus && this.overdueType == radioSimOverdueInfo.overdueType && this.overdueApn == radioSimOverdueInfo.overdueApn;
    }

    public String toString() {
        return "{ overdueStatus='" + getOverdueStatus() + "', overdueType='" + getOverdueType() + "', overdueApn='" + getOverdueApn() + "'}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.overdueStatus);
        parcel.writeInt(this.overdueType);
        parcel.writeInt(this.overdueApn);
    }
}
