package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class SettingsLog implements Parcelable {
    public static final Parcelable.Creator<SettingsLog> CREATOR = new Parcelable.Creator<SettingsLog>() { // from class: com.tmobile.echolocate.SettingsLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SettingsLog createFromParcel(Parcel in) {
            return new SettingsLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SettingsLog[] newArray(int size) {
            return new SettingsLog[size];
        }
    };
    private String carrierConfigVersion;
    private Map<String, String> carrierSa5gBandConfig = new ArrayMap();
    private String networkMode;
    private String roaming;
    private String rtt;
    private String rttTranscript;
    private String vonrSetting;
    private String vonrStatus;
    private String wifi;
    private String wifiCalling;

    public SettingsLog() {
    }

    public SettingsLog(String wifiCalling, String wifi, String roaming, String rtt, String rttTranscript, String networkMode) {
        this.wifiCalling = wifiCalling;
        this.wifi = wifi;
        this.roaming = roaming;
        this.rtt = rtt;
        this.rttTranscript = rttTranscript;
        this.networkMode = networkMode;
    }

    protected SettingsLog(Parcel in) {
        this.wifiCalling = in.readString();
        this.wifi = in.readString();
        this.roaming = in.readString();
        this.rtt = in.readString();
        this.rttTranscript = in.readString();
        this.networkMode = in.readString();
        this.carrierConfigVersion = in.readString();
        in.readMap(this.carrierSa5gBandConfig, Map.class.getClassLoader());
        this.vonrSetting = in.readString();
        this.vonrStatus = in.readString();
    }

    public String toString() {
        return "wifiCalling = " + this.wifiCalling + ", wifi = " + this.wifi + ", roaming = " + this.roaming + ", rtt = " + this.rtt + ", rttTranscript = " + this.rttTranscript + ", networkMode = " + this.networkMode + ", carrierConfigVersion = " + this.carrierConfigVersion + ", carrierSa5gBandConfig = " + this.carrierSa5gBandConfig + ", vonrSetting = " + this.vonrSetting + ", vonrStatus = " + this.vonrStatus;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.wifiCalling);
        parcel.writeString(this.wifi);
        parcel.writeString(this.roaming);
        parcel.writeString(this.rtt);
        parcel.writeString(this.rttTranscript);
        parcel.writeString(this.networkMode);
        parcel.writeString(this.carrierConfigVersion);
        parcel.writeMap(this.carrierSa5gBandConfig);
        parcel.writeString(this.vonrSetting);
        parcel.writeString(this.vonrStatus);
    }

    public String getWifiCalling() {
        return this.wifiCalling;
    }

    public void setWifiCalling(String wifiCalling) {
        this.wifiCalling = wifiCalling;
    }

    public String getWifi() {
        return this.wifi;
    }

    public void setWifi(String wifi) {
        this.wifi = wifi;
    }

    public String getRoaming() {
        return this.roaming;
    }

    public void setRoaming(String roaming) {
        this.roaming = roaming;
    }

    public String getRtt() {
        return this.rtt;
    }

    public void setRtt(String rtt) {
        this.rtt = rtt;
    }

    public String getRttTranscript() {
        return this.rttTranscript;
    }

    public void setRttTranscript(String rttTranscript) {
        this.rttTranscript = rttTranscript;
    }

    public String getNetworkMode() {
        return this.networkMode;
    }

    public void setNetworkMode(String networkMode) {
        this.networkMode = networkMode;
    }

    public String getCarrierConfigVersion() {
        return this.carrierConfigVersion;
    }

    public void setCarrierConfigVersion(String ccVersion) {
        this.carrierConfigVersion = ccVersion;
    }

    public Map<String, String> getCarrierSa5gBandConfig() {
        return this.carrierSa5gBandConfig;
    }

    public void setCarrierSa5gBandConfig(Map<String, String> ccSa5gBandConfig) {
        this.carrierSa5gBandConfig = ccSa5gBandConfig;
    }

    public String getVonrSetting() {
        return this.vonrSetting;
    }

    public void setVonrSetting(String vonrSetting) {
        this.vonrSetting = vonrSetting;
    }

    public String getVonrStatus() {
        return this.vonrStatus;
    }

    public void setVonrStatus(String vonrStatus) {
        this.vonrStatus = vonrStatus;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(this.wifiCalling);
        arrayList.add(this.wifi);
        arrayList.add(this.roaming);
        arrayList.add(this.rtt);
        arrayList.add(this.rttTranscript);
        arrayList.add(this.networkMode);
        arrayList.add(this.carrierConfigVersion);
        arrayList.add(String.valueOf(this.carrierSa5gBandConfig));
        arrayList.add(this.vonrSetting);
        arrayList.add(this.vonrStatus);
        return arrayList;
    }
}
