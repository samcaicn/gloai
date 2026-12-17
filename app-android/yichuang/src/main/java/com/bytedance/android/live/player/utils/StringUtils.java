package com.bytedance.android.live.player.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: StringUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/player/utils/StringUtils;", "", "()V", "equal", "", "s1", "", "s2", "isEmpty", "s", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.live.player.utils.StringUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StringUtils {
    public static final StringUtils StringUtils = new StringUtils();

    private StringUtils() {
    }

    public final boolean StringUtils(String str, String str2) {
        l.e(str2, "s2");
        return (StringUtils(str) && StringUtils(str2)) || (str != null && l.StringUtils(str, str2));
    }

    public final boolean StringUtils(String str) {
        return str == null || str.length() == 0;
    }
}
