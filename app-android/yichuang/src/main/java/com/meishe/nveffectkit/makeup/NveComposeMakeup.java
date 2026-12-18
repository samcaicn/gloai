package com.meishe.nveffectkit.makeup;

import glide.s_.a.d.a_;
import java.io.Serializable;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NveComposeMakeup implements Serializable {
    private String assetsDirectory;
    private String cover;
    private a effectContent;
    private float intensity = 1.0f;
    private String minSdkVersion;
    private String name;
    private String supportedAspectRatio;
    private List<Object> translation;
    private String uuid;
    private int version;

    public String getAssetsDirectory() {
        return this.assetsDirectory;
    }

    public String getCover() {
        return this.cover;
    }

    public a getEffectContent() {
        return this.effectContent;
    }

    public float getIntensity() {
        return this.intensity;
    }

    public String getMinSdkVersion() {
        return this.minSdkVersion;
    }

    public String getName() {
        return this.name;
    }

    public String getSupportedAspectRatio() {
        return this.supportedAspectRatio;
    }

    public List<Object> getTranslation() {
        return this.translation;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int getVersion() {
        return this.version;
    }

    public void setAssetsDirectory(String str) {
        this.assetsDirectory = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setEffectContent(a aVar) {
    }

    public void setIntensity(float f2) {
        this.intensity = f2;
    }

    public void setMinSdkVersion(String str) {
        this.minSdkVersion = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSupportedAspectRatio(String str) {
        this.supportedAspectRatio = str;
    }

    public void setTranslation(List<Object> list) {
        this.translation = list;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVersion(int i2) {
        this.version = i2;
    }
}
