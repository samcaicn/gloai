package com.bytedance.forest.utils;

import android.content.res.AssetManager;
import android.os.Build;
import android.webkit.WebResourceResponse;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;

/* compiled from: OfflineUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004J\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J.\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J(\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0017"}, d2 = {"Lcom/bytedance/forest/utils/OfflineUtil;", "", "()V", "extractExtension", "", "url", "isFilePath", "", "getMimeTypeFromExtension", "extension", "loadAssetResponse", "Landroid/webkit/WebResourceResponse;", "assetManager", "Landroid/content/res/AssetManager;", "path", "loadLocalResponse", "inputStream", "Ljava/io/InputStream;", "mimeType", "charset", "loadResponse", "encode", "is", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OfflineUtil {
    public static final OfflineUtil a = new OfflineUtil();

    private OfflineUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(java.lang.String r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r3, r0)
            if (r4 == 0) goto L2a
            r4 = 46
            java.lang.String r0 = ""
            java.lang.String r3 = kotlin.e.n.d(r3, r4, r0)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r0 = "Locale.ROOT"
            kotlin.jvm.internal.l.b(r4, r0)
            if (r3 == 0) goto L22
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = "(this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.l.b(r3, r4)
            goto L4a
        L22:
            kotlin.u r3 = new kotlin.u
            java.lang.String r4 = "null cannot be cast to non-null type java.lang.String"
            r3.<init>(r4)
            throw r3
        L2a:
            r4 = 0
            java.lang.String r3 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r3)     // Catch: java.lang.Throwable -> L49
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)     // Catch: java.lang.Throwable -> L49
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L44
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L42
            goto L44
        L42:
            r0 = 0
            goto L45
        L44:
            r0 = 1
        L45:
            if (r0 == 0) goto L48
            goto L49
        L48:
            r4 = r3
        L49:
            r3 = r4
        L4a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.OfflineUtil.a(java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 != 0) goto L4
            goto L86
        L4:
            int r0 = r2.hashCode()
            switch(r0) {
                case 3401: goto L7b;
                case 98819: goto L70;
                case 102340: goto L65;
                case 104085: goto L5a;
                case 105441: goto L4f;
                case 114276: goto L44;
                case 115174: goto L39;
                case 3213227: goto L2e;
                case 3268712: goto L25;
                case 3271912: goto L19;
                case 3655064: goto Ld;
                default: goto Lb;
            }
        Lb:
            goto L86
        Ld:
            java.lang.String r0 = "woff"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "font/woff"
            goto L87
        L19:
            java.lang.String r0 = "json"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "application/json"
            goto L87
        L25:
            java.lang.String r0 = "jpeg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            goto L57
        L2e:
            java.lang.String r0 = "html"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "text/html"
            goto L87
        L39:
            java.lang.String r0 = "ttf"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "font/ttf"
            goto L87
        L44:
            java.lang.String r0 = "svg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "image/svg+xml"
            goto L87
        L4f:
            java.lang.String r0 = "jpg"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
        L57:
            java.lang.String r2 = "image/jpeg"
            goto L87
        L5a:
            java.lang.String r0 = "ico"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "image/x-icon"
            goto L87
        L65:
            java.lang.String r0 = "gif"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "image/gif"
            goto L87
        L70:
            java.lang.String r0 = "css"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "text/css"
            goto L87
        L7b:
            java.lang.String r0 = "js"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L86
            java.lang.String r2 = "application/x-javascript"
            goto L87
        L86:
            r2 = 0
        L87:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.OfflineUtil.a(java.lang.String):java.lang.String");
    }

    public final WebResourceResponse a(AssetManager assetManager, String str) {
        if (assetManager != null) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(charSequence == null || charSequence.length() == 0)) {
                String a2 = a(a(str, true));
                if (a2 == null) {
                    a2 = "";
                }
                return a(a2, "", assetManager.open(str));
            }
        }
        return null;
    }

    public final WebResourceResponse a(String str, InputStream inputStream, String str2, String str3) {
        l.d(inputStream, "inputStream");
        try {
            o.a aVar = o.a;
            if (str != null) {
                File file = new File(str);
                if (!(file.exists() && !file.isDirectory())) {
                    file = null;
                }
                if (file != null) {
                    OfflineUtil offlineUtil = a;
                    if (str2 == null) {
                        str2 = offlineUtil.a(offlineUtil.a(str, true));
                    }
                    return offlineUtil.a(str2, str3, inputStream);
                }
            }
            o.f((Object) null);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
        return null;
    }

    private final WebResourceResponse a(String str, String str2, InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        try {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map.put("Access-Control-Allow-Origin", "*");
            if (Build.VERSION.SDK_INT >= 21 && l.a("font/ttf", str)) {
                return new WebResourceResponse(str, str2, 200, "OK", map, inputStream);
            }
            WebResourceResponse webResourceResponse = new WebResourceResponse(str, str2, inputStream);
            if (Build.VERSION.SDK_INT >= 21) {
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            }
            try {
                Field field = webResourceResponse.getClass().getField("mResponseHeaders");
                l.b(field, "headerField");
                field.setAccessible(true);
                field.set(webResourceResponse, map);
                return webResourceResponse;
            } catch (Throwable th) {
                th.printStackTrace();
                return webResourceResponse;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
