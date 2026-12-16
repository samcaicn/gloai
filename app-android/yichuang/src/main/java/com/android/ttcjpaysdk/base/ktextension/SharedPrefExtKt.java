package com.android.ttcjpaysdk.base.ktextension;

import android.content.Context;
import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: SharedPrefExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\u0001\u001a\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0005\u001a#\u0010\t\u001a\u00020\u0007*\u00020\u00012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\r\u001a \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f*\u00020\u00012\u0006\u0010\b\u001a\u00020\u0005\u001a\u001a\u0010\u0010\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0014\u001a\u001a\u0010\u0015\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0016\u001a\u001a\u0010\u0017\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0018\u001a&\u0010\u0019\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000f\u001a\u001a\u0010\u001a\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005\u001a \u0010\u001b\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u001c¨\u0006\u001d"}, d2 = {"getSharePref", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "name", "", "clear", "", "key", "edit", "action", "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lkotlin/ExtensionFunctionType;", "getMap", "", "putBoolean", "value", "", "putFloat", "", "putInt", "", "putLong", "", "putMap", "putString", "putStringSet", "", "base-context_release"}, k = 2, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharedPrefExtKt {
    public static final SharedPreferences getSharePref(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "name");
        SharedPreferences sharedPreferences = context2.getSharedPreferences(str, 0);
        l.b(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public static /* synthetic */ SharedPreferences getSharePref$default(Context context, String str, int i, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            str = "cjpay_sdk";
        }
        return getSharePref(context2, str);
    }

    public static final void edit(SharedPreferences sharedPreferences, Function1<? super SharedPreferences.Editor, ab> function1) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(function12, "action");
        SharedPreferences.Editor edit = sharedPreferences2.edit();
        function12.invoke(edit);
        edit.apply();
    }

    public static final void putString(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        l.d(str2, "value");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putString$1(str, str2), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putInt(SharedPreferences sharedPreferences, String str, int i) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putInt$1(str, i), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putBoolean(SharedPreferences sharedPreferences, String str, boolean z) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putBoolean$1(str, z), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putFloat(SharedPreferences sharedPreferences, String str, float f) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putFloat$1(str, f), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putLong(SharedPreferences sharedPreferences, String str, long j) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putLong$1(str, j), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putStringSet(SharedPreferences sharedPreferences, String str, Set<String> set) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        l.d(set2, "value");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putStringSet$1(str, set2), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void clear(SharedPreferences sharedPreferences, String str) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$clear$1(str), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void clear(SharedPreferences sharedPreferences) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(SharedPrefExtKt$clear$2.INSTANCE, Function1.class, "com.byted.broadcast.lite"));
    }

    public static final void putMap(SharedPreferences sharedPreferences, String str, Map<String, String> map) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        l.d(map2, "value");
        edit(sharedPreferences2, (Function1) ZeusTransformUtils.preCheckCast(new SharedPrefExtKt$putMap$1(str, map2), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final Map<String, String> getMap(SharedPreferences sharedPreferences, String str) {
        SharedPreferences sharedPreferences2 = (SharedPreferences) ZeusTransformUtils.wrapperContextForParams(sharedPreferences, SharedPreferences.class, "com.byted.broadcast.lite");
        l.d(sharedPreferences2, "receiver$0");
        l.d(str, "key");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, "com.byted.broadcast.lite");
        String string = sharedPreferences2.getString(str, "");
        if (string != null) {
            String str2 = ((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? string : null;
            if (str2 != null) {
                JSONObject jSONObject = new JSONObject(str2);
                map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                try {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String str3 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                        l.b(str3, "keyStr");
                        Object obj = jSONObject.get(str3);
                        if (obj == null) {
                            throw new u("null cannot be cast to non-null type kotlin.String");
                        }
                        map.put(str3, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
                    }
                } catch (Exception unused) {
                }
            }
        }
        return map;
    }
}
