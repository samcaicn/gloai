package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ProspectEntity implements Parcelable {
    public static final Parcelable.Creator<ProspectEntity> CREATOR = new Parcelable.Creator<ProspectEntity>() { // from class: com.luxin.yichuang.template.db.entity.ProspectEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProspectEntity createFromParcel(Parcel parcel) {
            return new ProspectEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProspectEntity[] newArray(int i) {
            return new ProspectEntity[i];
        }
    };
    private long createTime;
    private Long id;
    private boolean isCheck;
    private String prospectCoverPath;
    private boolean prospectIsDefault;
    private boolean prospectIsSel;
    private String prospectName;
    private int prospectOrder;
    private int prospectType;
    private String userId;

    public ProspectEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.userId = parcel.readString();
        this.createTime = parcel.readLong();
        this.prospectCoverPath = parcel.readString();
        this.prospectName = parcel.readString();
        this.prospectOrder = parcel.readInt();
        this.prospectIsSel = parcel.readByte() != 0;
        this.prospectType = parcel.readInt();
        this.prospectIsDefault = parcel.readByte() != 0;
        this.isCheck = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public String getProspectCoverPath() {
        return this.prospectCoverPath;
    }

    public boolean getProspectIsDefault() {
        return this.prospectIsDefault;
    }

    public boolean getProspectIsSel() {
        return this.prospectIsSel;
    }

    public String getProspectName() {
        return this.prospectName;
    }

    public int getProspectOrder() {
        return this.prospectOrder;
    }

    public int getProspectType() {
        return this.prospectType;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public boolean isProspectIsDefault() {
        return this.prospectIsDefault;
    }

    public boolean isProspectIsSel() {
        return this.prospectIsSel;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setProspectCoverPath(String str) {
        this.prospectCoverPath = str;
    }

    public void setProspectIsDefault(boolean z) {
        this.prospectIsDefault = z;
    }

    public void setProspectIsSel(boolean z) {
        this.prospectIsSel = z;
    }

    public void setProspectName(String str) {
        this.prospectName = str;
    }

    public void setProspectOrder(int i) {
        this.prospectOrder = i;
    }

    public void setProspectType(int i) {
        this.prospectType = i;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.userId);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.prospectCoverPath);
        parcel.writeString(this.prospectName);
        parcel.writeInt(this.prospectOrder);
        parcel.writeByte(this.prospectIsSel ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.prospectType);
        parcel.writeByte(this.prospectIsDefault ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCheck ? (byte) 1 : (byte) 0);
    }

    public ProspectEntity(Long l, String str, long j, String str2, String str3, int i, boolean z, int i2, boolean z2) {
        this.id = l;
        this.userId = str;
        this.createTime = j;
        this.prospectCoverPath = str2;
        this.prospectName = str3;
        this.prospectOrder = i;
        this.prospectIsSel = z;
        this.prospectType = i2;
        this.prospectIsDefault = z2;
    }

    public ProspectEntity() {
    }
}
