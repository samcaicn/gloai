package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioLpmCfgInfo implements Parcelable {
    public static final Parcelable.Creator<RadioLpmCfgInfo> CREATOR = new Parcelable.Creator<RadioLpmCfgInfo>() { // from class: com.oplus.telephony.RadioLpmCfgInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLpmCfgInfo createFromParcel(Parcel in) {
            return new RadioLpmCfgInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioLpmCfgInfo[] newArray(int size) {
            return new RadioLpmCfgInfo[size];
        }
    };
    int cdmaBSR;
    int limitedBSRMax;
    int limitedBSRT0;
    int oemOosDurationThreshold0;
    int oemOosDurationThreshold1;
    int oemOosDurationThreshold2;
    int oemOosDurationThreshold3;
    int oemOosDurationThreshold4;
    int simOverdueSwitch;

    public RadioLpmCfgInfo() {
    }

    public RadioLpmCfgInfo(Parcel in) {
        this.simOverdueSwitch = in.readInt();
        this.limitedBSRT0 = in.readInt();
        this.limitedBSRMax = in.readInt();
        this.cdmaBSR = in.readInt();
        this.oemOosDurationThreshold0 = in.readInt();
        this.oemOosDurationThreshold1 = in.readInt();
        this.oemOosDurationThreshold2 = in.readInt();
        this.oemOosDurationThreshold3 = in.readInt();
        this.oemOosDurationThreshold4 = in.readInt();
    }

    public RadioLpmCfgInfo(int simOverdueSwitch, int limitedBSRT0, int limitedBSRMax, int cdmaBSR, int oemOosDurationThreshold0, int oemOosDurationThreshold1, int oemOosDurationThreshold2, int oemOosDurationThreshold3, int oemOosDurationThreshold4) {
        this.simOverdueSwitch = simOverdueSwitch;
        this.limitedBSRT0 = limitedBSRT0;
        this.limitedBSRMax = limitedBSRMax;
        this.cdmaBSR = cdmaBSR;
        this.oemOosDurationThreshold0 = oemOosDurationThreshold0;
        this.oemOosDurationThreshold1 = oemOosDurationThreshold1;
        this.oemOosDurationThreshold2 = oemOosDurationThreshold2;
        this.oemOosDurationThreshold3 = oemOosDurationThreshold3;
        this.oemOosDurationThreshold4 = oemOosDurationThreshold4;
    }

    public int getSimOverdueSwitch() {
        return this.simOverdueSwitch;
    }

    public void setSimOverdueSwitch(int simOverdueSwitch) {
        this.simOverdueSwitch = simOverdueSwitch;
    }

    public int getLimitedBSRT0() {
        return this.limitedBSRT0;
    }

    public void setLimitedBSRT0(int limitedBSRT0) {
        this.limitedBSRT0 = limitedBSRT0;
    }

    public int getLimitedBSRMax() {
        return this.limitedBSRMax;
    }

    public void setLimitedBSRMax(int limitedBSRMax) {
        this.limitedBSRMax = limitedBSRMax;
    }

    public int getCdmaBSR() {
        return this.cdmaBSR;
    }

    public void setCdmaBSR(int cdmaBSR) {
        this.cdmaBSR = cdmaBSR;
    }

    public int getOemOosDurationThreshold0() {
        return this.oemOosDurationThreshold0;
    }

    public void setOemOosDurationThreshold0(int oemOosDurationThreshold0) {
        this.oemOosDurationThreshold0 = oemOosDurationThreshold0;
    }

    public int getOemOosDurationThreshold1() {
        return this.oemOosDurationThreshold1;
    }

    public void setOemOosDurationThreshold1(int oemOosDurationThreshold1) {
        this.oemOosDurationThreshold1 = oemOosDurationThreshold1;
    }

    public int getOemOosDurationThreshold2() {
        return this.oemOosDurationThreshold2;
    }

    public void setOemOosDurationThreshold2(int oemOosDurationThreshold2) {
        this.oemOosDurationThreshold2 = oemOosDurationThreshold2;
    }

    public int getOemOosDurationThreshold3() {
        return this.oemOosDurationThreshold3;
    }

    public void setOemOosDurationThreshold3(int oemOosDurationThreshold3) {
        this.oemOosDurationThreshold3 = oemOosDurationThreshold3;
    }

    public int getOemOosDurationThreshold4() {
        return this.oemOosDurationThreshold4;
    }

    public void setOemOosDurationThreshold4(int oemOosDurationThreshold4) {
        this.oemOosDurationThreshold4 = oemOosDurationThreshold4;
    }

    public RadioLpmCfgInfo simOverdueSwitch(int simOverdueSwitch) {
        setSimOverdueSwitch(simOverdueSwitch);
        return this;
    }

    public RadioLpmCfgInfo limitedBSRT0(int limitedBSRT0) {
        setLimitedBSRT0(limitedBSRT0);
        return this;
    }

    public RadioLpmCfgInfo limitedBSRMax(int limitedBSRMax) {
        setLimitedBSRMax(limitedBSRMax);
        return this;
    }

    public RadioLpmCfgInfo cdmaBSR(int cdmaBSR) {
        setCdmaBSR(cdmaBSR);
        return this;
    }

    public RadioLpmCfgInfo oemOosDurationThreshold0(int oemOosDurationThreshold0) {
        setOemOosDurationThreshold0(oemOosDurationThreshold0);
        return this;
    }

    public RadioLpmCfgInfo oemOosDurationThreshold1(int oemOosDurationThreshold1) {
        setOemOosDurationThreshold1(oemOosDurationThreshold1);
        return this;
    }

    public RadioLpmCfgInfo oemOosDurationThreshold2(int oemOosDurationThreshold2) {
        setOemOosDurationThreshold2(oemOosDurationThreshold2);
        return this;
    }

    public RadioLpmCfgInfo oemOosDurationThreshold3(int oemOosDurationThreshold3) {
        setOemOosDurationThreshold3(oemOosDurationThreshold3);
        return this;
    }

    public RadioLpmCfgInfo oemOosDurationThreshold4(int oemOosDurationThreshold4) {
        setOemOosDurationThreshold4(oemOosDurationThreshold4);
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RadioLpmCfgInfo)) {
            return false;
        }
        RadioLpmCfgInfo radioLpmCfgInfo = (RadioLpmCfgInfo) o;
        return this.simOverdueSwitch == radioLpmCfgInfo.simOverdueSwitch && this.limitedBSRT0 == radioLpmCfgInfo.limitedBSRT0 && this.limitedBSRMax == radioLpmCfgInfo.limitedBSRMax && this.cdmaBSR == radioLpmCfgInfo.cdmaBSR && this.oemOosDurationThreshold0 == radioLpmCfgInfo.oemOosDurationThreshold0 && this.oemOosDurationThreshold1 == radioLpmCfgInfo.oemOosDurationThreshold1 && this.oemOosDurationThreshold2 == radioLpmCfgInfo.oemOosDurationThreshold2 && this.oemOosDurationThreshold3 == radioLpmCfgInfo.oemOosDurationThreshold3 && this.oemOosDurationThreshold4 == radioLpmCfgInfo.oemOosDurationThreshold4;
    }

    public String toString() {
        return "{ simOverdueSwitch='" + getSimOverdueSwitch() + "', limitedBSRT0='" + getLimitedBSRT0() + "', limitedBSRMax='" + getLimitedBSRMax() + "', cdmaBSR='" + getCdmaBSR() + "', oemOosDurationThreshold0='" + getOemOosDurationThreshold0() + "', oemOosDurationThreshold1='" + getOemOosDurationThreshold1() + "', oemOosDurationThreshold2='" + getOemOosDurationThreshold2() + "', oemOosDurationThreshold3='" + getOemOosDurationThreshold3() + "', oemOosDurationThreshold4='" + getOemOosDurationThreshold4() + "'}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.simOverdueSwitch);
        parcel.writeInt(this.limitedBSRT0);
        parcel.writeInt(this.limitedBSRMax);
        parcel.writeInt(this.cdmaBSR);
        parcel.writeInt(this.oemOosDurationThreshold0);
        parcel.writeInt(this.oemOosDurationThreshold1);
        parcel.writeInt(this.oemOosDurationThreshold2);
        parcel.writeInt(this.oemOosDurationThreshold3);
        parcel.writeInt(this.oemOosDurationThreshold4);
    }
}
