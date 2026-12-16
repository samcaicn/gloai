package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioPolicyConfig implements Parcelable {
    public static final Parcelable.Creator<RadioPolicyConfig> CREATOR = new Parcelable.Creator<RadioPolicyConfig>() { // from class: com.oplus.telephony.RadioPolicyConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPolicyConfig createFromParcel(Parcel in) {
            return new RadioPolicyConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPolicyConfig[] newArray(int size) {
            return new RadioPolicyConfig[size];
        }
    };
    public RadioParamConfig config;
    public int msgId;
    public boolean status;

    public RadioPolicyConfig(int msgId, boolean status, RadioParamConfig config) {
        this.msgId = msgId;
        this.status = status;
        this.config = config;
    }

    protected RadioPolicyConfig(Parcel in) {
        this.msgId = in.readInt();
        this.status = in.readBoolean();
        this.config = (RadioParamConfig) in.readParcelable(RadioParamConfig.class.getClassLoader());
    }

    public String toString() {
        return "[" + this.msgId + " " + this.status + " " + this.config + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.msgId);
        parcel.writeBoolean(this.status);
        parcel.writeParcelable(this.config, 0);
    }
}
