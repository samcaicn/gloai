package com.baidu.tiny.yu.nz;

import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class d implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Handler handler;
        e.f = true;
        e.e();
        handler = e.c;
        handler.postDelayed(this, 3600000L);
    }
}
