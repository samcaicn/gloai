package com.bytedance.android.live.core.setting;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: SettingTracer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/core/setting/SettingTracer;", "", "()V", "TAG", "", "trace", "", "info", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingTracer {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingTracer f3580a = new SettingTracer();

    private SettingTracer() {
    }

    @JvmStatic
    public static final void a(String str) {
        kotlin.jvm.internal.l.d(str, "info");
        if (LiveSettingOldContext.b()) {
            Log.d("LiveSetting", str);
        }
        LiveSettingOldContext.b("LiveSetting", str);
    }
}
