package com.bytedance.android.livesdk.af;

import android.os.Message;
import com.bytedance.android.livesdkapi.LiveSaaSInternalService;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ProcessDataProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    com.bytedance.android.dy.saas.process.c.a a = null;

    public boolean a() {
        if (LiveSaaSInternalService.getSaaSInternalService() != null && LiveSaaSInternalService.getSaaSInternalService().runInLiveProcess()) {
            if (this.a == null) {
                c();
            }
            if (this.a != null) {
                Message obtain = Message.obtain();
                obtain.what = 10001;
                Message a = this.a.a(obtain);
                if (a != null && a.getData() != null) {
                    return a.getData().getBoolean("warmingRoom", false);
                }
            }
        }
        return false;
    }

    public boolean b() {
        if (LiveSaaSInternalService.getSaaSInternalService() != null && LiveSaaSInternalService.getSaaSInternalService().runInLiveProcess()) {
            if (this.a == null) {
                c();
            }
            if (this.a != null) {
                Message obtain = Message.obtain();
                obtain.what = 10002;
                Message a = this.a.a(obtain);
                if (a != null && a.getData() != null) {
                    return a.getData().getBoolean("hasAuthenticated", false);
                }
            }
        }
        return false;
    }

    public void c() {
        Class cls;
        Class cls2;
        try {
            cls = ZeusTransformUtils.forName("com.bytedance.android.openlive.process.connect.MainGetLiveConnHolder", "com.byted.broadcast.lite");
        } catch (ClassNotFoundException e) {
            e = e;
            cls = null;
        }
        try {
            cls2 = ZeusTransformUtils.forName("com.bytedance.android.openlive.process.connect.MainGetLiveConnHolder$Companion", "com.byted.broadcast.lite");
        } catch (ClassNotFoundException e2) {
            e = e2;
            e.printStackTrace();
            cls2 = null;
            if (cls != null) {
                return;
            } else {
                return;
            }
        }
        if (cls != null || cls2 == null) {
            return;
        }
        try {
            this.a = (com.bytedance.android.dy.saas.process.c.a) ZeusTransformUtils.preCheckCast(cls2.getMethod("getInstance", new Class[0]).invoke(cls.getDeclaredField("Companion").get(null), new Object[0]), com.bytedance.android.dy.saas.process.c.a.class, "com.byted.broadcast.lite");
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
