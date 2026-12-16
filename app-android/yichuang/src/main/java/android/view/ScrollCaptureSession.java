package android.view;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ScrollCaptureSession {
    private final Point mPositionInWindow;
    private final Rect mScrollBounds;
    private final Surface mSurface;

    public ScrollCaptureSession(Surface surface, Rect scrollBounds, Point positionInWindow) {
        this.mSurface = (Surface) Objects.requireNonNull(surface);
        this.mScrollBounds = (Rect) Objects.requireNonNull(scrollBounds);
        this.mPositionInWindow = (Point) Objects.requireNonNull(positionInWindow);
    }

    public Surface getSurface() {
        return this.mSurface;
    }

    public Rect getScrollBounds() {
        return this.mScrollBounds;
    }

    public Point getPositionInWindow() {
        return this.mPositionInWindow;
    }
}
