package com.luxin.yichuang.template.db.entity;

import android.content.IntentFilter;
import android.hardware.gnss.GnssSignalType;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.geckox.net.Api;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.act.MainActivity;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import glide.w_.a.m.a;
import glide.w_.a.m.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BgBean {
    private String bgName;
    private int bgOrder;
    private String bgPath;
    private int bgPlayEndEffect;
    private String bgThumbnailUrl;
    private int bgType;
    private int comparisonIsOpen;
    private long creteTime;
    private String curSelTier;
    private long curSelTierTime;
    private String describe;
    private int djwCut;
    private String djwCutFrameInfo;
    private float djwSaveWidth;
    private int djwShowFrame;
    private int djwShowOrHide;
    private int djwTier;
    private String fenShenDownloadJson;
    private String fenShenJson;
    private double iosPrice;
    private boolean isLoopLocusAnim;
    private boolean isProtect;
    private boolean isSel;
    private boolean isVip;
    private boolean isYanBo;
    private int ktMode;
    private List<locusAnimBean> locusAnimBeanList;
    private String locusBgTier;
    private double price;
    private List<ProductBean> productBeanList;
    private List<RelevancePendantBean> relevancePendantBeanList;
    private int rxAlpha;
    private long rxDelayShowTime;
    private float rxRotation;
    private float rxRotation2;
    private int rxShowOrHide;
    private String selTier;
    private String themeName;
    private long time;
    private int updGjAutoShow;
    private String userName;
    private String yulanVideo;
    private String yunJinDownloadJson;
    private String yunJinEntityJson;
    private int currentForeground = 0;
    private long recentlyUsedTime = -1;
    private long themeId = -1;
    private String promptContent = "";
    private int promptTextSizeType = 0;
    private float screenWidth = 0.0f;
    private float screenHeight = 0.0f;
    private int bgVolume = 50;
    private boolean isBgVoiceOpen = true;
    private int djwKtMode = 4;
    private float djwSaveCenterX = -5000.0f;
    private float djwSaveCenterY = -5000.0f;
    private String pendantTierShowHideInfo = "A1_B1_C1_U1_V1_W1";
    private String followInfo = "A0_B0_C0_U0_V0_W0";
    private String tierRelation = "APB";
    private String downloadUrl = "";
    private long serviceId = 0;
    private float centerX = 0.0f;
    private float centerY = 0.0f;
    private float layerWidth = 0.0f;
    private float layerHeight = 0.0f;
    private float centerX2 = 0.0f;
    private float centerY2 = 0.0f;
    private float layerWidth2 = 0.0f;
    private float layerHeight2 = 0.0f;
    private long rXtransitionsTime = 1000;
    private String rXtransitionsSel = "no_animation";
    private boolean isShowRx = true;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class ProductBean {
        private int ProductChangeCount;
        private int ProductOrder;
        private String ProductPath;
        private int ProductType;
        private String bgName;
        private long creteTime;
        private String foregroundThumbnailUrl;
        private int height;
        private boolean isSel;
        private int[] layoutPoint;
        private String name;
        private String themeName;
        private int width;
        private long recentlyUsedTime = -1;
        private boolean isTemporarySelected = false;
        private float scale = 1.0f;
        private float angle = 0.0f;
        private long themeId = -1;
        private String downloadUrl = "";
        private float screenWidth = 0.0f;
        private float screenHeight = 0.0f;
        private long serviceId = 0;

        public float getAngle() {
            return this.angle;
        }

        public String getBgName() {
            return this.bgName;
        }

        public long getCreteTime() {
            return this.creteTime;
        }

        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public String getForegroundThumbnailUrl() {
            return this.foregroundThumbnailUrl;
        }

        public int getHeight() {
            return this.height;
        }

        public int[] getLayoutPoint() {
            return this.layoutPoint;
        }

        public String getName() {
            return this.name;
        }

        public int getProductChangeCount() {
            return this.ProductChangeCount;
        }

        public int getProductOrder() {
            return this.ProductOrder;
        }

        public String getProductPath() {
            return this.ProductPath;
        }

        public int getProductType() {
            if (!TextUtils.isEmpty(this.ProductPath) && e.v(this.ProductPath)) {
                return 2;
            }
            if (TextUtils.isEmpty(this.ProductPath) || e.v(this.ProductPath)) {
                return this.ProductType;
            }
            return 1;
        }

        public long getRecentlyUsedTime() {
            return this.recentlyUsedTime;
        }

        public float getScale() {
            return this.scale;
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

        public long getThemeId() {
            return this.themeId;
        }

        public String getThemeName() {
            return this.themeName;
        }

        public int getWidth() {
            return this.width;
        }

        public boolean isSel() {
            return this.isSel;
        }

        public boolean isTemporarySelected() {
            return this.isTemporarySelected;
        }

        public void setAngle(float f2) {
            this.angle = f2;
        }

        public void setBgName(String str) {
            this.bgName = str;
        }

        public void setCreteTime(long j2) {
            this.creteTime = j2;
        }

        public void setDownloadUrl(String str) {
            this.downloadUrl = str;
        }

        public void setForegroundThumbnailUrl(String str) {
            this.foregroundThumbnailUrl = str;
        }

        public void setHeight(int i2) {
            this.height = i2;
        }

        public void setLayoutPoint(int[] iArr) {
            this.layoutPoint = iArr;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setProductChangeCount(int i2) {
            this.ProductChangeCount = i2;
        }

        public void setProductOrder(int i2) {
            this.ProductOrder = i2;
        }

        public void setProductPath(String str) {
            this.ProductPath = str;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (e.v(str)) {
                setProductType(2);
            } else {
                setProductType(1);
            }
        }

        public void setProductType(int i2) {
            this.ProductType = i2;
        }

        public void setRecentlyUsedTime(long j2) {
            this.recentlyUsedTime = j2;
        }

        public void setScale(float f2) {
            this.scale = f2;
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

        public void setTemporarySelected(boolean z) {
            this.isTemporarySelected = z;
        }

        public void setThemeId(long j2) {
            this.themeId = j2;
        }

        public void setThemeName(String str) {
            this.themeName = str;
        }

        public void setWidth(int i2) {
            this.width = i2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class RelevancePendantBean {
        private int alpha;
        private float centerPositionX;
        private float centerPositionY;
        private long createTime;
        private long id;
        private boolean isAutoPlay;
        private boolean isAutoShow;
        private boolean isFullScreen;
        private boolean isLoopLocusAnim;
        private boolean isOpenVoice;
        private boolean isPickGreen;
        private boolean isPlay;
        private boolean isSel;
        private boolean isSetBottom;
        private boolean isVideo;
        private int ktColorType;
        private List<locusAnimBean> locusAnimBeanList;
        private int loopTime;
        private String pendantBgPath;
        private float pendantHeight;
        private int pendantId;
        private String pendantName;
        private float pendantRotation;
        private float pendantWidth;
        private int playType;
        private String tier;
        private long videoTime;
        private long serviceId = 0;
        private int strength = 30;
        private int chromaticAberration = 70;
        private String thumbnailUrl = "";
        private String coverUrl = "";
        private Integer voiceNum = 100;
        private long transitionsTime = 1000;
        private String transitionsSel = "no_animation";
        private String downloadUrl = "";
        private float screenWidth = 0.0f;
        private float screenHeight = 0.0f;
        private int maxYz = 0;
        private long delayShowTime = 0;
        private String svgaAudioPath = "";

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RelevancePendantBean relevancePendantBean = (RelevancePendantBean) obj;
            return this.id == relevancePendantBean.id && this.createTime == relevancePendantBean.createTime;
        }

        public int getAlpha() {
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

        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public long getId() {
            return this.id;
        }

        public int getKtColorType() {
            return this.ktColorType;
        }

        public List<locusAnimBean> getLocusAnimBeanList() {
            if (this.locusAnimBeanList == null) {
                this.locusAnimBeanList = new ArrayList();
            }
            return this.locusAnimBeanList;
        }

        public int getLoopTime() {
            if (this.loopTime == 0) {
                this.loopTime = 5000;
                if (isVideo()) {
                    this.loopTime = (int) getVideoTime();
                }
            }
            return this.loopTime;
        }

        public int getMaxYz() {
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

        public float getPendantRotation() {
            return this.pendantRotation;
        }

        public float getPendantWidth() {
            return this.pendantWidth;
        }

        public int getPlayType() {
            return this.playType;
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
            return this.tier;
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

        public long getVideoTime() {
            return this.videoTime;
        }

        public Integer getVoiceNum() {
            if (this.voiceNum == null) {
                this.voiceNum = 100;
            }
            return this.voiceNum;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.id), Long.valueOf(this.createTime));
        }

        public boolean isAutoPlay() {
            return this.isAutoPlay;
        }

        public boolean isAutoShow() {
            return this.isAutoShow;
        }

        public boolean isFullScreen() {
            return this.isFullScreen;
        }

        public boolean isLoopLocusAnim() {
            return this.isLoopLocusAnim;
        }

        public boolean isOpenVoice() {
            return this.isOpenVoice;
        }

        public boolean isPickGreen() {
            return this.isPickGreen;
        }

        public boolean isPlay() {
            return this.isPlay;
        }

        public boolean isSel() {
            return this.isSel;
        }

        public boolean isSetBottom() {
            return this.isSetBottom;
        }

        public boolean isSvga() {
            if (TextUtils.isEmpty(this.pendantBgPath)) {
                return false;
            }
            return this.pendantBgPath.toLowerCase().endsWith(".svga");
        }

        public boolean isVideo() {
            return this.isVideo;
        }

        public void setAlpha(int i2) {
            this.alpha = i2 + 10;
        }

        public void setAutoPlay(boolean z) {
            this.isAutoPlay = z;
        }

        public void setAutoShow(boolean z) {
            this.isAutoShow = z;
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

        public void setDownloadUrl(String str) {
            this.downloadUrl = str;
        }

        public void setFullScreen(boolean z) {
            this.isFullScreen = z;
        }

        public void setId(long j2) {
            this.id = j2;
        }

        public void setKtColorType(int i2) {
            this.ktColorType = i2;
        }

        public void setLocusAnimBeanList(List<locusAnimBean> list) {
            this.locusAnimBeanList = list;
        }

        public void setLoopLocusAnim(boolean z) {
            this.isLoopLocusAnim = z;
        }

        public void setLoopTime(int i2) {
            this.loopTime = i2;
        }

        public void setMaxYz(int i2) {
            this.maxYz = i2;
        }

        public void setOpenVoice(boolean z) {
            this.isOpenVoice = z;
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

        public void setPendantRotation(float f2) {
            this.pendantRotation = f2;
        }

        public void setPendantWidth(float f2) {
            this.pendantWidth = f2;
        }

        public void setPickGreen(boolean z) {
            this.isPickGreen = z;
        }

        public void setPlay(boolean z) {
            this.isPlay = z;
        }

        public void setPlayType(int i2) {
            this.playType = i2;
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

        public void setSetBottom(boolean z) {
            this.isSetBottom = z;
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

        public void setTier(String str) {
            this.tier = str;
        }

        public void setTransitionsSel(String str) {
            this.transitionsSel = str;
        }

        public void setTransitionsTime(long j2) {
            this.transitionsTime = j2;
        }

        public void setVideo(boolean z) {
            this.isVideo = z;
        }

        public void setVideoTime(long j2) {
            this.videoTime = j2;
        }

        public void setVoiceNum(Integer num) {
            this.voiceNum = num;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class locusAnimBean {
        private float alpha;
        private float animTime;
        private float centerX;
        private float centerX2;
        private float centerY;
        private float centerY2;
        private long createTime;
        private boolean isSelTag;
        private float layerHeight;
        private float layerHeight2;
        private float layerRotation;
        private float layerWidth;
        private float layerWidth2;
        private float rotate;
        private String tagName;
        private float zoomBl;

        public float getAlpha() {
            return this.alpha;
        }

        public float getAlphaNeed() {
            return 1.0f - (this.alpha / 100.0f);
        }

        public float getAnimTime() {
            return this.animTime;
        }

        public long getAnimTimeLong() {
            return this.animTime * 1000.0f;
        }

        public float getCenterX() {
            return getCenterX(true);
        }

        public float getCenterX(boolean z) {
            if (!z) {
                return this.centerX;
            }
            if (this.centerX2 == 0.0f) {
                this.centerX2 = this.centerX;
            }
            return this.centerX2;
        }

        public float getCenterY() {
            return getCenterY(true);
        }

        public float getCenterY(boolean z) {
            if (!z) {
                return this.centerY;
            }
            if (this.centerY2 == 0.0f) {
                this.centerY2 = this.centerY;
            }
            return this.centerY2;
        }

        public long getCreateTime() {
            return this.createTime;
        }

        public float getLayerHeight() {
            return getLayerHeight(true);
        }

        public float getLayerHeight(boolean z) {
            if (!z) {
                return this.layerHeight;
            }
            if (this.layerHeight2 == 0.0f) {
                this.layerHeight2 = this.layerHeight;
            }
            return this.layerHeight2;
        }

        public float getLayerRotation() {
            return this.layerRotation;
        }

        public float getLayerWidth() {
            return getLayerWidth(true);
        }

        public float getLayerWidth(boolean z) {
            if (!z) {
                return this.layerWidth;
            }
            if (this.layerWidth2 == 0.0f) {
                this.layerWidth2 = this.layerWidth;
            }
            return this.layerWidth2;
        }

        public float getRotate() {
            return this.rotate;
        }

        public String getTagName() {
            return this.tagName;
        }

        public float getZoomBl() {
            return this.zoomBl;
        }

        public boolean isSelTag() {
            return this.isSelTag;
        }

        public void setAlpha(float f2) {
            this.alpha = f2;
        }

        public void setAnimTime(float f2) {
            this.animTime = f2;
        }

        public void setCenterX(float f2) {
            this.centerX = f2;
        }

        public void setCenterX2(float f2) {
            this.centerX2 = f2;
        }

        public void setCenterY(float f2) {
            this.centerY = f2;
        }

        public void setCenterY2(float f2) {
            this.centerY2 = f2;
        }

        public void setCreateTime(long j2) {
            this.createTime = j2;
        }

        public void setLayerHeight(float f2) {
            this.layerHeight = f2;
        }

        public void setLayerHeight2(float f2) {
            this.layerHeight2 = f2;
        }

        public void setLayerRotation(float f2) {
            this.layerRotation = f2;
        }

        public void setLayerWidth(float f2) {
            this.layerWidth = f2;
        }

        public void setLayerWidth2(float f2) {
            this.layerWidth2 = f2;
        }

        public void setRotate(float f2) {
            this.rotate = f2;
        }

        public void setSelTag(boolean z) {
            this.isSelTag = z;
        }

        public void setTagName(String str) {
            this.tagName = str;
        }

        public void setZoomBl(float f2) {
            this.zoomBl = f2;
        }
    }

    public String getBgName() {
        return this.bgName;
    }

    public int getBgOrder() {
        return this.bgOrder;
    }

    public String getBgPath() {
        return this.bgPath;
    }

    public int getBgPlayEndEffect() {
        return this.bgPlayEndEffect;
    }

    public String getBgThumbnailUrl() {
        if (!TextUtils.isEmpty(this.bgThumbnailUrl) && this.bgThumbnailUrl.startsWith(IntentFilter.SCHEME_HTTPS)) {
            this.bgThumbnailUrl = this.bgThumbnailUrl.replace(Api.SCHEMA_HTTPS, "http://");
        }
        return this.bgThumbnailUrl;
    }

    public int getBgType() {
        if (!TextUtils.isEmpty(this.bgPath) && e.v(this.bgPath)) {
            return 2;
        }
        if (TextUtils.isEmpty(this.bgPath) || e.v(this.bgPath)) {
            return this.bgType;
        }
        return 1;
    }

    public int getBgVolume() {
        return this.bgVolume;
    }

    public float getCenterX() {
        return this.centerX;
    }

    public float getCenterX2() {
        return this.centerX2;
    }

    public float getCenterY() {
        return this.centerY;
    }

    public float getCenterY2() {
        return this.centerY2;
    }

    public int getComparisonIsOpen() {
        return this.comparisonIsOpen;
    }

    public long getCreteTime() {
        return this.creteTime;
    }

    public String getCurSelTier() {
        return this.curSelTier;
    }

    public long getCurSelTierTime() {
        return this.curSelTierTime;
    }

    public int getCurrentForeground() {
        return this.currentForeground;
    }

    public String getDescribe() {
        return this.describe;
    }

    public int getDjwCut() {
        return this.djwCut;
    }

    public String getDjwCutFrameInfo() {
        return this.djwCutFrameInfo;
    }

    public int getDjwKtMode() {
        return this.djwKtMode;
    }

    public float getDjwSaveCenterX() {
        return this.djwSaveCenterX;
    }

    public float getDjwSaveCenterY() {
        return this.djwSaveCenterY;
    }

    public float getDjwSaveWidth() {
        return this.djwSaveWidth;
    }

    public int getDjwShowFrame() {
        return this.djwShowFrame;
    }

    public int getDjwShowOrHide() {
        return this.djwShowOrHide;
    }

    public int getDjwTier() {
        return this.djwTier;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getFenShenDownloadJson() {
        return this.fenShenDownloadJson;
    }

    public String getFenShenJson() {
        return this.fenShenJson;
    }

    public String getFollowInfo() {
        if (!this.followInfo.startsWith("A")) {
            StringBuilder sb = new StringBuilder(this.followInfo);
            sb.replace(0, 1, "A");
            this.followInfo = sb.toString();
        }
        return this.followInfo;
    }

    public double getIosPrice() {
        return this.iosPrice;
    }

    public int getKtMode() {
        return this.ktMode;
    }

    public float getLayerHeight() {
        return this.layerHeight;
    }

    public float getLayerHeight2() {
        return this.layerHeight2;
    }

    public float getLayerWidth() {
        return this.layerWidth;
    }

    public float getLayerWidth2() {
        return this.layerWidth2;
    }

    public List<locusAnimBean> getLocusAnimBeanList() {
        if (this.locusAnimBeanList == null) {
            this.locusAnimBeanList = new ArrayList();
        }
        return this.locusAnimBeanList;
    }

    public String getLocusBgTier() {
        return this.locusBgTier;
    }

    public String getPendantTierShowHideInfo() {
        return this.pendantTierShowHideInfo;
    }

    public double getPrice() {
        return this.price;
    }

    public List<ProductBean> getProductBeanList() {
        return new ArrayList();
    }

    public String getPromptContent() {
        return this.promptContent;
    }

    public int getPromptTextSizeType() {
        return this.promptTextSizeType;
    }

    public long getRecentlyUsedTime() {
        return this.recentlyUsedTime;
    }

    public List<RelevancePendantBean> getRelevancePendantBeanList() {
        if (this.relevancePendantBeanList == null) {
            this.relevancePendantBeanList = new ArrayList();
        }
        return this.relevancePendantBeanList;
    }

    public int getRxAlpha() {
        return this.rxAlpha - 10;
    }

    public float getRxAlphaFloat() {
        float f2 = this.rxAlpha + (-10) >= 0 ? (r0 - 10) / 100.0f : 0.0f;
        a.b("aaae", "alpha:" + f2);
        return 1.0f - f2;
    }

    public long getRxDelayShowTime() {
        return this.rxDelayShowTime;
    }

    public float getRxRotation() {
        return this.rxRotation;
    }

    public float getRxRotation2() {
        return this.rxRotation2;
    }

    public int getRxShowOrHide() {
        return this.rxShowOrHide;
    }

    public float getScreenHeight() {
        return this.screenHeight;
    }

    public float getScreenWidth() {
        return this.screenWidth;
    }

    public String getSelTier() {
        return this.selTier;
    }

    public long getServiceId() {
        return this.serviceId;
    }

    public long getThemeId() {
        return this.themeId;
    }

    public String getThemeName() {
        return this.themeName;
    }

    public String getTierRelation() {
        a.b("aaae", "bgBean_getTierRelation:" + this.tierRelation);
        if (!TextUtils.isEmpty(d.f80452c)) {
            return d.f80452c;
        }
        if (TextUtils.isEmpty(this.tierRelation)) {
            this.tierRelation = "APBCUVW";
        }
        if (!this.tierRelation.contains(GnssSignalType.CODE_TYPE_D)) {
            int i2 = this.djwTier;
            if (i2 == 0) {
                this.tierRelation += GnssSignalType.CODE_TYPE_D;
            } else if (i2 == 1) {
                this.tierRelation += GnssSignalType.CODE_TYPE_D;
            } else if (i2 == 2) {
                this.tierRelation = GnssSignalType.CODE_TYPE_D + this.tierRelation;
            }
        }
        return d0.e(this.tierRelation) ? this.tierRelation : "APBCUVW";
    }

    public String getTierRelationActual() {
        return this.tierRelation;
    }

    public long getTime() {
        return this.time;
    }

    public int getUpdGjAutoShow() {
        return this.updGjAutoShow;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public String getYunJinDownloadJson() {
        return this.yunJinDownloadJson;
    }

    public String getYunJinEntityJson() {
        return this.yunJinEntityJson;
    }

    public int getZbTypeId() {
        int i2 = this.ktMode;
        if (i2 == 1) {
            return R.id.rb_close_kt;
        }
        if (i2 == 2) {
            return R.id.rb_lm_kt;
        }
        if (i2 == 3) {
            return Build.VERSION.SDK_INT < 26 ? R.id.rb_lm_kt : R.id.rb_intelligence_kt;
        }
        if (i2 != 4) {
            return 0;
        }
        return R.id.rb_lanm_kt;
    }

    public String getrXtransitionsSel() {
        if (TextUtils.isEmpty(this.rXtransitionsSel)) {
            this.rXtransitionsSel = "no_animation";
        }
        return this.rXtransitionsSel;
    }

    public long getrXtransitionsTime() {
        return this.rXtransitionsTime;
    }

    public boolean isBgVoiceOpen() {
        return this.isBgVoiceOpen;
    }

    public boolean isLoopLocusAnim() {
        return this.isLoopLocusAnim;
    }

    public boolean isProtect() {
        if (MainActivity.S) {
            return false;
        }
        return this.isProtect;
    }

    public boolean isSel() {
        return this.isSel;
    }

    public boolean isShowRx() {
        a.b("aaae", "isShowRx:" + this.isShowRx);
        return this.isShowRx;
    }

    public boolean isVip() {
        return this.isVip;
    }

    public boolean isYanBo() {
        return this.isYanBo;
    }

    public void setBgName(String str) {
        this.bgName = str;
    }

    public void setBgOrder(int i2) {
        this.bgOrder = i2;
    }

    public void setBgPath(String str) {
        this.bgPath = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (e.v(str)) {
            setBgType(2);
        } else {
            setBgType(1);
        }
    }

    public void setBgPlayEndEffect(int i2) {
        this.bgPlayEndEffect = i2;
    }

    public void setBgThumbnailUrl(String str) {
        this.bgThumbnailUrl = str;
    }

    public void setBgType(int i2) {
        this.bgType = i2;
    }

    public void setBgVoiceOpen(boolean z) {
        this.isBgVoiceOpen = z;
    }

    public void setBgVolume(int i2) {
        this.bgVolume = i2;
    }

    public void setCenterX(float f2) {
        this.centerX = f2;
    }

    public void setCenterX2(float f2) {
        this.centerX2 = f2;
    }

    public void setCenterY(float f2) {
        this.centerY = f2;
    }

    public void setCenterY2(float f2) {
        this.centerY2 = f2;
    }

    public void setComparisonIsOpen(int i2) {
        this.comparisonIsOpen = i2;
    }

    public void setCreteTime(long j2) {
        this.creteTime = j2;
    }

    public void setCurSelTier(String str) {
        this.curSelTier = str;
    }

    public void setCurSelTierTime(long j2) {
        this.curSelTierTime = j2;
    }

    public void setCurrentForeground(int i2) {
        this.currentForeground = i2;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setDjwCut(int i2) {
        this.djwCut = i2;
    }

    public void setDjwCutFrameInfo(String str) {
        this.djwCutFrameInfo = str;
    }

    public void setDjwKtMode(int i2) {
        this.djwKtMode = i2;
    }

    public void setDjwSaveCenterX(float f2) {
        this.djwSaveCenterX = f2;
    }

    public void setDjwSaveCenterY(float f2) {
        this.djwSaveCenterY = f2;
    }

    public void setDjwSaveWidth(float f2) {
        this.djwSaveWidth = f2;
    }

    public void setDjwShowFrame(int i2) {
        this.djwShowFrame = i2;
    }

    public void setDjwShowOrHide(int i2) {
        this.djwShowOrHide = i2;
    }

    public void setDjwTier(int i2) {
        this.djwTier = i2;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setFenShenDownloadJson(String str) {
        this.fenShenDownloadJson = str;
    }

    public void setFenShenJson(String str) {
        this.fenShenJson = str;
    }

    public void setFollowInfo(String str) {
        this.followInfo = str;
    }

    public void setIosPrice(double d2) {
        this.iosPrice = d2;
    }

    public void setKtMode(int i2) {
        this.ktMode = i2;
    }

    public void setLayerHeight(float f2) {
        this.layerHeight = f2;
    }

    public void setLayerHeight2(float f2) {
        this.layerHeight2 = f2;
    }

    public void setLayerWidth(float f2) {
        this.layerWidth = f2;
    }

    public void setLayerWidth2(float f2) {
        this.layerWidth2 = f2;
    }

    public void setLocusAnimBeanList(List<locusAnimBean> list) {
        this.locusAnimBeanList = list;
    }

    public void setLocusBgTier(String str) {
        this.locusBgTier = str;
    }

    public void setLoopLocusAnim(boolean z) {
        this.isLoopLocusAnim = z;
    }

    public void setPendantTierShowHideInfo(String str) {
        this.pendantTierShowHideInfo = str;
    }

    public void setPrice(double d2) {
        this.price = d2;
    }

    public void setProductBeanList(List<ProductBean> list) {
        this.productBeanList = list;
    }

    public void setPromptContent(String str) {
        this.promptContent = str;
    }

    public void setPromptTextSizeType(int i2) {
        this.promptTextSizeType = i2;
    }

    public void setProtect(boolean z) {
        this.isProtect = z;
    }

    public void setRecentlyUsedTime(long j2) {
        this.recentlyUsedTime = j2;
    }

    public void setRelevancePendantBeanList(List<RelevancePendantBean> list) {
        this.relevancePendantBeanList = list;
    }

    public void setRxAlpha(int i2) {
        this.rxAlpha = i2 + 10;
    }

    public void setRxDelayShowTime(long j2) {
        this.rxDelayShowTime = j2;
    }

    public void setRxRotation(float f2) {
        this.rxRotation = f2;
    }

    public void setRxRotation2(float f2) {
        this.rxRotation2 = f2;
    }

    public void setRxShowOrHide(int i2) {
        this.rxShowOrHide = i2;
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

    public void setSelTier(String str) {
        this.selTier = str;
    }

    public void setServiceId(long j2) {
        this.serviceId = j2;
    }

    public void setShowRx(boolean z) {
        this.isShowRx = z;
    }

    public void setThemeId(long j2) {
        this.themeId = j2;
    }

    public void setThemeName(String str) {
        this.themeName = str;
    }

    public void setTierRelation(String str) {
        this.tierRelation = str;
    }

    public void setTime(long j2) {
        this.time = j2;
    }

    public void setUpdGjAutoShow(int i2) {
        this.updGjAutoShow = i2;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setVip(boolean z) {
        this.isVip = z;
    }

    public void setYanBo(boolean z) {
        this.isYanBo = z;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
    }

    public void setYunJinDownloadJson(String str) {
        this.yunJinDownloadJson = str;
    }

    public void setYunJinEntityJson(String str) {
        this.yunJinEntityJson = str;
    }

    public void setrXtransitionsSel(String str) {
        this.rXtransitionsSel = str;
    }

    public void setrXtransitionsTime(long j2) {
        this.rXtransitionsTime = j2;
    }

    public void setrXtransitionsTime(long j2, boolean z) {
        this.rXtransitionsTime = j2;
    }
}
