package com.lynx.tasm.image;

import android.content.Context;
import android.view.View;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class LynxImageUI extends LynxUI<g> {
    private final d a;

    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxImageUI(com.lynx.tasm.behavior.j r4) {
        /*
            r3 = this;
            java.lang.Class<com.lynx.tasm.behavior.j> r0 = com.lynx.tasm.behavior.j.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.lynx.tasm.behavior.j r4 = (com.lynx.tasm.behavior.j) r4
            r3.<init>(r4)
            com.lynx.tasm.image.d r0 = new com.lynx.tasm.image.d
            com.lynx.tasm.image.LynxImageUI$1 r2 = new com.lynx.tasm.image.LynxImageUI$1
            r2.<init>()
            r0.<init>(r4, r3, r2)
            r3.a = r0
            android.view.View r4 = r3.getView()
            java.lang.Class<com.lynx.tasm.image.g> r2 = com.lynx.tasm.image.g.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            com.lynx.tasm.image.g r4 = (com.lynx.tasm.image.g) r4
            com.lynx.tasm.image.c r0 = r0.a()
            r4.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.LynxImageUI.<init>(com.lynx.tasm.behavior.j):void");
    }

    public g a(Context context) {
        return new g((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public void setSign(int i, String str) {
        super.setSign(i, str);
        g gVar = (g) ZeusTransformUtils.preCheckCast(this.mView, g.class, "com.byted.broadcast.lite");
        if (gVar == null) {
            return;
        }
        gVar.a(str);
    }

    public void updateAttributes(q qVar) {
        super.updateAttributes(qVar);
        this.a.a(qVar);
    }

    public void afterPropsUpdated(q qVar) {
        super.afterPropsUpdated(qVar);
        this.a.a(qVar);
    }

    public void setBorderRadius(int i, float f2, float f3) {
        super.setBorderRadius(i, f2, f3);
        this.a.a(i, f2, f3);
    }

    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        this.a.a(getWidth(), getHeight(), this.mPaddingLeft, this.mPaddingTop, this.mPaddingRight, this.mPaddingBottom, this.mBorderLeftWidth, this.mBorderTopWidth, this.mBorderRightWidth, this.mBorderBottomWidth);
    }

    public void setEvents(Map<String, com.lynx.tasm.b_.a> map) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        super.setEvents(map2);
        this.a.a(map2);
    }

    public void onAttach() {
        super.onAttach();
    }

    public void onDetach() {
        super.onDetach();
    }

    public void destroy() {
        g gVar = (g) ZeusTransformUtils.preCheckCast(this.mView, g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            gVar.a();
        }
        this.a.c();
        super.destroy();
    }
}
