package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;

/* compiled from: OppoDeviceIdSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bd implements av {
    private boolean a = false;

    @Override // com.umeng.analytics.pro.av
    public String a(Context context) {
        try {
            if (!this.a) {
                q.d.b.a.a.a.a.a(context);
                this.a = true;
            }
            if (!q.d.b.a.a.a.a.b()) {
                UMLog.mutlInfo(2, new String[]{"当前设备不支持获取OAID"});
                return null;
            }
            return q.d.b.a.a.a.a.c(context);
        } catch (Exception unused) {
            UMLog.mutlInfo(2, new String[]{"未检测到您集成OAID SDK包"});
            return null;
        }
    }
}
