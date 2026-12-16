package com.bytedance.android.live.core.setting.v2.update;

import com.bytedance.android.live.core.setting.SettingVersionUtils;
import com.bytedance.android.live.core.setting.v2.cache.CacheManger;
import com.bytedance.android.live.core.setting.v2.strategy.ColdUpdateStrategy;
import com.bytedance.android.live.core.setting.v2.strategy.ContextStrategy;
import com.bytedance.android.live.core.setting.v2.strategy.IUpdateStrategy;
import com.bytedance.android.live.core.setting.v2.strategy.PushUpdateStrategy;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.SettingV2Monitor;
import com.bytedance.android.live.setting.LiveSettingManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SettingIncStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J$\u0010\u0015\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/update/SettingIncStrategy;", "Lcom/bytedance/android/live/core/setting/v2/update/IIncSettingV2;", "()V", "mCacheManger", "Lcom/bytedance/android/live/core/setting/v2/cache/CacheManger;", "getMCacheManger", "()Lcom/bytedance/android/live/core/setting/v2/cache/CacheManger;", "mIsIncUpdate", "", "cacheUpdate", "scene", "Lcom/bytedance/android/live/core/setting/v2/update/SettingIncStrategy$IncScene;", "key", "", "value", "", "incUpdate", "settings", "Lcom/google/gson/JsonObject;", "extra", "incUpdateV1", "incUpdateV2", "isIncUpdate", "isUseV2", "IncScene", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingIncStrategy {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingIncStrategy f3547a = new SettingIncStrategy();

    /* renamed from: b, reason: collision with root package name */
    private static final CacheManger f3548b = new CacheManger();

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f3549c;

    /* compiled from: SettingIncStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/update/SettingIncStrategy$IncScene;", "", "(Ljava/lang/String;I)V", "COLD_LAUNCH", "FRONTIER", "STICK", "OBJECT", "live-setting_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.setting.a.f.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        COLD_LAUNCH,
        FRONTIER,
        STICK,
        OBJECT;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    private final boolean b(JsonObject jsonObject) {
        return false;
    }

    private SettingIncStrategy() {
    }

    public final CacheManger a() {
        return f3548b;
    }

    public boolean a(a aVar, JsonObject jsonObject, JsonObject jsonObject2) {
        JsonElement jsonElement;
        l.d(aVar, "scene");
        try {
            if (a(jsonObject2)) {
                SettingReportMonitor.f3543a.a("_MAIN", "///...............................开始更新数据, scene = " + aVar.name() + ": ......................///");
                SettingReportMonitor.f3543a.a("incUpdate");
                boolean b2 = b(aVar, jsonObject, jsonObject2);
                f3549c = true;
                if (LiveSettingManager.f4305a.b().getF3532a()) {
                    CacheManger cacheManger = f3548b;
                    cacheManger.a((Map<String, ? extends Object>) cacheManger.a());
                }
                SettingReportMonitor.f3543a.b("incUpdate");
                SettingReportMonitor.f3543a.a("_MAIN", "///...............................更新数据结束, 结果为: " + b2 + ".............................................///");
                return b2;
            }
            return b(jsonObject);
        } catch (Exception e) {
            SettingReportMonitor.f3543a.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            SettingV2Monitor.a(1, l.a((jsonObject2 == null || (jsonElement = jsonObject2.get("setting_update_mode")) == null) ? null : jsonElement.getAsString(), "full") ? "full" : "incr", aVar == a.COLD_LAUNCH ? "clod" : "frontier", null, -1, -1, e.getMessage());
            return false;
        }
    }

    public boolean a(JsonObject jsonObject) {
        if (jsonObject != null) {
            JsonElement jsonElement = jsonObject.get("setting_version");
            if (l.a(jsonElement != null ? jsonElement.getAsString() : null, "v2")) {
                return true;
            }
        }
        return false;
    }

    public boolean b() {
        return SettingVersionUtils.a();
    }

    private final boolean b(a aVar, JsonObject jsonObject, JsonObject jsonObject2) {
        int i = b.f3553a[aVar.ordinal()];
        if (i == 1) {
            return ContextStrategy.a(new ContextStrategy((IUpdateStrategy) ZeusTransformUtils.preCheckCast(new ColdUpdateStrategy(), IUpdateStrategy.class, "com.byted.broadcast.lite")), jsonObject, jsonObject2, null, 4, null);
        }
        if (i != 2) {
            return false;
        }
        return ContextStrategy.a(new ContextStrategy((IUpdateStrategy) ZeusTransformUtils.preCheckCast(new PushUpdateStrategy(), IUpdateStrategy.class, "com.byted.broadcast.lite")), jsonObject, jsonObject2, null, 4, null);
    }
}
