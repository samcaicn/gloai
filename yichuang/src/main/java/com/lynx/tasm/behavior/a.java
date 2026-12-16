package com.lynx.tasm.behavior;

import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;

/* compiled from: Behavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private final boolean mFlatten;
    private String mName;

    public com.lynx.tasm.a createClassWarmer() {
        return null;
    }

    public LynxFlattenUI createFlattenUI(j jVar) {
        return null;
    }

    public LynxFlattenUI createFlattenUIFiber(j jVar) {
        return null;
    }

    public ShadowNode createShadowNode() {
        return null;
    }

    public a(String str) {
        this(str, false);
    }

    public a(String str, boolean z) {
        this.mName = str;
        this.mFlatten = z;
    }

    public LynxUI createUI(j jVar) {
        throw new RuntimeException(this.mName + " is a virtual node, do not have real ui!");
    }

    public LynxUI createUIFiber(j jVar) {
        throw new RuntimeException(this.mName + " is a virtual node, do not have real ui!");
    }

    public final boolean supportUIFlatten() {
        return this.mFlatten;
    }

    public String getName() {
        return this.mName;
    }

    public String toString() {
        return "[" + getClass().getSimpleName() + " - " + this.mName + "]";
    }
}
