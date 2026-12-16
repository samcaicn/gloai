package com.luxin.yichuang.bean;

import android.app.slice.Slice;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.luxin.yichuang.bean.MaterialHotListBean;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LiveThemeBean implements Parcelable {
    public static final Parcelable.Creator<LiveThemeBean> CREATOR = new Parcelable.Creator<LiveThemeBean>() { // from class: com.luxin.yichuang.bean.LiveThemeBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveThemeBean createFromParcel(Parcel parcel) {
            return new LiveThemeBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LiveThemeBean[] newArray(int i2) {
            return new LiveThemeBean[i2];
        }
    };
    private int auth;
    private long createDate;
    private String describe;
    private String fileSize;
    private String headImage;
    private int id;
    private boolean isDownloading;
    private boolean isHaveDownloaded;
    private boolean isSel;

    @SerializedName(alternate = {"list1"}, value = Slice.HINT_LIST)
    private List<MaterialHotListBean.HotListBean> list;
    private int liveType;
    private String name;
    private int pay;
    private String picUrl;
    private double price;
    private String remark;
    private int scriptId;
    private int status;

    @SerializedName(alternate = {"topicJson"}, value = "themejson")
    private String themejson;
    private String typeName;
    private String userId;
    private String userName;
    private int vip;
    private String yulanVideo;
    private String zipUrl;

    public LiveThemeBean(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.picUrl = parcel.readString();
        this.zipUrl = parcel.readString();
        this.vip = parcel.readInt();
        this.scriptId = parcel.readInt();
        this.status = parcel.readInt();
        this.auth = parcel.readInt();
        this.fileSize = parcel.readString();
        this.remark = parcel.readString();
        this.list = parcel.createTypedArrayList(MaterialHotListBean.HotListBean.CREATOR);
        this.isSel = parcel.readByte() != 0;
        this.isDownloading = parcel.readByte() != 0;
        this.isHaveDownloaded = parcel.readByte() != 0;
        this.liveType = parcel.readInt();
        this.themejson = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LiveThemeBean liveThemeBean = (LiveThemeBean) obj;
        return this.id == liveThemeBean.id && Objects.equals(this.name, liveThemeBean.name) && Objects.equals(this.zipUrl, liveThemeBean.zipUrl);
    }

    public int getAuth() {
        return this.auth;
    }

    public long getCreateDate() {
        return this.createDate;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getFileSize() {
        return this.fileSize;
    }

    public String getHeadImage() {
        return this.headImage;
    }

    public int getId() {
        return this.id;
    }

    public List<MaterialHotListBean.HotListBean> getList() {
        return this.list;
    }

    public int getLiveType() {
        return this.liveType;
    }

    public String getName() {
        return this.name;
    }

    public int getPay() {
        return this.pay;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public double getPrice() {
        return this.price;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getScriptId() {
        return this.scriptId;
    }

    public int getStatus() {
        return this.status;
    }

    public String getThemejson() {
        return this.themejson;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public int getVip() {
        return this.vip;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public String getZipUrl() {
        return this.zipUrl;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.id), this.name, this.zipUrl);
    }

    public boolean isDownloading() {
        return this.isDownloading;
    }

    public boolean isHaveDownloaded() {
        return this.isHaveDownloaded;
    }

    public boolean isSel() {
        return this.isSel;
    }

    public void setAuth(int i2) {
        this.auth = i2;
    }

    public void setCreateDate(long j2) {
        this.createDate = j2;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
    }

    public void setHaveDownloaded(boolean z) {
        this.isHaveDownloaded = z;
    }

    public void setHeadImage(String str) {
        this.headImage = str;
    }

    public void setId(int i2) {
        this.id = i2;
    }

    public void setList(List<MaterialHotListBean.HotListBean> list) {
        this.list = list;
    }

    public void setLiveType(int i2) {
        this.liveType = i2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPay(int i2) {
        this.pay = i2;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setScriptId(int i2) {
        this.scriptId = i2;
    }

    public void setSel(boolean z) {
        this.isSel = z;
    }

    public void setStatus(int i2) {
        this.status = i2;
    }

    public void setThemejson(String str) {
        this.themejson = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setVip(int i2) {
        this.vip = i2;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
    }

    public void setZipUrl(String str) {
        this.zipUrl = str;
    }

    public String toString() {
        return "LiveThemeBean{id=" + this.id + ", name='" + this.name + "', picUrl='" + this.picUrl + "', zipUrl='" + this.zipUrl + "', vip=" + this.vip + ", scriptId=" + this.scriptId + ", status=" + this.status + ", auth=" + this.auth + ", liveType=" + this.liveType + ", fileSize='" + this.fileSize + "', remark='" + this.remark + "', list=" + ((Object) this.list) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.picUrl);
        parcel.writeString(this.zipUrl);
        parcel.writeInt(this.vip);
        parcel.writeInt(this.scriptId);
        parcel.writeInt(this.status);
        parcel.writeInt(this.auth);
        parcel.writeString(this.fileSize);
        parcel.writeString(this.remark);
        parcel.writeTypedList(this.list);
        parcel.writeByte(this.isSel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isDownloading ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHaveDownloaded ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.liveType);
        parcel.writeString(this.themejson);
    }
}
