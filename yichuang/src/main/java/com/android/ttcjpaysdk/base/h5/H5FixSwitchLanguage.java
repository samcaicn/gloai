package com.android.ttcjpaysdk.base.h5;

import android.os.Build;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class H5FixSwitchLanguage {
    private static boolean isDo = false;

    public static void doFix() {
        if (CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE.equals(CJPayHostInfo.languageTypeStr) && Build.VERSION.SDK_INT >= 24 && !isDo) {
            try {
                if (CJPayHostInfo.applicationContext != null) {
                    new WebView(CJPayHostInfo.applicationContext).destroy();
                }
                isDo = true;
            } catch (Exception unused) {
            }
        }
    }
}
