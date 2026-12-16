package com.tencent.liteav.audio.earmonitor.a.b.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.tencent.liteav.audio.earmonitor.a.a.b;
import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class c extends com.tencent.liteav.audio.earmonitor.a.b.a.a {
    public Context a;
    public b b;
    public com.tencent.liteav.audio.earmonitor.a.a.b d;
    public boolean c = false;
    public IBinder e = null;
    private ServiceConnection g = new ServiceConnection() { // from class: com.tencent.liteav.audio.earmonitor.a.b.a.c.1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            c.this.d = b.a.a(iBinder);
            c cVar = c.this;
            if (cVar.d != null) {
                cVar.c = true;
                cVar.b.a(1000);
                c cVar2 = c.this;
                String packageName = cVar2.a.getPackageName();
                try {
                    com.tencent.liteav.audio.earmonitor.a.a.b bVar = cVar2.d;
                    if (bVar != null && cVar2.c) {
                        bVar.a(packageName);
                    }
                } catch (RemoteException e) {
                    LiteavLog.e("HwAudioKit.HwAudioKaraokeFeatureKit", "isFeatureSupported,RemoteException ex : %s", e.getMessage());
                }
                c.a(c.this, iBinder);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            c cVar = c.this;
            cVar.c = false;
            b bVar = cVar.b;
            if (bVar != null) {
                bVar.a(1001);
            }
        }
    };
    public IBinder.DeathRecipient f = new IBinder.DeathRecipient() { // from class: com.tencent.liteav.audio.earmonitor.a.b.a.c.2
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            LiteavLog.e("HwAudioKit.HwAudioKaraokeFeatureKit", "binderDied");
            c cVar = c.this;
            cVar.e.unlinkToDeath(cVar.f, 0);
            c.this.b.a(1003);
            c.this.e = null;
        }
    };

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum a {
        CMD_SET_AUDIO_EFFECT_MODE_BASE("Karaoke_reverb_mode="),
        CMD_SET_VOCAL_VOLUME_BASE("Karaoke_volume="),
        CMD_SET_VOCAL_EQUALIZER_MODE("Karaoke_eq_mode=");

        public String mParameName;

        a(String str) {
            this.mParameName = str;
        }
    }

    public c(Context context) {
        this.b = null;
        this.b = b.a();
        this.a = context;
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        if (!b.a(context)) {
            this.b.a(2);
        } else {
            if (this.b == null || this.c) {
                return;
            }
            b.a(context, this.g, "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService");
        }
    }

    public final void a() {
        if (this.c) {
            this.c = false;
            b.a(this.a, this.g);
        }
    }

    public final int a(boolean z) {
        try {
            com.tencent.liteav.audio.earmonitor.a.a.b bVar = this.d;
            if (bVar == null || !this.c) {
                return -2;
            }
            return bVar.a(z);
        } catch (RemoteException e) {
            LiteavLog.e("HwAudioKit.HwAudioKaraokeFeatureKit", "enableKaraokeFeature,RemoteException ex : %s", e.getMessage());
            return -2;
        }
    }

    public final int a(a aVar, int i) {
        if (aVar == null) {
            return 1807;
        }
        try {
            com.tencent.liteav.audio.earmonitor.a.a.b bVar = this.d;
            if (bVar == null || !this.c) {
                return -2;
            }
            return bVar.a(aVar.mParameName, i);
        } catch (RemoteException e) {
            LiteavLog.e("HwAudioKit.HwAudioKaraokeFeatureKit", "setParameter,RemoteException ex : %s", e.getMessage());
            return -2;
        }
    }

    public static /* synthetic */ void a(c cVar, IBinder iBinder) {
        cVar.e = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(cVar.f, 0);
            } catch (RemoteException unused) {
                cVar.b.a(1002);
                LiteavLog.e("HwAudioKit.HwAudioKaraokeFeatureKit", "serviceLinkToDeath, RemoteException");
            }
        }
    }
}
