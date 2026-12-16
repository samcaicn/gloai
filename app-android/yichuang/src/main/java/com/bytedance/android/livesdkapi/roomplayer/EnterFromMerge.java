package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EnterFromMerge.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EnterFromMerge;", "", "(Ljava/lang/String;I)V", "lowerName", "", "HOMEPAGE_HOT", "HOMEPAGE_HOT_TASK", "LIVE_CHANNEL", "CONTENT_PLAY_DETAIL", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum EnterFromMerge {
    HOMEPAGE_HOT,
    HOMEPAGE_HOT_TASK,
    LIVE_CHANNEL,
    CONTENT_PLAY_DETAIL;

    public static EnterFromMerge valueOf(String str) {
        return (EnterFromMerge) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnterFromMerge.class, str), EnterFromMerge.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String lowerName() {
        String name = name();
        Locale locale = Locale.ENGLISH;
        l.b(locale, "Locale.ENGLISH");
        Objects.requireNonNull(name, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = name.toLowerCase(locale);
        l.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
