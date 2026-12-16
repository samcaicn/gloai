package com.bytedance.android.live.core.setting.v2.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.setting.v2.cache.ICacheManger;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: LocalUpdateManger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fJ\b\u0010\u000e\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0010\u001a\u00020\nH\u0002J/\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u0001H\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J/\u0010\u0017\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u0001H\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010\u001a\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u001c\u0010\u001c\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u001c\u0010\u001d\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fH\u0002J\u001c\u0010\u001e\u001a\u00020\u00072\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fH\u0002J\"\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fJ\u001e\u0010\"\u001a\u00020\u00192\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fJ\"\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/storage/LocalUpdateManger;", "", "()V", "mStorageAction", "Lcom/bytedance/android/live/core/setting/v2/storage/LiveSpStorageAction;", "mTestStorageAction", "clear", "", "containsTestKey", "key", "", "getAll", "", "getLocalMap", "getOnlineSpFile", "getTestOriginValue", "getTestSpFile", "getTestValue", "T", "defaultValue", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getValue", "lazyTestFile", "", "minusMap", "map", "minusTestMap", "plusMap", "plusTestMap", "update", "operation", "Lcom/bytedance/android/live/core/setting/v2/cache/ICacheManger$Operation;", "updateAllCacheMap", "allCacheMap", "updateTest", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LocalUpdateManger {

    /* renamed from: a, reason: collision with root package name */
    private final LiveSpStorageAction f3538a = new LiveSpStorageAction((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), c());

    /* renamed from: b, reason: collision with root package name */
    private LiveSpStorageAction f3539b;

    private final String c() {
        return "ttlive_sdk_shared_pref_cache_v2";
    }

    private final String d() {
        return "ttlive_sdk_shared_pref_cache_v2_test_mock";
    }

    public final void a(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        LiveSpStorageAction liveSpStorageAction = this.f3538a;
        Map map3 = null;
        if (map2 != null) {
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                boolean z = false;
                if (n.b((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), "__origin_Type__", false, 2, (Object) null) && (l.a(entry.getValue(), 4) || l.a(entry.getValue(), 3))) {
                    z = true;
                }
                if (z) {
                    map4.put(entry.getKey(), entry.getValue());
                }
            }
            map3 = map4;
        }
        liveSpStorageAction.a((Map<String, ? extends Object>) map3);
    }

    public final boolean update(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(bVar, "operation");
        l.d(map2, "map");
        int i = c.f3540a[bVar.ordinal()];
        if (i == 1) {
            return b(map2);
        }
        if (i == 2) {
            return c(map2);
        }
        throw new kotlin.l();
    }

    public final <T> T a(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        return (T) this.f3538a.a(str, (String) t, type2);
    }

    public final boolean a() {
        return this.f3538a.b();
    }

    public final Map<String, Object> b() {
        return this.f3538a.a();
    }

    public final boolean a(ICacheManger.b bVar, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(bVar, "operation");
        l.d(map2, "map");
        e();
        int i = c.f3541b[bVar.ordinal()];
        if (i == 1) {
            return d(map2);
        }
        if (i == 2) {
            return e(map2);
        }
        throw new kotlin.l();
    }

    public final <T> T b(String str, T t, Type type) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        e();
        LiveSpStorageAction liveSpStorageAction = this.f3539b;
        if (liveSpStorageAction != null) {
            return (T) liveSpStorageAction.a(str, (String) t, type2);
        }
        return null;
    }

    public final boolean a(String str) {
        l.d(str, "key");
        e();
        LiveSpStorageAction liveSpStorageAction = this.f3539b;
        return liveSpStorageAction != null && liveSpStorageAction.b(str);
    }

    public final Object b(String str) {
        l.d(str, "key");
        e();
        LiveSpStorageAction liveSpStorageAction = this.f3539b;
        if (liveSpStorageAction != null) {
            return liveSpStorageAction.c(str);
        }
        return null;
    }

    private final void e() {
        if (this.f3539b == null) {
            this.f3539b = new LiveSpStorageAction((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), d());
        }
    }

    private final boolean b(Map<String, ? extends Object> map) {
        int i;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        SharedPreferences.Editor c2 = this.f3538a.c();
        if (c2 != null) {
            Iterator it = map2.entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (this.f3538a.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) entry.getValue(), c2)) {
                    i++;
                }
            }
            c2.apply();
        } else {
            i = 0;
        }
        SettingReportMonitor.f3543a.a("_MAIN", "SP plus：本次总共数据条数：" + map2.size() + ", plus成功条数 " + i);
        return i == map2.size();
    }

    private final boolean c(Map<String, ? extends Object> map) {
        int i;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        SharedPreferences.Editor c2 = this.f3538a.c();
        if (c2 != null) {
            Iterator it = map2.entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                if (this.f3538a.a((String) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey(), String.class, "com.byted.broadcast.lite"))) {
                    i++;
                }
            }
            c2.apply();
        } else {
            i = 0;
        }
        SettingReportMonitor.f3543a.a("_MAIN", "SP minus： 本次总共数据条数：" + map2.size() + ", minus成功条数 " + i);
        return i == map2.size();
    }

    private final boolean d(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = map2.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            LiveSpStorageAction liveSpStorageAction = this.f3539b;
            if (l.a(liveSpStorageAction != null ? Boolean.valueOf(liveSpStorageAction.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) entry.getValue())) : null, true)) {
                i++;
            }
        }
        SettingReportMonitor.f3543a.a("_MAIN", "SP plus：本次Test总共数据条数：" + map2.size() + ", plus成功条数 " + i);
        return i == map2.size();
    }

    private final boolean e(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Iterator it = map2.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            LiveSpStorageAction liveSpStorageAction = this.f3539b;
            if (l.a(liveSpStorageAction != null ? Boolean.valueOf(liveSpStorageAction.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"))) : null, true)) {
                i++;
            }
        }
        SettingReportMonitor.f3543a.a("_MAIN", "SP minus： 本次Test总共数据条数：" + map2.size() + ", minus成功条数 " + i);
        return i == map2.size();
    }
}
