package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioParamConfig implements Parcelable {
    public static final Parcelable.Creator<RadioParamConfig> CREATOR = new Parcelable.Creator<RadioParamConfig>() { // from class: com.oplus.telephony.RadioParamConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioParamConfig createFromParcel(Parcel in) {
            return new RadioParamConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioParamConfig[] newArray(int size) {
            return new RadioParamConfig[size];
        }
    };
    public String mKey;
    public String mValue;

    public RadioParamConfig(String key, String vaule) {
        this.mKey = key;
        this.mValue = vaule;
    }

    protected RadioParamConfig(Parcel in) {
        this.mKey = in.readString();
        this.mValue = in.readString();
    }

    public String toString() {
        return "[" + this.mKey + " " + this.mValue + "]";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mKey);
        parcel.writeString(this.mValue);
    }
}
