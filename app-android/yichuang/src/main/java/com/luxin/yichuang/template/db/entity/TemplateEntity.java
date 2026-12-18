package com.luxin.yichuang.template.db.entity;

import android.content.IntentFilter;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.geckox.net.Api;
import glide.w_.a.b.b;
import glide.w_.a.m.a;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateEntity implements Parcelable {
    public static final Parcelable.Creator<TemplateEntity> CREATOR = new Parcelable.Creator<TemplateEntity>() { // from class: com.luxin.yichuang.template.db.entity.TemplateEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TemplateEntity createFromParcel(Parcel parcel) {
            return new TemplateEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TemplateEntity[] newArray(int i2) {
            return new TemplateEntity[i2];
        }
    };
    private int auth;
    private String bgBeanJson;
    private long createTime;
    private String describe;
    private String foreBeanJson;
    private Long id;
    private double iosPrice;
    private int isChangeFull;
    private boolean isCheck;
    private boolean isHide;
    private boolean isShootScene;
    private boolean isYanBo;
    private long loopTime;
    private int loopType;
    private String photoAlbumPath;
    private double price;
    private long recentlyUsedTime;
    private long serviceId;
    private long shineeTime;
    private int templateBgCarouselTime;
    private int templateCarouselMode;
    private boolean templateCarouselSwitch;
    private String templateCoverPath;
    private boolean templateIsDefault;
    private boolean templateIsSel;
    private String templateName;
    private int templateOrder;
    private String templateThumbnailUrl;
    private int templateVideoCarouselMode;
    private int templateVideoCarouselTime;
    private String userId;
    private String yulanVideo;
    private int ztType;

    public TemplateEntity() {
        this.templateBgCarouselTime = 10;
        this.templateVideoCarouselTime = 10;
        this.recentlyUsedTime = -1L;
        setIsYanBo(true);
    }

    public TemplateEntity(Parcel parcel) {
        this.templateBgCarouselTime = 10;
        this.templateVideoCarouselTime = 10;
        this.recentlyUsedTime = -1L;
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.userId = parcel.readString();
        this.createTime = parcel.readLong();
        this.templateCoverPath = parcel.readString();
        this.templateName = parcel.readString();
        this.templateOrder = parcel.readInt();
        this.templateIsSel = parcel.readByte() != 0;
        this.bgBeanJson = parcel.readString();
        this.templateIsDefault = parcel.readByte() != 0;
        this.isCheck = parcel.readByte() != 0;
        this.isHide = parcel.readByte() != 0;
        this.foreBeanJson = parcel.readString();
        this.templateCarouselSwitch = parcel.readByte() != 0;
        this.templateBgCarouselTime = parcel.readInt();
        this.templateVideoCarouselMode = parcel.readInt();
        this.templateVideoCarouselTime = parcel.readInt();
        this.templateCarouselMode = parcel.readInt();
        this.templateThumbnailUrl = parcel.readString();
        this.recentlyUsedTime = parcel.readLong();
        this.isYanBo = parcel.readByte() != 0;
        this.serviceId = parcel.readLong();
        this.isShootScene = parcel.readByte() != 0;
        this.shineeTime = parcel.readLong();
        this.photoAlbumPath = parcel.readString();
        this.isChangeFull = parcel.readInt();
        this.loopTime = parcel.readLong();
        this.loopType = parcel.readInt();
        this.auth = parcel.readInt();
    }

    public TemplateEntity(Long l2, String str, long j2, String str2, String str3, int i2, boolean z, String str4, boolean z2, boolean z3, String str5, boolean z4, int i3, int i4, int i5, int i6, String str6, long j3, boolean z5, long j4, boolean z6, long j5, String str7, int i7, long j6, int i8, int i9) {
        this.templateBgCarouselTime = 10;
        this.templateVideoCarouselTime = 10;
        this.recentlyUsedTime = -1L;
        this.id = l2;
        this.userId = str;
        this.createTime = j2;
        this.templateCoverPath = str2;
        this.templateName = str3;
        this.templateOrder = i2;
        this.templateIsSel = z;
        this.bgBeanJson = str4;
        this.templateIsDefault = z2;
        this.isHide = z3;
        this.foreBeanJson = str5;
        this.templateCarouselSwitch = z4;
        this.templateBgCarouselTime = i3;
        this.templateVideoCarouselMode = i4;
        this.templateVideoCarouselTime = i5;
        this.templateCarouselMode = i6;
        this.templateThumbnailUrl = str6;
        this.recentlyUsedTime = j3;
        this.isYanBo = z5;
        this.serviceId = j4;
        this.isShootScene = z6;
        this.shineeTime = j5;
        this.photoAlbumPath = str7;
        this.isChangeFull = i7;
        this.loopTime = j6;
        this.loopType = i8;
        this.ztType = i9;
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
        TemplateEntity templateEntity = (TemplateEntity) obj;
        return this.createTime == templateEntity.createTime && this.templateOrder == templateEntity.templateOrder && Objects.equals(this.id, templateEntity.id) && Objects.equals(this.templateCoverPath, templateEntity.templateCoverPath) && Objects.equals(this.templateName, templateEntity.templateName);
    }

    public int getAuth() {
        return this.auth;
    }

    public String getBgBeanJson() {
        return this.bgBeanJson;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getDescribe() {
        return this.describe;
    }

    public boolean getFinalIsYanBo() {
        return true;
    }

    public String getForeBeanJson() {
        return this.foreBeanJson;
    }

    public Long getId() {
        return this.id;
    }

    public double getIosPrice() {
        return this.iosPrice;
    }

    public int getIsChangeFull() {
        return this.isChangeFull;
    }

    public boolean getIsHide() {
        return this.isHide;
    }

    public boolean getIsShootScene() {
        return this.isShootScene;
    }

    public boolean getIsYanBo() {
        return true;
    }

    public long getLoopTime() {
        return this.loopTime;
    }

    public int getLoopType() {
        return this.loopType;
    }

    public String getPhotoAlbumPath() {
        return this.photoAlbumPath;
    }

    public double getPrice() {
        return this.price;
    }

    public long getRecentlyUsedTime() {
        return this.recentlyUsedTime;
    }

    public long getServiceId() {
        return this.serviceId;
    }

    public long getShineeTime() {
        return this.shineeTime;
    }

    public int getTemplateBgCarouselTime() {
        return this.templateBgCarouselTime;
    }

    public int getTemplateCarouselMode() {
        return this.templateCarouselMode;
    }

    public boolean getTemplateCarouselSwitch() {
        if (b.x() || b.f81404f) {
            return this.templateCarouselSwitch;
        }
        return false;
    }

    public String getTemplateCoverPath() {
        return this.templateCoverPath;
    }

    public boolean getTemplateIsDefault() {
        return this.templateIsDefault;
    }

    public boolean getTemplateIsSel() {
        return this.templateIsSel;
    }

    public String getTemplateName() {
        if (this.templateName == null) {
            this.templateName = "";
        }
        return this.templateName;
    }

    public int getTemplateOrder() {
        return this.templateOrder;
    }

    public String getTemplateThumbnailUrl() {
        if (!TextUtils.isEmpty(this.templateThumbnailUrl) && this.templateThumbnailUrl.startsWith(IntentFilter.SCHEME_HTTPS)) {
            this.templateThumbnailUrl = this.templateThumbnailUrl.replace(Api.SCHEMA_HTTPS, "http://");
        }
        return this.templateThumbnailUrl;
    }

    public int getTemplateVideoCarouselMode() {
        return this.templateVideoCarouselMode;
    }

    public int getTemplateVideoCarouselTime() {
        return this.templateVideoCarouselTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public int getZtType() {
        return this.ztType;
    }

    public int hashCode() {
        return Objects.hash(this.id, Long.valueOf(this.createTime), this.templateCoverPath, this.templateName, Integer.valueOf(this.templateOrder));
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setAuth(int i2) {
        this.auth = i2;
    }

    public void setBgBeanJson(String str) {
        this.bgBeanJson = str;
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setForeBeanJson(String str) {
        this.foreBeanJson = str;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIosPrice(double d2) {
        this.iosPrice = d2;
    }

    public void setIsChangeFull(int i2) {
        this.isChangeFull = i2;
    }

    public void setIsHide(boolean z) {
        this.isHide = z;
    }

    public void setIsShootScene(boolean z) {
        this.isShootScene = z;
    }

    public void setIsYanBo(boolean z) {
        a.b("aaa", "yanBo：" + z);
        this.isYanBo = z;
    }

    public void setLoopTime(long j2) {
        this.loopTime = j2;
    }

    public void setLoopType(int i2) {
        this.loopType = i2;
    }

    public void setPhotoAlbumPath(String str) {
        this.photoAlbumPath = str;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setRecentlyUsedTime(long j2) {
        this.recentlyUsedTime = j2;
    }

    public void setServiceId(long j2) {
        this.serviceId = j2;
    }

    public void setShineeTime(long j2) {
        this.shineeTime = j2;
    }

    public void setTemplateBgCarouselTime(int i2) {
        this.templateBgCarouselTime = i2;
    }

    public void setTemplateCarouselMode(int i2) {
        this.templateCarouselMode = i2;
    }

    public void setTemplateCarouselSwitch(boolean z) {
        this.templateCarouselSwitch = z;
    }

    public void setTemplateCoverPath(String str) {
        this.templateCoverPath = str;
    }

    public void setTemplateIsDefault(boolean z) {
        this.templateIsDefault = z;
    }

    public void setTemplateIsSel(boolean z) {
        this.templateIsSel = z;
    }

    public void setTemplateName(String str) {
        this.templateName = str.trim();
    }

    public void setTemplateOrder(int i2) {
        this.templateOrder = i2;
    }

    public void setTemplateThumbnailUrl(String str) {
        this.templateThumbnailUrl = str;
    }

    public void setTemplateVideoCarouselMode(int i2) {
        this.templateVideoCarouselMode = i2;
    }

    public void setTemplateVideoCarouselTime(int i2) {
        this.templateVideoCarouselTime = i2;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
    }

    public void setZtType(int i2) {
        this.ztType = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.userId);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.templateCoverPath);
        parcel.writeString(this.templateName);
        parcel.writeInt(this.templateOrder);
        parcel.writeByte(this.templateIsSel ? (byte) 1 : (byte) 0);
        parcel.writeString(this.bgBeanJson);
        parcel.writeByte(this.templateIsDefault ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHide ? (byte) 1 : (byte) 0);
        parcel.writeString(this.foreBeanJson);
        parcel.writeByte(this.templateCarouselSwitch ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.templateBgCarouselTime);
        parcel.writeInt(this.templateVideoCarouselMode);
        parcel.writeInt(this.templateVideoCarouselTime);
        parcel.writeInt(this.templateCarouselMode);
        parcel.writeString(this.templateThumbnailUrl);
        parcel.writeLong(this.recentlyUsedTime);
        parcel.writeByte(this.isYanBo ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.serviceId);
        parcel.writeByte(this.isShootScene ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.shineeTime);
        parcel.writeString(this.photoAlbumPath);
        parcel.writeInt(this.isChangeFull);
        parcel.writeLong(this.loopTime);
        parcel.writeInt(this.loopType);
        parcel.writeInt(this.ztType);
        parcel.writeInt(this.auth);
        parcel.writeDouble(this.price);
        parcel.writeDouble(this.iosPrice);
        parcel.writeString(this.yulanVideo);
        parcel.writeString(this.describe);
    }
}
