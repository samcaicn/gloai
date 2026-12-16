package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioMcfgRemoteDiscoverInfo implements Parcelable {
    public static final Parcelable.Creator<RadioMcfgRemoteDiscoverInfo> CREATOR = new Parcelable.Creator<RadioMcfgRemoteDiscoverInfo>() { // from class: com.oplus.telephony.RadioMcfgRemoteDiscoverInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMcfgRemoteDiscoverInfo createFromParcel(Parcel in) {
            return new RadioMcfgRemoteDiscoverInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMcfgRemoteDiscoverInfo[] newArray(int size) {
            return new RadioMcfgRemoteDiscoverInfo[size];
        }
    };
    public int error;
    public int hwMbnDiscoveryInfo;
    public int ind_token;
    public byte ind_token_valid;
    public byte remoteDiscoveryInfoValid;
    public int swMbnDiscoveryInfo;

    public RadioMcfgRemoteDiscoverInfo(int error, byte remoteDiscoveryInfoValid, int hwMbnDiscoveryInfo, int swMbnDiscoveryInfo, byte ind_token_valid, int ind_token) {
        this.error = error;
        this.remoteDiscoveryInfoValid = remoteDiscoveryInfoValid;
        this.hwMbnDiscoveryInfo = hwMbnDiscoveryInfo;
        this.swMbnDiscoveryInfo = swMbnDiscoveryInfo;
        this.ind_token_valid = ind_token_valid;
        this.ind_token = ind_token;
    }

    protected RadioMcfgRemoteDiscoverInfo(Parcel in) {
        this.error = in.readInt();
        this.remoteDiscoveryInfoValid = in.readByte();
        this.hwMbnDiscoveryInfo = in.readInt();
        this.swMbnDiscoveryInfo = in.readInt();
        this.ind_token_valid = in.readByte();
        this.ind_token = in.readInt();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioMcfgRemoteDiscoverInfo{" + this.error + ", " + ((int) this.remoteDiscoveryInfoValid) + ", " + this.hwMbnDiscoveryInfo + ", " + this.swMbnDiscoveryInfo + ", " + ((int) this.ind_token_valid) + ", " + this.ind_token + "}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.error);
        parcel.writeByte(this.remoteDiscoveryInfoValid);
        parcel.writeInt(this.hwMbnDiscoveryInfo);
        parcel.writeInt(this.swMbnDiscoveryInfo);
        parcel.writeByte(this.ind_token_valid);
        parcel.writeInt(this.ind_token);
    }
}
