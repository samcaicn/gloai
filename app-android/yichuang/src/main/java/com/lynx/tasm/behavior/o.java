package com.lynx.tasm.behavior;

import android.util.DisplayMetrics;
import android.util.SparseArray;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ShadowNodeOwner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o extends LayoutContext {
    private j a;
    private final com.lynx.tasm.behavior.shadow.f b;
    private final c c;
    private final PaintingContext d;
    private final p e;
    private final com.lynx.tasm.base.f f;
    private boolean g;
    private boolean h;

    public o(j jVar, c cVar, PaintingContext paintingContext, com.lynx.tasm.behavior.shadow.f fVar, com.lynx.tasm.base.f fVar2) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.behavior.shadow.f fVar3 = (com.lynx.tasm.behavior.shadow.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.lynx.tasm.behavior.shadow.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.base.f fVar4 = (com.lynx.tasm.base.f) ZeusTransformUtils.wrapperContextForParams(fVar2, com.lynx.tasm.base.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = jVar2;
        this.e = new p();
        this.c = cVar;
        this.d = paintingContext;
        this.b = fVar3;
        this.f = fVar4;
        this.g = true;
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void detachNativePtr() {
        SparseArray<ShadowNode> a;
        super.detachNativePtr();
        p pVar = this.e;
        if (pVar == null || (a = pVar.a()) == null || a.size() <= 0) {
            return;
        }
        for (int i = 0; i < a.size(); i++) {
            ((ShadowNode) ZeusTransformUtils.preCheckCast(a.valueAt(i), ShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public int createNode(int i, String str, ReadableMap readableMap, long j, ReadableArray readableArray) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a a = this.c.a(str);
        ShadowNode createShadowNode = a.createShadowNode();
        int i2 = a.supportUIFlatten() ? 8 : 0;
        if (createShadowNode == null) {
            return i2 | 1;
        }
        int i3 = i2 | 4;
        createShadowNode.c(i);
        createShadowNode.b(str);
        createShadowNode.a(this.a);
        createShadowNode.a(com.lynx.tasm.b_.a.a(readableArray2));
        this.e.a(createShadowNode);
        if (!c()) {
            createShadowNode.a(j);
        }
        if (readableMap2 != null) {
            createShadowNode.a(new q(readableMap2));
        }
        return createShadowNode.b() ? i3 | 2 : i3;
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void removeNode(int i, int i2, int i3) {
        this.e.b(i).a(i3);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void insertNode(int i, int i2, int i3) {
        this.e.b(i).a(this.e.b(i2), i3);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void insertNativeNodeRef(int i, int i2, int i3, long j) {
        ShadowNode b = this.e.b(i);
        ShadowNode b2 = this.e.b(i2);
        if (b2 == null) {
            b2 = new NativeLayoutNodeRef();
        }
        b2.c(i2);
        b2.a(this.a);
        if (!c()) {
            b2.a(j);
        }
        this.e.a(b2);
        b.a(b2, i3);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void moveNode(int i, int i2, int i3, int i4) {
        ShadowNode b = this.e.b(i);
        ShadowNode b2 = this.e.b(i2);
        b.a(i3);
        b.a(b2, i4);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void destroyNodes(int[] iArr) {
        for (int i : iArr) {
            this.e.a(i).e();
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void dispatchOnLayoutBefore(int i) {
        this.e.b(i).f();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void dispatchOnLayout(int i, int i2, int i3, int i4, int i5) {
        this.e.b(i).a(i2, i3, i4, i5);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void dispatchOnLayoutFinish() {
        if (this.g) {
            this.g = false;
            com.lynx.tasm.base.f fVar = this.f;
            if (fVar != null) {
                fVar.a();
                return;
            }
            return;
        }
        com.lynx.tasm.base.f fVar2 = this.f;
        if (fVar2 != null) {
            fVar2.b();
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void updateProps(int i, ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ShadowNode b = this.e.b(i);
        if (b != null) {
            if (readableMap2 != null) {
                b.a(new q(readableMap2));
            }
        } else {
            throw new RuntimeException("Trying to update non-existent view with tag " + i);
        }
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void setFontFaces(ReadableMap readableMap) {
        this.a.b(((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMap("fontfaces"));
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public Object getExtraBundle(int i) {
        ShadowNode b = this.e.b(i);
        if (b == null) {
            return null;
        }
        return b.u();
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public DisplayMetrics a() {
        return this.a.c();
    }

    private void b(final long j) {
        this.b.a(new Runnable() { // from class: com.lynx.tasm.behavior.o.1
            @Override // java.lang.Runnable
            public void run() {
                o.this.a(j);
            }
        });
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void scheduleLayout(long j) {
        if (c()) {
            return;
        }
        b(j);
    }

    @Override // com.lynx.tasm.behavior.LayoutContext
    public void updateDataWithoutChange() {
        if (!this.h) {
            this.h = true;
            return;
        }
        com.lynx.tasm.base.f fVar = this.f;
        if (fVar != null) {
            fVar.c();
        }
    }

    public ShadowNode a(int i) {
        return this.e.b(i);
    }
}
