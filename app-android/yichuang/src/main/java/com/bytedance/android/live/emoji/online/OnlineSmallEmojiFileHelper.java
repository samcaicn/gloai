package com.bytedance.android.live.emoji.online;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.emoji.online.model.OnlineSmallEmojiResInfo;
import com.bytedance.android.live.emoji.utils.FileRWerHelper;
import com.bytedance.android.live.emoji.utils.GsonUtil;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.DigestUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.j;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: OnlineSmallEmojiFileHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0007J!\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0017\"\u00020\bH\u0007¢\u0006\u0002\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u0006\u0010!\u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bJ\u000e\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020\bJ\u0018\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0007J\u0018\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bJ>\u0010'\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001a\u0018\u00010*j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001a\u0018\u0001`+2\u0006\u0010(\u001a\u00020\b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0-H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010 \u001a\u00020\bH\u0007J\u000e\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\bJ\u0018\u00102\u001a\u00020$2\u0006\u0010&\u001a\u00020\b2\u0006\u00103\u001a\u00020\bH\u0007J\u0014\u00104\u001a\u000205*\u0002062\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/live/emoji/online/OnlineSmallEmojiFileHelper;", "", "()V", "BITMAP_MAX_WIDTH", "", "BITMAP_MAX_WIDTH_DIP", "", "CACHE_DIR_PATH", "", "DATA_DIR_PATH", "DIP_UPPER", "DIR_PATH", "ILLEGAL_PATH", "INFO_FILE_NAME", "PREFIX_EMOJI", "STATIC_FILE_DIR_PATH", "SUFFIX_ZIP", "TAG", "TMP_PATH", "clearDownloadCache", "", "clearExpiredCache", "whiteMd5", "", "([Ljava/lang/String;)V", "createBitmapFromFile", "Landroid/graphics/Bitmap;", "file", "Ljava/io/File;", "dp2Px", "dp", "getAbsUnZipDirPath", "md5", "getDownloadPath", "getZipFileName", "isCacheExpired", "", "isZipFileValid", "zipFilePath", "loadBitmapCache", "picFileDirPath", "picFileName", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "picFileNameList", "", "loadDiskCacheInfo", "Lcom/bytedance/android/live/emoji/online/model/OnlineSmallEmojiResInfo;", "removeAllFilesAndDirectoriesUnderPath", "path", "unZipFile", "outputDirPath", "copyTo", "", "Ljava/io/InputStream;", "liveemoji-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.emoji.online.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlineSmallEmojiFileHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final OnlineSmallEmojiFileHelper f4234a;

    /* renamed from: b, reason: collision with root package name */
    private static final String f4235b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f4236c;
    private static final int d;

    static {
        OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = new OnlineSmallEmojiFileHelper();
        f4234a = onlineSmallEmojiFileHelper;
        StringBuilder sb = new StringBuilder();
        sb.append("/data/data/");
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        l.b(application, "GlobalContext.getApplication()");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(application.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "GlobalContext.getApplication().applicationContext");
        sb.append(context.getPackageName());
        sb.append('/');
        String sb2 = sb.toString();
        f4235b = sb2;
        f4236c = sb2 + "small_emoji_res/";
        d = onlineSmallEmojiFileHelper.a(32.0f);
    }

    private OnlineSmallEmojiFileHelper() {
    }

    public final int a(float f) {
        return (int) ((f * an.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final String a() {
        return f4236c + "tmp/";
    }

    public final String a(String str) {
        l.d(str, "md5");
        return str + ".zip";
    }

    public final String b(String str) {
        l.d(str, "md5");
        return f4236c + str + File.separator;
    }

    public final boolean a(String str, String str2) {
        l.d(str, "zipFilePath");
        l.d(str2, "outputDirPath");
        com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", "unZipFile: zipFilePath=" + str + ", outputDirPath=" + str2);
        File file = new File(str2);
        if (file.exists()) {
            Log.d("OnlineEmojiFileHelper", "unZipFile baseDir exits");
            d(str2);
        }
        file.mkdirs();
        File file2 = new File(str);
        boolean z = false;
        if (file2.exists()) {
            String name = file2.getName();
            l.b(name, "zipFile.name");
            int i = 2;
            if (n.c(name, ".zip", false, 2, (Object) null)) {
                try {
                    Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new ZipFile(file2), Closeable.class, "com.byted.broadcast.lite");
                    Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                    try {
                        ZipFile zipFile = (ZipFile) ZeusTransformUtils.preCheckCast(closeable, ZipFile.class, "com.byted.broadcast.lite");
                        Enumeration<? extends ZipEntry> entries = zipFile.entries();
                        l.b(entries, "zip.entries()");
                        Iterator a2 = s.a(entries);
                        boolean z2 = false;
                        while (a2.hasNext()) {
                            ZipEntry zipEntry = (ZipEntry) ZeusTransformUtils.preCheckCast(a2.next(), ZipEntry.class, "com.byted.broadcast.lite");
                            l.b(zipEntry, "entry");
                            String name2 = zipEntry.getName();
                            l.b(name2, "entry.name");
                            if (n.b(name2, "emoji_", z, i, (Object) null)) {
                                String name3 = zipEntry.getName();
                                l.b(name3, "entry.name");
                                if (!n.c((CharSequence) ZeusTransformUtils.preCheckCast(name3, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("../", CharSequence.class, "com.byted.broadcast.lite"), false, i, (Object) null)) {
                                    com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", "unZipFile entry=" + zipEntry.getName());
                                    File file3 = new File(file, zipEntry.getName());
                                    if (zipEntry.isDirectory()) {
                                        file3.mkdirs();
                                    } else {
                                        closeable = (Closeable) ZeusTransformUtils.preCheckCast(zipFile.getInputStream(zipEntry), Closeable.class, "com.byted.broadcast.lite");
                                        Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                                        try {
                                            InputStream inputStream = (InputStream) ZeusTransformUtils.preCheckCast(closeable, InputStream.class, "com.byted.broadcast.lite");
                                            OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = f4234a;
                                            l.b(inputStream, "it");
                                            onlineSmallEmojiFileHelper.a(inputStream, file3);
                                            kotlin.io.c.a(closeable, th2);
                                        } finally {
                                        }
                                    }
                                    z2 = true;
                                    z = false;
                                    i = 2;
                                }
                            }
                            Log.d("OnlineEmojiFileHelper", "unZipFile invalid entry: " + zipEntry.getName());
                            z = false;
                            i = 2;
                        }
                        ab abVar = ab.a;
                        kotlin.io.c.a(closeable, th);
                        return z2;
                    } finally {
                    }
                } catch (Exception e) {
                    com.bytedance.android.live.core.b.a.e("OnlineEmojiFileHelper", "unZipFile cause exception: " + e.getMessage());
                    return false;
                }
            }
        }
        file2.delete();
        com.bytedance.android.live.core.b.a.e("OnlineEmojiFileHelper", " unZipFile zipFile invalid: " + str + ", " + str2);
        return false;
    }

    private final long a(InputStream inputStream, File file) {
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new FileOutputStream(file), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            long a2 = kotlin.io.b.a(inputStream, (OutputStream) ZeusTransformUtils.preCheckCast((FileOutputStream) ZeusTransformUtils.preCheckCast(closeable, FileOutputStream.class, "com.byted.broadcast.lite"), OutputStream.class, "com.byted.broadcast.lite"), 0, 2, (Object) null);
            kotlin.io.c.a(closeable, th);
            return a2;
        } finally {
        }
    }

    public final boolean b(String str, String str2) {
        l.d(str, "zipFilePath");
        l.d(str2, "md5");
        File file = new File(str);
        if (!file.exists()) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " isZipFileValid: zFile not exist: " + str + ", " + str2);
            return false;
        }
        if (!file.isFile()) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " isZipFileValid: zFile not a file: " + str + ", " + str2);
            return false;
        }
        String md5Hex = DigestUtils.md5Hex(file);
        if (!(!l.a(str2, md5Hex))) {
            return true;
        }
        com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " isZipFileValid: md5 not match: " + str + ", " + str2 + ", " + md5Hex);
        return false;
    }

    public final boolean c(String str) {
        l.d(str, "md5");
        File file = new File(b(str));
        return (file.exists() && file.isDirectory()) ? false : true;
    }

    public final synchronized void a(String... strArr) {
        l.d(strArr, "whiteMd5");
        File file = new File(f4236c);
        if (file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles((FilenameFilter) ZeusTransformUtils.preCheckCast(new a(strArr), FilenameFilter.class, "com.byted.broadcast.lite"));
            l.b(listFiles, "cacheDir.listFiles { _, …ix(SUFFIX_ZIP))\n        }");
            for (File file2 : listFiles) {
                l.b(file2, "it");
                if (file2.isDirectory()) {
                    OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = f4234a;
                    String absolutePath = file2.getAbsolutePath();
                    l.b(absolutePath, "it.absolutePath");
                    onlineSmallEmojiFileHelper.d(absolutePath);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OnlineSmallEmojiFileHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "fileName", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements FilenameFilter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f4237a;

        a(String[] strArr) {
            this.f4237a = strArr;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            String[] strArr = this.f4237a;
            l.b(str, "fileName");
            return !j.a(strArr, n.b(str, (CharSequence) ZeusTransformUtils.preCheckCast(".zip", CharSequence.class, "com.byted.broadcast.lite")));
        }
    }

    public final void b() {
        File file = new File(a());
        if (file.isDirectory()) {
            OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = f4234a;
            String absolutePath = file.getAbsolutePath();
            l.b(absolutePath, "absolutePath");
            onlineSmallEmojiFileHelper.d(absolutePath);
            return;
        }
        file.delete();
    }

    public final void d(String str) {
        File[] listFiles;
        l.d(str, "path");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                l.b(file2, "child");
                if (file2.isDirectory()) {
                    String path = file2.getPath();
                    l.b(path, "child.path");
                    d(path);
                } else {
                    file2.delete();
                }
            }
            file.delete();
        }
    }

    public final OnlineSmallEmojiResInfo e(String str) {
        l.d(str, "md5");
        File file = new File(b(str));
        if (!file.exists() || !file.isDirectory()) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " loadCache, cacheDir not exist");
            return null;
        }
        File[] listFiles = file.listFiles();
        boolean z = true;
        if (listFiles != null) {
            if (!(listFiles.length == 0)) {
                z = false;
            }
        }
        if (z) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " loadCache, cacheDirFileList is empty");
            return null;
        }
        File file2 = listFiles[0];
        File file3 = new File(file2, "info.json");
        if (!file3.exists() || !file3.isFile()) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " loadCache, infoFile not exist");
            return null;
        }
        String a2 = FileRWerHelper.a(file3);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " loadCache, infoJsonStr is empty");
            return null;
        }
        OnlineSmallEmojiResInfo onlineSmallEmojiResInfo = (OnlineSmallEmojiResInfo) ZeusTransformUtils.preCheckCast((Object) null, OnlineSmallEmojiResInfo.class, "com.byted.broadcast.lite");
        try {
            onlineSmallEmojiResInfo = (OnlineSmallEmojiResInfo) ZeusTransformUtils.preCheckCast(GsonUtil.a(a2, OnlineSmallEmojiResInfo.class), OnlineSmallEmojiResInfo.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", th);
        }
        if (onlineSmallEmojiResInfo == null) {
            com.bytedance.android.live.core.b.a.b("OnlineEmojiFileHelper", " loadCache resultResInfo is null");
            return null;
        }
        onlineSmallEmojiResInfo.a(str);
        l.b(file2, "resourceDir");
        String absolutePath = file2.getAbsolutePath();
        l.b(absolutePath, "resourceDir.absolutePath");
        onlineSmallEmojiResInfo.b(absolutePath);
        String absolutePath2 = new File(file2, "static/").getAbsolutePath();
        l.b(absolutePath2, "File(resourceDir, STATIC…LE_DIR_PATH).absolutePath");
        onlineSmallEmojiResInfo.c(absolutePath2);
        return onlineSmallEmojiResInfo;
    }

    public final Bitmap c(String str, String str2) {
        l.d(str, "picFileDirPath");
        l.d(str2, "picFileName");
        LinkedHashMap<String, Bitmap> a2 = a(str, s.c(new String[]{str2}));
        if (a2 != null) {
            if (!(a2.size() == 1)) {
                a2 = null;
            }
            if (a2 != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite");
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(map.size()), Collection.class, "com.byted.broadcast.lite");
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    collection.add((Bitmap) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), Bitmap.class, "com.byted.broadcast.lite"));
                }
                return (Bitmap) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite")).get(0), Bitmap.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    private final LinkedHashMap<String, Bitmap> a(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            Log.d("OnlineEmojiFileHelper", "loadBitmapCache, picFileNameSet is empty: " + str + ", " + list2);
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory()) {
            Log.d("OnlineEmojiFileHelper", "loadBitmapCache, picFileDir not exist: " + str + ", " + list2);
            return null;
        }
        File[] listFiles = file.listFiles((FilenameFilter) ZeusTransformUtils.preCheckCast(new b(list2), FilenameFilter.class, "com.byted.broadcast.lite"));
        boolean z = true;
        if (listFiles != null) {
            if (!(listFiles.length == 0)) {
                z = false;
            }
        }
        if (z) {
            Log.d("OnlineEmojiFileHelper", "loadBitmapCache, picFileList is empty: " + str + ", " + list2);
            return null;
        }
        LinkedHashMap<String, Bitmap> linkedHashMap = new LinkedHashMap<>();
        for (File file2 : listFiles) {
            OnlineSmallEmojiFileHelper onlineSmallEmojiFileHelper = f4234a;
            l.b(file2, "it");
            Bitmap a2 = onlineSmallEmojiFileHelper.a(file2);
            if (a2 != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite");
                String name = file2.getName();
                l.b(name, "it.name");
                map.put(name, a2);
            } else {
                Log.d("OnlineEmojiFileHelper", "loadBitmapCache, bitmap is null: " + file2.getName() + ", : " + str + ", " + list2);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OnlineSmallEmojiFileHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "fileName", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.emoji.online.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements FilenameFilter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f4238a;

        b(List list) {
            this.f4238a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return this.f4238a.contains(str);
        }
    }

    private final Bitmap a(File file) {
        return BitmapUtils.decodeBitmap(file, d);
    }
}
