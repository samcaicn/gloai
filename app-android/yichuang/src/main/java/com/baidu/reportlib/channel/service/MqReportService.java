package com.baidu.reportlib.channel.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import yu.yu.yu.ab.ab.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class MqReportService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new e(intent);
    }
}
