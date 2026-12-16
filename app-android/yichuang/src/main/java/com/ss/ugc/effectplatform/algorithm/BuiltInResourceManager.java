package com.ss.ugc.effectplatform.algorithm;

import android.content.Context;
import android.content.res.AssetManager;
import c.a.d.a.k;
import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.text.Regex;

/* compiled from: BuiltInResourceManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0004J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0004H\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "", "appContext", "exclusionPattern", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "getAppContext", "()Ljava/lang/Object;", "exists", "", "fileName", "getBuiltInPath", "list", "", "filePath", "open", "Lbytekn/foundation/io/file/FileInputStream;", "readFile", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class BuiltInResourceManager {
    private final Object a;
    private final String b;

    public BuiltInResourceManager(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    /* renamed from: a, reason: from getter */
    public final Object getA() {
        return this.a;
    }

    private final c.a.d.a.c d(String str) {
        if (!ZeusTransformUtils.instanceOf(this.a, Context.class)) {
            return null;
        }
        Object obj = this.a;
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.content.Context");
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(obj, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "(appContext as Context).applicationContext");
        AssetManager assets = context.getAssets();
        String a = ModelNameProcessor.a.a(str);
        String str2 = this.b;
        if (str2 != null && new Regex(str2).a((CharSequence) ZeusTransformUtils.preCheckCast(a, CharSequence.class, "com.byted.broadcast.lite"))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(str + " manually excluded by DownloadableModelSupport.exclusionPattern"), Throwable.class, "com.byted.broadcast.lite"));
        }
        c.a.d.a.c cVar = new c.a.d.a.c();
        InputStream open = assets.open(str, 2);
        l.b(open, "assetManager.open(fileNa…Manager.ACCESS_STREAMING)");
        cVar.a(open);
        return cVar;
    }

    public final boolean a(String fileName) {
        l.d(fileName, "fileName");
        c.a.d.a.c cVar = (c.a.d.a.c) ZeusTransformUtils.preCheckCast(null, c.a.d.a.c.class, "com.byted.broadcast.lite");
        try {
            c.a.d.a.c d2 = d(fileName);
            boolean z = d2 != null;
            if (d2 != null) {
                c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(d2, k.class, "com.byted.broadcast.lite"));
            }
            return z;
        } catch (Exception unused) {
            if (cVar != null) {
                c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(cVar, k.class, "com.byted.broadcast.lite"));
            }
            return false;
        } catch (Throwable th) {
            if (cVar != null) {
                c.a.d.a.d.a.a((k) ZeusTransformUtils.preCheckCast(cVar, k.class, "com.byted.broadcast.lite"));
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
    public final String b(String filePath) {
        l.d(filePath, "filePath");
        if (!ZeusTransformUtils.instanceOf(this.a, Context.class)) {
            return null;
        }
        try {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "appContext.applicationContext");
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(context.getAssets().open(filePath)), Reader.class, "com.byted.broadcast.lite")), Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
            try {
                BufferedReader bufferedReader = (BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite");
                StringBuilder sb = new StringBuilder();
                w.d dVar = new w.d();
                while (true) {
                    ?? readLine = bufferedReader.readLine();
                    dVar.a = readLine;
                    if (readLine != 0) {
                        sb.append((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, "com.byted.broadcast.lite"));
                    } else {
                        String sb2 = sb.toString();
                        kotlin.io.c.a(closeable, th);
                        return sb2;
                    }
                }
            } finally {
            }
        } catch (Exception unused) {
            c.a.e.b.a.a("effect_platform", "AssetUtils#loadJson::jsonFilePath=" + filePath + ", file not exists");
            return (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite");
        }
    }

    public final List<String> c(String filePath) {
        l.d(filePath, "filePath");
        if (!ZeusTransformUtils.instanceOf(this.a, Context.class)) {
            return null;
        }
        try {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "appContext.applicationContext");
            String[] list = context.getAssets().list(filePath);
            if (list != null) {
                return j.j(list);
            }
            return null;
        } catch (Exception e2) {
            c.a.e.b.a.a("effect_platform", "error in list file: " + filePath, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
    }
}
