package com.luxin.yichuang.template.db.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DownloadedSceneEntity implements Parcelable {
    public static final Parcelable.Creator<DownloadedSceneEntity> CREATOR = new Parcelable.Creator<DownloadedSceneEntity>() { // from class: com.luxin.yichuang.template.db.entity.DownloadedSceneEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadedSceneEntity createFromParcel(Parcel parcel) {
            return new DownloadedSceneEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadedSceneEntity[] newArray(int i) {
            return new DownloadedSceneEntity[i];
        }
    };
    private String bgBeanJson;
    private String fileSize;
    private String forePic;
    private int id;
    private int isHot;
    private int liveType;
    private int materialTypeId;
    private String name;
    private String picUrl;
    private String picUrlTwo;
    private Long pid;
    private String remark;
    private String sketchUrl;
    private String tips;
    private int type;
    private String videoUrl;
    private int vip;

    public DownloadedSceneEntity() {
    }

    public DownloadedSceneEntity(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.pid = null;
        } else {
            this.pid = Long.valueOf(parcel.readLong());
        }
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.picUrl = parcel.readString();
        this.picUrlTwo = parcel.readString();
        this.videoUrl = parcel.readString();
        this.vip = parcel.readInt();
        this.isHot = parcel.readInt();
        this.tips = parcel.readString();
        this.sketchUrl = parcel.readString();
        this.fileSize = parcel.readString();
        this.type = parcel.readInt();
        this.remark = parcel.readString();
        this.forePic = parcel.readString();
        this.bgBeanJson = parcel.readString();
        this.materialTypeId = parcel.readInt();
        this.liveType = parcel.readInt();
    }

    public DownloadedSceneEntity(Long l, int i, String str, String str2, String str3, String str4, int i2, int i3, String str5, String str6, String str7, int i4, String str8, String str9, int i5, int i6, String str10) {
        this.pid = l;
        this.id = i;
        this.name = str;
        this.picUrl = str2;
        this.picUrlTwo = str3;
        this.videoUrl = str4;
        this.vip = i2;
        this.isHot = i3;
        this.tips = str5;
        this.sketchUrl = str6;
        this.fileSize = str7;
        this.type = i4;
        this.remark = str8;
        this.forePic = str9;
        this.materialTypeId = i5;
        this.liveType = i6;
        this.bgBeanJson = str10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBgBeanJson() {
        return this.bgBeanJson;
    }

    public String getFileSize() {
        return this.fileSize;
    }

    public String getForePic() {
        return this.forePic;
    }

    public int getId() {
        return this.id;
    }

    public int getIsHot() {
        return this.isHot;
    }

    public int getLiveType() {
        return this.liveType;
    }

    public int getMaterialTypeId() {
        return this.materialTypeId;
    }

    public String getName() {
        return this.name;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public String getPicUrlTwo() {
        return this.picUrlTwo;
    }

    public Long getPid() {
        return this.pid;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getSketchUrl() {
        return this.sketchUrl;
    }

    public String getTips() {
        return this.tips;
    }

    public int getType() {
        return this.type;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public int getVip() {
        return this.vip;
    }

    public void setBgBeanJson(String str) {
        this.bgBeanJson = str;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
    }

    public void setForePic(String str) {
        this.forePic = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public void setLiveType(int i) {
        this.liveType = i;
    }

    public void setMaterialTypeId(int i) {
        this.materialTypeId = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public void setPicUrlTwo(String str) {
        this.picUrlTwo = str;
    }

    public void setPid(Long l) {
        this.pid = l;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setSketchUrl(String str) {
        this.sketchUrl = str;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public void setVip(int i) {
        this.vip = i;
    }

    public String toString() {
        return "DownloadedSceneEntity{pid=" + this.pid + ", id=" + this.id + ", name='" + this.name + "', picUrl='" + this.picUrl + "', picUrlTwo='" + this.picUrlTwo + "', videoUrl='" + this.videoUrl + "', vip=" + this.vip + ", isHot=" + this.isHot + ", tips='" + this.tips + "', sketchUrl='" + this.sketchUrl + "', fileSize='" + this.fileSize + "', type=" + this.type + ", remark='" + this.remark + "', forePic='" + this.forePic + "', materialTypeId=" + this.materialTypeId + ", liveType=" + this.liveType + ", bgBeanJson='" + this.bgBeanJson + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.pid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.pid.longValue());
        }
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.picUrl);
        parcel.writeString(this.picUrlTwo);
        parcel.writeString(this.videoUrl);
        parcel.writeInt(this.vip);
        parcel.writeInt(this.isHot);
        parcel.writeString(this.tips);
        parcel.writeString(this.sketchUrl);
        parcel.writeString(this.fileSize);
        parcel.writeInt(this.type);
        parcel.writeString(this.remark);
        parcel.writeString(this.forePic);
        parcel.writeInt(this.materialTypeId);
        parcel.writeInt(this.liveType);
        parcel.writeString(this.bgBeanJson);
    }
}
