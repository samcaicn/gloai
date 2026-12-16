package com.luxin.yichuang.bean;

import android.text.TextUtils;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantTierBean {
    private BgBean.RelevancePendantBean adjustPendant;
    private List<BgBean> bgBeanList;
    private String bgPath;
    private int djwCut;
    private int djwShowOrHide;
    private boolean isEdit;
    private boolean isPendant;
    private boolean isPendantOneTier;
    private boolean isShowGjLayer;
    private boolean isTierFollow;
    private boolean isYanBo;
    private List<BgBean.locusAnimBean> locusAnimBeanList;
    private String portraitAnim;
    private BgBean.RelevancePendantBean previewPendant;
    private List<BgBean.ProductBean> productBeanList;
    private String refreshTier;
    private int refreshType;
    private List<BgBean.RelevancePendantBean> relevancePedantList;
    private long showDefaultPendantId;
    private PendantCustomEntity showPendantCustomEntity;
    private String showTierInfo;
    private String tierName;
    private PendantCustomEntity usePendantCustomEntity;
    private boolean isForegroundSwitchOpen = false;
    private boolean isForegroundSoundOpen = false;
    private boolean isPortraitShow = false;
    private int greenLiveStatus = 0;

    private void isPendantTier(String str) {
        setIsPendant(TextUtils.equals("A", str) || TextUtils.equals("B", str) || TextUtils.equals("C", str) || TextUtils.equals("U", str) || TextUtils.equals("V", str) || TextUtils.equals("W", str));
    }

    public BgBean.RelevancePendantBean getAdjustPendant() {
        return this.adjustPendant;
    }

    public List<BgBean> getBgBeanList() {
        if (this.bgBeanList == null) {
            this.bgBeanList = new ArrayList();
        }
        return this.bgBeanList;
    }

    public String getBgPath() {
        return this.bgPath;
    }

    public int getDjwCut() {
        return this.djwCut;
    }

    public int getDjwShowOrHide() {
        return this.djwShowOrHide;
    }

    public int getGreenLiveStatus() {
        return this.greenLiveStatus;
    }

    public List<BgBean.locusAnimBean> getLocusAnimBeanList() {
        if (this.locusAnimBeanList == null) {
            this.locusAnimBeanList = new ArrayList();
        }
        return this.locusAnimBeanList;
    }

    public String getPortraitAnim() {
        return TextUtils.isEmpty(this.portraitAnim) ? "no_animation" : this.portraitAnim;
    }

    public BgBean.RelevancePendantBean getPreviewPendant() {
        return this.previewPendant;
    }

    public List<BgBean.ProductBean> getProductBeanList() {
        if (this.productBeanList == null) {
            this.productBeanList = new ArrayList();
        }
        return this.productBeanList;
    }

    public String getRefreshTier() {
        return this.refreshTier;
    }

    public int getRefreshType() {
        return this.refreshType;
    }

    public List<BgBean.RelevancePendantBean> getRelevancePedantList() {
        if (this.relevancePedantList == null) {
            this.relevancePedantList = new ArrayList();
        }
        return this.relevancePedantList;
    }

    public long getShowDefaultPendantId() {
        return this.showDefaultPendantId;
    }

    public PendantCustomEntity getShowPendantCustomEntity() {
        return this.showPendantCustomEntity;
    }

    public String getShowTierInfo() {
        if (TextUtils.isEmpty(this.showTierInfo)) {
            this.showTierInfo = "";
        }
        return this.showTierInfo;
    }

    public String getTierName() {
        return this.tierName;
    }

    public PendantCustomEntity getUsePendantCustomEntity() {
        return this.usePendantCustomEntity;
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    public boolean isForegroundSoundOpen() {
        return this.isForegroundSoundOpen;
    }

    public boolean isForegroundSwitchOpen() {
        return this.isForegroundSwitchOpen;
    }

    public boolean isPendant() {
        return this.isPendant;
    }

    public boolean isPendantOneTier() {
        return TextUtils.equals(this.tierName, "B");
    }

    public boolean isPortraitShow() {
        return this.isPortraitShow;
    }

    public boolean isShowGjLayer() {
        return this.isShowGjLayer;
    }

    public boolean isTierFollow() {
        return this.isTierFollow;
    }

    public boolean isYanBo() {
        return this.isYanBo;
    }

    public void setAdjustPendant(BgBean.RelevancePendantBean relevancePendantBean) {
        this.adjustPendant = relevancePendantBean;
    }

    public void setBgBeanList(List<BgBean> list) {
        this.bgBeanList = list;
    }

    public void setBgPath(String str) {
        this.bgPath = str;
    }

    public void setDjwCut(int i) {
        this.djwCut = i;
    }

    public void setDjwShowOrHide(int i) {
        this.djwShowOrHide = i;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
    }

    public void setForegroundSoundOpen(boolean z) {
        this.isForegroundSoundOpen = z;
    }

    public void setForegroundSwitchOpen(boolean z) {
        this.isForegroundSwitchOpen = z;
    }

    public void setGreenLiveStatus(int i) {
        this.greenLiveStatus = i;
    }

    public void setIsPendant(boolean z) {
        this.isPendant = z;
    }

    public void setLocusAnimBeanList(List<BgBean.locusAnimBean> list) {
        this.locusAnimBeanList = list;
    }

    public void setPendantOneTier(boolean z) {
        this.isPendantOneTier = z;
    }

    public void setPortraitAnim(String str) {
        this.portraitAnim = str;
    }

    public void setPortraitShow(boolean z) {
        this.isPortraitShow = z;
    }

    public void setPreviewPendant(BgBean.RelevancePendantBean relevancePendantBean) {
        this.previewPendant = relevancePendantBean;
    }

    public void setProductBeanList(List<BgBean.ProductBean> list) {
        this.productBeanList = list;
    }

    public void setRefreshTier(String str) {
        this.refreshTier = str;
    }

    public void setRefreshType(int i) {
        this.refreshType = i;
    }

    public void setRelevancePedantList(List<BgBean.RelevancePendantBean> list) {
        this.relevancePedantList = list;
    }

    public void setShowDefaultPendantId(long j) {
        this.showDefaultPendantId = j;
    }

    public void setShowGjLayer(boolean z) {
        this.isShowGjLayer = z;
    }

    public void setShowPendantCustomEntity(PendantCustomEntity pendantCustomEntity) {
        this.showPendantCustomEntity = pendantCustomEntity;
    }

    public void setShowTierInfo(String str) {
        this.showTierInfo = str;
    }

    public void setTierFollow(boolean z) {
        this.isTierFollow = z;
    }

    public void setTierName(String str) {
        this.tierName = str;
        isPendantTier(str);
    }

    public void setUsePendantCustomEntity(PendantCustomEntity pendantCustomEntity) {
        this.usePendantCustomEntity = pendantCustomEntity;
    }

    public void setYanBo(boolean z) {
        this.isYanBo = z;
    }
}
