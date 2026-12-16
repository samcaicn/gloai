package com.bytedance.android.live.lifecycle;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.u.c.q;
import com.bytedance.android.logsdk.a.b.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveLifecycleLogManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/lifecycle/LiveLifecycleLogManager;", "", "()V", "getActivityLifecycleLogObserver", "Lcom/bytedance/android/logsdk/collect/observer/ActivityLifecycleLogObserver;", "getLifecycleLogObserver", "Lcom/bytedance/android/logsdk/collect/observer/LifecycleLogObserver;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveLifecycleLogManager {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveLifecycleLogManager f4252a = new LiveLifecycleLogManager();

    private LiveLifecycleLogManager() {
    }

    @JvmStatic
    public static final a a() {
        SettingKey settingKey = LiveSettingKeys.LIVE_LOGSDK_CONFIG;
        l.b(settingKey, "LiveSettingKeys.LIVE_LOGSDK_CONFIG");
        Object value = settingKey.getValue();
        l.b(value, "LiveSettingKeys.LIVE_LOGSDK_CONFIG.value");
        if (((q) ZeusTransformUtils.preCheckCast(value, q.class, "com.byted.broadcast.lite")).b()) {
            return a.a;
        }
        return null;
    }
}
