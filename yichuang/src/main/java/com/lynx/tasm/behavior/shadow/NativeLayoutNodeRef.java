package com.lynx.tasm.behavior.shadow;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NativeLayoutNodeRef extends ShadowNode {
    public int a;
    public int b;
    private boolean g = false;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void a(com.lynx.tasm.behavior.j jVar) {
        super.a((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            this.g = ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).u();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends com.lynx.tasm.behavior.shadow.text.h {
        public a(int i, Map<String, com.lynx.tasm.b_.a> map, boolean z) {
            super(i, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
        }
    }

    public com.lynx.tasm.behavior.shadow.text.o a(int i, int i2, List<BaseTextShadowNode.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = i;
        this.b = i2;
        com.lynx.tasm.behavior.shadow.text.o oVar = new com.lynx.tasm.behavior.shadow.text.o(this.g);
        list2.add(new BaseTextShadowNode.b(i, i2, oVar));
        list2.add(new BaseTextShadowNode.b(i, i2, new a(p(), this.e, false)));
        return oVar;
    }

    public l a(g gVar, k kVar) {
        long nativeMeasureNativeNode = nativeMeasureNativeNode(i(), kVar.a, kVar.b.a(), kVar.c, kVar.d.a(), gVar.a);
        return new l(j.a(nativeMeasureNativeNode), j.b(nativeMeasureNativeNode));
    }

    public void a(com.lynx.tasm.behavior.shadow.a aVar, b bVar) {
        nativeAlignNativeNode(i(), bVar.b(), bVar.a());
    }
}
