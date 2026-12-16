package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NrDcParam implements Parcelable {
    public static final Parcelable.Creator<NrDcParam> CREATOR = new Parcelable.Creator<NrDcParam>() { // from class: com.oplus.telephony.NrDcParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrDcParam createFromParcel(Parcel in) {
            return new NrDcParam(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrDcParam[] newArray(int size) {
            return new NrDcParam[size];
        }
    };
    public int mDcnr;
    public int mEndc;
    public int mSlotId;

    public void update(int mSlotId, int dcnr, int endc) {
        this.mSlotId = mSlotId;
        this.mDcnr = dcnr;
        this.mEndc = endc;
    }

    public NrDcParam() {
        this.mSlotId = 0;
        this.mDcnr = -1;
        this.mEndc = -1;
    }

    protected NrDcParam(Parcel in) {
        this.mSlotId = in.readInt();
        this.mDcnr = in.readInt();
        this.mEndc = in.readInt();
    }

    public String toString() {
        return "mSlotId=" + this.mSlotId + " mDcnr " + this.mDcnr + " mEndc " + this.mEndc;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSlotId);
        parcel.writeInt(this.mDcnr);
        parcel.writeInt(this.mEndc);
    }
}
