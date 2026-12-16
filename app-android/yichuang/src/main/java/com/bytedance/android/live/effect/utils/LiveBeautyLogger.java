package com.bytedance.android.live.effect.utils;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveBeautyLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0002\u001a\u0004\b\u0006\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/effect/utils/LiveBeautyLogger;", "", "()V", "PAGE_LIVE_DETAIL", "", "PAGE_LIVE_TAKE", "isDefault", "", "isDefault$annotations", "()Z", "setDefault", "(Z)V", "endLogger", "", "selectLogger", "beautyType", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.j.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveBeautyLogger {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveBeautyLogger f4031a = new LiveBeautyLogger();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f4032b;

    private LiveBeautyLogger() {
    }

    public static final void a(boolean z) {
        f4032b = z;
    }

    @JvmStatic
    public static final void a(String str) {
        l.d(str, "beautyType");
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("beauty_type", str);
        LiveEffectContext.f3807a.a().b().a("livesdk_beauty_select", hashMap);
    }
}
