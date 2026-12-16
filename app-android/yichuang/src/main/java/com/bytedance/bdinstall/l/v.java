package com.bytedance.bdinstall.l;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.BDInstall;
import com.bytedance.bdinstall.ac;
import com.bytedance.bdinstall.ah;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.am;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TimeoutInstallListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class v implements ac {
    private final long a;
    private am b;
    private final Handler c;
    private ai d;

    static /* synthetic */ am a(v vVar, am amVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        vVar.b = amVar2;
        return amVar2;
    }

    public v(long j, am amVar, ai aiVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new Handler(Looper.getMainLooper());
        this.a = j;
        this.b = amVar2;
        this.d = aiVar;
    }

    @Override // com.bytedance.bdinstall.ac
    public void installFinished(final ah ahVar) {
        this.c.post(new Runnable() { // from class: com.bytedance.bdinstall.l.v.1
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.b != null) {
                    v.this.b.a(ahVar);
                    v.this.b();
                }
                v.a(v.this, null);
            }
        });
    }

    public void a() {
        this.c.postDelayed(new Runnable() { // from class: com.bytedance.bdinstall.l.v.2
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.b != null) {
                    v.this.b.a();
                    v.this.b();
                }
                v.a(v.this, null);
            }
        }, this.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        ai aiVar = this.d;
        if (aiVar == null || aiVar.o()) {
            BDInstall.removeInstallListener(this);
        } else {
            BDInstall.getInstance(String.valueOf(this.d.a())).a(this);
        }
    }
}
