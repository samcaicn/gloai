package com.bytedance.forest.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.ResourceReporter;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.io.c;
import kotlin.jvm.internal.l;

/* compiled from: LoaderUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bJ!\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0012J9\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u0017H\u0086\bJ9\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00140\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u0017H\u0086\bJ&\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0004J\u000e\u0010!\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0006J\f\u0010\"\u001a\u00020\u0004*\u0004\u0018\u00010\u0006J\n\u0010#\u001a\u00020\u0014*\u00020\u001c¨\u0006$"}, d2 = {"Lcom/bytedance/forest/utils/LoaderUtils;", "", "()V", "checkFileExists", "", "path", "", "createFile", "Ljava/io/File;", "isFile", "getFileSize", "", "f", "loadInputStreamAsByteArray", "", "response", "Lcom/bytedance/forest/model/Response;", "setFailureIfLoadFailed", "loadInputStreamAsByteArray$forest_noasanRelease", "readFile", "", "file", "resolve", "Lkotlin/Function1;", "reject", "", "readStream", "inputStream", "Ljava/io/InputStream;", "tryLoadResource", "from", "Lcom/bytedance/forest/model/ResourceFrom;", "isCache", "getUrlWithoutParams", "isNotNullOrEmpty", "saveClose", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LoaderUtils {
    public static final LoaderUtils a = new LoaderUtils();

    private LoaderUtils() {
    }

    public final boolean a(Response response, File file, ResourceFrom resourceFrom, boolean z) {
        l.d(response, "response");
        l.d(file, "file");
        l.d(resourceFrom, "from");
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        response.c(true);
        response.b(file.getAbsolutePath());
        response.d(response.getIsCache() || z);
        response.b(resourceFrom);
        return true;
    }

    public static /* synthetic */ byte[] a(LoaderUtils loaderUtils, Response response, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return loaderUtils.a(response, z);
    }

    public final byte[] a(Response response, boolean z) {
        l.d(response, "response");
        if (response.getIsSucceed() && response.getFrom() != ResourceFrom.MEMORY) {
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(new IOException("fetch succeeded but IO failed"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            InputStream b = response.b(true);
            if (b != null) {
                Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(b, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    byte[] bArr = (byte[]) null;
                    try {
                        bArr = b.a((InputStream) ZeusTransformUtils.preCheckCast(closeable, InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    } catch (Throwable th3) {
                        LogUtils.a.a("FOREST", "error occurs when read data", th3);
                    }
                    if (bArr != null && response.getRequest().getP()) {
                        MemoryUtils.a.a(response, bArr);
                    }
                    c.a(closeable, th2);
                    return bArr;
                } finally {
                }
            } else {
                if (z) {
                    response.c(false);
                    ResourceReporter.a.a(response, th);
                    ErrorInfo errorInfo = response.getErrorInfo();
                    String message = th.getMessage();
                    errorInfo.a(4, message != null ? message : "fetch succeeded but IO failed");
                }
                MemoryUtils.a.b(response);
            }
        }
        return null;
    }

    public final boolean a(String str) {
        return str != null && str.length() > 0;
    }
}
