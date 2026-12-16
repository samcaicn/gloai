package com.bytedance.android.live.core.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CommonUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {
    public static boolean a() {
        try {
            return ZeusTransformUtils.forName("miui.os.Build", "com.byted.broadcast.lite") != null;
        } catch (Exception unused) {
            return false;
        }
    }
}
