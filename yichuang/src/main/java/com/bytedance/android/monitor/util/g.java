package com.bytedance.android.monitor.util;

import com.bytedance.geckox.Constants;
import java.util.UUID;

/* compiled from: NavigationUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public static String a() {
        return System.currentTimeMillis() + Constants.KEY_SEPARATOR + UUID.randomUUID().toString();
    }
}
