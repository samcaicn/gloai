package com.bytedance.android.live.core.setting.v2.tools;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ContextHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {
    public static Context getContext() {
        if (((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSettingOldContext.c(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) == null) {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        }
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveSettingOldContext.c(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
    }

    private static Application a() {
        try {
            return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.app.ActivityThread", "com.byted.broadcast.lite").getMethod("currentApplication", new Class[0]).invoke(null, (Object[]) null), Application.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            SettingReportMonitor.f3543a.a(e);
            return null;
        }
    }
}
