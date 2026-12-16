package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Point {
    private final android.graphics.Point mPoint;

    public Point(android.graphics.Point point) {
        this.mPoint = point;
    }

    public void set(android.graphics.Point src) {
        this.mPoint.set(src);
    }

    public String flattenToString() {
        return this.mPoint.flattenToString();
    }
}
