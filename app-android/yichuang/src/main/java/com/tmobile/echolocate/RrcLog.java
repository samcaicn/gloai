package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RrcLog implements Parcelable {
    public static final Parcelable.Creator<RrcLog> CREATOR = new Parcelable.Creator<RrcLog>() { // from class: com.tmobile.echolocate.RrcLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RrcLog createFromParcel(Parcel in) {
            return new RrcLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RrcLog[] newArray(int size) {
            return new RrcLog[size];
        }
    };
    private String lteRrcState;
    private String nrRrcState;

    public RrcLog() {
        this.lteRrcState = "null";
        this.nrRrcState = "null";
    }

    public RrcLog(String lteRrcState, String nrRrcState) {
        this.lteRrcState = lteRrcState;
        this.nrRrcState = nrRrcState;
    }

    protected RrcLog(Parcel in) {
        this.lteRrcState = in.readString();
        this.nrRrcState = in.readString();
    }

    public String toString() {
        return "lteRrcState = " + this.lteRrcState + ", nrRrcState = " + this.nrRrcState;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.lteRrcState);
        parcel.writeString(this.nrRrcState);
    }

    public String getLteRrcState() {
        return this.lteRrcState;
    }

    public void setLteRrcState(String lteRrcState) {
        this.lteRrcState = lteRrcState;
    }

    public String getNrRrcState() {
        return this.nrRrcState;
    }

    public void setNrRrcState(String nrRrcState) {
        this.nrRrcState = nrRrcState;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(this.lteRrcState);
        arrayList.add(this.nrRrcState);
        return arrayList;
    }
}
