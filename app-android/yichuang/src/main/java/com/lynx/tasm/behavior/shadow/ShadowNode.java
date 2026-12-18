package com.lynx.tasm.behavior.shadow;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.utils.PropsUpdater;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ShadowNode extends LayoutNode {
    private int a;
    private String b;
    protected com.lynx.tasm.behavior.j c;
    protected n d;
    protected Map<String, com.lynx.tasm.b_.a> e;
    protected boolean f;
    private ArrayList<ShadowNode> g;
    private ShadowNode h;
    private boolean i;

    public boolean b() {
        return false;
    }

    public void o() {
    }

    public void t() {
    }

    public Object u() {
        return null;
    }

    public final String m() {
        return (String) ZeusTransformUtils.preCheckCast(com.lynx.tasm.base.b.a(this.b), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(Map<String, com.lynx.tasm.b_.a> map) {
        this.e = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(ShadowNode shadowNode, int i) {
        if (shadowNode.q() != null) {
            throw new RuntimeException("Tried to add child that already has a parent! Remove it from its parent first.");
        }
        if (this.g == null) {
            this.g = new ArrayList<>(4);
        }
        this.g.add(i, shadowNode);
        shadowNode.h = this;
    }

    public ShadowNode a(int i) {
        ArrayList<ShadowNode> arrayList = this.g;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
        }
        ShadowNode shadowNode = (ShadowNode) ZeusTransformUtils.preCheckCast(arrayList.remove(i), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        shadowNode.h = null;
        return shadowNode;
    }

    public final int n() {
        ArrayList<ShadowNode> arrayList = this.g;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ShadowNode b(int i) {
        ArrayList<ShadowNode> arrayList = this.g;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
        }
        return (ShadowNode) ZeusTransformUtils.preCheckCast(arrayList.get(i), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(q qVar) {
        PropsUpdater.a(this, qVar);
        o();
    }

    public final int p() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
    }

    public final void b(String str) {
        this.b = str;
    }

    public final ShadowNode q() {
        return this.h;
    }

    public final com.lynx.tasm.behavior.j getContext() {
        return (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(com.lynx.tasm.base.b.a(this.c), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(com.lynx.tasm.behavior.j jVar) {
        this.c = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public n r() {
        return this.d;
    }

    public String toString() {
        return this.b;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public final void e() {
        this.i = true;
        t();
        super.e();
    }

    public final boolean s() {
        return this.i;
    }

    private ShadowNode a() {
        if (!b()) {
            return this;
        }
        ShadowNode q = q();
        while (q != null && q.b()) {
            q = q.q();
        }
        return q;
    }

    @Override // com.lynx.tasm.behavior.shadow.LayoutNode
    public void g() {
        if (this.i) {
            return;
        }
        if (!b()) {
            super.g();
            return;
        }
        ShadowNode a = a();
        if (a != null) {
            a.g();
        }
    }

    @LynxProp(name = "vertical-align")
    public void setVerticalAlign(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.d == null) {
            this.d = new n();
        }
        if (readableArray2 == null || readableArray2.size() < 2) {
            this.d.a = 0;
            this.d.b = 0.0f;
        } else {
            this.d.a = readableArray2.getInt(0);
            this.d.b = (float) readableArray2.getDouble(1);
        }
    }

    @LynxProp(name = "ignore-focus")
    public void setIgnoreFocus(boolean z) {
        this.f = z;
    }
}
