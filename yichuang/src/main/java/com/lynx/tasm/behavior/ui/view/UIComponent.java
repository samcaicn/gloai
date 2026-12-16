package com.lynx.tasm.behavior.ui.view;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxProp;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIComponent extends UIView {
    private a a;
    private String b;
    private String c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(UIComponent uIComponent);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UIComponent(com.lynx.tasm.behavior.j r3) {
        /*
            r2 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.lynx.tasm.behavior.j r3 = (com.lynx.tasm.behavior.j) r3
            r2.<init>(r3)
            boolean r3 = r3.b()
            if (r3 == 0) goto L16
            r3 = 3
            r2.mOverflow = r3
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.view.UIComponent.<init>(com.lynx.tasm.behavior.j):void");
    }

    @Override // com.lynx.tasm.behavior.ui.view.UIView
    public com.lynx.tasm.behavior.ui.view.a a(Context context) {
        return new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public String getType() {
        return this.b;
    }

    @LynxProp(name = "item-key")
    public void setItemKey(String str) {
        this.c = str;
    }

    public String a() {
        return this.c;
    }
}
