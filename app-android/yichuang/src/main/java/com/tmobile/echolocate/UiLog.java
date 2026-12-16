package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class UiLog implements Parcelable {
    public static final Parcelable.Creator<UiLog> CREATOR = new Parcelable.Creator<UiLog>() { // from class: com.tmobile.echolocate.UiLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UiLog createFromParcel(Parcel in) {
            return new UiLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UiLog[] newArray(int size) {
            return new UiLog[size];
        }
    };
    public String networkType;
    public long timestamp;
    public String uiDataTransmission;
    public String uiNetworkType;
    public int uiNumberOfAntennaBars;

    public UiLog() {
    }

    public UiLog(long timestamp, String networkType, String uiNetworkType, String uiDataTransmission, int uiNumberOfAntennaBars) {
        this.timestamp = timestamp;
        this.networkType = networkType;
        this.uiNetworkType = uiNetworkType;
        this.uiDataTransmission = uiDataTransmission;
        this.uiNumberOfAntennaBars = uiNumberOfAntennaBars;
    }

    protected UiLog(Parcel in) {
        this.timestamp = in.readLong();
        this.networkType = in.readString();
        this.uiNetworkType = in.readString();
        this.uiDataTransmission = in.readString();
        this.uiNumberOfAntennaBars = in.readInt();
    }

    public String toString() {
        return "timestamp = " + this.timestamp + ", networkType = " + this.networkType + ", uiNetworkType = " + this.uiNetworkType + ", uiDataTransmission = " + this.uiDataTransmission + ", uiNumberOfAntennaBars = " + this.uiNumberOfAntennaBars;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.timestamp);
        parcel.writeString(this.networkType);
        parcel.writeString(this.uiNetworkType);
        parcel.writeString(this.uiDataTransmission);
        parcel.writeInt(this.uiNumberOfAntennaBars);
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public String getUiNetworkType() {
        return this.uiNetworkType;
    }

    public void setUiNetworkType(String uiNetworkType) {
        this.uiNetworkType = uiNetworkType;
    }

    public String getUiDataTransmission() {
        return this.uiDataTransmission;
    }

    public void setUiDataTransmission(String uiDataTransmission) {
        this.uiDataTransmission = uiDataTransmission;
    }

    public int getUiNumberOfAntennaBars() {
        return this.uiNumberOfAntennaBars;
    }

    public void setUiNumberOfAntennaBars(int uiNumberOfAntennaBars) {
        this.uiNumberOfAntennaBars = uiNumberOfAntennaBars;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(String.valueOf(this.timestamp));
        arrayList.add(this.networkType);
        arrayList.add(this.uiNetworkType);
        arrayList.add(this.uiDataTransmission);
        arrayList.add(String.valueOf(this.uiNumberOfAntennaBars));
        return arrayList;
    }
}
