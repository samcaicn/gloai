package com.lynx.tasm.behavior;

import android.util.DisplayMetrics;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LayoutContext {
    private long a = 0;
    private boolean b;

    private native void nativeTriggerLayout(long j, long j2);

    public abstract DisplayMetrics a();

    public abstract int createNode(int i, String str, ReadableMap readableMap, long j, ReadableArray readableArray);

    public abstract void destroyNodes(int[] iArr);

    public abstract void dispatchOnLayout(int i, int i2, int i3, int i4, int i5);

    public abstract void dispatchOnLayoutBefore(int i);

    public abstract void dispatchOnLayoutFinish();

    public abstract Object getExtraBundle(int i);

    public abstract void insertNativeNodeRef(int i, int i2, int i3, long j);

    public abstract void insertNode(int i, int i2, int i3);

    public abstract void moveNode(int i, int i2, int i3, int i4);

    public abstract void removeNode(int i, int i2, int i3);

    public abstract void scheduleLayout(long j);

    public abstract void setFontFaces(ReadableMap readableMap);

    public abstract void updateDataWithoutChange();

    public abstract void updateProps(int i, ReadableMap readableMap);

    public void attachNativePtr(long j) {
        this.a = j;
    }

    public void detachNativePtr() {
        this.a = 0L;
    }

    public void a(long j) {
        long j2 = this.a;
        if (j2 != 0) {
            nativeTriggerLayout(j2, j);
        }
    }

    public void b() {
        this.b = true;
    }

    public boolean c() {
        return this.b;
    }
}
