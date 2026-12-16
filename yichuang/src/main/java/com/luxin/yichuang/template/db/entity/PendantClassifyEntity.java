package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantClassifyEntity implements Parcelable {
    public static final Parcelable.Creator<PendantClassifyEntity> CREATOR = new Parcelable.Creator<PendantClassifyEntity>() { // from class: com.luxin.yichuang.template.db.entity.PendantClassifyEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantClassifyEntity createFromParcel(Parcel parcel) {
            return new PendantClassifyEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantClassifyEntity[] newArray(int i2) {
            return new PendantClassifyEntity[i2];
        }
    };
    private Long id;
    private boolean isSel;
    private boolean isSelAll;
    private long orderTime;
    private String pendantClassifyListIdsJson;
    private String pendantClassifyName;
    private int type;

    public PendantClassifyEntity() {
    }

    public PendantClassifyEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.pendantClassifyName = parcel.readString();
        this.pendantClassifyListIdsJson = parcel.readString();
        this.orderTime = parcel.readLong();
        this.type = parcel.readInt();
    }

    public PendantClassifyEntity(Long l2, String str, String str2, long j2, int i2) {
        this.id = l2;
        this.pendantClassifyName = str;
        this.pendantClassifyListIdsJson = str2;
        this.orderTime = j2;
        this.type = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getId() {
        return this.id;
    }

    public long getOrderTime() {
        return this.orderTime;
    }

    public String getPendantClassifyListIdsJson() {
        return this.pendantClassifyListIdsJson;
    }

    public String getPendantClassifyName() {
        return this.pendantClassifyName;
    }

    public int getType() {
        return this.type;
    }

    public boolean isSel() {
        return this.isSel;
    }

    public boolean isSelAll() {
        return this.isSelAll;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setOrderTime(long j2) {
        this.orderTime = j2;
    }

    public void setPendantClassifyListIdsJson(String str) {
        this.pendantClassifyListIdsJson = str;
    }

    public void setPendantClassifyName(String str) {
        this.pendantClassifyName = str;
    }

    public void setSel(boolean z) {
        this.isSel = z;
    }

    public void setSelAll(boolean z) {
        this.isSelAll = z;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.pendantClassifyName);
        parcel.writeString(this.pendantClassifyListIdsJson);
        parcel.writeLong(this.orderTime);
        parcel.writeInt(this.type);
    }
}
