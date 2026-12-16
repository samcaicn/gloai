package android.view.viewdrag;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusTextDragShadowBuilder extends View.DragShadowBuilder {
    private int mHeight;
    private String mText;
    private int mTouchX;
    private int mTouchY;
    private int mWidth;
    private int mX;
    private int mY;

    public OplusTextDragShadowBuilder(View view) {
        super(view);
    }

    public OplusTextDragShadowBuilder text(String text) {
        this.mText = text;
        return this;
    }

    public OplusTextDragShadowBuilder touch(int touchX, int touchY) {
        this.mTouchX = touchX;
        this.mTouchY = touchY;
        return this;
    }

    public OplusTextDragShadowBuilder layout(int x, int y, int w, int h) {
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
        canvas.drawColor(-1);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(48);
        textPaint.setAntiAlias(true);
        textPaint.getFontMetrics();
        StaticLayout layout = StaticLayout.Builder.obtain(this.mText, 0, this.mText.length(), textPaint, canvas.getWidth()).setLineSpacing(0.0f, 1.5f).build();
        layout.draw(canvas);
        canvas.restore();
    }
}
