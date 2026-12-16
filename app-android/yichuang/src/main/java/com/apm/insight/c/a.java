package com.apm.insight.c;

import android.content.Context;
import com.apm.insight.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static void a() {
        File[] listFiles;
        File file = new File(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir(), "apminsight/crashCommand");
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                try {
                    String[] split = file2.getName().split("_");
                    if (split[0].equals(String.valueOf(0))) {
                        a(split);
                    }
                    file2.delete();
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                    try {
                        file2.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private static void a(String... strArr) {
    }
}
