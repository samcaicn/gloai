package com.android.ttcjpaysdk.base.h5.jsb;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.d.e;
import kotlin.d.h;
import kotlin.io.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u0002J \u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\"\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/jsb/ImageCompressUtil;", "", "()V", "KB", "", "compressStrictly", "", "bitmap", "Landroid/graphics/Bitmap;", "compressLimit", "getBytesFromBitmap", "kotlin.jvm.PlatformType", "quality", "saveBitmapToFile", "", "dir", "img", "zoomAndCompress", "maxWidth", "zoomByWidth", "targetWith", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ImageCompressUtil {
    public static final ImageCompressUtil INSTANCE = new ImageCompressUtil();
    private static final int KB = 1024;

    private ImageCompressUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getBytesFromBitmap(Bitmap bitmap, int quality) {
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new ByteArrayOutputStream(), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) ZeusTransformUtils.preCheckCast(closeable, ByteArrayOutputStream.class, "com.byted.broadcast.lite");
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, (OutputStream) ZeusTransformUtils.preCheckCast(byteArrayOutputStream, OutputStream.class, "com.byted.broadcast.lite"));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            c.a(closeable, th);
            return byteArray;
        } finally {
        }
    }

    private final Bitmap zoomByWidth(Bitmap bitmap, int targetWith) {
        float width = targetWith / bitmap.getWidth();
        Bitmap extractThumbnail = ThumbnailUtils.extractThumbnail(bitmap, (int) (bitmap.getWidth() * width), (int) (bitmap.getHeight() * width));
        l.b(extractThumbnail, "ThumbnailUtils.extractTh…ht * zoomFactor).toInt())");
        return extractThumbnail;
    }

    private final byte[] compressStrictly(Bitmap bitmap, int compressLimit) {
        Object obj;
        e c2 = h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(RangesKt.step(RangesKt.downTo(100, 80), 10), Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new ImageCompressUtil$compressStrictly$seq$1(bitmap), Function1.class, "com.byted.broadcast.lite"));
        Iterator a2 = c2.a();
        while (true) {
            if (!a2.hasNext()) {
                obj = null;
                break;
            }
            obj = a2.next();
            if (((byte[]) obj).length < compressLimit) {
                break;
            }
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            bArr = (byte[]) h.c(c2);
        }
        l.b(bArr, "bytes");
        return bArr;
    }

    public static /* synthetic */ byte[] zoomAndCompress$default(ImageCompressUtil imageCompressUtil, Bitmap bitmap, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 819200;
        }
        if ((i3 & 4) != 0) {
            i2 = 800;
        }
        return imageCompressUtil.zoomAndCompress(bitmap, i, i2);
    }

    public final byte[] zoomAndCompress(Bitmap bitmap, int compressLimit, int maxWidth) {
        l.d(bitmap, "bitmap");
        Bitmap zoomByWidth = bitmap.getWidth() <= maxWidth ? bitmap : zoomByWidth(bitmap, maxWidth);
        byte[] compressStrictly = compressStrictly(zoomByWidth, compressLimit);
        if (!l.a(zoomByWidth, bitmap)) {
            zoomByWidth.recycle();
        }
        return compressStrictly;
    }

    public final String saveBitmapToFile(String dir, Bitmap img) {
        l.d(dir, "dir");
        String str = dir + "/" + System.currentTimeMillis() + ".jpg";
        try {
            File file = new File(dir);
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new FileOutputStream(file2), Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                FileOutputStream fileOutputStream = (FileOutputStream) ZeusTransformUtils.preCheckCast(closeable, FileOutputStream.class, "com.byted.broadcast.lite");
                if (img != null) {
                    Boolean.valueOf(img.compress(Bitmap.CompressFormat.JPEG, 100, (OutputStream) ZeusTransformUtils.preCheckCast(fileOutputStream, OutputStream.class, "com.byted.broadcast.lite")));
                }
                c.a(closeable, th);
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }
}
