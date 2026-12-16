package android.graphics;

import android.graphics.Path;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PathExtImpl implements IPathExt {
    private static final float DEFAULT_WEIGHT = 1.5f;
    private Path mPath;
    private float mWeight = DEFAULT_WEIGHT;
    private boolean mIsAddArea = false;

    public PathExtImpl(Object base) {
        this.mPath = (Path) base;
    }

    public boolean isAddArea() {
        return this.mIsAddArea;
    }

    private void setIsAddRect(boolean isAddArea) {
        this.mIsAddArea = isAddArea;
    }

    private void setIsAddRect(IPathExt pathExt) {
        if (pathExt != null) {
            this.mIsAddArea = pathExt.isAddArea();
        }
    }

    public void hookPath(IPathExt pathExt) {
        setIsAddRect(pathExt);
    }

    public void hookAddRect() {
        setIsAddRect(true);
    }

    public void hookAddRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
        setIsAddRect(true);
    }

    public void hookAddRoundRect(float left, float top, float right, float bottom, float[] radii, Path.Direction dir) {
        setIsAddRect(true);
    }

    public void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, float weight, Path.Direction dir) {
        this.mPath.getWrapper().addSmoothRoundRect(left, top, right, bottom, rx, ry, weight, dir);
    }

    public void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
        this.mPath.getWrapper().addSmoothRoundRect(left, top, right, bottom, rx, ry, dir);
    }

    public void addSmoothRoundRect(RectF rect, float[] radii, Path.Direction dir, float weight) {
        this.mPath.getWrapper().addSmoothRoundRect(rect, radii, dir, weight);
    }

    public float getWeight() {
        return this.mWeight;
    }
}
