package com.bytedance.android.livesdk.utils;

import android.app.Dialog;

/* compiled from: LiveDialogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ak {
    public static void a(Dialog dialog, int i) {
        if (dialog == null) {
            return;
        }
        try {
            dialog.requestWindowFeature(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
