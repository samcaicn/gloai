package com.bytedance.android.live.core.setting.v2.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.setting.v2.helper.SettingGsonHelper;
import com.bytedance.android.live.core.setting.v2.helper.SettingOptConfig;
import com.bytedance.android.live.core.setting.v2.helper.a;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.google.gson.internal.LinkedTreeMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveSpStorageAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\bH\u0016J\u0016\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016J!\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u001aJ!\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u001aJ)\u0010\u001c\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u001fJ!\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0002\u0010#J!\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020%H\u0002¢\u0006\u0002\u0010&J!\u0010'\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010(J+\u0010)\u001a\u0004\u0018\u00010!2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020!H\u0002¢\u0006\u0002\u0010*J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J!\u0010-\u001a\u0004\u0018\u00010%2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020%H\u0002¢\u0006\u0002\u0010&J+\u0010.\u001a\u0004\u0018\u00010%2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020%H\u0002¢\u0006\u0002\u0010/J!\u00100\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010(J\u0012\u00101\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0002J!\u00102\u001a\u0004\u0018\u0001032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u000203H\u0002¢\u0006\u0002\u00104J\u001e\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0002J\u0014\u00106\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J3\u00107\u001a\u0004\u0018\u0001H8\"\u0004\b\u0000\u001082\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u0001H82\b\u0010:\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020>2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J/\u0010?\u001a\u00020\u0013\"\u0004\b\u0000\u001082\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u0001H82\u0006\u0010@\u001a\u00020,H\u0016¢\u0006\u0002\u0010AJ\u0012\u0010B\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016J'\u0010C\u001a\u00020\u0013\"\u0004\b\u0000\u001082\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u0001H8H\u0016¢\u0006\u0002\u0010DJ&\u0010E\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020\u00132\n\b\u0002\u0010@\u001a\u0004\u0018\u00010,H\u0002J&\u0010F\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020\u001e2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010,H\u0002J&\u0010G\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\"\u001a\u0002032\n\b\u0002\u0010@\u001a\u0004\u0018\u00010,H\u0002J(\u0010H\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010@\u001a\u0004\u0018\u00010,H\u0002J\u0012\u0010I\u001a\u00020\u00132\b\u0010@\u001a\u0004\u0018\u00010,H\u0002R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/storage/LiveSpStorageAction;", "Lcom/bytedance/android/live/core/setting/v2/storage/ILiveSpStorageAction;", "context", "Landroid/content/Context;", "fileName", "", "(Landroid/content/Context;Ljava/lang/String;)V", "mAllCacheMap", "", "", "getMAllCacheMap$live_setting_release", "()Ljava/util/Map;", "setMAllCacheMap$live_setting_release", "(Ljava/util/Map;)V", "mContext", "mFileName", "mSpf", "Landroid/content/SharedPreferences;", "clear", "", "containsKey", "key", "getAll", "getAllMap", "getBoolean", "defValue", "(Ljava/lang/String;Z)Ljava/lang/Boolean;", "getBooleanByAll", "getBooleanByType", "originType", "", "(Ljava/lang/Integer;Ljava/lang/String;Z)Z", "getCompatibleDouble", "", "value", "(Ljava/lang/String;D)Ljava/lang/Double;", "getCompatibleFloat", "", "(Ljava/lang/String;F)Ljava/lang/Float;", "getCompatibleInt", "(Ljava/lang/String;I)Ljava/lang/Integer;", "getDoubleByType", "(Ljava/lang/Integer;Ljava/lang/String;D)Ljava/lang/Double;", "getEditor", "Landroid/content/SharedPreferences$Editor;", "getFloatByAll", "getFloatByType", "(Ljava/lang/Integer;Ljava/lang/String;F)Ljava/lang/Float;", "getInt", "getIntType", "getLong", "", "(Ljava/lang/String;J)Ljava/lang/Long;", "getString", "getTestOriginValue", "getValue", "T", "defaultValue", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "lazyInit", "", "put", "editor", "(Ljava/lang/String;Ljava/lang/Object;Landroid/content/SharedPreferences$Editor;)Z", "remove", "save", "(Ljava/lang/String;Ljava/lang/Object;)Z", "setBoolean", "setInt", "setLong", "setString", "submit", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSpStorageAction {

    /* renamed from: a, reason: collision with root package name */
    private Context f3535a;

    /* renamed from: b, reason: collision with root package name */
    private SharedPreferences f3536b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3537c;
    private Map<String, ? extends Object> d;

    public LiveSpStorageAction(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(str, "fileName");
        this.f3535a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f3537c = str;
    }

    public final void a(Map<String, ? extends Object> map) {
        this.d = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    public <T> boolean a(String str, T t) {
        d(this.f3537c);
        if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
            a(this, str, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 4, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, String.class)) {
            a(this, str, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 3, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
            a(this, str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).intValue(), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 2, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, Long.class)) {
            a(this, str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).longValue(), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 2, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, Float.class)) {
            a(this, str, t.toString(), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 3, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, LinkedTreeMap.class)) {
            a(this, str, SettingGsonHelper.f3529a.a().toJson(t), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 0, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        if (ZeusTransformUtils.instanceOf(t, ArrayList.class)) {
            a(this, str, SettingGsonHelper.f3529a.a().toJson(t), (SharedPreferences.Editor) null, 4, (Object) null);
            return a(this, "__origin_Type__" + str, 1, (SharedPreferences.Editor) null, 4, (Object) null);
        }
        return a(this, str, SettingGsonHelper.f3529a.a().toJson(t), (SharedPreferences.Editor) null, 4, (Object) null);
    }

    public <T> boolean a(String str, T t, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        l.d(editor2, "editor");
        d(this.f3537c);
        if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
            a(str, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), editor2);
            return a("__origin_Type__" + str, 4, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, String.class)) {
            a(str, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"), editor2);
            return a("__origin_Type__" + str, 3, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
            a(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).intValue(), editor2);
            return a("__origin_Type__" + str, 2, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, Long.class)) {
            a(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).longValue(), editor2);
            return a("__origin_Type__" + str, 2, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, Float.class)) {
            a(str, t.toString(), editor2);
            return a("__origin_Type__" + str, 3, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, Double.class)) {
            a(str, t.toString(), editor2);
            return a("__origin_Type__" + str, 3, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, LinkedTreeMap.class)) {
            a(str, SettingGsonHelper.f3529a.a().toJson(t), editor2);
            return a("__origin_Type__" + str, 0, editor2);
        }
        if (ZeusTransformUtils.instanceOf(t, ArrayList.class)) {
            a(str, SettingGsonHelper.f3529a.a().toJson(t), editor2);
            return a("__origin_Type__" + str, 1, editor2);
        }
        return a(str, SettingGsonHelper.f3529a.a().toJson(t), editor2);
    }

    public Map<String, Object> a() {
        Map<String, ?> all;
        d(this.f3537c);
        SharedPreferences sharedPreferences = this.f3536b;
        return (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite") : all;
    }

    public boolean a(String str) {
        d(this.f3537c);
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences == null || !sharedPreferences.contains(str)) {
            return true;
        }
        String str2 = "__origin_Type__" + str;
        SharedPreferences sharedPreferences2 = this.f3536b;
        if (sharedPreferences2 != null && sharedPreferences2.contains(str2)) {
            SharedPreferences.Editor c2 = c();
            a(c2 != null ? c2.remove(str2) : null);
        }
        SharedPreferences.Editor c3 = c();
        return a(c3 != null ? c3.remove(str) : null);
    }

    public boolean b(String str) {
        d(this.f3537c);
        SharedPreferences sharedPreferences = this.f3536b;
        return sharedPreferences != null && sharedPreferences.contains(str);
    }

    public <T> T a(String str, T t, Type type) {
        Map<String, ?> all;
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        d(this.f3537c);
        if (t == null) {
            SharedPreferences sharedPreferences = this.f3536b;
            Object obj = (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.get(str);
            if (obj != null) {
                return (T) SettingGsonHelper.f3529a.a().fromJson(obj.toString(), type2);
            }
            return null;
        }
        if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
            t = (T) a(str, ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        } else if (ZeusTransformUtils.instanceOf(t, String.class)) {
            t = (T) a(str, (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite"));
        } else if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
            t = (T) b(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).intValue());
        } else if (ZeusTransformUtils.instanceOf(t, Long.class)) {
            t = (T) a(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).longValue());
        } else if (ZeusTransformUtils.instanceOf(t, Float.class)) {
            t = (T) a(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).floatValue());
        } else if (ZeusTransformUtils.instanceOf(t, Double.class)) {
            t = (T) a(str, ((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).doubleValue());
        } else if (SettingOptConfig.f3531a.a()) {
            String a2 = a(str, (String) null);
            if (a2 != null) {
                t = (T) SettingGsonHelper.f3529a.a().fromJson(a2, type2);
            }
        } else {
            t = (T) SettingGsonHelper.f3529a.a().fromJson(a(str, SettingGsonHelper.f3529a.a().toJson(t)), type2);
        }
        if (ZeusTransformUtils.instanceOf(t, Object.class)) {
            return t;
        }
        return null;
    }

    public Object c(String str) {
        Map<String, ?> all;
        d(this.f3537c);
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) {
            return null;
        }
        return all.get(str);
    }

    public boolean b() {
        SharedPreferences.Editor clear;
        d(this.f3537c);
        SharedPreferences.Editor c2 = c();
        return (c2 == null || (clear = c2.clear()) == null || !clear.commit()) ? false : true;
    }

    public SharedPreferences.Editor c() {
        d(this.f3537c);
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    private final void d(String str) {
        Context context;
        if (this.f3536b != null || (context = this.f3535a) == null) {
            return;
        }
        this.f3536b = context.getSharedPreferences(str, 0);
    }

    private final boolean a(SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 == null) {
            return false;
        }
        editor2.apply();
        return true;
    }

    static /* synthetic */ boolean a(LiveSpStorageAction liveSpStorageAction, String str, String str2, SharedPreferences.Editor editor, int i, Object obj) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            editor2 = (SharedPreferences.Editor) ZeusTransformUtils.preCheckCast((Object) null, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        }
        return liveSpStorageAction.a(str, str2, editor2);
    }

    private final boolean a(String str, String str2, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 != null) {
            return editor2.putString(str, str2) != null;
        }
        SharedPreferences.Editor c2 = c();
        return a(c2 != null ? c2.putString(str, str2) : null);
    }

    static /* synthetic */ boolean a(LiveSpStorageAction liveSpStorageAction, String str, boolean z, SharedPreferences.Editor editor, int i, Object obj) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            editor2 = (SharedPreferences.Editor) ZeusTransformUtils.preCheckCast((Object) null, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        }
        return liveSpStorageAction.a(str, z, editor2);
    }

    private final boolean a(String str, boolean z, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 != null) {
            return editor2.putBoolean(str, z) != null;
        }
        SharedPreferences.Editor c2 = c();
        return a(c2 != null ? c2.putBoolean(str, z) : null);
    }

    static /* synthetic */ boolean a(LiveSpStorageAction liveSpStorageAction, String str, int i, SharedPreferences.Editor editor, int i2, Object obj) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if ((i2 & 4) != 0) {
            editor2 = (SharedPreferences.Editor) ZeusTransformUtils.preCheckCast((Object) null, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        }
        return liveSpStorageAction.a(str, i, editor2);
    }

    private final boolean a(String str, int i, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 != null) {
            return editor2.putInt(str, i) != null;
        }
        SharedPreferences.Editor c2 = c();
        return a(c2 != null ? c2.putInt(str, i) : null);
    }

    static /* synthetic */ boolean a(LiveSpStorageAction liveSpStorageAction, String str, long j, SharedPreferences.Editor editor, int i, Object obj) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            editor2 = (SharedPreferences.Editor) ZeusTransformUtils.preCheckCast((Object) null, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        }
        return liveSpStorageAction.a(str, j, editor2);
    }

    private final boolean a(String str, long j, SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, "com.byted.broadcast.lite");
        if (editor2 != null) {
            return editor2.putLong(str, j) != null;
        }
        SharedPreferences.Editor c2 = c();
        return a(c2 != null ? c2.putLong(str, j) : null);
    }

    private final String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(str, str2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    private final Boolean a(String str, boolean z) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            try {
                int e = e(str);
                if (e == -1) {
                    str = b(str, z);
                } else {
                    str = Boolean.valueOf(a(Integer.valueOf(e), str, z));
                }
                return str;
            } catch (Exception e2) {
                SettingReportMonitor.f3543a.a((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                return b(str, z);
            }
        }
        return Boolean.valueOf(z);
    }

    private final Integer a(String str, int i) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null) {
            return Integer.valueOf(sharedPreferences.getInt(str, i));
        }
        return null;
    }

    private final Integer b(String str, int i) {
        Long a2 = a(str, i);
        if (a2 != null) {
            return Integer.valueOf(a.a(((Number) ZeusTransformUtils.preCheckCast(a2, Number.class, "com.byted.broadcast.lite")).longValue(), i));
        }
        return Integer.valueOf(i);
    }

    private final Long a(String str, long j) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null) {
            return Long.valueOf(sharedPreferences.getLong(str, j));
        }
        return null;
    }

    private final Double a(String str, double d) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            int e = e(str);
            if (e == -1) {
                return Double.valueOf(a.a(a(str, String.valueOf(d)), d));
            }
            return a(Integer.valueOf(e), str, d);
        }
        return Double.valueOf(d);
    }

    private final Float a(String str, float f) {
        SharedPreferences sharedPreferences = this.f3536b;
        if (sharedPreferences != null && sharedPreferences.contains(str)) {
            int e = e(str);
            if (e == -1) {
                return b(str, f);
            }
            return a(Integer.valueOf(e), str, f);
        }
        return Float.valueOf(f);
    }

    private final Boolean b(String str, boolean z) {
        Map<String, ?> all;
        SharedPreferences sharedPreferences = this.f3536b;
        Object obj = (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.get(str);
        if (obj != null) {
            z = a.a(obj, z);
        }
        return Boolean.valueOf(z);
    }

    private final boolean a(Integer num, String str, boolean z) {
        if (num != null && num.intValue() == 4) {
            SharedPreferences sharedPreferences = this.f3536b;
            Boolean valueOf = sharedPreferences != null ? Boolean.valueOf(sharedPreferences.getBoolean(str, z)) : null;
            if (valueOf == null) {
                return z;
            }
            valueOf.booleanValue();
            return a.a(valueOf, z);
        }
        if (num != null && num.intValue() == 3) {
            SharedPreferences sharedPreferences2 = this.f3536b;
            String string = sharedPreferences2 != null ? sharedPreferences2.getString(str, null) : null;
            return string != null ? a.a(string, z) : z;
        }
        if (num == null || num.intValue() != 2) {
            return z;
        }
        SharedPreferences sharedPreferences3 = this.f3536b;
        Long valueOf2 = sharedPreferences3 != null ? Long.valueOf(sharedPreferences3.getLong(str, -100L)) : null;
        if ((valueOf2 != null && valueOf2.longValue() == -100) || valueOf2 == null) {
            return z;
        }
        ((Number) ZeusTransformUtils.preCheckCast(valueOf2, Number.class, "com.byted.broadcast.lite")).longValue();
        return a.a(valueOf2, z);
    }

    private final Float b(String str, float f) {
        Map<String, ?> all;
        SettingReportMonitor.f3543a.a("_GET_ALL", "key=" + str + ", defValue= " + f);
        SharedPreferences sharedPreferences = this.f3536b;
        Object obj = (sharedPreferences == null || (all = sharedPreferences.getAll()) == null) ? null : all.get(str);
        if (obj != null) {
            return Float.valueOf(a.a(obj.toString(), f));
        }
        return null;
    }

    private final Float a(Integer num, String str, float f) {
        if (num != null && num.intValue() == 3) {
            SharedPreferences sharedPreferences = this.f3536b;
            String string = sharedPreferences != null ? sharedPreferences.getString(str, null) : null;
            if (string != null) {
                return Float.valueOf(a.a(string.toString(), f));
            }
            return Float.valueOf(f);
        }
        if (num != null && num.intValue() == 2) {
            SharedPreferences sharedPreferences2 = this.f3536b;
            Long valueOf = sharedPreferences2 != null ? Long.valueOf(sharedPreferences2.getLong(str, -100L)) : null;
            if (valueOf != null) {
                ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).longValue();
                return Float.valueOf(a.a(String.valueOf(valueOf.longValue()), f));
            }
            return Float.valueOf(f);
        }
        return Float.valueOf(f);
    }

    private final Double a(Integer num, String str, double d) {
        if (num != null && num.intValue() == 3) {
            SharedPreferences sharedPreferences = this.f3536b;
            String string = sharedPreferences != null ? sharedPreferences.getString(str, null) : null;
            if (string != null) {
                return Double.valueOf(a.a(string.toString(), d));
            }
            return Double.valueOf(d);
        }
        if (num != null && num.intValue() == 2) {
            SharedPreferences sharedPreferences2 = this.f3536b;
            Long valueOf = sharedPreferences2 != null ? Long.valueOf(sharedPreferences2.getLong(str, -100L)) : null;
            if (valueOf != null) {
                ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).longValue();
                return Double.valueOf(a.a(String.valueOf(valueOf.longValue()), d));
            }
            return Double.valueOf(d);
        }
        return Double.valueOf(d);
    }

    private final int e(String str) {
        Integer a2;
        Map<String, ? extends Object> map;
        String str2 = "__origin_Type__" + str;
        if (SettingOptConfig.f3531a.b() && (map = this.d) != null && map.containsKey(str2)) {
            Map<String, ? extends Object> map2 = this.d;
            Object obj = map2 != null ? map2.get(str2) : null;
            a2 = (Integer) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj, Integer.class) ? obj : null, Integer.class, "com.byted.broadcast.lite");
        } else {
            a2 = a(str2, -1);
        }
        if (a2 != null) {
            return a2.intValue();
        }
        return -1;
    }
}
