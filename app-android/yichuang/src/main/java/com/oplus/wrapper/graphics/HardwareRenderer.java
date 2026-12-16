package com.oplus.wrapper.graphics;

import android.graphics.Bitmap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class HardwareRenderer {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface FrameDrawingCallback {
        void onFrameDraw(long j);
    }

    private HardwareRenderer() {
    }

    public static Bitmap createHardwareBitmap(android.graphics.RenderNode node, int width, int height) {
        return android.graphics.HardwareRenderer.createHardwareBitmap(node, width, height);
    }
}
