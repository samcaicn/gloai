package com.oplus.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.view.OplusSmoothRoundedManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusPath {
    private static final String TAG = "OplusPath";
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();
    private final Path mPath;

    public OplusPath(Path path) {
        this.mPath = path;
    }

    public void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, float weight, Path.Direction dir) {
        if (this.mIsSmoothOn) {
            this.mPath.getWrapper().getPathExt().addSmoothRoundRect(left, top, right, bottom, rx, ry, weight, dir);
        } else {
            this.mPath.addRoundRect(left, top, right, bottom, rx, ry, dir);
        }
    }

    public void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
        if (this.mIsSmoothOn) {
            this.mPath.getWrapper().getPathExt().addSmoothRoundRect(left, top, right, bottom, rx, ry, dir);
        } else {
            this.mPath.addRoundRect(left, top, right, bottom, rx, ry, dir);
        }
    }

    public void addSmoothRoundRect(RectF rect, float rx, float ry, Path.Direction dir) {
        addSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, dir);
    }

    public void addSmoothRoundRect(RectF rect, float rx, float ry, float weight, Path.Direction dir) {
        addSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, weight, dir);
    }

    public void addSmoothRoundRect(RectF rect, float[] radii, Path.Direction dir, float weight) {
        if (this.mIsSmoothOn) {
            this.mPath.getWrapper().getPathExt().addSmoothRoundRect(rect, radii, dir, weight);
        } else {
            this.mPath.addRoundRect(rect, radii, dir);
        }
    }
}
