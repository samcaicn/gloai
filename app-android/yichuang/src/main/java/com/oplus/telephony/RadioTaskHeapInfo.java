package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioTaskHeapInfo implements Parcelable {
    public static final Parcelable.Creator<RadioTaskHeapInfo> CREATOR = new Parcelable.Creator<RadioTaskHeapInfo>() { // from class: com.oplus.telephony.RadioTaskHeapInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTaskHeapInfo createFromParcel(Parcel in) {
            return new RadioTaskHeapInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioTaskHeapInfo[] newArray(int size) {
            return new RadioTaskHeapInfo[size];
        }
    };
    public int mHeapUsed;
    public String taskName;

    public RadioTaskHeapInfo(String name, int heapUsed) {
        this.taskName = name;
        this.mHeapUsed = heapUsed;
    }

    protected RadioTaskHeapInfo(Parcel in) {
        this.taskName = in.readString();
        this.mHeapUsed = in.readInt();
    }

    public String toString() {
        return "taskName=" + this.taskName + ", mHeapUsed=" + this.mHeapUsed;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.taskName);
        parcel.writeInt(this.mHeapUsed);
    }
}
