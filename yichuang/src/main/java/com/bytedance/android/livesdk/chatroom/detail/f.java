package com.bytedance.android.livesdk.chatroom.detail;

import android.os.CountDownTimer;
import java.util.HashMap;

/* compiled from: RoomNetworkToastHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    private CountDownTimer a;
    private CountDownTimer b;
    private CountDownTimer c;

    public f() {
        e();
    }

    private void e() {
        this.a = new CountDownTimer(3000L, 3000L) { // from class: com.bytedance.android.livesdk.chatroom.detail.f.1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        };
        this.b = new CountDownTimer(6000L, 6000L) { // from class: com.bytedance.android.livesdk.chatroom.detail.f.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        };
        this.c = new CountDownTimer(3000L, 3000L) { // from class: com.bytedance.android.livesdk.chatroom.detail.f.3
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }
        };
    }

    public void a() {
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
        CountDownTimer countDownTimer2 = this.b;
        if (countDownTimer2 != null) {
            countDownTimer2.start();
        }
    }

    public void b() {
        CountDownTimer countDownTimer = this.c;
        if (countDownTimer != null) {
            countDownTimer.start();
        }
    }

    public void c() {
        CountDownTimer countDownTimer = this.a;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = this.b;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        CountDownTimer countDownTimer3 = this.c;
        if (countDownTimer3 != null) {
            countDownTimer3.cancel();
        }
    }

    public void d() {
        c();
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public static void a(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_type", String.valueOf(i));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_client_network_error", hashMap, new Object[0]);
    }
}
