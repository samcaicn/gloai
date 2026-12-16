package com.tmobile.echolocate;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class DlCarrierLog implements Parcelable {
    public static final Parcelable.Creator<DlCarrierLog> CREATOR = new Parcelable.Creator<DlCarrierLog>() { // from class: com.tmobile.echolocate.DlCarrierLog.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DlCarrierLog createFromParcel(Parcel in) {
            return new DlCarrierLog(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DlCarrierLog[] newArray(int size) {
            return new DlCarrierLog[size];
        }
    };
    private int arfcn;
    private String bandNumber;
    private float bandWidth;
    private long cellId;
    private float csiRsrp;
    private float csiRsrq;
    private float csiRssi;
    private float csiSinr;
    private int isEndcAnchor;
    private int isPrimary;
    private int lac;
    private String modulationType;
    private int numberLayers;
    private int pci;
    private float rscp;
    private float rsrp;
    private float rsrq;
    private float rssi;
    private float sinr;
    private int tac;
    private String techType;
    private int transmissionMode;

    public DlCarrierLog() {
        this.techType = "-2";
        this.bandNumber = "-2";
        this.arfcn = -2;
        this.bandWidth = -2.0f;
        this.isPrimary = -2;
        this.isEndcAnchor = -2;
        this.modulationType = "-2";
        this.transmissionMode = -2;
        this.numberLayers = -2;
        this.cellId = -2L;
        this.pci = -2;
        this.tac = -2;
        this.lac = -2;
        this.rsrp = -999.0f;
        this.rsrq = -999.0f;
        this.rssi = -999.0f;
        this.rscp = -999.0f;
        this.sinr = -999.0f;
        this.csiRsrp = -999.0f;
        this.csiRsrq = -999.0f;
        this.csiRssi = -999.0f;
        this.csiSinr = -999.0f;
    }

    public DlCarrierLog(String techType, String bandNumber, int arfcn, float bandWidth, int isPrimary, int isEndcAnchor, String modulationType, int transmissionMode, int numberLayers, long cellId, int pci, int tac, int lac, float rsrp, float rsrq, float rssi, float rscp, float sinr) {
        this.techType = techType;
        this.bandNumber = bandNumber;
        this.arfcn = arfcn;
        this.bandWidth = bandWidth;
        this.isPrimary = isPrimary;
        this.isEndcAnchor = isEndcAnchor;
        this.modulationType = modulationType;
        this.transmissionMode = transmissionMode;
        this.numberLayers = numberLayers;
        this.cellId = cellId;
        this.pci = pci;
        this.tac = tac;
        this.lac = lac;
        this.rsrp = rsrp;
        this.rsrq = rsrq;
        this.rssi = rssi;
        this.rscp = rscp;
        this.sinr = sinr;
        this.csiRsrp = -999.0f;
        this.csiRsrq = -999.0f;
        this.csiRssi = -999.0f;
        this.csiSinr = -999.0f;
    }

    public DlCarrierLog(String techType, String bandNumber, int arfcn, float bandWidth, int isPrimary, int isEndcAnchor, String modulationType, int transmissionMode, int numberLayers, long cellId, int pci, int tac, int lac, float rsrp, float rsrq, float rssi, float rscp, float sinr, float csiRsrp, float csiRsrq, float csiRssi, float csiSinr) {
        this.techType = techType;
        this.bandNumber = bandNumber;
        this.arfcn = arfcn;
        this.bandWidth = bandWidth;
        this.isPrimary = isPrimary;
        this.isEndcAnchor = isEndcAnchor;
        this.modulationType = modulationType;
        this.transmissionMode = transmissionMode;
        this.numberLayers = numberLayers;
        this.cellId = cellId;
        this.pci = pci;
        this.tac = tac;
        this.lac = lac;
        this.rsrp = rsrp;
        this.rsrq = rsrq;
        this.rssi = rssi;
        this.rscp = rscp;
        this.sinr = sinr;
        this.csiRsrp = csiRsrp;
        this.csiRsrq = csiRsrq;
        this.csiRssi = csiRssi;
        this.csiSinr = csiSinr;
    }

    protected DlCarrierLog(Parcel in) {
        this.techType = in.readString();
        this.bandNumber = in.readString();
        this.arfcn = in.readInt();
        this.bandWidth = in.readFloat();
        this.isPrimary = in.readInt();
        this.isEndcAnchor = in.readInt();
        this.modulationType = in.readString();
        this.transmissionMode = in.readInt();
        this.numberLayers = in.readInt();
        this.cellId = in.readLong();
        this.pci = in.readInt();
        this.tac = in.readInt();
        this.lac = in.readInt();
        this.rsrp = in.readFloat();
        this.rsrq = in.readFloat();
        this.rssi = in.readFloat();
        this.rscp = in.readFloat();
        this.sinr = in.readFloat();
        this.csiRsrp = in.readFloat();
        this.csiRsrq = in.readFloat();
        this.csiRssi = in.readFloat();
        this.csiSinr = in.readFloat();
    }

    public String toString() {
        return "techType = " + this.techType + ", bandNumber = " + this.bandNumber + ", arfcn = " + this.arfcn + ", bandWidth = " + this.bandWidth + ", isPrimary = " + this.isPrimary + ", isEndcAnchor = " + this.isEndcAnchor + ", modulationType = " + this.modulationType + ", transmissionMode = " + this.transmissionMode + ", numberLayers = " + this.numberLayers + ", cellId = " + this.cellId + ", pci = " + this.pci + ", tac = " + this.tac + ", lac = " + this.lac + ", rsrp = " + this.rsrp + ", rsrq = " + this.rsrq + ", rssi = " + this.rssi + ", rscp = " + this.rscp + ", sinr = " + this.sinr + ", csiRsrp = " + this.csiRsrp + ", csiRsrq = " + this.csiRsrq + ", csiRssi = " + this.csiRssi + ", csiSinr = " + this.csiSinr;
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
        parcel.writeInt(this.isEndcAnchor);
        parcel.writeString(this.modulationType);
        parcel.writeInt(this.transmissionMode);
        parcel.writeInt(this.numberLayers);
        parcel.writeLong(this.cellId);
        parcel.writeInt(this.pci);
        parcel.writeInt(this.tac);
        parcel.writeInt(this.lac);
        parcel.writeFloat(this.rsrp);
        parcel.writeFloat(this.rsrq);
        parcel.writeFloat(this.rssi);
        parcel.writeFloat(this.rscp);
        parcel.writeFloat(this.sinr);
        parcel.writeFloat(this.csiRsrp);
        parcel.writeFloat(this.csiRsrq);
        parcel.writeFloat(this.csiRssi);
        parcel.writeFloat(this.csiSinr);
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

    public int getIsEndcAnchor() {
        return this.isEndcAnchor;
    }

    public void setIsEndcAnchor(int isEndcAnchor) {
        this.isEndcAnchor = isEndcAnchor;
    }

    public String getModulationType() {
        return this.modulationType;
    }

    public void setModulationType(int modulationType) {
        this.modulationType = OPDataMetricsUtil.modulationTypeToEcho(modulationType);
    }

    public void setModulationType(String modulationType) {
        this.modulationType = modulationType;
    }

    public int getTransmissionMode() {
        return this.transmissionMode;
    }

    public void setTransmissionMode(int transmissionMode) {
        this.transmissionMode = transmissionMode;
    }

    public int getNumberLayers() {
        return this.numberLayers;
    }

    public void setNumberLayers(int numberLayers) {
        this.numberLayers = numberLayers;
    }

    public long getCellId() {
        return this.cellId;
    }

    public void setCellId(long cellId) {
        this.cellId = cellId;
    }

    public int getPci() {
        return this.pci;
    }

    public void setPci(int pci) {
        this.pci = pci;
    }

    public int getTac() {
        return this.tac;
    }

    public void setTac(int tac) {
        this.tac = tac;
    }

    public int getLac() {
        return this.lac;
    }

    public void setLac(int lac) {
        this.lac = lac;
    }

    public float getRsrp() {
        return this.rsrp;
    }

    public void setRsrp(float rsrp) {
        this.rsrp = rsrp;
    }

    public float getRsrq() {
        return this.rsrq;
    }

    public void setRsrq(float rsrq) {
        this.rsrq = rsrq;
    }

    public float getRssi() {
        return this.rssi;
    }

    public void setRssi(float rssi) {
        this.rssi = rssi;
    }

    public float getRscp() {
        return this.rscp;
    }

    public void setRscp(float rscp) {
        this.rscp = rscp;
    }

    public float getSinr() {
        return this.sinr;
    }

    public void setSinr(float sinr) {
        this.sinr = sinr;
    }

    public float getCsiRsrp() {
        return this.csiRsrp;
    }

    public float getCsiRsrq() {
        return this.csiRsrq;
    }

    public float getCsiRssi() {
        return this.csiRssi;
    }

    public float getCsiSinr() {
        return this.csiSinr;
    }

    public List<String> toStringList() {
        List<String> arrayList = new ArrayList<>();
        arrayList.add(this.techType);
        arrayList.add(this.bandNumber);
        arrayList.add(String.valueOf(this.arfcn));
        arrayList.add(String.valueOf(this.bandWidth));
        arrayList.add(String.valueOf(this.isPrimary));
        arrayList.add(String.valueOf(this.isEndcAnchor));
        arrayList.add(this.modulationType);
        arrayList.add(String.valueOf(this.transmissionMode));
        arrayList.add(String.valueOf(this.numberLayers));
        arrayList.add(String.valueOf(this.cellId));
        arrayList.add(String.valueOf(this.pci));
        arrayList.add(String.valueOf(this.tac));
        arrayList.add(String.valueOf(this.lac));
        arrayList.add(String.valueOf(this.rsrp));
        arrayList.add(String.valueOf(this.rsrq));
        arrayList.add(String.valueOf(this.rssi));
        arrayList.add(String.valueOf(this.rscp));
        arrayList.add(String.valueOf(this.sinr));
        arrayList.add(String.valueOf(this.csiRsrp));
        arrayList.add(String.valueOf(this.csiRsrq));
        arrayList.add(String.valueOf(this.csiRssi));
        arrayList.add(String.valueOf(this.csiSinr));
        return arrayList;
    }
}
