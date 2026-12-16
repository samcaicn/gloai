package com.bytedance.android.monitorV2.util;

import com.bytedance.apm.ApmContext;
import com.bytedance.applog.server.Api;

/* compiled from: PackageUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    public static String a() {
        try {
            return f.c(ApmContext.getHeader(), "version_name");
        } catch (Throwable th) {
            c.a(th);
            return "";
        }
    }

    public static int b() {
        try {
            return f.a(ApmContext.getHeader(), Api.KEY_VERSION_CODE);
        } catch (Throwable th) {
            c.a(th);
            return 0;
        }
    }
}
