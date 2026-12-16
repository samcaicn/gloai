package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class CdmaPositionInfo implements Parcelable {
    public static final Parcelable.Creator<CdmaPositionInfo> CREATOR = new Parcelable.Creator<CdmaPositionInfo>() { // from class: com.oplus.telephony.CdmaPositionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CdmaPositionInfo createFromParcel(Parcel in) {
            return new CdmaPositionInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CdmaPositionInfo[] newArray(int size) {
            return new CdmaPositionInfo[size];
        }
    };
    private int[] mBaseId;
    private int mCdmaLen;
    private int[] mPilotType;

    public CdmaPositionInfo(int[] pilotType, int[] baseId, int cdmaLen) {
        this.mPilotType = new int[10];
        this.mBaseId = new int[10];
        this.mPilotType = pilotType;
        this.mBaseId = baseId;
        this.mCdmaLen = cdmaLen;
    }

    protected CdmaPositionInfo(Parcel in) {
        this.mPilotType = new int[10];
        this.mBaseId = new int[10];
        this.mCdmaLen = in.readInt();
        for (int i = 0; i < this.mCdmaLen; i++) {
            this.mPilotType[i] = in.readInt();
            this.mBaseId[i] = in.readInt();
        }
    }

    public int[] getPilotType() {
        return this.mPilotType;
    }

    public int[] getBaseId() {
        return this.mBaseId;
    }

    public int getCdmaLength() {
        return this.mCdmaLen;
    }

    public String toString() {
        return "mPilotType: " + this.mPilotType + ", mBaseId: " + this.mBaseId + ", mCdmaLen: " + this.mCdmaLen;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCdmaLen);
        for (int index = 0; index < this.mCdmaLen; index++) {
            parcel.writeInt(this.mPilotType[index]);
            parcel.writeInt(this.mBaseId[index]);
        }
    }
}
