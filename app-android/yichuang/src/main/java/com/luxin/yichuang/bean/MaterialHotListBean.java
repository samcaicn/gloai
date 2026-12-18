package com.luxin.yichuang.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.w_.a.b.a;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialHotListBean {
    private List<HotListBean> hotList;
    private List<MaterialTypesBean> materialTypeList;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class HotListBean implements Parcelable {
        public static final Parcelable.Creator<HotListBean> CREATOR = new Parcelable.Creator<HotListBean>() { // from class: com.luxin.yichuang.bean.MaterialHotListBean.HotListBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HotListBean createFromParcel(Parcel parcel) {
                return new HotListBean(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HotListBean[] newArray(int i2) {
                return new HotListBean[i2];
            }
        };
        private String bgBeanJson;
        private String content;
        private long createDate;
        private String describe;
        private String fengmianUrl;
        private String fengmianVoide;
        private String fileSize;
        private List<Foreground> foreList;
        private String forePic;
        private int id;
        private int isHot;
        private String label;
        private List<ListDTO> list;
        private int liveType;
        private int materialTypeId;
        private String name;
        private List<Pendant> pendantList;
        private String picUrl;
        private String picUrlTwo;
        private int pid;
        private String remark;
        private String sketchUrl;
        private int status;
        private String tips;
        private int type;
        private String typeName;
        private long updateDate;
        private String videoUrl;
        private int vip;
        private int wordsTypeId;
        private String yulanVideo;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class Foreground implements Parcelable {
            public static final Parcelable.Creator<Foreground> CREATOR = new Parcelable.Creator<Foreground>() { // from class: com.luxin.yichuang.bean.MaterialHotListBean.HotListBean.Foreground.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public Foreground createFromParcel(Parcel parcel) {
                    return new Foreground(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public Foreground[] newArray(int i2) {
                    return new Foreground[i2];
                }
            };
            private String createDate;
            private Integer downloadCount;
            private Integer foreTypeId;
            private String foreUrl;
            private String foregroundJson;
            private Integer hotSerial;
            private Integer id;
            private Integer isHot;
            private String label;
            private String name;
            private String picUrl;
            private Integer pid;
            private String remark;
            private Integer serial;
            private Integer type;
            private String updateDate;
            private Integer vip;

            public Foreground(Parcel parcel) {
                if (parcel.readByte() == 0) {
                    this.id = null;
                } else {
                    this.id = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readByte() == 0) {
                    this.pid = null;
                } else {
                    this.pid = Integer.valueOf(parcel.readInt());
                }
                this.name = parcel.readString();
                this.picUrl = parcel.readString();
                this.foreUrl = parcel.readString();
                if (parcel.readByte() == 0) {
                    this.vip = null;
                } else {
                    this.vip = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readByte() == 0) {
                    this.isHot = null;
                } else {
                    this.isHot = Integer.valueOf(parcel.readInt());
                }
                this.remark = parcel.readString();
                this.label = parcel.readString();
                if (parcel.readByte() == 0) {
                    this.type = null;
                } else {
                    this.type = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readByte() == 0) {
                    this.foreTypeId = null;
                } else {
                    this.foreTypeId = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readByte() == 0) {
                    this.serial = null;
                } else {
                    this.serial = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readByte() == 0) {
                    this.hotSerial = null;
                } else {
                    this.hotSerial = Integer.valueOf(parcel.readInt());
                }
                this.createDate = parcel.readString();
                this.updateDate = parcel.readString();
                if (parcel.readByte() == 0) {
                    this.downloadCount = null;
                } else {
                    this.downloadCount = Integer.valueOf(parcel.readInt());
                }
                this.foregroundJson = parcel.readString();
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String getCreateDate() {
                return this.createDate;
            }

            public Integer getDownloadCount() {
                return this.downloadCount;
            }

            public Integer getForeTypeId() {
                return this.foreTypeId;
            }

            public String getForeUrl() {
                return this.foreUrl;
            }

            public String getForegroudJson() {
                return this.foregroundJson;
            }

            public Integer getHotSerial() {
                return this.hotSerial;
            }

            public Integer getId() {
                return this.id;
            }

            public Integer getIsHot() {
                return this.isHot;
            }

            public String getLabel() {
                return this.label;
            }

            public String getName() {
                return this.name;
            }

            public String getPicUrl() {
                return this.picUrl;
            }

            public Integer getPid() {
                return this.pid;
            }

            public String getRemark() {
                return this.remark;
            }

            public Integer getSerial() {
                return this.serial;
            }

            public Integer getType() {
                return this.type;
            }

            public String getUpdateDate() {
                return this.updateDate;
            }

            public Integer getVip() {
                return this.vip;
            }

            public void setCreateDate(String str) {
                this.createDate = str;
            }

            public void setDownloadCount(Integer num) {
                this.downloadCount = num;
            }

            public void setForeTypeId(Integer num) {
                this.foreTypeId = num;
            }

            public void setForeUrl(String str) {
                this.foreUrl = str;
            }

            public void setForegroudJson(String str) {
                this.foregroundJson = str;
            }

            public void setHotSerial(Integer num) {
                this.hotSerial = num;
            }

            public void setId(Integer num) {
                this.id = num;
            }

            public void setIsHot(Integer num) {
                this.isHot = num;
            }

            public void setLabel(String str) {
                this.label = str;
            }

            public void setName(String str) {
                this.name = str;
            }

            public void setPicUrl(String str) {
                this.picUrl = str;
            }

            public void setPid(Integer num) {
                this.pid = num;
            }

            public void setRemark(String str) {
                this.remark = str;
            }

            public void setSerial(Integer num) {
                this.serial = num;
            }

            public void setType(Integer num) {
                this.type = num;
            }

            public void setUpdateDate(String str) {
                this.updateDate = str;
            }

            public void setVip(Integer num) {
                this.vip = num;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i2) {
                if (this.id == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.id.intValue());
                }
                if (this.pid == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.pid.intValue());
                }
                parcel.writeString(this.name);
                parcel.writeString(this.picUrl);
                parcel.writeString(this.foreUrl);
                if (this.vip == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.vip.intValue());
                }
                if (this.isHot == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.isHot.intValue());
                }
                parcel.writeString(this.remark);
                parcel.writeString(this.label);
                if (this.type == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.type.intValue());
                }
                if (this.foreTypeId == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.foreTypeId.intValue());
                }
                if (this.serial == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.serial.intValue());
                }
                if (this.hotSerial == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.hotSerial.intValue());
                }
                parcel.writeString(this.createDate);
                parcel.writeString(this.updateDate);
                if (this.downloadCount == null) {
                    parcel.writeByte((byte) 0);
                } else {
                    parcel.writeByte((byte) 1);
                    parcel.writeInt(this.downloadCount.intValue());
                }
                parcel.writeString(this.foregroundJson);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class Pendant implements Parcelable {
            public static final Parcelable.Creator<Pendant> CREATOR = new Parcelable.Creator<Pendant>() { // from class: com.luxin.yichuang.bean.MaterialHotListBean.HotListBean.Pendant.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public Pendant createFromParcel(Parcel parcel) {
                    return new Pendant(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public Pendant[] newArray(int i2) {
                    return new Pendant[i2];
                }
            };
            private String coverUrl;
            private int id;
            private int isShow;
            private int isTop;
            private int klType;
            private String pendantLevel;
            private String pendantName;
            private int playerCount;
            private int playerType;
            private int qlType;
            private int qpType;
            private String url;

            public Pendant(Parcel parcel) {
                this.id = parcel.readInt();
                this.isShow = parcel.readInt();
                this.isTop = parcel.readInt();
                this.pendantName = parcel.readString();
                this.playerCount = parcel.readInt();
                this.playerType = parcel.readInt();
                this.qlType = parcel.readInt();
                this.klType = parcel.readInt();
                this.qpType = parcel.readInt();
                this.url = parcel.readString();
                this.coverUrl = parcel.readString();
                this.pendantLevel = parcel.readString();
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String getCoverUrl() {
                return this.coverUrl;
            }

            public int getId() {
                return this.id;
            }

            public int getIsShow() {
                return this.isShow;
            }

            public int getIsTop() {
                return this.isTop;
            }

            public int getKlType() {
                return this.klType;
            }

            public String getPendantLevel() {
                return this.pendantLevel;
            }

            public String getPendantName() {
                return this.pendantName;
            }

            public int getPlayerCount() {
                if (this.playerCount == 0) {
                    this.playerCount = 1;
                }
                return this.playerCount;
            }

            public int getPlayerType() {
                return this.playerType;
            }

            public int getQlType() {
                return this.qlType;
            }

            public int getQpType() {
                return this.qpType;
            }

            public String getUrl() {
                return this.url;
            }

            public void setCoverUrl(String str) {
                this.coverUrl = str;
            }

            public void setId(int i2) {
                this.id = i2;
            }

            public void setIsShow(int i2) {
                this.isShow = i2;
            }

            public void setIsTop(int i2) {
                this.isTop = i2;
            }

            public void setKlType(int i2) {
                this.klType = i2;
            }

            public void setPendantLevel(String str) {
                this.pendantLevel = str;
            }

            public void setPendantName(String str) {
                this.pendantName = str;
            }

            public void setPlayerCount(int i2) {
                this.playerCount = i2;
            }

            public void setPlayerType(int i2) {
                this.playerType = i2;
            }

            public void setQlType(int i2) {
                this.qlType = i2;
            }

            public void setQpType(int i2) {
                this.qpType = i2;
            }

            public void setUrl(String str) {
                this.url = str;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i2) {
                parcel.writeInt(this.id);
                parcel.writeInt(this.isShow);
                parcel.writeInt(this.isTop);
                parcel.writeString(this.pendantName);
                parcel.writeInt(this.playerCount);
                parcel.writeInt(this.playerType);
                parcel.writeInt(this.qlType);
                parcel.writeInt(this.klType);
                parcel.writeInt(this.qpType);
                parcel.writeString(this.url);
                parcel.writeString(this.coverUrl);
                parcel.writeString(this.pendantLevel);
            }
        }

        public HotListBean() {
        }

        public HotListBean(Parcel parcel) {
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
            this.content = parcel.readString();
            this.materialTypeId = parcel.readInt();
            this.liveType = parcel.readInt();
            this.wordsTypeId = parcel.readInt();
            this.createDate = parcel.readLong();
            this.label = parcel.readString();
            this.pid = parcel.readInt();
            this.status = parcel.readInt();
            this.updateDate = parcel.readLong();
            this.pendantList = parcel.createTypedArrayList(Pendant.CREATOR);
            this.foreList = parcel.createTypedArrayList(Foreground.CREATOR);
            this.bgBeanJson = parcel.readString();
            this.fengmianUrl = parcel.readString();
            this.fengmianVoide = parcel.readString();
            this.describe = parcel.readString();
        }

        private boolean isHaveForePic() {
            if (this.foreList == null) {
                this.foreList = new ArrayList();
            }
            Iterator<Foreground> iterator2 = this.foreList.iterator2();
            while (iterator2.getHasNext()) {
                if (TextUtils.equals(iterator2.next().getForeUrl(), this.forePic)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getBgBeanJson() {
            if (!TextUtils.isEmpty(this.bgBeanJson)) {
                StringBuilder sb = new StringBuilder();
                String str = a.f81384f;
                sb.append(str);
                String str2 = File.separator;
                sb.append(str2);
                sb.append("template_material");
                sb.append(str2);
                String sb2 = sb.toString();
                String str3 = str + str2 + "foreground" + str2;
                String str4 = MyApp.q().getExternalFilesDir("pendant").getAbsolutePath() + str2;
                BgBean bgBean = (BgBean) glide.b(this.bgBeanJson, BgBean.class);
                File file = new File(bgBean.getBgPath());
                String q2 = c.q(bgBean.getDownloadUrl());
                if (!file.isFile() || !bgBean.getBgPath().contains(q2)) {
                    bgBean.setBgPath(sb2 + q2);
                }
                if (bgBean.getProductBeanList() != null && bgBean.getProductBeanList().size() > 0) {
                    for (BgBean.ProductBean productBean : bgBean.getProductBeanList()) {
                        File file2 = new File(productBean.getProductPath());
                        String q3 = c.q(productBean.getDownloadUrl());
                        if (!file2.isFile() || !productBean.getProductPath().contains(q3)) {
                            productBean.setProductPath(str3 + c.q(productBean.getDownloadUrl()));
                        }
                    }
                }
                if (bgBean.getRelevancePendantBeanList() != null && bgBean.getRelevancePendantBeanList().size() > 0) {
                    for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
                        File file3 = new File(relevancePendantBean.getPendantBgPath());
                        String q4 = c.q(relevancePendantBean.getDownloadUrl());
                        if (!file3.isFile() || !relevancePendantBean.getPendantBgPath().contains(q4)) {
                            relevancePendantBean.setPendantBgPath(str4 + c.q(relevancePendantBean.getDownloadUrl()));
                        }
                    }
                }
                this.bgBeanJson = glide.a(bgBean);
            }
            return this.bgBeanJson;
        }

        public String getContent() {
            return this.content;
        }

        public long getCreateDate() {
            return this.createDate;
        }

        public String getDescribe() {
            return this.describe;
        }

        public String getFengmianUrl() {
            return this.fengmianUrl;
        }

        public String getFengmianVoide() {
            return this.fengmianVoide;
        }

        public String getFileSize() {
            return this.fileSize;
        }

        public List<Foreground> getForeList() {
            return new ArrayList();
        }

        public String getForePic() {
            return "";
        }

        public int getId() {
            return this.id;
        }

        public int getIsHot() {
            return this.isHot;
        }

        public String getLabel() {
            return this.label;
        }

        public List<ListDTO> getList() {
            return this.list;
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

        public List<Pendant> getPendantList() {
            return this.pendantList;
        }

        public String getPicUrl() {
            return this.picUrl;
        }

        public String getPicUrlTwo() {
            if (TextUtils.isEmpty(this.picUrlTwo)) {
                this.picUrlTwo = this.picUrl;
            }
            return this.picUrlTwo;
        }

        public int getPid() {
            return this.pid;
        }

        public String getRemark() {
            return this.remark;
        }

        public String getSketchUrl() {
            return this.sketchUrl;
        }

        public int getStatus() {
            return this.status;
        }

        public String getTips() {
            return this.tips;
        }

        public int getType() {
            return this.type;
        }

        public String getTypeName() {
            return this.typeName;
        }

        public long getUpdateDate() {
            return this.updateDate;
        }

        public String getVideoUrl() {
            return this.videoUrl;
        }

        public int getVip() {
            return this.vip;
        }

        public int getWordsTypeId() {
            return this.wordsTypeId;
        }

        public String getYulanVideo() {
            return this.yulanVideo;
        }

        public void setBgBeanJson(String str) {
            this.bgBeanJson = str;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setCreateDate(long j2) {
            this.createDate = j2;
        }

        public void setDescribe(String str) {
            this.describe = str;
        }

        public void setFengmianUrl(String str) {
            this.fengmianUrl = str;
        }

        public void setFengmianVoide(String str) {
            this.fengmianVoide = str;
        }

        public void setFileSize(String str) {
            this.fileSize = str;
        }

        public void setForeList(List<Foreground> list) {
            this.foreList = list;
        }

        public void setForePic(String str) {
            this.forePic = str;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setIsHot(int i2) {
            this.isHot = i2;
        }

        public void setLabel(String str) {
            this.label = str;
        }

        public void setList(List<ListDTO> list) {
            this.list = list;
        }

        public void setLiveType(int i2) {
            this.liveType = i2;
        }

        public void setMaterialTypeId(int i2) {
            this.materialTypeId = i2;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPendantList(List<Pendant> list) {
            this.pendantList = list;
        }

        public void setPicUrl(String str) {
            this.picUrl = str;
        }

        public void setPicUrlTwo(String str) {
            this.picUrlTwo = str;
        }

        public void setPid(int i2) {
            this.pid = i2;
        }

        public void setRemark(String str) {
            this.remark = str;
        }

        public void setSketchUrl(String str) {
            this.sketchUrl = str;
        }

        public void setStatus(int i2) {
            this.status = i2;
        }

        public void setTips(String str) {
            this.tips = str;
        }

        public void setType(int i2) {
            this.type = i2;
        }

        public void setUpdateDate(long j2) {
            this.updateDate = j2;
        }

        public void setVideoUrl(String str) {
            this.videoUrl = str;
        }

        public void setVip(int i2) {
            this.vip = i2;
        }

        public void setWordsTypeId(int i2) {
            this.wordsTypeId = i2;
        }

        public String toString() {
            return "HotListBean{id=" + this.id + ", name='" + this.name + "', picUrlTwo='" + this.picUrlTwo + "', picUrl='" + this.picUrl + "', videoUrl='" + this.videoUrl + "', vip=" + this.vip + ", isHot=" + this.isHot + ", tips=" + this.tips + ", sketchUrl='" + this.sketchUrl + "', fileSize='" + this.fileSize + "', type=" + this.type + ", liveType=" + this.liveType + ", wordsTypeId=" + this.wordsTypeId + ", remark='" + this.remark + "', forePic='" + this.forePic + "', content='" + this.content + "', materialTypeId='" + this.materialTypeId + "'}";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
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
            parcel.writeString(this.content);
            parcel.writeInt(this.materialTypeId);
            parcel.writeInt(this.liveType);
            parcel.writeInt(this.wordsTypeId);
            parcel.writeLong(this.createDate);
            parcel.writeString(this.label);
            parcel.writeInt(this.pid);
            parcel.writeInt(this.status);
            parcel.writeLong(this.updateDate);
            parcel.writeTypedList(this.pendantList);
            parcel.writeTypedList(this.foreList);
            parcel.writeString(this.bgBeanJson);
            parcel.writeString(this.fengmianUrl);
            parcel.writeString(this.fengmianVoide);
            parcel.writeString(this.describe);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class MaterialTypesBean {
        private int id;

        @SerializedName(alternate = {"industryName"}, value = "name")
        private String name;
        private int serial;

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public int getSerial() {
            return this.serial;
        }

        public void setId(int i2) {
            this.id = i2;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setSerial(int i2) {
            this.serial = i2;
        }

        public String toString() {
            return "MaterialTypesBean{id=" + this.id + ", name='" + this.name + "', serial=" + this.serial + '}';
        }
    }

    public List<HotListBean> getHotList() {
        return this.hotList;
    }

    public List<MaterialTypesBean> getMaterialTypeList() {
        return this.materialTypeList;
    }

    public void setHotList(List<HotListBean> list) {
        this.hotList = list;
    }

    public void setMaterialTypeList(List<MaterialTypesBean> list) {
        this.materialTypeList = list;
    }
}
