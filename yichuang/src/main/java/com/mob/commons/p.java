package com.mob.commons;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.ResHelper;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class p {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f269f;
    public static final String g;
    public static final String h;
    public static final Object i;
    public static final Object j;
    private static final String k;

    static {
        String a2 = m.a("011a>bibdbdWjeFbi@a*cfdgBj");
        k = a2;
        a = a2 + ".mrlock";
        b = a2 + m.a("007Jbjba2fe$biWa!cf");
        c = a2 + m.a("0118bjchOe7biddJbe>dcbi8a;cf");
        d = a2 + m.a("008TbjbacabfUe%biUa1cf");
        e = a2 + m.a("008XbjbadgbfQeVbi:a7cf");
        f269f = a2 + ".cl_lock";
        g = a2 + ".gcf_lock";
        h = a2 + ".mp_lock";
        i = new Object();
        j = new Object();
    }

    public static synchronized File a(String str) {
        File dataCacheFile;
        synchronized (p.class) {
            dataCacheFile = ResHelper.getDataCacheFile(MobSDK.getContext(), str, true);
        }
        return dataCacheFile;
    }

    private static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f269f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = g;
            if (str.endsWith(str7)) {
                return str7;
            }
        }
        return str;
    }

    public static boolean a(File file, o oVar) {
        return a(file, true, oVar);
    }

    public static boolean a(File file, boolean z, o oVar) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (b(absolutePath)) {
                FileLocker fileLocker = new FileLocker();
                fileLocker.setLockFile(absolutePath);
                if (!fileLocker.lock(z)) {
                    return false;
                }
                try {
                    if (!oVar.a(fileLocker)) {
                        fileLocker.release();
                    }
                } catch (Throwable unused) {
                    fileLocker.release();
                }
                return true;
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return true;
        }
    }

    public static boolean a(String str, boolean z, long j2, long j3, o oVar) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z, j2, j3)) {
                return false;
            }
            try {
                if (!oVar.a(fileLocker)) {
                    fileLocker.release();
                }
            } catch (Throwable unused) {
                fileLocker.release();
            }
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            fileLocker.release();
            return true;
        }
    }
}
