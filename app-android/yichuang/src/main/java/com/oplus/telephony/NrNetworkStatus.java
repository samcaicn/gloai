package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NrNetworkStatus implements Parcelable {
    public static final Parcelable.Creator<NrNetworkStatus> CREATOR = new Parcelable.Creator<NrNetworkStatus>() { // from class: com.oplus.telephony.NrNetworkStatus.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrNetworkStatus createFromParcel(Parcel in) {
            return new NrNetworkStatus(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NrNetworkStatus[] newArray(int size) {
            return new NrNetworkStatus[size];
        }
    };
    public boolean mEnableStatus;
    public int mSlotId;
    public int mStatus;

    public void update(int mSlotId, int status, boolean enableStatus) {
        this.mSlotId = mSlotId;
        this.mStatus = status;
        this.mEnableStatus = enableStatus;
    }

    public NrNetworkStatus(int mSlotId, int status, boolean enableStatus) {
        this.mSlotId = mSlotId;
        this.mStatus = status;
        this.mEnableStatus = enableStatus;
    }

    protected NrNetworkStatus(Parcel in) {
        this.mSlotId = in.readInt();
        this.mStatus = in.readInt();
        this.mEnableStatus = in.readBoolean();
    }

    public String toString() {
        return "mSlotId=" + this.mSlotId + " mStatus " + this.mStatus + " mEnableStatus " + this.mEnableStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSlotId);
        parcel.writeInt(this.mStatus);
        parcel.writeBoolean(this.mEnableStatus);
    }
}
