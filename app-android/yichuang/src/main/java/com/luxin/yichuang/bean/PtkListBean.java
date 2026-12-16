package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PtkListBean implements Parcelable {
    public static final Parcelable.Creator<PtkListBean> CREATOR = new Parcelable.Creator<PtkListBean>() { // from class: com.luxin.yichuang.bean.PtkListBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PtkListBean createFromParcel(Parcel parcel) {
            return new PtkListBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PtkListBean[] newArray(int i2) {
            return new PtkListBean[i2];
        }
    };
    private Long createDate;
    private String describe;
    private String fengmianPic;
    private String fengmianVoide;
    private int id;
    private String name;
    private int reourceId;
    private int status;
    private int tuijian;
    private int type;
    private int useCount;
    private int vip;
    private int zuijin;

    public PtkListBean(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.createDate = null;
        } else {
            this.createDate = Long.valueOf(parcel.readLong());
        }
        this.fengmianPic = parcel.readString();
        this.fengmianVoide = parcel.readString();
        this.describe = parcel.readString();
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.reourceId = parcel.readInt();
        this.status = parcel.readInt();
        this.tuijian = parcel.readInt();
        this.type = parcel.readInt();
        this.useCount = parcel.readInt();
        this.vip = parcel.readInt();
        this.zuijin = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Long getCreateDate() {
        return this.createDate;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getFengmianPic() {
        return this.fengmianPic;
    }

    public String getFengmianVoide() {
        return this.fengmianVoide;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getReourceId() {
        return this.reourceId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTuijian() {
        return this.tuijian;
    }

    public int getType() {
        return this.type;
    }

    public int getUseCount() {
        return this.useCount;
    }

    public int getVip() {
        return this.vip;
    }

    public int getZuijin() {
        return this.zuijin;
    }

    public void setCreateDate(Long l2) {
        this.createDate = l2;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setFengmianPic(String str) {
        this.fengmianPic = str;
    }

    public void setFengmianVoide(String str) {
        this.fengmianVoide = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setReourceId(int i2) {
        this.reourceId = i2;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setTuijian(int i2) {
        this.tuijian = i2;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public void setUseCount(int i2) {
        this.useCount = i2;
    }

    public void setVip(int i2) {
        this.vip = i2;
    }

    public void setZuijin(int i2) {
        this.zuijin = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.createDate == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.createDate.longValue());
        }
        parcel.writeString(this.fengmianPic);
        parcel.writeString(this.fengmianVoide);
        parcel.writeString(this.describe);
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeInt(this.reourceId);
        parcel.writeInt(this.status);
        parcel.writeInt(this.tuijian);
        parcel.writeInt(this.type);
        parcel.writeInt(this.useCount);
        parcel.writeInt(this.vip);
        parcel.writeInt(this.zuijin);
    }
}
