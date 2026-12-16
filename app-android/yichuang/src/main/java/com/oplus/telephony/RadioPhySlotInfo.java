package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPhySlotInfo implements Parcelable {
    public static final Parcelable.Creator<RadioPhySlotInfo> CREATOR = new Parcelable.Creator<RadioPhySlotInfo>() { // from class: com.oplus.telephony.RadioPhySlotInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPhySlotInfo createFromParcel(Parcel in) {
            return new RadioPhySlotInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPhySlotInfo[] newArray(int size) {
            return new RadioPhySlotInfo[size];
        }
    };
    public int mCardState;
    public byte[] mIccid;
    public byte mIccidLen;
    public int mLogicalSlot;
    public int mSlotState;

    public RadioPhySlotInfo(int cardState, int slotState, int logicalSlot, byte iccid_len, byte[] iccid) {
        this.mCardState = cardState;
        this.mSlotState = slotState;
        this.mLogicalSlot = logicalSlot;
        this.mIccidLen = iccid_len;
        this.mIccid = new byte[iccid_len];
        for (int i = 0; i < iccid_len; i++) {
            this.mIccid[i] = iccid[i];
        }
    }

    protected RadioPhySlotInfo(Parcel in) {
        this.mCardState = in.readInt();
        this.mSlotState = in.readInt();
        this.mLogicalSlot = in.readInt();
        this.mIccidLen = in.readByte();
        this.mIccid = new byte[this.mIccidLen];
        in.readByteArray(this.mIccid);
    }

    public String toString() {
        return "mCardState = " + this.mCardState + ", mSlotState = " + this.mSlotState + ", mLogicalSlot = " + this.mLogicalSlot;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCardState);
        parcel.writeInt(this.mSlotState);
        parcel.writeInt(this.mLogicalSlot);
        parcel.writeByte(this.mIccidLen);
        parcel.writeByteArray(this.mIccid);
    }
}
