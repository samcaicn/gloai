package com.bytedance.android.uicomponent;

import com.ss.android.ugc.aweme.crossplatform.SkinHelper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DouyinThemeManager {
    public static boolean isDouyinLight() {
        try {
            return SkinHelper.isWhite();
        } catch (Throwable unused) {
            return false;
        }
    }
}
