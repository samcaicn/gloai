package com.android.ttcjpaysdk.base.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.e.d;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DiskCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016J8\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u00152\u001a\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015H\u0002J\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\u0019\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/android/ttcjpaysdk/base/imageloader/DiskCache;", "Lcom/android/ttcjpaysdk/base/imageloader/Cache;", "()V", "cachePath", "", "maxFileCount", "", "maxKeepTime", "checkAndClearDisk", "", "checkFileMaxNum", "checkFileTimeOut", "deleteFile", "", "filePath", "getBitmap", "Landroid/graphics/Bitmap;", "key", "listFileSortByModifyTime", "Ljava/util/ArrayList;", "Ljava/io/File;", "Lkotlin/collections/ArrayList;", "list", "md5Encrypt", "string", "setBitmap", "value", "base-image-loader_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DiskCache implements Cache {
    private String cachePath;
    private final int maxFileCount = 20;
    private final int maxKeepTime = 86400000;

    public DiskCache() {
        File cacheDir;
        try {
            Context context = CJPayHostInfo.applicationContext;
            this.cachePath = l.a((context == null || (cacheDir = context.getCacheDir()) == null) ? null : cacheDir.getAbsolutePath(), "/CJPayImageLoader");
        } catch (Exception unused) {
        }
    }

    @Override // com.android.ttcjpaysdk.base.imageloader.Cache
    public void setBitmap(String key, Bitmap value) {
        if (l.a(value != null ? Boolean.valueOf(value.isRecycled()) : null, true)) {
            return;
        }
        try {
            File file = new File(this.cachePath, md5Encrypt(key));
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (value != null) {
                value.compress(Bitmap.CompressFormat.PNG, 100, (OutputStream) ZeusTransformUtils.preCheckCast(new FileOutputStream(file), OutputStream.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.android.ttcjpaysdk.base.imageloader.Cache
    public Bitmap getBitmap(String key) {
        checkFileMaxNum();
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        try {
            File file = new File(this.cachePath, md5Encrypt(key));
            if (file.exists()) {
                Bitmap decodeStream = BitmapFactory.decodeStream((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(file), InputStream.class, "com.byted.broadcast.lite"));
                if (l.a(decodeStream != null ? Boolean.valueOf(decodeStream.isRecycled()) : null, false)) {
                    return decodeStream;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (str != null) {
                deleteFile(this.cachePath + '/' + str);
            }
        }
        return null;
    }

    private final boolean deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.isFile() && file.exists()) {
            return file.delete();
        }
        return false;
    }

    private final String md5Encrypt(String string) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"))) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            if (string == null) {
                l.a();
            }
            Charset charset = d.b;
            if (string == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = string.getBytes(charset);
            l.b(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] digest = messageDigest.digest(bytes);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    hexString = '0' + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    public final void checkAndClearDisk() {
        checkFileTimeOut();
        checkFileMaxNum();
    }

    private final void checkFileTimeOut() {
        try {
            File file = new File(this.cachePath);
            if (file.isDirectory() && file.exists()) {
                File[] listFiles = file.listFiles();
                l.b(listFiles, "dir.listFiles()");
                for (File file2 : listFiles) {
                    if (System.currentTimeMillis() - file2.lastModified() > this.maxKeepTime) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void checkFileMaxNum() {
        try {
            File file = new File(this.cachePath);
            if (file.isDirectory() && file.exists()) {
                File[] listFiles = file.listFiles();
                l.b(listFiles, "dir.listFiles()");
                List j = j.j(listFiles);
                if (j == null) {
                    throw new u("null cannot be cast to non-null type kotlin.collections.ArrayList<java.io.File> /* = java.util.ArrayList<java.io.File> */");
                }
                ArrayList<File> listFileSortByModifyTime = listFileSortByModifyTime((ArrayList) ZeusTransformUtils.preCheckCast(j, ArrayList.class, "com.byted.broadcast.lite"));
                if (listFileSortByModifyTime == null || listFileSortByModifyTime.size() <= this.maxFileCount) {
                    return;
                }
                int size = listFileSortByModifyTime.size() - this.maxFileCount;
                for (int i = 0; i < size; i++) {
                    ((File) ZeusTransformUtils.preCheckCast(listFileSortByModifyTime.get(i), File.class, "com.byted.broadcast.lite")).delete();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final ArrayList<File> listFileSortByModifyTime(ArrayList<File> list) {
        if (list != null && list.size() > 0) {
            Collections.sort((List) ZeusTransformUtils.preCheckCast(list, List.class, "com.byted.broadcast.lite"), (Comparator) ZeusTransformUtils.preCheckCast(new Comparator<File>() { // from class: com.android.ttcjpaysdk.base.imageloader.DiskCache$listFileSortByModifyTime$1
                @Override // java.util.Comparator
                public /* synthetic */ int compare(File file, File file2) {
                    return compare2((File) ZeusTransformUtils.preCheckCast(file, File.class, "com.byted.broadcast.lite"), (File) ZeusTransformUtils.preCheckCast(file2, File.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: compare, reason: avoid collision after fix types in other method */
                public final int compare2(File file, File file2) {
                    if (file.lastModified() < file2.lastModified()) {
                        return -1;
                    }
                    return file.lastModified() == file2.lastModified() ? 0 : 1;
                }
            }, Comparator.class, "com.byted.broadcast.lite"));
        }
        return list;
    }
}
