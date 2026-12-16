package com.apm.insight.c;

import android.app.Application;
import com.apm.insight.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static AtomicBoolean f587a = new AtomicBoolean(false);

    public static boolean a() {
        synchronized (f587a) {
            if (f587a.get()) {
                return false;
            }
            f587a.set(true);
            return b();
        }
    }

    public static boolean b() {
        if (!com.apm.insight.runtime.a.h()) {
            return false;
        }
        try {
            File file = new File(((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getFilesDir(), "apminsight/crashCommand");
            file.mkdirs();
            new File(file, "0_" + System.currentTimeMillis()).createNewFile();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
