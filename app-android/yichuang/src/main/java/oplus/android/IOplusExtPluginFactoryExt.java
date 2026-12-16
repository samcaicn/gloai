package oplus.android;

import android.common.IOplusCommonFeature;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusExtPluginFactoryExt {
    default <T extends IOplusCommonFeature> T getFeature(T def, Object... vars) {
        return def;
    }
}
