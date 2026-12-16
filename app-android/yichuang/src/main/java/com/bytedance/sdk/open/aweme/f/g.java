package com.bytedance.sdk.open.aweme.f;

import android.text.TextUtils;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public static void a(View view, int i) {
        if (view == null || view.getVisibility() == i || !a(i)) {
            return;
        }
        view.setVisibility(i);
    }

    public static boolean a() {
        return TextUtils.equals("chinaexternal", "chinainternal");
    }

    private static boolean a(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static boolean b() {
        return TextUtils.equals("chinaexternal", "chinaexternal");
    }
}
