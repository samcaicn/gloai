package com.bytedance.android.live.effect.utils;

import android.util.Log;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import com.ss.android.ugc.effectmanager.common.a.b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* compiled from: EffectJsonConverter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private Gson f4025a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public <T> T a(InputStream th, Class<T> cls) {
        JsonReader jsonReader;
        if (this.f4025a == null) {
            this.f4025a = new Gson();
        }
        JsonReader jsonReader2 = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            jsonReader2 = jsonReader;
        }
        try {
            try {
                jsonReader = new JsonReader(new InputStreamReader(th));
            } catch (Throwable th3) {
                th = th3;
                th.printStackTrace();
            }
            try {
                jsonReader2 = (T) this.f4025a.fromJson(jsonReader, cls);
                try {
                    jsonReader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                StreamParser.safeClose((Closeable) th);
            } catch (JsonSyntaxException e2) {
                e = e2;
                Log.e("Steven", "EFFECT SDK PLATFORM JsonConvertImpl ERROR : " + e.getMessage());
                if (jsonReader != null) {
                    try {
                        jsonReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                StreamParser.safeClose((Closeable) th);
                return (T) jsonReader2;
            }
        } catch (JsonSyntaxException e4) {
            e = e4;
            jsonReader = null;
        } catch (Throwable th4) {
            th = th4;
            if (jsonReader2 != null) {
                try {
                    jsonReader2.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            try {
                StreamParser.safeClose((Closeable) th);
                throw th;
            } catch (Throwable th5) {
                th5.printStackTrace();
                throw th;
            }
        }
        return (T) jsonReader2;
    }

    public <T> String a(T t) throws Exception {
        if (this.f4025a == null) {
            this.f4025a = new Gson();
        }
        return this.f4025a.toJson(t);
    }
}
