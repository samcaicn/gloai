package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadForegroundEntity implements Parcelable {
    public static final Parcelable.Creator<DownloadForegroundEntity> CREATOR = new Parcelable.Creator<DownloadForegroundEntity>() { // from class: com.luxin.yichuang.template.db.entity.DownloadForegroundEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadForegroundEntity createFromParcel(Parcel parcel) {
            return new DownloadForegroundEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadForegroundEntity[] newArray(int i2) {
            return new DownloadForegroundEntity[i2];
        }
    };
    private String foregroundJson;
    private Long id;
    private String name;
    private String productPath;
    private long service_id;

    public DownloadForegroundEntity() {
    }

    public DownloadForegroundEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.name = parcel.readString();
        this.foregroundJson = parcel.readString();
        this.service_id = parcel.readLong();
        this.productPath = parcel.readString();
    }

    public DownloadForegroundEntity(Long l2, String str, String str2, long j2, String str3) {
        this.id = l2;
        this.name = str;
        this.foregroundJson = str2;
        this.service_id = j2;
        this.productPath = str3;
    }

    public static Parcelable.Creator<DownloadForegroundEntity> getCREATOR() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getForegroundJson() {
        return this.foregroundJson;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getProductPath() {
        return this.productPath;
    }

    public long getService_id() {
        return this.service_id;
    }

    public void setForegroundJson(String str) {
        this.foregroundJson = str;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProductPath(String str) {
        this.productPath = str;
    }

    public void setService_id(long j2) {
        this.service_id = j2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.name);
        parcel.writeString(this.foregroundJson);
        parcel.writeLong(this.service_id);
        parcel.writeString(this.productPath);
    }
}
