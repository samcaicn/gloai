package com.bytedance.android.annie.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import b.b.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.io.c;
import kotlin.jvm.internal.l;

/* compiled from: FileUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003\u001a*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¨\u0006\u0013"}, d2 = {"base64StrToBitmap", "Landroid/graphics/Bitmap;", "imgStr", "", "copyFileTocCachedFile", "Lcom/bytedance/android/annie/util/Response;", "context", "Landroid/content/Context;", "sourceFile", "Ljava/io/File;", "sourceFilePath", "saveImageBitmap", "", "bitmap", "file", "quality", "", "format", "Landroid/graphics/Bitmap$CompressFormat;", "annie_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class f {
    public static final Response a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "sourceFilePath");
        return a(context2, new File(str));
    }

    public static final Response a(Context context, File file) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(file, "sourceFile");
        if (!file.exists()) {
            return new Response(false, "source file not exists");
        }
        if (!file.isFile()) {
            return new Response(false, "source file is not a file");
        }
        File cacheDir = context2.getCacheDir();
        l.b(cacheDir, "context.cacheDir");
        cacheDir.getCanonicalPath();
        StringBuilder sb = new StringBuilder();
        File cacheDir2 = context2.getCacheDir();
        l.b(cacheDir2, "context.cacheDir");
        sb.append(cacheDir2.getAbsolutePath());
        sb.append(File.separator);
        sb.append(file.getName());
        String sb2 = sb.toString();
        b.a(file, new File(sb2));
        return new Response(true, sb2);
    }

    public static final Bitmap a(String str) {
        byte[] decode;
        l.d(str, "imgStr");
        try {
            List b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{","}, false, 0, 6, (Object) null);
            if (b2.size() == 1) {
                decode = Base64.decode(str, 0);
            } else {
                decode = Base64.decode((String) ZeusTransformUtils.preCheckCast(b2.get(1), String.class, "com.byted.broadcast.lite"), 0);
            }
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean a(Bitmap bitmap, File file, int i, Bitmap.CompressFormat compressFormat) {
        l.d(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return false;
        }
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new BufferedOutputStream((OutputStream) ZeusTransformUtils.preCheckCast(new FileOutputStream(file), OutputStream.class, "com.byted.broadcast.lite")), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) ZeusTransformUtils.preCheckCast(closeable, BufferedOutputStream.class, "com.byted.broadcast.lite");
            bitmap.compress(compressFormat, i, (OutputStream) ZeusTransformUtils.preCheckCast(bufferedOutputStream, OutputStream.class, "com.byted.broadcast.lite"));
            bufferedOutputStream.flush();
            ab abVar = ab.a;
            c.a(closeable, th);
            return true;
        } finally {
        }
    }
}
