package com.mediatek.internal.os;

import android.app.ActivityThread;
import android.content.Context;
import android.widget.Toast;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class HbtToast {
    public static boolean showToast = false;

    public static void show() {
        if (showToast) {
            Toast.makeText((Context) ActivityThread.currentActivityThread().getSystemUiContext(), (CharSequence) "[Mediatek HBT]\nOptimizing 32-bit app", 3).show();
        }
    }
}
