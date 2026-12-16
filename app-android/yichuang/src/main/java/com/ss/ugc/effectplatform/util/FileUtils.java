package com.ss.ugc.effectplatform.util;

import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;

/* compiled from: FileUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006J\\\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2:\b\u0002\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011J\\\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2:\b\u0002\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006J\u0017\u0010\u001b\u001a\u00020\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0082\bJ\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u0006J\u0010\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\"\u0010#\u001a\u00020\u00182\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u0018J\\\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\n2:\b\u0002\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0011J\u0016\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/ss/ugc/effectplatform/util/FileUtils;", "", "()V", "BUFFER_SIZE", "", "addPathSuffix", "", "originPath", "suffix", "copyStream", "", "source", "Lbytekn/foundation/io/file/FileInputStream;", "sink", "Lbytekn/foundation/io/file/FileOutputStream;", "contentLength", "onProgressCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "progress", "", "copyStreamAndGetMd5", "delete", "", DownloadConstants.PATH_KEY, "Lbytekn/foundation/io/file/FilePathComponent;", "execSafely", "func", "Lkotlin/Function0;", "getFileMd5", "filePath", "getFileSize", "folderPath", "getParentDir", "rename", "destPath", "deleteAfterRename", "streamToFile", "outFilePath", "inputStream", "unzip", "zipFilePath", "unzipFileFolderPath", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FileUtils {
    public static final FileUtils a = new FileUtils();

    private FileUtils() {
    }

    public final long a(String str) {
        c.a.d.a.f c;
        long longValue;
        if (str == null || (c = c.a.d.a.d.a.c(str)) == null) {
            return 0L;
        }
        if (c.getType() == c.a.d.a.i.b) {
            List a2 = c.a.d.a.d.a.a(str);
            if (a2 == null) {
                return 0L;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            long j = 0;
            while (it.hasNext()) {
                c.a.d.a.f fVar = (c.a.d.a.f) ZeusTransformUtils.preCheckCast(it.next(), c.a.d.a.f.class, "com.byted.broadcast.lite");
                if (fVar.getType() == c.a.d.a.i.b) {
                    longValue = a.a(fVar.a().a());
                } else {
                    Long b = fVar.b();
                    longValue = b != null ? b.longValue() : 0L;
                }
                j += longValue;
            }
            return j;
        }
        Long b2 = c.b();
        if (b2 != null) {
            return b2.longValue();
        }
        return 0L;
    }

    public static /* synthetic */ long a(FileUtils fileUtils, String str, c.a.d.a.c cVar, long j, Function2 function2, int i, Object obj) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function22 = (Function2) ZeusTransformUtils.preCheckCast(null, Function2.class, "com.byted.broadcast.lite");
        }
        return fileUtils.a(str, cVar, j2, function22);
    }

    public final long a(String outFilePath, c.a.d.a.c inputStream, long j, Function2<? super Integer, ? super Long, ab> function2) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(outFilePath, "outFilePath");
        kotlin.jvm.internal.l.d(inputStream, "inputStream");
        c.a.d.a.g a2 = c.a.d.a.d.a(c.a.d.a.d.a, outFilePath, false, 2, (Object) null);
        if (a2 == null) {
            return 0L;
        }
        a.a(inputStream, a2, j, function22);
        return 0L;
    }

    public static /* synthetic */ long a(FileUtils fileUtils, c.a.d.a.c cVar, c.a.d.a.g gVar, long j, Function2 function2, int i, Object obj) {
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function22 = (Function2) ZeusTransformUtils.preCheckCast(null, Function2.class, "com.byted.broadcast.lite");
        }
        return fileUtils.a(cVar, gVar, j2, function22);
    }

    public final long a(c.a.d.a.c source, c.a.d.a.g sink, long j, Function2<? super Integer, ? super Long, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(source, "source");
        kotlin.jvm.internal.l.d(sink, "sink");
        byte[] bArr = new byte[8192];
        int a2 = source.a(bArr, 0, 8192);
        long j2 = 0;
        while (a2 > 0) {
            sink.a(bArr, 0, a2);
            byte[] bArr2 = bArr;
            j2 += a2;
            if (j2 < j && j > 0 && function22 != null) {
            }
            a2 = source.a(bArr2, 0, 8192);
            bArr = bArr2;
        }
        if (function22 != null) {
        }
        sink.c();
        sink.b();
        return j2;
    }

    public final String b(c.a.d.a.c source, c.a.d.a.g sink, long j, Function2<? super Integer, ? super Long, ab> function2) {
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(source, "source");
        kotlin.jvm.internal.l.d(sink, "sink");
        c.a.c.g gVar = new c.a.c.g();
        byte[] bArr = new byte[8192];
        int a2 = source.a(bArr, 0, 8192);
        long j2 = 0;
        while (a2 > 0) {
            sink.a(bArr, 0, a2);
            j2 += a2;
            gVar.update(bArr, 0, a2);
            if (j2 < j && j > 0 && function22 != null) {
            }
            a2 = source.a(bArr, 0, 8192);
        }
        if (function22 != null) {
        }
        byte[] b = gVar.b();
        sink.c();
        sink.b();
        return c.a.c.c.a(b);
    }

    public final String b(String str) {
        int b;
        if (str == null || (b = kotlin.text.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), c.a.d.a.d.a.a(), 0, false, 6, (Object) null)) < 0) {
            return null;
        }
        String substring = str.substring(0, b);
        kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final String a(String str, String suffix) {
        kotlin.jvm.internal.l.d(suffix, "suffix");
        if (str == null) {
            return null;
        }
        if (kotlin.text.n.c(str, c.a.d.a.d.a.a(), false, 2, (Object) null)) {
            return kotlin.text.n.d(str, 1) + suffix + c.a.d.a.d.a.a();
        }
        return str + suffix;
    }

    public final boolean a(String str, String destPath, boolean z) {
        kotlin.jvm.internal.l.d(destPath, "destPath");
        if (str == null) {
            return false;
        }
        if (c.a.d.a.d.a.a(str, destPath)) {
            return true;
        }
        if (z) {
            return c.a.d.a.d.a.a(new c.a.d.a.h(str), new c.a.d.a.h(destPath));
        }
        return false;
    }

    public final boolean delete(c.a.d.a.h hVar) {
        if (hVar == null) {
            return false;
        }
        boolean d2 = c.a.d.a.d.a.d(hVar);
        if (!d2 && c.a.d.a.d.a.c(hVar)) {
            c.a.e.b.a(c.a.e.b.a, "FileUtils", "remove file: " + hVar.a() + " failed!", (Throwable) null, 4, (Object) null);
            a(hVar.a(), hVar.a() + "_dirty", true);
        }
        return d2;
    }

    public final boolean delete(String path) {
        if (path == null) {
            return false;
        }
        boolean g2 = c.a.d.a.d.a.g(path);
        if (!g2 && c.a.d.a.d.a.f(path)) {
            c.a.e.b.a(c.a.e.b.a, "FileUtils", "remove file: " + path + " failed!", (Throwable) null, 4, (Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(path);
            sb.append("_dirty");
            a(path, sb.toString(), true);
        }
        return g2;
    }
}
