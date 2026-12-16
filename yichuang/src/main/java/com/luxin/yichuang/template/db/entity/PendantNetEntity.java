package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantNetEntity implements Parcelable {
    public static final Parcelable.Creator<PendantNetEntity> CREATOR = new Parcelable.Creator<PendantNetEntity>() { // from class: com.luxin.yichuang.template.db.entity.PendantNetEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantNetEntity createFromParcel(Parcel parcel) {
            return new PendantNetEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantNetEntity[] newArray(int i2) {
            return new PendantNetEntity[i2];
        }
    };
    private Long id;
    private int pendantId;
    private String pendantJson;
    private String pendantName;

    public PendantNetEntity() {
    }

    public PendantNetEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.pendantId = parcel.readInt();
        this.pendantName = parcel.readString();
        this.pendantJson = parcel.readString();
    }

    public PendantNetEntity(Long l2, int i2, String str, String str2) {
        this.id = l2;
        this.pendantId = i2;
        this.pendantName = str;
        this.pendantJson = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getId() {
        return this.id;
    }

    public int getPendantId() {
        return this.pendantId;
    }

    public String getPendantJson() {
        return this.pendantJson;
    }

    public String getPendantName() {
        return this.pendantName;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setPendantId(int i2) {
        this.pendantId = i2;
    }

    public void setPendantJson(String str) {
        this.pendantJson = str;
    }

    public void setPendantName(String str) {
        this.pendantName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeInt(this.pendantId);
        parcel.writeString(this.pendantName);
        parcel.writeString(this.pendantJson);
    }
}
