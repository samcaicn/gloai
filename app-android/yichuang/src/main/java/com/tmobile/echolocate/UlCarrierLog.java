package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class UlCarrierLog implements Parcelable {
    public static final Parcelable.Creator<UlCarrierLog> CREATOR = new Parcelable.Creator<UlCarrierLog>() { // from class: com.tmobile.echolocate.UlCarrierLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UlCarrierLog createFromParcel(Parcel in) {
            return new UlCarrierLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UlCarrierLog[] newArray(int size) {
            return new UlCarrierLog[size];
        }
    };
    private int arfcn;
    private String bandNumber;
    private float bandWidth;
    private int isPrimary;
    private String techType;

    public UlCarrierLog() {
        this.techType = "-2";
        this.bandNumber = "-2";
        this.arfcn = -2;
        this.bandWidth = -2.0f;
        this.isPrimary = -2;
    }

    public UlCarrierLog(String techType, String bandNumber, int arfcn, float bandWidth, int isPrimary) {
        this.techType = techType;
        this.bandNumber = bandNumber;
        this.arfcn = arfcn;
        this.bandWidth = bandWidth;
        this.isPrimary = isPrimary;
    }

    protected UlCarrierLog(Parcel in) {
        this.techType = in.readString();
        this.bandNumber = in.readString();
        this.arfcn = in.readInt();
        this.bandWidth = in.readFloat();
        this.isPrimary = in.readInt();
    }

    public String toString() {
        return "techType = " + this.techType + ", bandNumber = " + this.bandNumber + ", arfcn = " + this.arfcn + ", bandWidth = " + this.bandWidth + ", isPrimary = " + this.isPrimary;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.techType);
        parcel.writeString(this.bandNumber);
        parcel.writeInt(this.arfcn);
        parcel.writeFloat(this.bandWidth);
        parcel.writeInt(this.isPrimary);
    }

    public String getTechType() {
        return this.techType;
    }

    public void setTechType(int techType) {
        this.techType = OPDataMetricsUtil.techTypeToEcho(techType);
    }

    public void setTechType(String techType) {
        this.techType = techType;
    }

    public String getBandNumber() {
        return this.bandNumber;
    }

    public void setBandNumber(int rat, String bandNumber) {
        if (rat == 6) {
            this.bandNumber = "n" + bandNumber;
        } else {
            this.bandNumber = bandNumber;
        }
    }

    public void setBandNumber(String bandNumber) {
        this.bandNumber = bandNumber;
    }

    public int getArfcn() {
        return this.arfcn;
    }

    public void setArfcn(int arfcn) {
        this.arfcn = arfcn;
    }

    public float getBandWidth() {
        return this.bandWidth;
    }

    public void setBandWidth(int bandWidth) {
        this.bandWidth = OPDataMetricsUtil.bandWidthToEcho(bandWidth);
    }

    public void setBandWidth(float bandWidth) {
        this.bandWidth = bandWidth;
    }

    public int getIsPrimary() {
        return this.isPrimary;
    }

    public void setIsPrimary(int isPrimary) {
        this.isPrimary = isPrimary;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(this.techType);
        arrayList.add(this.bandNumber);
        arrayList.add(String.valueOf(this.arfcn));
        arrayList.add(String.valueOf(this.bandWidth));
        arrayList.add(String.valueOf(this.isPrimary));
        return arrayList;
    }
}
