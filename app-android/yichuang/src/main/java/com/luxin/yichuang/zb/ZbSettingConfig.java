package com.luxin.yichuang.zb;

import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import com.android.internal.telephony.CommandsInterface;
import com.luxin.yichuang.R;
import glide.w_.a.b.b;
import glide.w_.a.m.a;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbSettingConfig implements Serializable {
    public static final String ZB_SETTING_CONFIG = "zb_setting_config";
    private int allVoiceNum;
    private boolean bgIsOpenBgLoop;
    private long bgLoopTime;
    private int bgLoopType;
    private long bgTransitionsTime;
    private int bgVagueNum;
    private int bgVolume;
    private float dbPosX;
    private float dbPosY;
    private float djwSaveWidth;
    private float djwSaveWidth2;
    private int dpiType;
    private boolean isAllTransitionsDisableOpen;
    private boolean isDoubleTool;
    private boolean isFixed;
    private boolean isFrontCamera;
    private boolean isMarqueeBgAlpha;
    private boolean isOpenBgVolume;
    private boolean isOpenCompare;
    private boolean isOpenFillet;
    private int isOpenGjYjz;
    private boolean isOpenKtGlCj;
    private boolean isOpenProduct;
    private boolean isOpenProductVolume;
    private boolean isProductLoop;
    private boolean isSaveMarquee;
    private boolean isShow16bi9;
    private boolean isShowYqm;
    private int marqueeBgAlphaNum;
    private String marqueeBgColor;
    private String marqueeContent;
    private boolean marqueeIsOpen;
    private String marqueeTemplateContentJson;
    private String marqueeTextColor;
    private int marqueeTextSizeNum;
    private Map<String, Boolean> mirrorMap;
    private long pendantTransitionsTime;
    private long portraitTransitionsTime;
    private int productLoopTime;
    private int productVolume;
    private RectF prostectRectF;
    private float saveDjwCenterX;
    private float saveDjwCenterX2;
    private float saveDjwCenterY;
    private float saveDjwCenterY2;
    private String selBgTransitions;
    private String selPendantTransitions;
    private String selPortraitTransitions;
    private int soundEffectVolume;
    private int textSpeedNum;
    private float translationX;
    private float translationY;
    private float xEnd;
    private float xStart;
    private float yEnd;
    private float yStart;
    private int zbType = 3;
    private int ktColorType = 0;
    private int ktStrength = 50;
    private int lmLatitude = 60;
    private int ktLanMuStrength = 50;
    private int lanMuLatitude = 60;
    private int djwKtStrength = 30;
    private int djwLmLatitude = 70;
    private int djwLanMuKtStrength = 30;
    private int djwLanMuLatitude = 70;
    private int djwHmStrength = 30;
    private int djwHmLatitude = 70;
    private int rxEdgeCropNum = 0;
    private boolean isRxWzFollow = true;
    private boolean isRxShowHide = false;
    private boolean isKtReinforce = true;
    private boolean isLSOProtectArea = false;
    private boolean editLSOProtectArea = false;
    private String cameraName = "前置";

    public ZbSettingConfig() {
        HashMap hashMap = new HashMap();
        this.mirrorMap = hashMap;
        this.isShow16bi9 = false;
        this.marqueeContent = "";
        this.isFixed = false;
        this.marqueeTemplateContentJson = "";
        this.marqueeTextColor = "#36A0FD";
        this.marqueeBgColor = "#000000";
        this.marqueeTextSizeNum = 27;
        this.marqueeBgAlphaNum = 70;
        this.textSpeedNum = 80;
        this.marqueeIsOpen = true;
        this.xStart = 0.0f;
        this.xEnd = 1.0f;
        this.yStart = 0.0f;
        this.yEnd = 1.0f;
        this.saveDjwCenterX = -5000.0f;
        this.saveDjwCenterY = -5000.0f;
        this.saveDjwCenterX2 = -5000.0f;
        this.saveDjwCenterY2 = -5000.0f;
        this.allVoiceNum = 100;
        this.isFrontCamera = true;
        this.portraitTransitionsTime = 1000L;
        this.selPortraitTransitions = "no_animation";
        this.bgTransitionsTime = 1000L;
        this.selBgTransitions = "no_animation";
        this.pendantTransitionsTime = 1000L;
        this.selPendantTransitions = "no_animation";
        this.isAllTransitionsDisableOpen = false;
        this.isOpenProduct = true;
        this.isProductLoop = true;
        this.productLoopTime = 10;
        this.productVolume = 35;
        this.isOpenProductVolume = false;
        this.isOpenBgVolume = true;
        this.bgVolume = 50;
        this.isMarqueeBgAlpha = false;
        this.soundEffectVolume = 100;
        hashMap.put("前置", Boolean.TRUE);
        this.mirrorMap.put("后置", Boolean.FALSE);
    }

    public int getAllVoiceNum() {
        return this.allVoiceNum;
    }

    public long getBgLoopTime() {
        return this.bgLoopTime;
    }

    public int getBgLoopType() {
        return this.bgLoopType;
    }

    public long getBgTransitionsTime() {
        return this.bgTransitionsTime;
    }

    public int getBgVagueNum() {
        return this.bgVagueNum;
    }

    public int getBgVagueNum2() {
        int i2 = this.bgVagueNum;
        if (i2 != 0) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 == 2) {
                return 5;
            }
            if (i2 == 3) {
                return 10;
            }
            if (i2 == 4) {
                return 20;
            }
            if (i2 == 5) {
                return 50;
            }
        }
        return 0;
    }

    public int getBgVolume() {
        return this.bgVolume;
    }

    public String getCameraName() {
        if (this.isFrontCamera) {
            this.cameraName = "前置";
        } else {
            this.cameraName = "后置";
        }
        return this.cameraName;
    }

    public float getDbPosX() {
        return this.dbPosX;
    }

    public float getDbPosY() {
        return this.dbPosY;
    }

    public int getDjwHmLatitude() {
        return this.djwHmLatitude;
    }

    public int getDjwHmStrength() {
        return this.djwHmStrength;
    }

    public int getDjwKtStrength() {
        return this.djwKtStrength;
    }

    public int getDjwLanMuKtStrength() {
        return this.djwLanMuKtStrength;
    }

    public int getDjwLanMuLatitude() {
        return this.djwLanMuLatitude;
    }

    public int getDjwLmLatitude() {
        return this.djwLmLatitude;
    }

    public float getDjwSaveWidth() {
        return this.djwSaveWidth;
    }

    public float getDjwSaveWidth2() {
        return this.djwSaveWidth2;
    }

    public int getDpiType() {
        return this.dpiType;
    }

    public int getIsOpenGjYjz() {
        return this.isOpenGjYjz;
    }

    public int getKtColorType() {
        return this.ktColorType;
    }

    public int getKtLanMuStrength() {
        return this.ktLanMuStrength;
    }

    public int getKtStrength() {
        return this.ktStrength;
    }

    public int getLanMuLatitude() {
        return this.lanMuLatitude;
    }

    public int getLmLatitude() {
        return this.lmLatitude;
    }

    public int getMarqueeBgAlphaNum() {
        return this.marqueeBgAlphaNum;
    }

    public String getMarqueeBgColor() {
        return this.marqueeBgColor;
    }

    public String getMarqueeContent() {
        return this.marqueeContent;
    }

    public String getMarqueeTemplateContentJson() {
        return this.marqueeTemplateContentJson;
    }

    public String getMarqueeTextColor() {
        return this.marqueeTextColor;
    }

    public int getMarqueeTextSizeNum() {
        return this.marqueeTextSizeNum;
    }

    public Map<String, Boolean> getMirrorMap() {
        return this.mirrorMap;
    }

    public long getPendantTransitionsTime() {
        return 0L;
    }

    public long getPortraitTransitionsTime() {
        return this.portraitTransitionsTime;
    }

    public int getProductLoopTime() {
        return this.productLoopTime;
    }

    public int getProductVolume() {
        return this.productVolume;
    }

    public RectF getProstectRectF() {
        return this.prostectRectF;
    }

    public int getRxEdgeCropNum() {
        return this.rxEdgeCropNum;
    }

    public float getSaveDjwCenterX() {
        return this.saveDjwCenterX;
    }

    public float getSaveDjwCenterX2() {
        return this.saveDjwCenterX2;
    }

    public float getSaveDjwCenterY() {
        return this.saveDjwCenterY;
    }

    public float getSaveDjwCenterY2() {
        return this.saveDjwCenterY2;
    }

    public String getSelBgTransitions() {
        if (TextUtils.isEmpty(this.selBgTransitions)) {
            this.selBgTransitions = "no_animation";
        }
        return this.selBgTransitions;
    }

    public String getSelPendantTransitions() {
        if (TextUtils.isEmpty(this.selPendantTransitions)) {
            this.selPendantTransitions = "no_animation";
        }
        return "no_animation";
    }

    public String getSelPortraitTransitions() {
        if (TextUtils.isEmpty(this.selPortraitTransitions)) {
            this.selPortraitTransitions = "no_animation";
        }
        this.selPortraitTransitions = "no_animation";
        return "no_animation";
    }

    public int getSoundEffectVolume() {
        return this.soundEffectVolume;
    }

    public int getTextSpeedNum() {
        return this.textSpeedNum;
    }

    public float getTranslationX() {
        return this.translationX;
    }

    public float getTranslationY() {
        return this.translationY;
    }

    public int getZbType() {
        if (Build.VERSION.SDK_INT < 26 && this.zbType == 3) {
            this.ktColorType = 0;
            return 2;
        }
        int i2 = this.zbType;
        if (i2 == 2) {
            this.ktColorType = 0;
        } else if (i2 == 4) {
            this.ktColorType = 1;
        }
        return i2;
    }

    public int getZbTypeId() {
        int i2 = this.zbType;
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

    public String getZbTypeStr() {
        if (Build.VERSION.SDK_INT < 26 && this.zbType == 3) {
            return "绿幕";
        }
        int i2 = this.zbType;
        return i2 != 1 ? i2 != 3 ? i2 != 4 ? "绿幕" : "蓝幕" : CommandsInterface.CB_FACILITY_BAIC : "实景";
    }

    public int getZsZbType() {
        return this.zbType;
    }

    public float getxEnd() {
        return this.xEnd;
    }

    public float getxStart() {
        return this.xStart;
    }

    public float getyEnd() {
        return this.yEnd;
    }

    public float getyStart() {
        return this.yStart;
    }

    public void initBgSet() {
        this.bgVagueNum = 0;
        this.bgIsOpenBgLoop = false;
        this.bgLoopTime = -1L;
        this.bgLoopType = 0;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void initHmSet() {
        this.dpiType = 0;
        this.mirrorMap.put("前置", Boolean.TRUE);
        this.mirrorMap.put("后置", Boolean.FALSE);
        this.isOpenFillet = false;
        this.isOpenCompare = false;
        this.isShow16bi9 = false;
        this.isShowYqm = false;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void initOtherSetting() {
        this.isOpenProduct = true;
        this.isProductLoop = false;
        this.productLoopTime = 3;
        this.translationX = 0.0f;
        this.translationY = 0.0f;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void initRxSet() {
        this.zbType = 2;
        this.ktColorType = 0;
        this.ktStrength = 50;
        this.lmLatitude = 60;
        this.ktLanMuStrength = 50;
        this.lanMuLatitude = 60;
        this.djwKtStrength = 50;
        this.djwLmLatitude = 60;
        this.rxEdgeCropNum = 0;
        this.isRxWzFollow = true;
        this.isRxShowHide = false;
        this.isKtReinforce = true;
        this.isOpenKtGlCj = false;
        this.isLSOProtectArea = false;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void initSettingMarquee(String str) {
        this.marqueeContent = str;
        this.marqueeTextColor = "#36A0FD";
        this.marqueeBgColor = "#000000";
        this.marqueeTextSizeNum = 27;
        this.marqueeBgAlphaNum = 70;
        this.textSpeedNum = 80;
        this.marqueeIsOpen = true;
        this.isMarqueeBgAlpha = false;
        this.isFixed = false;
        String a2 = glide.a(this);
        glide.t_.a.f.b("json:" + a2);
        i.m(ZB_SETTING_CONFIG, a2);
    }

    public void initTransitionsSetting() {
        this.portraitTransitionsTime = 1000L;
        this.selPortraitTransitions = "no_animation";
        this.bgTransitionsTime = 1000L;
        this.selBgTransitions = "";
        this.pendantTransitionsTime = 1000L;
        this.selPendantTransitions = "no_animation";
        this.isAllTransitionsDisableOpen = false;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void initVoiceSetting() {
        this.isOpenProductVolume = false;
        this.productVolume = 35;
        this.isOpenBgVolume = true;
        this.bgVolume = 50;
        this.soundEffectVolume = 100;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public boolean isAllTransitionsDisableOpen() {
        return this.isAllTransitionsDisableOpen;
    }

    public boolean isBgIsOpenBgLoop() {
        if (b.x()) {
            return this.bgIsOpenBgLoop;
        }
        return false;
    }

    public boolean isDoubleTool() {
        return this.isDoubleTool;
    }

    public boolean isEditLSOProtectArea() {
        return this.editLSOProtectArea;
    }

    public boolean isFixed() {
        return this.isFixed;
    }

    public boolean isFrontCamera() {
        return this.isFrontCamera;
    }

    public boolean isKtReinforce() {
        return this.isKtReinforce;
    }

    public boolean isLSOProtectArea() {
        return this.isLSOProtectArea;
    }

    public boolean isMarqueeBgAlpha() {
        return this.isMarqueeBgAlpha;
    }

    public boolean isMarqueeIsOpen() {
        return this.marqueeIsOpen;
    }

    public boolean isOpenBgVolume() {
        return this.isOpenBgVolume;
    }

    public boolean isOpenCompare() {
        return this.isOpenCompare;
    }

    public boolean isOpenFillet() {
        return this.isOpenFillet;
    }

    public boolean isOpenKtGlCj() {
        return this.isOpenKtGlCj;
    }

    public boolean isOpenProduct() {
        return this.isOpenProduct;
    }

    public boolean isOpenProductVolume() {
        return this.isOpenProductVolume;
    }

    public boolean isProductLoop() {
        return this.isProductLoop;
    }

    public boolean isRxShowHide() {
        return this.isRxShowHide;
    }

    public boolean isRxWzFollow() {
        return this.isRxWzFollow;
    }

    public boolean isSaveMarquee() {
        return this.isSaveMarquee;
    }

    public boolean isShow16bi9() {
        return this.isShow16bi9;
    }

    public boolean isShowYqm() {
        return this.isShowYqm;
    }

    public void putMirrorMapData(String str, boolean z) {
        this.mirrorMap.put(str, Boolean.valueOf(z));
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setAllTransitionsDisableOpen(boolean z) {
        this.isAllTransitionsDisableOpen = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setAllVoiceNum(int i2) {
        this.allVoiceNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgIsOpenBgLoop(boolean z) {
        this.bgIsOpenBgLoop = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgLoopTime(long j2) {
        this.bgLoopTime = j2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgLoopType(int i2) {
        this.bgLoopType = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgTransitionsTime(long j2) {
        this.bgTransitionsTime = j2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgVagueNum(int i2) {
        this.bgVagueNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setBgVolume(int i2) {
        this.bgVolume = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDbPosX(float f2) {
        this.dbPosX = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDbPosY(float f2) {
        this.dbPosY = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwHmLatitude(int i2) {
        this.djwHmLatitude = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwHmStrength(int i2) {
        this.djwHmStrength = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwKtStrength(int i2) {
        this.djwKtStrength = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwLanMuKtStrength(int i2) {
        this.djwLanMuKtStrength = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwLanMuLatitude(int i2) {
        this.djwLanMuLatitude = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwLmLatitude(int i2) {
        this.djwLmLatitude = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwSaveWidth(float f2) {
        this.djwSaveWidth = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDjwSaveWidth2(float f2) {
        this.djwSaveWidth2 = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setDoubleTool(boolean z) {
        this.isDoubleTool = z;
    }

    public void setDpiType(int i2) {
        this.dpiType = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setEditLSOProtectArea(boolean z) {
        this.editLSOProtectArea = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setFixed(boolean z) {
        this.isFixed = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setGreenMattingProtectRect(float f2, float f3, float f4, float f5) {
        this.xStart = f2;
        this.xEnd = f3;
        this.yStart = f4;
        this.yEnd = f5;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setIsFrontCamera(boolean z) {
        this.isFrontCamera = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setIsOpenGjYjz(int i2) {
        this.isOpenGjYjz = i2;
    }

    public void setKtColorType(int i2) {
        this.ktColorType = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setKtLanMuStrength(int i2) {
        this.ktLanMuStrength = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setKtReinforce(boolean z) {
        this.isKtReinforce = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setKtStrength(int i2) {
        this.ktStrength = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setLSOProtectArea(boolean z) {
        this.isLSOProtectArea = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setLanMuLatitude(int i2) {
        this.lanMuLatitude = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setLmLatitude(int i2) {
        this.lmLatitude = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeBgAlpha(boolean z) {
        this.isMarqueeBgAlpha = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeBgAlphaNum(int i2) {
        this.marqueeBgAlphaNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeBgColor(String str) {
        this.marqueeBgColor = str;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeContent(String str, boolean z) {
        this.marqueeContent = str;
        this.isSaveMarquee = z;
        String a2 = glide.a(this);
        if (z) {
            i.m(ZB_SETTING_CONFIG, a2);
        }
    }

    public void setMarqueeIsOpen(boolean z) {
        this.marqueeIsOpen = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeTemplateContentJson(String str, boolean z) {
        this.marqueeTemplateContentJson = str;
        this.isSaveMarquee = z;
        String a2 = glide.a(this);
        if (z) {
            i.m(ZB_SETTING_CONFIG, a2);
        }
    }

    public void setMarqueeTextColor(String str) {
        this.marqueeTextColor = str;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setMarqueeTextSizeNum(int i2) {
        this.marqueeTextSizeNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenBgVolume(boolean z) {
        this.isOpenBgVolume = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenCompare(boolean z) {
        this.isOpenCompare = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenFillet(boolean z) {
        this.isOpenFillet = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenKtGlCj(boolean z) {
        this.isOpenKtGlCj = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenProduct(boolean z) {
        this.isOpenProduct = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setOpenProductVolume(boolean z) {
        this.isOpenProductVolume = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setPendantTransitionsTime(long j2) {
        this.pendantTransitionsTime = j2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setPortraitTransitionsTime(long j2) {
        this.portraitTransitionsTime = j2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setProductLoop(boolean z) {
        this.isProductLoop = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setProductLoopTime(int i2) {
        this.productLoopTime = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setProductVolume(int i2) {
        this.productVolume = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setProstectRectF(RectF rectF) {
        this.prostectRectF = rectF;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setRxEdgeCropNum(int i2) {
        this.rxEdgeCropNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setRxShowHide(boolean z) {
        this.isRxShowHide = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setRxWzFollow(boolean z) {
        this.isRxWzFollow = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSaveDjwCenterX(float f2) {
        this.saveDjwCenterX = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSaveDjwCenterX2(float f2) {
        this.saveDjwCenterX2 = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSaveDjwCenterY(float f2) {
        this.saveDjwCenterY = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSaveDjwCenterY2(float f2) {
        this.saveDjwCenterY2 = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSelBgTransitions(String str) {
        this.selBgTransitions = str;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSelPendantTransitions(String str) {
        this.selPendantTransitions = str;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSelPortraitTransitions(String str) {
        this.selPortraitTransitions = str;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setShow16bi9(boolean z) {
        this.isShow16bi9 = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setShowYqm(boolean z) {
        this.isShowYqm = z;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setSoundEffectVolume(int i2) {
        this.soundEffectVolume = i2;
    }

    public void setTextSpeedNum(int i2) {
        this.textSpeedNum = i2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setTranslationX(float f2) {
        this.translationX = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setTranslationY(float f2) {
        this.translationY = f2;
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }

    public void setZbType(int i2) {
        a.b("aaae", "setZbType：" + i2);
        this.zbType = i2;
        if (i2 == 2) {
            this.ktColorType = 0;
        } else if (i2 == 4) {
            this.ktColorType = 1;
        }
        i.m(ZB_SETTING_CONFIG, glide.a(this));
    }
}
