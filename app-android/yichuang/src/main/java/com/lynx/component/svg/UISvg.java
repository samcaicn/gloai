package com.lynx.component.svg;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.component.svg.a.e;
import com.lynx.component.svg.a.f;
import com.lynx.component.svg.a.h;
import com.lynx.component.svg.c;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UISvg extends LynxUI<b> {
    private String a;
    private String b;
    private c c;
    private e d;
    private f e;

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ b createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UISvg(com.lynx.tasm.behavior.j r4) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            r3.<init>(r4)
            com.lynx.component.svg.a.e r0 = new com.lynx.component.svg.a.e
            com.lynx.tasm.behavior.ui.UIBody r1 = r4.p()
            float r1 = r1.getFontSize()
            float r2 = r3.getFontSize()
            r0.<init>(r1, r2)
            r3.d = r0
            com.lynx.component.svg.c r0 = new com.lynx.component.svg.c
            r0.<init>(r4)
            r3.c = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.UISvg.<init>(com.lynx.tasm.behavior.j):void");
    }

    public b a(Context context) {
        return new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxProp(name = "src")
    public void setSource(String str) {
        if (TextUtils.isEmpty(str)) {
            this.a = null;
            ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable(null);
        } else {
            if (str.equals(this.a)) {
                return;
            }
            this.a = str;
            if (a()) {
                return;
            }
            this.c.a(this.a, new c.b() { // from class: com.lynx.component.svg.UISvg.1
                @Override // com.lynx.component.svg.c.b
                public void a() {
                }

                @Override // com.lynx.component.svg.c.b
                public void a(f fVar) {
                    UISvg.this.a(fVar);
                }

                @Override // com.lynx.component.svg.c.b
                public void a(String str2) {
                    LLog.e("lynx_UISvg", str2);
                }
            });
        }
    }

    private boolean a() {
        if (!this.a.startsWith("data:image/svg+xml;base64")) {
            return false;
        }
        setContent(new String(Base64.decode(this.a.substring(26).getBytes(), 0)));
        return true;
    }

    @LynxProp(name = "content")
    public void setContent(final String str) {
        if (TextUtils.isEmpty(str)) {
            ((b) ZeusTransformUtils.preCheckCast(this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable(null);
        } else {
            if (str.equals(this.b)) {
                return;
            }
            this.b = str;
            com.lynx.tasm.core.a.a().execute(new Runnable() { // from class: com.lynx.component.svg.UISvg.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        UISvg.this.a(f.a(str));
                    } catch (h e) {
                        LLog.e("lynx_UISvg", e.toString());
                    }
                }
            });
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, rect);
        this.d.a(0.0f, 0.0f, getWidth(), getHeight());
        if (this.e != null) {
            b();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        this.d.a(0.0f, 0.0f, getWidth(), getHeight());
        if (this.e != null) {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final f fVar) {
        k.a(new Runnable() { // from class: com.lynx.component.svg.UISvg.3
            @Override // java.lang.Runnable
            public void run() {
                UISvg.this.e = fVar;
                ((b) ZeusTransformUtils.preCheckCast(UISvg.this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable(new a(fVar, UISvg.this.d, UISvg.this.c));
                UISvg.this.invalidate();
            }
        });
    }

    private void b() {
        k.a(new Runnable() { // from class: com.lynx.component.svg.UISvg.4
            @Override // java.lang.Runnable
            public void run() {
                if (UISvg.this.e == null) {
                    return;
                }
                ((b) ZeusTransformUtils.preCheckCast(UISvg.this.mView, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setImageDrawable(new a(UISvg.this.e, UISvg.this.d, UISvg.this.c));
                UISvg.this.invalidate();
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        this.c.a();
    }
}
