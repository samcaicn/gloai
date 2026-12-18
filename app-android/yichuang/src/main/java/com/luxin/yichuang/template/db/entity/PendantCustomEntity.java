package com.luxin.yichuang.template.db.entity;

import android.content.IntentFilter;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.geckox.net.Api;
import glide.w_.a.m.a;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantCustomEntity implements Parcelable {
    public static final Parcelable.Creator<PendantCustomEntity> CREATOR = new Parcelable.Creator<PendantCustomEntity>() { // from class: com.luxin.yichuang.template.db.entity.PendantCustomEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantCustomEntity createFromParcel(Parcel parcel) {
            return new PendantCustomEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PendantCustomEntity[] newArray(int i2) {
            return new PendantCustomEntity[i2];
        }
    };
    private int alpha;
    private float centerPositionX;
    private float centerPositionY;
    private int chromaticAberration;
    private String coverUrl;
    private long createTime;
    private long delayShowTime;
    private String describe;
    private String downloadUrl;
    private Long id;
    private double iosPrice;
    private boolean isAddSel;
    private boolean isAutoPlay;
    private boolean isCustom;
    private boolean isFullScreen;
    private boolean isOpenVoice;
    private boolean isPickGreen;
    private boolean isPlay;
    private boolean isRecentUse;
    private boolean isRelevance;
    private boolean isSel;
    private boolean isSetBottom;
    private boolean isTieZhi;
    private boolean isVideo;
    private int ktColorType;
    private int maxYz;
    private String pendantBgPath;
    private float pendantHeight;
    private int pendantId;
    private String pendantName;
    private int pendantOrder;
    private float pendantRotation;
    private float pendantWidth;
    private int playType;
    private double price;
    private int progress;
    private long recentUseTime;
    private float screenHeight;
    private float screenWidth;
    private long serviceId;
    private int strength;
    private String svgaAudioPath;
    private String thumbnailUrl;
    private String tier;
    private long time;
    private String transitionsSel;
    private long transitionsTime;
    private String userId;
    private long videoTime;
    private Integer voiceNum;
    private String yulanVideo;

    public PendantCustomEntity() {
        this.playType = 1;
        this.isAutoPlay = true;
        this.thumbnailUrl = "";
        this.strength = 30;
        this.chromaticAberration = 60;
        this.coverUrl = "";
        this.voiceNum = 50;
        this.transitionsTime = 1000L;
        this.transitionsSel = "no_animation";
        this.downloadUrl = "";
        this.screenWidth = 0.0f;
        this.screenHeight = 0.0f;
        this.serviceId = 0L;
        this.maxYz = 0;
        this.delayShowTime = 0L;
        this.alpha = 0;
        this.svgaAudioPath = "";
    }

    public PendantCustomEntity(Parcel parcel) {
        this.playType = 1;
        this.isAutoPlay = true;
        this.thumbnailUrl = "";
        this.strength = 30;
        this.chromaticAberration = 60;
        this.coverUrl = "";
        this.voiceNum = 50;
        this.transitionsTime = 1000L;
        this.transitionsSel = "no_animation";
        this.downloadUrl = "";
        this.screenWidth = 0.0f;
        this.screenHeight = 0.0f;
        this.serviceId = 0L;
        this.maxYz = 0;
        this.delayShowTime = 0L;
        this.alpha = 0;
        this.svgaAudioPath = "";
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.userId = parcel.readString();
        this.createTime = parcel.readLong();
        this.pendantBgPath = parcel.readString();
        this.pendantName = parcel.readString();
        this.pendantId = parcel.readInt();
        this.isCustom = parcel.readByte() != 0;
        this.centerPositionX = parcel.readFloat();
        this.centerPositionY = parcel.readFloat();
        this.pendantWidth = parcel.readFloat();
        this.pendantHeight = parcel.readFloat();
        this.pendantRotation = parcel.readFloat();
        this.pendantOrder = parcel.readInt();
        this.isFullScreen = parcel.readByte() != 0;
        this.isPickGreen = parcel.readByte() != 0;
        this.isRecentUse = parcel.readByte() != 0;
        this.recentUseTime = parcel.readLong();
        this.isSetBottom = parcel.readByte() != 0;
        this.playType = parcel.readInt();
        this.isAutoPlay = parcel.readByte() != 0;
        this.thumbnailUrl = parcel.readString();
        this.strength = parcel.readInt();
        this.chromaticAberration = parcel.readInt();
        this.videoTime = parcel.readLong();
        this.isVideo = parcel.readByte() != 0;
        this.isOpenVoice = parcel.readByte() != 0;
        this.ktColorType = parcel.readInt();
        this.coverUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.voiceNum = null;
        } else {
            this.voiceNum = Integer.valueOf(parcel.readInt());
        }
        this.transitionsTime = parcel.readLong();
        this.transitionsSel = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.svgaAudioPath = parcel.readString();
        this.screenWidth = parcel.readFloat();
        this.screenHeight = parcel.readFloat();
        this.serviceId = parcel.readLong();
        this.isSel = parcel.readByte() != 0;
        this.isAddSel = parcel.readByte() != 0;
        this.isRelevance = parcel.readByte() != 0;
        this.isTieZhi = parcel.readByte() != 0;
        this.isPlay = parcel.readByte() != 0;
        this.progress = parcel.readInt();
        this.tier = parcel.readString();
        this.maxYz = parcel.readInt();
        this.delayShowTime = parcel.readLong();
        this.alpha = parcel.readInt();
    }

    public PendantCustomEntity(Long l2, String str, long j2, String str2, String str3, int i2, boolean z, float f2, float f3, float f4, float f5, float f6, int i3, boolean z2, boolean z3, boolean z4, long j3, boolean z5, int i4, boolean z6, String str4, int i5, int i6, long j4, boolean z7, boolean z8, int i7, String str5, Integer num, long j5, String str6, String str7, float f7, float f8, long j6, int i8, long j7, int i9, String str8) {
        this.playType = 1;
        this.isAutoPlay = true;
        this.thumbnailUrl = "";
        this.strength = 30;
        this.chromaticAberration = 60;
        this.coverUrl = "";
        this.voiceNum = 50;
        this.transitionsTime = 1000L;
        this.transitionsSel = "no_animation";
        this.downloadUrl = "";
        this.screenWidth = 0.0f;
        this.screenHeight = 0.0f;
        this.serviceId = 0L;
        this.maxYz = 0;
        this.delayShowTime = 0L;
        this.alpha = 0;
        this.svgaAudioPath = "";
        this.id = l2;
        this.userId = str;
        this.createTime = j2;
        this.pendantBgPath = str2;
        this.pendantName = str3;
        this.pendantId = i2;
        this.isCustom = z;
        this.centerPositionX = f2;
        this.centerPositionY = f3;
        this.pendantWidth = f4;
        this.pendantHeight = f5;
        this.pendantRotation = f6;
        this.pendantOrder = i3;
        this.isFullScreen = z2;
        this.isPickGreen = z3;
        this.isRecentUse = z4;
        this.recentUseTime = j3;
        this.isSetBottom = z5;
        this.playType = i4;
        this.isAutoPlay = z6;
        this.thumbnailUrl = str4;
        this.strength = i5;
        this.chromaticAberration = i6;
        this.videoTime = j4;
        this.isVideo = z7;
        this.isOpenVoice = z8;
        this.ktColorType = i7;
        this.coverUrl = str5;
        this.voiceNum = num;
        this.transitionsTime = j5;
        this.transitionsSel = str6;
        this.downloadUrl = str7;
        this.screenWidth = f7;
        this.screenHeight = f8;
        this.serviceId = j6;
        this.maxYz = i8;
        this.delayShowTime = j7;
        this.alpha = i9;
        this.svgaAudioPath = str8;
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
        PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) obj;
        return this.createTime == pendantCustomEntity.createTime && Objects.equals(this.id, pendantCustomEntity.id) && Objects.equals(this.pendantBgPath, pendantCustomEntity.pendantBgPath);
    }

    public int getAlpha() {
        return this.alpha;
    }

    public float getAlphaFloat() {
        return 1.0f - (this.alpha + (-10) >= 0 ? (r0 - 10) / 100.0f : 0.0f);
    }

    public int getAlphaUse() {
        return this.alpha - 10;
    }

    public float getCenterPositionX() {
        return this.centerPositionX;
    }

    public float getCenterPositionY() {
        return this.centerPositionY;
    }

    public int getChromaticAberration() {
        return this.chromaticAberration;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getDelayShowTime() {
        return this.delayShowTime;
    }

    public long getDelayShowTimeUse() {
        return this.delayShowTime;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public Long getId() {
        return this.id;
    }

    public double getIosPrice() {
        return this.iosPrice;
    }

    public boolean getIsAutoPlay() {
        return this.isAutoPlay;
    }

    public boolean getIsCustom() {
        return this.isCustom;
    }

    public boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    public boolean getIsOpenVoice() {
        return this.isOpenVoice;
    }

    public boolean getIsPickGreen() {
        return this.isPickGreen;
    }

    public boolean getIsRecentUse() {
        return this.isRecentUse;
    }

    public boolean getIsSetBottom() {
        return this.isSetBottom;
    }

    public boolean getIsVideo() {
        return this.isVideo;
    }

    public int getKtColorType() {
        return this.ktColorType;
    }

    public int getMaxYz() {
        if (this.maxYz == 0) {
            this.maxYz = 210;
        }
        a.b("aaat", "maxYz:" + this.maxYz);
        return this.maxYz;
    }

    public String getPendantBgPath() {
        return this.pendantBgPath;
    }

    public float getPendantHeight() {
        return this.pendantHeight;
    }

    public int getPendantId() {
        return this.pendantId;
    }

    public String getPendantName() {
        return this.pendantName;
    }

    public int getPendantOrder() {
        return this.pendantOrder;
    }

    public float getPendantRotation() {
        return this.pendantRotation;
    }

    public float getPendantWidth() {
        return this.pendantWidth;
    }

    public int getPlayType() {
        return this.playType;
    }

    public double getPrice() {
        return this.price;
    }

    public int getProgress() {
        return this.progress;
    }

    public long getRecentUseTime() {
        return this.recentUseTime;
    }

    public float getScreenHeight() {
        return this.screenHeight;
    }

    public float getScreenWidth() {
        return this.screenWidth;
    }

    public long getServiceId() {
        return this.serviceId;
    }

    public int getStrength() {
        return this.strength;
    }

    public String getSvgaAudioPath() {
        return this.svgaAudioPath;
    }

    public String getThumbnailUrl() {
        if (!TextUtils.isEmpty(this.thumbnailUrl) && this.thumbnailUrl.startsWith(IntentFilter.SCHEME_HTTPS)) {
            this.thumbnailUrl = this.thumbnailUrl.replace(Api.SCHEMA_HTTPS, "http://");
        }
        if (!TextUtils.isEmpty(this.thumbnailUrl) && this.thumbnailUrl.toLowerCase().endsWith(".svga")) {
            this.thumbnailUrl = "";
        }
        return this.thumbnailUrl;
    }

    public String getTier() {
        if (this.tier == null) {
            this.tier = "";
        }
        return this.tier;
    }

    public long getTime() {
        return this.time;
    }

    public String getTransitionsSel() {
        if (TextUtils.isEmpty(this.transitionsSel)) {
            this.transitionsSel = "no_animation";
        }
        return this.transitionsSel;
    }

    public long getTransitionsTime() {
        return this.transitionsTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public long getVideoTime() {
        return this.videoTime;
    }

    public Integer getVoiceNum() {
        if (this.voiceNum == null) {
            this.voiceNum = 100;
        }
        return this.voiceNum;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public int hashCode() {
        return Objects.hash(this.id, Long.valueOf(this.createTime), this.pendantBgPath);
    }

    public boolean isAddSel() {
        return this.isAddSel;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public boolean isRelevance() {
        return this.isRelevance;
    }

    public boolean isSel() {
        return this.isSel;
    }

    public boolean isSvga() {
        if (TextUtils.isEmpty(this.pendantBgPath)) {
            return false;
        }
        return this.pendantBgPath.toLowerCase().endsWith(".svga");
    }

    public boolean isTieZhi() {
        return this.isTieZhi;
    }

    public void setAddSel(boolean z) {
        this.isAddSel = z;
    }

    public void setAlpha(int i2) {
        this.alpha = i2 + 10;
    }

    public void setCenterPositionX(float f2) {
        this.centerPositionX = f2;
    }

    public void setCenterPositionY(float f2) {
        this.centerPositionY = f2;
    }

    public void setChromaticAberration(int i2) {
        this.chromaticAberration = i2;
    }

    public void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setDelayShowTime(long j2) {
        this.delayShowTime = j2;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIosPrice(double d2) {
        this.iosPrice = d2;
    }

    public void setIsAutoPlay(boolean z) {
        this.isAutoPlay = z;
    }

    public void setIsCustom(boolean z) {
        this.isCustom = z;
    }

    public void setIsFullScreen(boolean z) {
        this.isFullScreen = z;
    }

    public void setIsOpenVoice(boolean z) {
        this.isOpenVoice = z;
    }

    public void setIsPickGreen(boolean z) {
        this.isPickGreen = z;
    }

    public void setIsRecentUse(boolean z) {
        this.isRecentUse = z;
    }

    public void setIsSetBottom(boolean z) {
        this.isSetBottom = z;
    }

    public void setIsVideo(boolean z) {
        this.isVideo = z;
    }

    public void setKtColorType(int i2) {
        this.ktColorType = i2;
    }

    public void setMaxYz(int i2) {
        this.maxYz = i2;
    }

    public void setPendantBgPath(String str) {
        this.pendantBgPath = str;
    }

    public void setPendantHeight(float f2) {
        this.pendantHeight = f2;
    }

    public void setPendantId(int i2) {
        this.pendantId = i2;
    }

    public void setPendantName(String str) {
        this.pendantName = str;
    }

    public void setPendantOrder(int i2) {
        this.pendantOrder = i2;
    }

    public void setPendantRotation(float f2) {
        this.pendantRotation = f2;
    }

    public void setPendantWidth(float f2) {
        this.pendantWidth = f2;
    }

    public void setPlay(boolean z) {
        this.isPlay = z;
    }

    public void setPlayType(int i2) {
        this.playType = i2;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setProgress(int i2) {
        this.progress = i2;
    }

    public void setRecentUseTime(long j2) {
        this.recentUseTime = j2;
    }

    public void setRelevance(boolean z) {
        this.isRelevance = z;
    }

    public void setScreenHeight(float f2) {
        this.screenHeight = f2;
    }

    public void setScreenWidth(float f2) {
        this.screenWidth = f2;
    }

    public void setSel(boolean z) {
        this.isSel = z;
    }

    public void setServiceId(long j2) {
        this.serviceId = j2;
    }

    public void setStrength(int i2) {
        this.strength = i2;
    }

    public void setSvgaAudioPath(String str) {
        this.svgaAudioPath = str;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public void setTieZhi(boolean z) {
        this.isTieZhi = z;
    }

    public void setTier(String str) {
        this.tier = str;
    }

    public void setTime(long j2) {
        this.time = j2;
    }

    public void setTransitionsSel(String str) {
        this.transitionsSel = str;
    }

    public void setTransitionsTime(long j2) {
        this.transitionsTime = j2;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setVideoTime(long j2) {
        this.videoTime = j2;
    }

    public void setVoiceNum(int i2) {
        this.voiceNum = Integer.valueOf(i2);
    }

    public void setVoiceNum(Integer num) {
        this.voiceNum = num;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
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
        parcel.writeString(this.pendantBgPath);
        parcel.writeString(this.pendantName);
        parcel.writeInt(this.pendantId);
        parcel.writeByte(this.isCustom ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.centerPositionX);
        parcel.writeFloat(this.centerPositionY);
        parcel.writeFloat(this.pendantWidth);
        parcel.writeFloat(this.pendantHeight);
        parcel.writeFloat(this.pendantRotation);
        parcel.writeInt(this.pendantOrder);
        parcel.writeByte(this.isFullScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPickGreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRecentUse ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.recentUseTime);
        parcel.writeByte(this.isSetBottom ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.playType);
        parcel.writeByte(this.isAutoPlay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.thumbnailUrl);
        parcel.writeInt(this.strength);
        parcel.writeInt(this.chromaticAberration);
        parcel.writeLong(this.videoTime);
        parcel.writeByte(this.isVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOpenVoice ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ktColorType);
        parcel.writeString(this.coverUrl);
        if (this.voiceNum == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.voiceNum.intValue());
        }
        parcel.writeLong(this.transitionsTime);
        parcel.writeString(this.transitionsSel);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.svgaAudioPath);
        parcel.writeFloat(this.screenWidth);
        parcel.writeFloat(this.screenHeight);
        parcel.writeLong(this.serviceId);
        parcel.writeByte(this.isSel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAddSel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRelevance ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isTieZhi ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPlay ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.progress);
        parcel.writeString(this.tier);
        parcel.writeInt(this.maxYz);
        parcel.writeLong(this.delayShowTime);
        parcel.writeInt(this.alpha);
    }
}
