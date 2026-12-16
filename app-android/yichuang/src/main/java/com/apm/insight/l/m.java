package com.apm.insight.l;

import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m {
    public final Writer a;
    public final List<a> b = new ArrayList();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public enum a {
        EMPTY_ARRAY,
        NONEMPTY_ARRAY,
        EMPTY_OBJECT,
        DANGLING_KEY,
        NONEMPTY_OBJECT,
        NULL
    }

    public m(Writer writer) {
        this.a = writer;
    }

    public static void h(JSONArray jSONArray, Writer writer) {
        new m(writer).g(jSONArray);
        writer.flush();
    }

    public static void j(JSONObject jSONObject, Writer writer) {
        new m(writer).i(jSONObject);
        writer.flush();
    }

    public m a() {
        c(a.EMPTY_ARRAY, "[");
        return this;
    }

    public m b(a aVar, a aVar2, String str) {
        o();
        this.b.remove(r1.size() - 1);
        this.a.write(str);
        return this;
    }

    public m c(a aVar, String str) {
        q();
        this.b.add(aVar);
        this.a.write(str);
        return this;
    }

    public m d(Object obj) {
        Writer writer;
        String numberToString;
        if (obj instanceof JSONArray) {
            g((JSONArray) obj);
            return this;
        }
        if (obj instanceof JSONObject) {
            i((JSONObject) obj);
            return this;
        }
        q();
        if (obj == null || obj == JSONObject.NULL) {
            this.a.write("null");
        } else {
            if (obj instanceof Boolean) {
                writer = this.a;
                numberToString = String.valueOf(obj);
            } else if (obj instanceof Number) {
                writer = this.a;
                numberToString = JSONObject.numberToString((Number) obj);
            } else {
                l(obj.toString());
            }
            writer.write(numberToString);
        }
        return this;
    }

    public m e(String str) {
        p();
        l(str);
        return this;
    }

    public final void f(a aVar) {
        this.b.set(r0.size() - 1, aVar);
    }

    public final void g(JSONArray jSONArray) {
        a();
        for (int i = 0; i < jSONArray.length(); i++) {
            d(jSONArray.get(i));
        }
        k();
    }

    public final void i(JSONObject jSONObject) {
        m();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object obj = jSONObject.get(next);
            e(next);
            d(obj);
        }
        n();
    }

    public m k() {
        b(a.EMPTY_ARRAY, a.NONEMPTY_ARRAY, "]");
        return this;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0027. Please report as an issue. */
    public final void l(String str) {
        Writer writer;
        String str2;
        this.a.write("\"");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\f') {
                writer = this.a;
                str2 = "\\f";
            } else if (charAt != '\r') {
                if (charAt == '\"' || charAt == '/' || charAt == '\\') {
                    this.a.write(92);
                } else {
                    switch (charAt) {
                        case '\b':
                            writer = this.a;
                            str2 = "\\b";
                            break;
                        case '\t':
                            writer = this.a;
                            str2 = "\\t";
                            break;
                        case '\n':
                            writer = this.a;
                            str2 = "\\n";
                            break;
                        default:
                            if (charAt <= 31) {
                                this.a.write(String.format("\\u%04x", Integer.valueOf(charAt)));
                                break;
                            }
                            break;
                    }
                }
                this.a.write(charAt);
            } else {
                writer = this.a;
                str2 = "\\r";
            }
            writer.write(str2);
        }
        this.a.write("\"");
    }

    public m m() {
        c(a.EMPTY_OBJECT, "{");
        return this;
    }

    public m n() {
        b(a.EMPTY_OBJECT, a.NONEMPTY_OBJECT, "}");
        return this;
    }

    public final a o() {
        return this.b.get(r0.size() - 1);
    }

    public final void p() {
        a o = o();
        if (o == a.NONEMPTY_OBJECT) {
            this.a.write(44);
        } else if (o != a.EMPTY_OBJECT) {
            throw new JSONException("Nesting problem");
        }
        f(a.DANGLING_KEY);
    }

    public final void q() {
        a aVar;
        if (this.b.isEmpty()) {
            return;
        }
        a o = o();
        if (o == a.EMPTY_ARRAY) {
            aVar = a.NONEMPTY_ARRAY;
        } else if (o == a.NONEMPTY_ARRAY) {
            this.a.write(44);
            return;
        } else if (o != a.DANGLING_KEY) {
            if (o != a.NULL) {
                throw new JSONException("Nesting problem");
            }
            return;
        } else {
            this.a.write(":");
            aVar = a.NONEMPTY_OBJECT;
        }
        f(aVar);
    }

    public String toString() {
        return BuildConfig.FLAVOR;
    }
}
