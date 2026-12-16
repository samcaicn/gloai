package com.oplus.wrapper.graphics;

import android.graphics.RenderNode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RenderNode {
    private final android.graphics.RenderNode mRenderNode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface PositionUpdateListener {
        void positionChanged(long j, int i, int i2, int i3, int i4);

        void positionLost(long j);
    }

    public RenderNode(android.graphics.RenderNode renderNode) {
        this.mRenderNode = renderNode;
    }

    public void addPositionUpdateListener(final PositionUpdateListener listener) {
        if (this.mRenderNode != null && listener != null) {
            RenderNode.PositionUpdateListener positionUpdateListener = new RenderNode.PositionUpdateListener() { // from class: com.oplus.wrapper.graphics.RenderNode.1
                public void positionChanged(long frameNumber, int left, int top, int right, int bottom) {
                    listener.positionChanged(frameNumber, left, top, right, bottom);
                }

                public void positionLost(long frameNumber) {
                    listener.positionLost(frameNumber);
                }
            };
            this.mRenderNode.addPositionUpdateListener(positionUpdateListener);
        }
    }
}
