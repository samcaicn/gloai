package com.sprint.hiddenmenu;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.telephony.NvItems;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioProtInfo implements Parcelable {
    public static final Parcelable.Creator<RadioProtInfo> CREATOR = new Parcelable.Creator<RadioProtInfo>() { // from class: com.sprint.hiddenmenu.RadioProtInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioProtInfo createFromParcel(Parcel in) {
            return new RadioProtInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioProtInfo[] newArray(int size) {
            return new RadioProtInfo[size];
        }
    };
    private static final int PROT_INFO_SECTOR2_MAX = 3;
    private static final int PROT_INFO_SECTOR_MAX = 16;
    public byte almpState;
    public byte atState;
    public int attemptsCount;
    public byte cdmaProtState;
    public byte colorCode;
    public byte connState;
    public int drc;
    public int duration;
    public byte evdoProtState;
    public int failureCount;
    public byte hybridMode;
    public byte idleState;
    public byte initState;
    public int macIndex;
    public byte msgSeq;
    public byte numHo;
    public byte ovhdState;
    public int pn;
    public byte result;
    public byte rupState;
    public byte[] sectorId;
    public byte[] sectorId2;
    public byte sessionState;
    public int successCount;
    public byte transId;

    public RadioProtInfo(byte cdmaProtState, byte evdoProtState, int macIndex, byte[] sectorId, int drc, byte atState, byte sessionState, byte almpState, byte initState, byte idleState, byte connState, byte rupState, byte ovhdState, byte hybridMode, byte transId, byte msgSeq, byte result, int duration, int successCount, int failureCount, int attemptsCount, int pn, byte[] sectorId2, byte colorCode, byte numHo) {
        this.cdmaProtState = cdmaProtState;
        this.evdoProtState = evdoProtState;
        this.macIndex = macIndex;
        this.sectorId = sectorId;
        this.drc = drc;
        this.atState = atState;
        this.sessionState = sessionState;
        this.almpState = almpState;
        this.initState = initState;
        this.idleState = idleState;
        this.connState = connState;
        this.rupState = rupState;
        this.ovhdState = ovhdState;
        this.hybridMode = hybridMode;
        this.transId = transId;
        this.msgSeq = msgSeq;
        this.result = result;
        this.duration = duration;
        this.successCount = successCount;
        this.failureCount = failureCount;
        this.attemptsCount = attemptsCount;
        this.pn = pn;
        this.sectorId2 = sectorId2;
        this.colorCode = colorCode;
        this.numHo = numHo;
    }

    protected RadioProtInfo(Parcel in) {
        this.cdmaProtState = in.readByte();
        this.evdoProtState = in.readByte();
        this.macIndex = in.readInt();
        this.sectorId = in.createByteArray();
        this.drc = in.readInt();
        this.atState = in.readByte();
        this.sessionState = in.readByte();
        this.almpState = in.readByte();
        this.initState = in.readByte();
        this.idleState = in.readByte();
        this.connState = in.readByte();
        this.rupState = in.readByte();
        this.ovhdState = in.readByte();
        this.hybridMode = in.readByte();
        this.transId = in.readByte();
        this.msgSeq = in.readByte();
        this.result = in.readByte();
        this.duration = in.readInt();
        this.successCount = in.readInt();
        this.failureCount = in.readInt();
        this.attemptsCount = in.readInt();
        this.pn = in.readInt();
        this.sectorId2 = in.createByteArray();
        this.colorCode = in.readByte();
        this.numHo = in.readByte();
    }

    private static String byteArrayToHexStr(byte[] byteArray) {
        if (byteArray == null) {
            return null;
        }
        char[] hexArray = "0123456789ABCDEF".toCharArray();
        char[] hexChars = new char[byteArray.length * 2];
        for (int i = 0; i < byteArray.length; i++) {
            int v = byteArray[i] & NvItems.INVALID_NV_INDEX;
            hexChars[i * 2] = hexArray[v >>> 4];
            hexChars[(i * 2) + 1] = hexArray[v & 15];
        }
        return new String(hexChars);
    }

    public String toString() {
        new String();
        String string = "RadioProtInfo{  cdmaProtState: " + ((int) this.cdmaProtState) + " evdoProtState: " + ((int) this.evdoProtState) + " macIndex: " + this.macIndex + " sectorId: " + byteArrayToHexStr(this.sectorId) + " drc: " + this.drc + " atState: " + ((int) this.atState) + " sessionState: " + ((int) this.sessionState) + " almpState: " + ((int) this.almpState) + " initState: " + ((int) this.initState) + " idleState: " + ((int) this.idleState) + " connState: " + ((int) this.connState) + " rupState: " + ((int) this.rupState) + " ovhdState: " + ((int) this.ovhdState) + " hybridMode: " + ((int) this.hybridMode) + " transId: " + ((int) this.transId) + " msgSeq: " + ((int) this.msgSeq) + " result: " + ((int) this.result) + " duration: " + this.duration + " successCount: " + this.successCount + " failureCount: " + this.failureCount + " attemptsCount: " + this.attemptsCount + " pn: " + this.pn + " sectorId2: " + byteArrayToHexStr(this.sectorId2) + " colorCode: " + ((int) this.colorCode) + " numHo: " + ((int) this.numHo) + " }";
        return string;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        out.writeByte(this.cdmaProtState);
        out.writeByte(this.evdoProtState);
        out.writeInt(this.macIndex);
        out.writeByteArray(this.sectorId);
        out.writeInt(this.drc);
        out.writeByte(this.atState);
        out.writeByte(this.sessionState);
        out.writeByte(this.almpState);
        out.writeByte(this.initState);
        out.writeByte(this.idleState);
        out.writeByte(this.connState);
        out.writeByte(this.rupState);
        out.writeByte(this.ovhdState);
        out.writeByte(this.hybridMode);
        out.writeByte(this.transId);
        out.writeByte(this.msgSeq);
        out.writeByte(this.result);
        out.writeInt(this.duration);
        out.writeInt(this.successCount);
        out.writeInt(this.failureCount);
        out.writeInt(this.attemptsCount);
        out.writeInt(this.pn);
        out.writeByteArray(this.sectorId2);
        out.writeByte(this.colorCode);
        out.writeByte(this.numHo);
    }
}
