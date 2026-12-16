package android.view.viewdrag;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import com.oplus.bluetooth.OplusBluetoothClass;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewDragShadowBuilder {
    private static final int AREA_LEVEL_1 = 14400;
    private static final int AREA_LEVEL_2 = 40000;
    private static final int AREA_LEVEL_3 = 129600;
    private static final int AREA_LEVEL_4 = 230400;
    private static final int RAUDIS = 12;
    private static final Float SCALE_LEVEL_0 = Float.valueOf(1.1f);
    private static final Float SCALE_LEVEL_1 = Float.valueOf(0.85f);
    private static final Float SCALE_LEVEL_2 = Float.valueOf(0.6f);
    private static final Float SCALE_LEVEL_3 = Float.valueOf(0.4f);
    private static final Float SCALE_LEVEL_4 = Float.valueOf(0.3f);
    private static final Float SCALE_LEVEL_5 = Float.valueOf(0.8f);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Base extends View.DragShadowBuilder {
        protected int mHeight;
        protected float mScale;
        protected int mTouchX;
        protected int mTouchY;
        protected int mWidth;
        protected int mX;
        protected int mY;

        public Base(View view) {
            super(view);
        }

        public Base scale(float scale) {
            this.mScale = scale;
            return this;
        }

        public Base touch(int touchX, int touchY) {
            this.mTouchX = touchX;
            this.mTouchY = touchY;
            return this;
        }

        public Base layout(int x, int y, int w, int h) {
            this.mX = x;
            this.mY = y;
            this.mWidth = w;
            this.mHeight = h;
            return this;
        }

        @Override // android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            outShadowSize.set((int) (this.mWidth * this.mScale), (int) (this.mHeight * this.mScale));
            outShadowTouchPoint.set((int) ((this.mTouchX - this.mX) * this.mScale), (int) ((this.mTouchY - this.mY) * this.mScale));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Image extends Base {
        private Bitmap mBitmap;
        private float mDensity;

        public Image(View view) {
            super(view);
            this.mDensity = view.getResources().getDisplayMetrics().density;
        }

        public Image src(Bitmap bitmap) {
            this.mBitmap = bitmap;
            return this;
        }

        @Override // android.view.viewdrag.OplusViewDragShadowBuilder.Base, android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            float scaleValue = OplusViewDragShadowBuilder.getScale(this.mWidth * this.mScale * this.mHeight * this.mScale, this.mDensity);
            outShadowSize.set((int) (this.mWidth * this.mScale * scaleValue), (int) (this.mHeight * this.mScale * scaleValue));
            outShadowTouchPoint.set(outShadowSize.x / 2, outShadowSize.y / 2);
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            int radius = Math.round(this.mDensity * 12.0f);
            float[] radii = {radius, radius, radius, radius, radius, radius, radius, radius};
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), radii, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(path);
            canvas.drawBitmap(this.mBitmap, new Rect(0, 0, this.mBitmap.getWidth(), this.mBitmap.getHeight()), new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), new Paint());
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getScale(float canvasSize, float density) {
        float[] size = {14400.0f * density * density, 40000.0f * density * density, 129600.0f * density * density, 230400.0f * density * density};
        if (canvasSize <= size[0]) {
            return SCALE_LEVEL_0.floatValue();
        }
        if (size[0] < canvasSize && canvasSize <= size[1]) {
            return SCALE_LEVEL_1.floatValue();
        }
        if (size[1] < canvasSize && canvasSize <= size[2]) {
            return SCALE_LEVEL_2.floatValue();
        }
        if (size[2] < canvasSize && canvasSize <= size[3]) {
            return SCALE_LEVEL_3.floatValue();
        }
        if (size[3] < canvasSize) {
            return SCALE_LEVEL_4.floatValue();
        }
        return SCALE_LEVEL_5.floatValue();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Text extends Base {
        private float mDensity;
        private float mFontSize;
        private StaticLayout mLayout;
        private float mLineHeight;
        private int mPadding;
        private String mText;

        public Text(View view) {
            super(view);
            this.mDensity = view.getResources().getDisplayMetrics().density;
            this.mPadding = Math.round(this.mDensity * 12.0f);
        }

        public Text text(String text) {
            this.mText = text;
            return this;
        }

        public Text fontSize(float fontSize) {
            this.mFontSize = fontSize;
            return this;
        }

        public Text lineHeight(float lineHeight) {
            this.mLineHeight = lineHeight;
            return this;
        }

        @Override // android.view.viewdrag.OplusViewDragShadowBuilder.Base, android.view.View.DragShadowBuilder
        public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(this.mFontSize * this.mScale);
            textPaint.setColor(OplusBluetoothClass.Device.UNKNOWN);
            textPaint.setAntiAlias(true);
            int measuredTextWidth = (int) textPaint.measureText(this.mText);
            int usedTextWidth = (int) Math.min(measuredTextWidth * this.mScale, (int) (this.mWidth * this.mScale));
            this.mLayout = StaticLayout.Builder.obtain(this.mText, 0, this.mText.length(), textPaint, usedTextWidth).setLineSpacing(0.0f, (this.mLineHeight <= 0.0f || this.mFontSize <= 0.0f) ? 1.5f : (this.mLineHeight - 4.0f) / this.mFontSize).setAlignment(Layout.Alignment.ALIGN_NORMAL).build();
            outShadowSize.set(this.mLayout.getWidth() + (this.mPadding * 2), this.mLayout.getHeight() + (this.mPadding * 2));
            outShadowTouchPoint.set((int) ((this.mTouchX - this.mX) * this.mScale), (int) ((this.mTouchY - this.mY) * this.mScale));
        }

        @Override // android.view.View.DragShadowBuilder
        public void onDrawShadow(Canvas canvas) {
            int radius = Math.round(this.mDensity * 12.0f);
            float[] radii = {radius, radius, radius, radius, radius, radius, radius, radius};
            Path path = new Path();
            canvas.save();
            path.addRoundRect(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), radii, Path.Direction.CW);
            canvas.clipPath(path);
            canvas.drawColor(-1);
            canvas.translate(radius, radius);
            this.mLayout.draw(canvas);
            canvas.restore();
        }
    }
}
