package f.a0.a.m$b;

import android.content.pm.PackageInfo;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.servermanager.AbsServerManager;
import f.a0.a.z.j;
import java.io.File;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d {
    public static e a(File file) {
        ZipFile zipFile;
        a aVar;
        int c;
        int i2;
        try {
            if (!file.exists()) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, file.getAbsolutePath() + " not exists!");
                j.h(null);
                return null;
            }
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ZipEntry entry = zipFile2.getEntry("AndroidManifest.xml");
                if (entry == null) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "没有找到AndroidManifest.xml entry");
                    j.h(zipFile2);
                    return null;
                }
                aVar = new a();
                try {
                    InputStream inputStream = zipFile2.getInputStream(entry);
                    aVar.b();
                    if (inputStream != null) {
                        aVar.c = new b(inputStream);
                    }
                    do {
                        c = aVar.c();
                        if (c == 1) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "已达到END_DOCUMENT");
                            try {
                                aVar.b();
                            } catch (Throwable unused) {
                            }
                            j.h(zipFile2);
                            return null;
                        }
                    } while (c != 2);
                    int length = aVar.a != 2 ? -1 : aVar.d.length / 5;
                    String str = null;
                    String str2 = null;
                    for (int i3 = 0; i3 != length; i3++) {
                        if ("versionCode".equals(aVar.a(i3))) {
                            str = c(aVar, i3);
                        } else if (AbsServerManager.PACKAGE_QUERY_BINDER.equals(aVar.a(i3))) {
                            str2 = c(aVar, i3);
                        }
                    }
                    try {
                        i2 = Integer.parseInt(str);
                    } catch (Throwable unused2) {
                        i2 = -1;
                    }
                    if (i2 == -1) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "versionCode获取失败:".concat(String.valueOf(str)));
                        try {
                            aVar.b();
                        } catch (Throwable unused3) {
                        }
                        j.h(zipFile2);
                        return null;
                    }
                    e eVar = new e(str2, i2);
                    try {
                        aVar.b();
                    } catch (Throwable unused4) {
                    }
                    j.h(zipFile2);
                    return eVar;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    zipFile = zipFile2;
                    th = th2;
                    try {
                        PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getPath(), 0);
                        if (packageArchiveInfo == null) {
                            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "packageArchiveInfo == null", th);
                            return null;
                        }
                        e eVar2 = new e(packageArchiveInfo.packageName, packageArchiveInfo.versionCode);
                        if (aVar != null) {
                            try {
                                aVar.b();
                            } catch (Throwable unused5) {
                            }
                        }
                        j.h(zipFile);
                        return eVar2;
                    } finally {
                        if (aVar != null) {
                            try {
                                aVar.b();
                            } catch (Throwable unused6) {
                            }
                        }
                        j.h(zipFile);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                aVar = null;
            }
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
            aVar = null;
        }
    }

    public static String b(int i2) {
        return (i2 >>> 24) == 1 ? "android:" : "";
    }

    public static String c(a aVar, int i2) {
        int d = aVar.d(i2);
        int e = aVar.e(i2);
        if (d == 3) {
            return aVar.g(i2);
        }
        return d == 2 ? String.format("?%s%08X", b(e), Integer.valueOf(e)) : (d < 16 || d > 31) ? String.format("<0x%X, type 0x%02X>", Integer.valueOf(e), Integer.valueOf(d)) : String.valueOf(e);
    }
}
