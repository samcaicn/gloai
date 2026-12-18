package com.lynx.tasm.behavior.shadow;

import android.os.Handler;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomLayoutTick.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements f {
    private Runnable a;
    private boolean b = false;
    private Handler c = null;
    private com.lynx.tasm.a_.c d;

    @Override // com.lynx.tasm.behavior.shadow.f
    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c == null) {
            this.c = new Handler();
            this.d = new com.lynx.tasm.a_.c();
        }
        this.d.a();
        if (this.b) {
            return;
        }
        this.a = runnable2;
        this.c.postDelayed(new Runnable() { // from class: com.lynx.tasm.behavior.shadow.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.a();
                d.this.b = false;
            }
        }, 16L);
        this.b = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
