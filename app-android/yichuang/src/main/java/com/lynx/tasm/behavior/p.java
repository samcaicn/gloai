package com.lynx.tasm.behavior;

import android.util.SparseArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ShadowNodeRegistry.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    private final SparseArray<ShadowNode> a = new SparseArray<>();

    public void a(ShadowNode shadowNode) {
        this.a.put(shadowNode.p(), shadowNode);
    }

    public ShadowNode a(int i) {
        ShadowNode shadowNode = (ShadowNode) ZeusTransformUtils.preCheckCast(this.a.get(i), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.remove(i);
        return shadowNode;
    }

    public ShadowNode b(int i) {
        return (ShadowNode) ZeusTransformUtils.preCheckCast(this.a.get(i), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public SparseArray<ShadowNode> a() {
        return this.a;
    }
}
