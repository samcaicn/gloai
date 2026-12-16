package android.view.viewdrag;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusImgDragShadowBuilder extends View.DragShadowBuilder {
    private Bitmap mBitmap;
    private int mHeight;
    private int mTouchX;
    private int mTouchY;
    private int mWidth;
    private int mX;
    private int mY;

    public OplusImgDragShadowBuilder(View view) {
        super(view);
    }

    public OplusImgDragShadowBuilder src(Bitmap bitmap) {
        this.mBitmap = bitmap;
        return this;
    }

    public OplusImgDragShadowBuilder touch(int touchX, int touchY) {
        this.mTouchX = touchX;
        this.mTouchY = touchY;
        return this;
    }

    public OplusImgDragShadowBuilder layout(int x, int y, int w, int h) {
        this.mX = x;
        this.mY = y;
        this.mWidth = w;
        this.mHeight = h;
        return this;
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
        outShadowSize.set(this.mWidth * 3, this.mHeight * 3);
        outShadowTouchPoint.set((this.mTouchX - this.mX) * 3, (this.mTouchY - this.mY) * 3);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), 50, 50, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        canvas.scale(canvas.getWidth() / this.mBitmap.getWidth(), canvas.getHeight() / this.mBitmap.getHeight());
        canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, new Paint());
        canvas.restore();
    }
}
