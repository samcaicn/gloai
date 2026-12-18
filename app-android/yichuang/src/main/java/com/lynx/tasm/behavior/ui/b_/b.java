package com.lynx.tasm.behavior.ui.b_;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.behavior.c_;
import com.lynx.tasm.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Constructor;

/* compiled from: LynxKryptonHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static Class b;
    private a a;
    private Constructor c;

    public b() {
        b();
    }

    private void b() {
        try {
            if (b == null) {
                b = ZeusTransformUtils.forName("com.lynx.canvas.CanvasManager", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if (this.c == null) {
                Class cls = b;
                this.c = cls != null ? cls.getConstructor(new Class[0]) : null;
            }
            Constructor constructor = this.c;
            Object newInstance = constructor != null ? constructor.newInstance(new Object[0]) : null;
            if (ZeusTransformUtils.instanceOf(newInstance, a.class)) {
                this.a = (a) ZeusTransformUtils.preCheckCast(newInstance, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        } catch (Exception e) {
            Log.e("LynxKryptonHelper", "LynxKrypton init canvasManager error" + e.toString());
        }
    }

    public void a(LynxTemplateRender lynxTemplateRender, l lVar, c cVar) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(lynxTemplateRender, lVar, cVar);
        }
    }

    public void a(LynxTemplateRender lynxTemplateRender) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(lynxTemplateRender);
        }
    }

    public a a() {
        return this.a;
    }
}
