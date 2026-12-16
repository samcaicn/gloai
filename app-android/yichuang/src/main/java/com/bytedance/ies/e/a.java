package com.bytedance.ies.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: SharedPrefHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static LruCache<String, a> a = null;
    private static String d = "default_app_sp";
    private static int e = 3;
    private final SharedPreferences b;
    private SharedPreferences.Editor c;

    public static a a(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), d);
    }

    public static a a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Objects.requireNonNull(context2, "null context!!");
        if (a == null) {
            a = new LruCache<>(e);
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(a.get(str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(context2, str);
        a.put(str, aVar2);
        return aVar2;
    }

    private a(Context context, String str) {
        this.b = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(str, 0);
    }

    public a a(String str, Object obj) {
        e();
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            this.c.putString(str, (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            this.c.putInt(str, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
        } else if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            this.c.putBoolean(str, ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
        } else if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
            this.c.putFloat(str, ((Float) ZeusTransformUtils.preCheckCast(obj, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
        } else if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            this.c.putLong(str, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
        } else if (ZeusTransformUtils.instanceOf(obj, Set.class)) {
            this.c.putStringSet(str, (Set) ZeusTransformUtils.preCheckCast(obj, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            this.c.putString(str, String.valueOf(obj));
        }
        return this;
    }

    public void b(String str, Object obj) {
        a(str, obj);
        c();
    }

    public a a(String str) {
        e();
        this.c.remove(str);
        return this;
    }

    public a a() {
        e();
        this.c.clear();
        c();
        return this;
    }

    public boolean b(String str) {
        return this.b.contains(str);
    }

    public SharedPreferences b() {
        return this.b;
    }

    public void c() {
        SharedPreferences.Editor editor = this.c;
        if (editor != null) {
            SharedPrefsEditorCompat.apply(editor);
        }
    }

    private void e() {
        if (this.c == null) {
            this.c = this.b.edit();
        }
    }

    private <T> T a(String str, EnumC0068a enumC0068a, Object obj) {
        return (T) b(str, enumC0068a, obj);
    }

    public String a(String str, String str2) {
        return (String) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.STRING, str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public int a(String str, int i) {
        return ((Integer) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.INTEGER, Integer.valueOf(i)), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public boolean a(String str, boolean z) {
        return ((Boolean) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.BOOLEAN, Boolean.valueOf(z)), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public float a(String str, float f) {
        return ((Float) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.FLOAT, Float.valueOf(f)), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
    }

    public long a(String str, long j) {
        return ((Long) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.LONG, Long.valueOf(j)), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
    }

    public Set<String> a(String str, Set<String> set) {
        return (Set) ZeusTransformUtils.preCheckCast(a(str, EnumC0068a.STRING_SET, (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Map<String, ?> d() {
        return (Map) ZeusTransformUtils.preCheckCast(a("", EnumC0068a.ALL, null), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SharedPrefHelper.java */
    /* renamed from: com.bytedance.ies.e.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC0068a.values().length];
            a = iArr;
            try {
                iArr[EnumC0068a.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[EnumC0068a.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[EnumC0068a.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[EnumC0068a.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[EnumC0068a.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[EnumC0068a.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[EnumC0068a.ALL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private Object b(String str, EnumC0068a enumC0068a, Object obj) {
        switch (AnonymousClass1.a[enumC0068a.ordinal()]) {
            case 1:
                return this.b.getString(str, (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            case 2:
                return Integer.valueOf(this.b.getInt(str, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
            case 3:
                return Boolean.valueOf(this.b.getBoolean(str, ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()));
            case 4:
                return Float.valueOf(this.b.getFloat(str, ((Float) ZeusTransformUtils.preCheckCast(obj, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue()));
            case 5:
                return Long.valueOf(this.b.getLong(str, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
            case 6:
                return this.b.getStringSet(str, (Set) ZeusTransformUtils.preCheckCast(obj, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            case 7:
                return this.b.getAll();
            default:
                return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SharedPrefHelper.java */
    /* renamed from: com.bytedance.ies.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0068a {
        STRING,
        INTEGER,
        BOOLEAN,
        FLOAT,
        LONG,
        STRING_SET,
        ALL;

        public static EnumC0068a valueOf(String str) {
            return (EnumC0068a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0068a.class, str), EnumC0068a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
