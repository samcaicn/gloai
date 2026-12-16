package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;

/* compiled from: IntervalPeriodCondition.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ae implements aa {
    private String a;
    private long b;

    public ae(String str, long j) {
        this.a = "";
        this.b = 0L;
        this.a = str;
        this.b = j;
    }

    @Override // com.umeng.analytics.pro.aa
    public boolean a() {
        try {
            String str = ar.b + this.a;
            SharedPreferences a = ar.a(UMGlobalContext.getAppContext());
            if (a == null) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis() - a.getLong(str, 0L);
            if (currentTimeMillis > this.b * 1000) {
                return true;
            }
            UMRTLog.i("MobclickRT", "internal period skipped. elapse: " + currentTimeMillis + "; config: " + (this.b * 1000));
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.aa
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.aa
    public long c() {
        return 0L;
    }
}
