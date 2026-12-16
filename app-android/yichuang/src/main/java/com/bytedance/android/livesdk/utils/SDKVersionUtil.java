package com.bytedance.android.livesdk.utils;

import android.os.Build;
import kotlin.Metadata;

/* compiled from: SDKVersionUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/utils/SDKVersionUtil;", "", "()V", "isAboveJellyBeanMR1", "", "isAboveLollipop", "isAboveOreo", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.bj, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SDKVersionUtil {
    public static final SDKVersionUtil a = new SDKVersionUtil();

    private SDKVersionUtil() {
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 17;
    }

    public final boolean b() {
        return Build.VERSION.SDK_INT >= 21;
    }
}
