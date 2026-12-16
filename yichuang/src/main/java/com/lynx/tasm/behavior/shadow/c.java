package com.lynx.tasm.behavior.shadow;

import android.view.Choreographer;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChoreographerLayoutTick.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements f {
    @Override // com.lynx.tasm.behavior.shadow.f
    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (runnable2 == null) {
            return;
        }
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this, runnable2) { // from class: com.lynx.tasm.behavior.shadow.c.1
            final /* synthetic */ Runnable a;
            final /* synthetic */ c b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = runnable3;
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                this.a.run();
            }
        });
    }
}
