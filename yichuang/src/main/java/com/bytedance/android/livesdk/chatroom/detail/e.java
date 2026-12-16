package com.bytedance.android.livesdk.chatroom.detail;

import android.os.Bundle;
import android.os.Handler;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LoadingViewDelayController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    private int a;
    private boolean b;
    private boolean c;
    private a d;
    private Handler e;
    private Runnable f;

    /* compiled from: LoadingViewDelayController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void b();
    }

    public e(Handler handler, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = 300;
        this.b = true;
        this.f = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.detail.e.1
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.c || e.this.d == null) {
                    return;
                }
                e.this.d.b();
            }
        };
        this.e = handler;
        this.d = aVar2;
    }

    private boolean a(boolean z) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ROOM_LOADING_DELAY_MILLIS.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        boolean z2 = z && this.b && this.e != null && intValue > 0;
        if (z2) {
            this.e.postDelayed(this.f, intValue);
        }
        this.b = false;
        return z2;
    }

    public boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return b(bundle.getBoolean("first_enter_room", false)) || a(bundle.getBoolean("is_slide_to_next_room"));
    }

    private boolean b(boolean z) {
        boolean z2 = this.b && this.e != null && z;
        if (z2) {
            this.e.postDelayed(this.f, this.a);
            this.b = false;
        }
        return z2;
    }

    public void a() {
        this.c = true;
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.f);
        }
    }

    public void b() {
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.f);
        }
    }
}
