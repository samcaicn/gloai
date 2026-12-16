package com.oplus.content.res;

import android.content.res.Resources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusResources {
    private final Resources mResources;

    public OplusResources(Resources resources) {
        this.mResources = resources;
    }

    public boolean getThemeChanged() {
        return this.mResources.mResourcesExt.getThemeChanged();
    }

    public void setIsThemeChanged(boolean changed) {
        this.mResources.mResourcesExt.setIsThemeChanged(changed);
    }
}
