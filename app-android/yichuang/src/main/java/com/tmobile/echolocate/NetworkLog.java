package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class NetworkLog implements Parcelable {
    public static final Parcelable.Creator<NetworkLog> CREATOR = new Parcelable.Creator<NetworkLog>() { // from class: com.tmobile.echolocate.NetworkLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkLog createFromParcel(Parcel in) {
            return new NetworkLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NetworkLog[] newArray(int size) {
            return new NetworkLog[size];
        }
    };
    private int endcCapability;
    private int endcConnectionStatus;
    private String mcc;
    private String mnc;

    public NetworkLog() {
    }

    public NetworkLog(String mcc, String mnc, int endcCapability, int endcConnectionStatus) {
        this.endcCapability = endcCapability;
        this.mcc = mcc;
        this.mnc = mnc;
        this.endcConnectionStatus = endcConnectionStatus;
    }

    protected NetworkLog(Parcel in) {
        this.mcc = in.readString();
        this.mnc = in.readString();
        this.endcCapability = in.readInt();
        this.endcConnectionStatus = in.readInt();
    }

    public String toString() {
        return "endcCapability = " + this.endcCapability + ", mcc = " + this.mcc + ", mnc = " + this.mnc + ", endcConnectionStatus = " + this.endcConnectionStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mcc);
        parcel.writeString(this.mnc);
        parcel.writeInt(this.endcCapability);
        parcel.writeInt(this.endcConnectionStatus);
    }

    public String getMcc() {
        return this.mcc;
    }

    public void setMcc(String mcc) {
        this.mcc = mcc;
    }

    public String getMnc() {
        return this.mnc;
    }

    public void setMnc(String mnc) {
        this.mnc = mnc;
    }

    public int getEndcCapability() {
        return this.endcCapability;
    }

    public void setEndcCapability(int endcCapability) {
        this.endcCapability = endcCapability;
    }

    public int getEndcConnectionStatus() {
        return this.endcConnectionStatus;
    }

    public void setEndcConnectionStatus(int endcConnectionStatus) {
        this.endcConnectionStatus = endcConnectionStatus;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(this.mcc);
        arrayList.add(this.mnc);
        arrayList.add(String.valueOf(this.endcCapability));
        arrayList.add(String.valueOf(this.endcConnectionStatus));
        return arrayList;
    }
}
