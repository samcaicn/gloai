package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbsInlineImageShadowNode extends BaseTextShadowNode {
    protected int a = 0;
    private boolean g;
    private boolean h;

    public abstract com.lynx.tasm.behavior.ui.text.a a();

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean b() {
        return true;
    }

    @LynxProp(name = "mode")
    public abstract void setMode(String str);

    @LynxProp(name = "src")
    public abstract void setSource(String str);

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void a(Map<String, com.lynx.tasm.b_.a> map) {
        Map<String, com.lynx.tasm.b_.a> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2);
        if (map2 != null) {
            this.g = map2.containsKey("load");
            this.h = map2.containsKey(PlayerMonitorEvent.LEVEL_ERROR);
        }
    }

    public void a(int i, int i2) {
        if (this.g) {
            com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(p(), "load");
            cVar.a("height", Integer.valueOf(i2));
            cVar.a("width", Integer.valueOf(i));
            ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
        }
    }

    public void a(String str) {
        if (this.h) {
            com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(p(), PlayerMonitorEvent.LEVEL_ERROR);
            cVar.a("errMsg", str);
            ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j().a(cVar);
        }
    }

    @LynxProp(defaultInt = 0, name = "background-color")
    public void setBackgroundColor(int i) {
        this.a = i;
    }

    public void a(int i, int i2, List<BaseTextShadowNode.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.behavior.ui.text.a a = a();
        if (w() && r() == null) {
            a.a(6, 0.0f);
        }
        a.a(this.a);
        a.a(v().p);
        list2.add(new BaseTextShadowNode.b(i, i2, a));
        if (this.e != null || this.f) {
            list2.add(new BaseTextShadowNode.b(i, i2, new h(p(), this.e, this.f)));
        }
    }
}
