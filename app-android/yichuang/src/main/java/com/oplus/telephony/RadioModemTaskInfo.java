package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioModemTaskInfo implements Parcelable {
    public static final Parcelable.Creator<RadioModemTaskInfo> CREATOR = new Parcelable.Creator<RadioModemTaskInfo>() { // from class: com.oplus.telephony.RadioModemTaskInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioModemTaskInfo createFromParcel(Parcel in) {
            return new RadioModemTaskInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioModemTaskInfo[] newArray(int size) {
            return new RadioModemTaskInfo[size];
        }
    };
    public int mCurUsage;
    public int mMaxUsage;
    public String mTaskName;

    public RadioModemTaskInfo(String name, int curUsage, int maxUsage) {
        this.mTaskName = name;
        this.mCurUsage = curUsage;
        this.mMaxUsage = maxUsage;
    }

    protected RadioModemTaskInfo(Parcel in) {
        this.mTaskName = in.readString();
        this.mCurUsage = in.readInt();
        this.mMaxUsage = in.readInt();
    }

    public String toString() {
        return "mTaskName=" + this.mTaskName + ", mCurUsage=" + this.mCurUsage + ", mMaxUsage=" + this.mMaxUsage;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mTaskName);
        parcel.writeInt(this.mCurUsage);
        parcel.writeInt(this.mMaxUsage);
    }
}
