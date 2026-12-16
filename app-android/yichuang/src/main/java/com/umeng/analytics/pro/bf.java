package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;

/* compiled from: VivoDeviceIdSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bf implements av {
    @Override // com.umeng.analytics.pro.av
    public String a(Context context) {
        String str = null;
        try {
            if (!q.d.b.d.a.d.a(context)) {
                UMLog.mutlInfo(2, new String[]{"当前设备不支持获取OAID"});
            } else {
                str = q.d.b.d.a.d.b(context);
            }
        } catch (Exception unused) {
            UMLog.mutlInfo(2, new String[]{"未检测到您集成OAID SDK包"});
        }
        return str;
    }
}
