package com.bytedance.ies.tools.prefetch;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Util.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\nH\u0000\u001a\u0018\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\f*\u00020\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\u0001*\u00020\u000fH\u0000\u001a\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\f*\u0004\u0018\u00010\u0007H\u0000\u001a\f\u0010\u0011\u001a\u00020\r*\u00020\rH\u0000\u001a\u001a\u0010\u0012\u001a\u00020\u0007*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0000\u001a\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004*\u0004\u0018\u00010\u0014H\u0000\u001a \u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00160\u0004*\u0004\u0018\u00010\u0007H\u0000\u001a\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0016*\u0004\u0018\u00010\u0014H\u0000\u001a\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\f*\u0004\u0018\u00010\u0007H\u0000\u001a\u001e\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\f*\u0004\u0018\u00010\u0007H\u0000¨\u0006\u001b"}, d2 = {"createApiUrl", "", "baseUrl", Api.COL_PARAM, "", "", "createSortedJSONObject", "Lorg/json/JSONObject;", "originalObject", "emptyStringTreeMap", "Ljava/util/TreeMap;", "getQueryMap", "Ljava/util/SortedMap;", "Landroid/net/Uri;", "stacktraceString", "", "toAnyMap", "toBasicUri", "toJSONObject", "toKeyValueMap", "Lorg/json/JSONArray;", "toListMap", "", "toStringList", "toStringMap", "toTypedMap", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "prefetch_release"}, k = 2, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ak {
    public static final SortedMap<String, String> a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return (SortedMap) ZeusTransformUtils.preCheckCast(new TreeMap(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            treeMap.put(str, jSONObject.getString(str));
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final SortedMap<String, Object> b(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return (SortedMap) ZeusTransformUtils.preCheckCast(new TreeMap(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map map = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(str, "it");
            Object obj = jSONObject.get(str);
            l.b(obj, "get(it)");
            map.put(str, obj);
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final Map<String, List<String>> c(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return kotlin.collections.ak.a();
        }
        Map<String, List<String>> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
            map.put(str, a(jSONObject.optJSONArray(str)));
        }
        return map;
    }

    public static final SortedMap<String, TypedParam<?>> d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return (SortedMap) ZeusTransformUtils.preCheckCast(new TreeMap(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "this@toTypedMap.keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            String string = jSONObject2.getString("type");
            l.b(string, "obj.getString(\"type\")");
            Locale locale = Locale.ROOT;
            l.b(locale, "Locale.ROOT");
            if (string == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = string.toLowerCase(locale);
            l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            switch (lowerCase.hashCode()) {
                case -1249586564:
                    if (!lowerCase.equals("variable")) {
                        break;
                    } else {
                        Map map = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                        String string2 = jSONObject2.getString("value");
                        l.b(string2, "obj.getString(\"value\")");
                        map.put(str, new VariableParam(string2));
                        break;
                    }
                case -1048944393:
                    if (!lowerCase.equals("nested")) {
                        break;
                    } else {
                        Map map2 = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                        map2.put(str, new NestedParam(d(jSONObject2.getJSONObject("value"))));
                        break;
                    }
                case -892481938:
                    if (!lowerCase.equals(Jato.JATO_VERSION_STATIC)) {
                        break;
                    } else {
                        Map map3 = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                        Object obj = jSONObject2.get("value");
                        l.b(obj, "obj.get(\"value\")");
                        map3.put(str, new StaticParam(obj));
                        break;
                    }
                case -362445944:
                    if (!lowerCase.equals("pathparam")) {
                        break;
                    } else {
                        Map map4 = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                        String string3 = jSONObject2.getString("value");
                        l.b(string3, "obj.getString(\"value\")");
                        String optString = jSONObject2.optString("dataType", "string");
                        l.b(optString, "obj.optString(\"dataType\", \"string\")");
                        map4.put(str, new PathParam(string3, optString));
                        break;
                    }
                case 107944136:
                    if (!lowerCase.equals("query")) {
                        break;
                    } else {
                        Map map5 = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                        String string4 = jSONObject2.getString("value");
                        l.b(string4, "obj.getString(\"value\")");
                        String optString2 = jSONObject2.optString("dataType", "string");
                        l.b(optString2, "obj.optString(\"dataType\", \"string\")");
                        map5.put(str, new ParameterizedParam(string4, optString2));
                        break;
                    }
            }
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final List<String> a(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return s.a();
        }
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            l.b(string, "this@toStringList.getString(i)");
            list.add(string);
        }
        return list;
    }

    public static final Map<String, String> b(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return kotlin.collections.ak.a();
        }
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String optString = jSONObject.optString(Api.KEY_ENCRYPT_RESP_KEY);
            l.b(optString, "obj.optString(\"key\")");
            String optString2 = jSONObject.optString("value");
            l.b(optString2, "obj.optString(\"value\")");
            map.put(optString, optString2);
        }
        return map;
    }

    public static final SortedMap<String, String> a(Uri uri) {
        List b;
        l.d(uri, "$this$getQueryMap");
        TreeMap treeMap = new TreeMap();
        String fragment = uri.getFragment();
        if (fragment != null && n.c((CharSequence) ZeusTransformUtils.preCheckCast(fragment, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast("?", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 2, (Object) null)) {
            Iterator it = n.b((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(fragment, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"?"}, false, 0, 6, (Object) null).get(1), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                int a = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "=", 0, false, 6, (Object) null);
                if (a >= 0) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (str == null) {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                    String substring = str.substring(0, a);
                    l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String decode = URLDecoder.decode(substring, "UTF-8");
                    l.b(decode, "URLDecoder.decode(pair.s…tring(0, index), \"UTF-8\")");
                    int i = a + 1;
                    if (str != null) {
                        String substring2 = str.substring(i);
                        l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                        String decode2 = URLDecoder.decode(substring2, "UTF-8");
                        l.b(decode2, "URLDecoder.decode(pair.s…ring(index + 1), \"UTF-8\")");
                        map.put(decode, decode2);
                    } else {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                }
            }
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(uri.getQuery(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        String query = uri.getQuery();
        if (query == null || (b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(query, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
            return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Iterator it2 = b.iterator();
        while (it2.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "=", 0, false, 6, (Object) null);
            if (a2 >= 0) {
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str2 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                String substring3 = str2.substring(0, a2);
                l.b(substring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String decode3 = URLDecoder.decode(substring3, "UTF-8");
                l.b(decode3, "URLDecoder.decode(pair.s…tring(0, index), \"UTF-8\")");
                int i2 = a2 + 1;
                if (str2 != null) {
                    String substring4 = str2.substring(i2);
                    l.b(substring4, "(this as java.lang.String).substring(startIndex)");
                    String decode4 = URLDecoder.decode(substring4, "UTF-8");
                    l.b(decode4, "URLDecoder.decode(pair.s…ring(index + 1), \"UTF-8\")");
                    map2.put(decode3, decode4);
                } else {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
            }
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final JSONObject a(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(map2.entrySet(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
        }
        return jSONObject;
    }

    public static final String a(String str, Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "baseUrl");
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue().toString());
            }
        }
        String builder = buildUpon.toString();
        l.b(builder, "builder.toString()");
        return builder;
    }

    public static final JSONObject e(JSONObject jSONObject) {
        l.d(jSONObject, "originalObject");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        l.b(keys, "originalObject.keys()");
        Iterator a = h.e(h.a(keys)).a();
        while (a.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(a.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object obj = jSONObject.get(str);
            if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                jSONObject2.put(str, e((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } else {
                jSONObject2.put(str, obj);
            }
        }
        return jSONObject2;
    }

    public static final TreeMap<String, String> a() {
        return new TreeMap<>();
    }

    public static final String a(Throwable th) {
        l.d(th, "$this$stacktraceString");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) ZeusTransformUtils.preCheckCast(stringWriter, Writer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        String stringWriter2 = stringWriter.toString();
        l.b(stringWriter2, "StringWriter()\n    .also…er(it)) }\n    .toString()");
        return stringWriter2;
    }
}
