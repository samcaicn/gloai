package com.oplus.font;

import android.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusFontManager extends IOplusBaseFontManager {
    public static final IOplusFontManager DEFAULT = new IOplusFontManager() { // from class: com.oplus.font.IOplusFontManager.1
    };
    public static final String NAME = "OplusFontManager";

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusFontManager;
    }

    default IOplusFontManager getDefault() {
        return DEFAULT;
    }
}
