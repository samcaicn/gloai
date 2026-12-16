package com.oplus.telephony;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class RadioNvBackupStat implements Parcelable {
    public static final Parcelable.Creator<RadioNvBackupStat> CREATOR = new Parcelable.Creator<RadioNvBackupStat>() { // from class: com.oplus.telephony.RadioNvBackupStat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNvBackupStat createFromParcel(Parcel in) {
            return new RadioNvBackupStat(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioNvBackupStat[] newArray(int size) {
            return new RadioNvBackupStat[size];
        }
    };
    public static final int UNBACKUP_ITEMS_MAX = 4;
    public int backupCnt;
    public boolean checkResult;
    public byte day;
    public byte month;
    public String nvImgVersion;
    public int totalCnt;
    public int[] unbackupItems;
    public byte year;

    public RadioNvBackupStat(int totalCnt, int backupCnt, int[] unbackupItems, boolean checkResult, byte year, byte month, byte day, String nvImgVersion) {
        this.totalCnt = totalCnt;
        this.backupCnt = backupCnt;
        if (unbackupItems.length > 0) {
            this.unbackupItems = new int[unbackupItems.length];
            for (int i = 0; i < unbackupItems.length; i++) {
                this.unbackupItems[i] = unbackupItems[i];
            }
        } else {
            this.unbackupItems = null;
        }
        this.checkResult = checkResult;
        this.year = year;
        this.month = month;
        this.day = day;
        this.nvImgVersion = nvImgVersion;
    }

    protected RadioNvBackupStat(Parcel in) {
        this.totalCnt = in.readInt();
        this.backupCnt = in.readInt();
        this.unbackupItems = new int[4];
        in.readIntArray(this.unbackupItems);
        this.checkResult = in.readBoolean();
        this.year = in.readByte();
        this.month = in.readByte();
        this.day = in.readByte();
        this.nvImgVersion = in.readString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RadioNvBackupStat{" + this.totalCnt + ", " + this.backupCnt + ", [");
        for (int i = 0; i < 4; i++) {
            sb.append(this.unbackupItems[i] + ", ");
            if (i < 3) {
                sb.append(", ");
            }
        }
        sb.append("], " + this.checkResult + ", " + ((int) this.year) + ", " + ((int) this.month) + ", " + ((int) this.day) + "}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.totalCnt);
        parcel.writeInt(this.backupCnt);
        parcel.writeIntArray(this.unbackupItems);
        parcel.writeBoolean(this.checkResult);
        parcel.writeByte(this.year);
        parcel.writeByte(this.month);
        parcel.writeByte(this.day);
        parcel.writeString(this.nvImgVersion);
    }
}
