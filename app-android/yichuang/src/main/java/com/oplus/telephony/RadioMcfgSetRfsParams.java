package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioMcfgSetRfsParams implements Parcelable {
    public static final Parcelable.Creator<RadioMcfgSetRfsParams> CREATOR = new Parcelable.Creator<RadioMcfgSetRfsParams>() { // from class: com.oplus.telephony.RadioMcfgSetRfsParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMcfgSetRfsParams createFromParcel(Parcel in) {
            return new RadioMcfgSetRfsParams(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioMcfgSetRfsParams[] newArray(int size) {
            return new RadioMcfgSetRfsParams[size];
        }
    };
    public int discoverTimerTimeout;
    public String oemHwPathInfo;
    public String oemSwPathInfo;
    public byte retryMbnLoading;
    public byte retryRemoteInaccessible;
    public int rfsParamsVer;
    public String rfsPathDiscover;

    public RadioMcfgSetRfsParams(int rfsParamsVer, int discoverTimerTimeout, byte retryMbnLoading, byte retryRemoteInaccessible, String rfsPathDiscover, String oemHwPathInfo, String oemSwPathInfo) {
        this.rfsParamsVer = rfsParamsVer;
        this.discoverTimerTimeout = discoverTimerTimeout;
        this.retryMbnLoading = retryMbnLoading;
        this.retryRemoteInaccessible = retryRemoteInaccessible;
        this.rfsPathDiscover = rfsPathDiscover;
        this.oemHwPathInfo = oemHwPathInfo;
        this.oemSwPathInfo = oemSwPathInfo;
    }

    protected RadioMcfgSetRfsParams(Parcel in) {
        this.rfsParamsVer = in.readInt();
        this.discoverTimerTimeout = in.readInt();
        this.retryMbnLoading = in.readByte();
        this.retryRemoteInaccessible = in.readByte();
        this.rfsPathDiscover = in.readString();
        this.oemHwPathInfo = in.readString();
        this.oemSwPathInfo = in.readString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioMcfgSetRfsParams{" + this.rfsParamsVer + ", " + this.discoverTimerTimeout + ", " + ((int) this.retryMbnLoading) + ", " + ((int) this.retryRemoteInaccessible) + ", " + this.rfsPathDiscover + ", " + this.oemHwPathInfo + ", " + this.oemSwPathInfo + "}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rfsParamsVer);
        parcel.writeInt(this.discoverTimerTimeout);
        parcel.writeByte(this.retryMbnLoading);
        parcel.writeByte(this.retryRemoteInaccessible);
        parcel.writeString(this.rfsPathDiscover);
        parcel.writeString(this.oemHwPathInfo);
        parcel.writeString(this.oemSwPathInfo);
    }
}
