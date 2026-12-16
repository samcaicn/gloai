package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioModemHeapInfo implements Parcelable {
    public static final Parcelable.Creator<RadioModemHeapInfo> CREATOR = new Parcelable.Creator<RadioModemHeapInfo>() { // from class: com.oplus.telephony.RadioModemHeapInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioModemHeapInfo createFromParcel(Parcel in) {
            return new RadioModemHeapInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioModemHeapInfo[] newArray(int size) {
            return new RadioModemHeapInfo[size];
        }
    };
    public String mHeapName;
    public int mHeapUsedBytes;
    public int mMaxRequest;
    public int mMaxUsed;
    public RadioModemTaskInfo[] mTaskList;
    public int mTotalBytes;
    public int mUsedBytes;

    public RadioModemHeapInfo(String name, int totalBytes, int usedBytes, int heapUsedBytes, int maxUsed, int maxRequest, RadioModemTaskInfo[] taskList) {
        this.mHeapName = name;
        this.mTotalBytes = totalBytes;
        this.mUsedBytes = usedBytes;
        this.mHeapUsedBytes = heapUsedBytes;
        this.mMaxUsed = maxUsed;
        this.mMaxRequest = maxRequest;
        this.mTaskList = taskList;
    }

    protected RadioModemHeapInfo(Parcel in) {
        this.mHeapName = in.readString();
        this.mTotalBytes = in.readInt();
        this.mUsedBytes = in.readInt();
        this.mHeapUsedBytes = in.readInt();
        this.mMaxUsed = in.readInt();
        this.mMaxRequest = in.readInt();
        this.mTaskList = (RadioModemTaskInfo[]) in.readParcelableArray(RadioModemTaskInfo.class.getClassLoader(), RadioModemTaskInfo.class);
    }

    public String toString() {
        return "mHeapName=" + this.mHeapName + ", mTotalBytes=" + this.mTotalBytes + ", mUsedBytes=" + this.mUsedBytes + ", mHeapUsedBytes=" + this.mHeapUsedBytes + ", mMaxUsed=" + this.mMaxUsed + ", mMaxRequest=" + this.mMaxRequest + ", mTaskList={" + Arrays.toString(this.mTaskList) + "}";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mHeapName);
        parcel.writeInt(this.mTotalBytes);
        parcel.writeInt(this.mUsedBytes);
        parcel.writeInt(this.mHeapUsedBytes);
        parcel.writeInt(this.mMaxUsed);
        parcel.writeInt(this.mMaxRequest);
        parcel.writeParcelableArray(this.mTaskList, i);
    }
}
