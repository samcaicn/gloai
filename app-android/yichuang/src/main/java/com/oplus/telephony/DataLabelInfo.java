package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class DataLabelInfo implements Parcelable {
    public static final Parcelable.Creator<DataLabelInfo> CREATOR = new Parcelable.Creator<DataLabelInfo>() { // from class: com.oplus.telephony.DataLabelInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataLabelInfo createFromParcel(Parcel in) {
            return new DataLabelInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DataLabelInfo[] newArray(int size) {
            return new DataLabelInfo[size];
        }
    };
    public int mCount;
    public int mId;
    public boolean mStatus;
    public boolean mTimingMode;

    public DataLabelInfo(int id, boolean timeMode, int count, boolean status) {
        this.mId = id;
        this.mTimingMode = timeMode;
        this.mCount = count;
        this.mStatus = status;
    }

    protected DataLabelInfo(Parcel in) {
        this.mId = in.readInt();
        this.mTimingMode = in.readBoolean();
        this.mCount = in.readInt();
        this.mStatus = in.readBoolean();
    }

    public String toString() {
        return "mId=" + this.mId + ", mTimingMode" + this.mTimingMode + ", mCount=" + this.mCount + ", mStatus=" + this.mStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mId);
        parcel.writeBoolean(this.mTimingMode);
        parcel.writeInt(this.mCount);
        parcel.writeBoolean(this.mStatus);
    }
}
