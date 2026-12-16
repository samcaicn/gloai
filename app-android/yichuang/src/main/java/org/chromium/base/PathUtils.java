package org.chromium.base;

import WV.AbstractC0721ah;
import WV.AbstractC1455m4;
import WV.C1670pR;
import WV.ExecutorC1263j4;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.provider.MediaStore;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class PathUtils {
    public static final AtomicBoolean a = new AtomicBoolean();
    public static FutureTask b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;

    public static void a(int i, String str) {
        try {
            Os.chmod(str, i);
        } catch (Exception unused) {
            Log.e("cr_PathUtils", "Failed to set permissions for path \"" + str + "\"");
        }
    }

    public static String b(int i) {
        if (!b.isDone()) {
            C1670pR e2 = C1670pR.e();
            try {
                b.run();
                e2.close();
            } catch (Throwable th) {
                try {
                    e2.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
        return ((String[]) b.get())[i];
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.concurrent.Callable] */
    public static void c(String str, String str2, String str3, String str4) {
        if (!a.getAndSet(true)) {
            e = str;
            f = str2;
            c = str3;
            d = str4;
            b = new FutureTask(new Object());
            ExecutorC1263j4 executorC1263j4 = AbstractC1455m4.e;
            PostTask.c(1, b);
        }
    }

    public static String[] d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file != null && !TextUtils.isEmpty(file.getAbsolutePath())) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String[] getAllPrivateDownloadsDirectories() {
        List arrayList = new ArrayList();
        C1670pR e2 = C1670pR.e();
        try {
            File[] externalFilesDirs = AbstractC0721ah.a.getExternalFilesDirs(Environment.DIRECTORY_DOWNLOADS);
            if (externalFilesDirs != null) {
                arrayList = Arrays.asList(externalFilesDirs);
            }
            e2.close();
            return d(arrayList);
        } catch (Throwable th) {
            try {
                e2.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static String getCacheDirectory() {
        return b(2);
    }

    public static String getDataDirectory() {
        return b(0);
    }

    public static String getDownloadsDirectory() {
        String str;
        C1670pR c2 = C1670pR.c();
        try {
            String[] allPrivateDownloadsDirectories = getAllPrivateDownloadsDirectories();
            if (allPrivateDownloadsDirectories.length == 0) {
                str = "";
            } else {
                str = allPrivateDownloadsDirectories[0];
            }
            c2.close();
            return str;
        } finally {
            try {
                c2.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String[] getExternalDownloadVolumesNames() {
        File directory;
        ArrayList arrayList = new ArrayList();
        for (String str : MediaStore.getExternalVolumeNames(AbstractC0721ah.a)) {
            if (!TextUtils.isEmpty(str) && !str.contains("external_primary")) {
                StorageManager storageManager = (StorageManager) AbstractC0721ah.a.getSystemService(StorageManager.class);
                Uri contentUri = MediaStore.Files.getContentUri(str);
                try {
                    directory = storageManager.getStorageVolume(contentUri).getDirectory();
                    File file = new File(directory, Environment.DIRECTORY_DOWNLOADS);
                    if (!file.isDirectory()) {
                        String str2 = "cr_PathUtils";
                        Log.w(str2, "Download dir missing: " + file.getAbsolutePath() + ", parent dir:" + directory.getAbsolutePath() + ", isDirectory:" + directory.isDirectory());
                    }
                    arrayList.add(file);
                } catch (Exception e2) {
                    Log.e("cr_PathUtils", "Failed to get storage volume for uri: ".concat(String.valueOf(contentUri)), e2);
                }
            }
        }
        return d(arrayList);
    }

    public static String getExternalStorageDirectory() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    public static String getNativeLibraryDirectory() {
        ApplicationInfo applicationInfo = AbstractC0721ah.a.getApplicationInfo();
        int i = applicationInfo.flags;
        if ((i & 128) == 0 && (i & 1) != 0) {
            return "/system/lib/";
        }
        return applicationInfo.nativeLibraryDir;
    }

    public static String getThumbnailCacheDirectory() {
        return b(1);
    }
}
