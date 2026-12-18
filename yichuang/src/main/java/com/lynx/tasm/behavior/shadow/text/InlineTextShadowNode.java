package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class InlineTextShadowNode extends BaseTextShadowNode {
    private int a = 0;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean b() {
        return true;
    }

    @LynxProp(defaultInt = 0, name = "background-color")
    public void setBackgroundColor(int i) {
        this.a = i;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void b(int i, int i2, List<BaseTextShadowNode.b> list) {
        List<BaseTextShadowNode.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.b(i, i2, list2);
        list2.add(new BaseTextShadowNode.b(i, i2, new b(this.a)));
        if (this.e != null || this.f) {
            list2.add(new BaseTextShadowNode.b(i, i2, new h(p(), this.e, this.f)));
        }
        if (this.a != 0) {
            list2.add(new BaseTextShadowNode.b(i, i2, new b(this.a)));
        }
        if (v().n != 1.0E21f) {
            list2.add(new BaseTextShadowNode.b(i, i2, new a(Math.round(v().n))));
        }
        if (TextUtils.isEmpty(v().s)) {
            return;
        }
        String str = v().s;
        int x = x();
        Typeface a = z.a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, x);
        if (a == null) {
            com.lynx.tasm.c_.c.a().a((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, x, new TextShadowNode.a(this));
            a = Typeface.defaultFromStyle(x());
        }
        list2.add(new BaseTextShadowNode.b(i, i2, new i(a)));
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public void setTextAlign(int i) {
        super.setTextAlign(i);
        if (w()) {
            LLog.e("InlineTextShadowNode", "inline-text will no longer support text-align in future, set on root text instead");
        }
    }
}
