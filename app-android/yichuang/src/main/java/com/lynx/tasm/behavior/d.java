package com.lynx.tasm.behavior;

import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.text.InlineTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.RawTextShadowNode;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.scroll.UIBounceView;
import com.lynx.tasm.behavior.ui.scroll.UIScrollView;
import com.lynx.tasm.behavior.ui.text.FlattenUIText;
import com.lynx.tasm.behavior.ui.text.UIText;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BuiltInBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements b {
    @Override // com.lynx.tasm.behavior.b
    public List<a> create() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        arrayList.add(new a("view", z) { // from class: com.lynx.tasm.behavior.d.1
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIView((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.lynx.tasm.behavior.a
            public LynxFlattenUI createFlattenUI(j jVar) {
                return new LynxFlattenUI((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        arrayList.add(new a(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL, z) { // from class: com.lynx.tasm.behavior.d.2
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIText((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.lynx.tasm.behavior.a
            public LynxFlattenUI createFlattenUI(j jVar) {
                return new FlattenUIText((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.lynx.tasm.behavior.a
            public ShadowNode createShadowNode() {
                return new TextShadowNode();
            }
        });
        arrayList.add(new a("raw-text") { // from class: com.lynx.tasm.behavior.d.3
            @Override // com.lynx.tasm.behavior.a
            public ShadowNode createShadowNode() {
                return new RawTextShadowNode();
            }
        });
        arrayList.add(new a("inline-text") { // from class: com.lynx.tasm.behavior.d.4
            @Override // com.lynx.tasm.behavior.a
            public ShadowNode createShadowNode() {
                return new InlineTextShadowNode();
            }
        });
        arrayList.add(new a("scroll-view") { // from class: com.lynx.tasm.behavior.d.5
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIScrollView((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        arrayList.add(new a("bounce-view") { // from class: com.lynx.tasm.behavior.d.6
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIBounceView((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        arrayList.add(new a("component", z) { // from class: com.lynx.tasm.behavior.d.7
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIComponent((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.lynx.tasm.behavior.a
            public LynxFlattenUI createFlattenUI(j jVar) {
                return new LynxFlattenUI((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        arrayList.add(new a("list") { // from class: com.lynx.tasm.behavior.d.8
            @Override // com.lynx.tasm.behavior.a
            public LynxUI createUI(j jVar) {
                return new UIList((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        });
        return arrayList;
    }
}
