package com.lansosdk.box;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.lansosdk.videoeditor.R;
import com.meicam.sdk.NvsMakeupEffectInfo;
import f.a.c.m1;
import f.a.c.u;
import f.a.c.v;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOLayerTouchView extends View {
    private static int STATUS_DELETE = 2;
    private static int STATUS_IDLE = 0;
    private static int STATUS_MIRROR = 5;
    private static int STATUS_MOVE = 1;
    private static int STATUS_POINT_MOVE = 4;
    private static int STATUS_ROTATE = 3;
    private static final String TAG = "LSOLayerTouchView";
    public static Bitmap deleteBmp = null;
    public static boolean drawSelect = true;
    private static boolean forceDisableSelectLine;
    public static Bitmap mirrorBmp;
    public static Bitmap scaleBmp;
    private LSOCameraLive cameraLive;
    private LayerItem currentItem;
    private m1 currentLayer;
    private int currentStatus;
    private int imageCount;
    private boolean isShowMirrorIcon;
    private LinkedHashMap<Integer, LayerItem> layerMaps;
    private Context mContext;
    private Point mPoint;
    private OnLayerTouchListener onLayerTouchListener;
    private Paint rectPaint;
    private float startX;
    private float startY;
    private boolean touchEnable;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class LayerItem {
        private static final int BUTTON_WIDTH = 30;
        private static final int HELP_BOX_PAD = 10;
        private static final float MAX_SCALE = 3.0f;
        private static final float MIN_SCALE = 0.02f;
        private Paint debugPaint;
        public RectF deleteRect;
        public RectF detectDeleteRect;
        public RectF detectMirrorRect;
        public RectF detectRotateRect;
        private Paint dstPaint;
        public RectF dstRect;
        public RectF helpBox;
        private Rect helpToolsRect;
        private float initWidth;
        public m1 lsoLayer;
        public Matrix matrix;
        public RectF mirrorRect;
        public RectF rotateRect;
        private float scaleHeight;
        private float scaleWidth;
        public Rect srcRect;
        private int viewHeight;
        private int viewWidth;
        public float rotateAngle = 0.0f;
        private Paint helpBoxPaint = new Paint();
        private float startSpace = 0.0f;
        private float lastSpace = 0.0f;

        public LayerItem(Context context, int i, int i2) {
            this.dstPaint = new Paint();
            this.debugPaint = new Paint();
            this.viewWidth = i;
            this.viewHeight = i2;
            this.helpBoxPaint.setColor(-1);
            this.helpBoxPaint.setStyle(Paint.Style.STROKE);
            this.helpBoxPaint.setAntiAlias(true);
            this.helpBoxPaint.setStrokeWidth(6.0f);
            Paint paint = new Paint();
            this.dstPaint = paint;
            paint.setColor(-65536);
            this.dstPaint.setAlpha(120);
            Paint paint2 = new Paint();
            this.debugPaint = paint2;
            paint2.setColor(-16711936);
            this.debugPaint.setAlpha(120);
            if (LSOLayerTouchView.deleteBmp == null) {
                LSOLayerTouchView.deleteBmp = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_delete);
            }
            if (LSOLayerTouchView.scaleBmp == null) {
                LSOLayerTouchView.scaleBmp = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_zoom);
            }
            if (LSOLayerTouchView.mirrorBmp == null) {
                LSOLayerTouchView.mirrorBmp = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_mirror);
            }
        }

        private void computeHelpBoxRect() {
            RectF rectF = this.helpBox;
            rectF.left -= 10.0f;
            rectF.right += 10.0f;
            rectF.top -= 10.0f;
            rectF.bottom += 10.0f;
        }

        private void rotateAllRect() {
            rotateRect(this.detectRotateRect, this.dstRect.centerX(), this.dstRect.centerY(), this.rotateAngle);
            rotateRect(this.detectDeleteRect, this.dstRect.centerX(), this.dstRect.centerY(), this.rotateAngle);
            rotateRect(this.detectMirrorRect, this.dstRect.centerX(), this.dstRect.centerY(), this.rotateAngle);
        }

        private void updateRectPosition() {
            RectF rectF = this.rotateRect;
            RectF rectF2 = this.helpBox;
            rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
            RectF rectF3 = this.deleteRect;
            RectF rectF4 = this.helpBox;
            rectF3.offsetTo(rectF4.left - 30.0f, rectF4.top - 30.0f);
            RectF rectF5 = this.mirrorRect;
            RectF rectF6 = this.helpBox;
            rectF5.offsetTo(rectF6.left - 30.0f, rectF6.bottom - 30.0f);
            RectF rectF7 = this.detectRotateRect;
            RectF rectF8 = this.helpBox;
            rectF7.offsetTo(rectF8.right - 30.0f, rectF8.bottom - 30.0f);
            RectF rectF9 = this.detectDeleteRect;
            RectF rectF10 = this.helpBox;
            rectF9.offsetTo(rectF10.left - 30.0f, rectF10.top - 30.0f);
            RectF rectF11 = this.detectMirrorRect;
            RectF rectF12 = this.helpBox;
            rectF11.offsetTo(rectF12.left - 30.0f, rectF12.bottom - 30.0f);
        }

        public void draw(Canvas canvas) {
            canvas.save();
            canvas.rotate(this.rotateAngle, this.helpBox.centerX(), this.helpBox.centerY());
            if (LSOLayerTouchView.drawSelect && !LSOLayerTouchView.forceDisableSelectLine) {
                canvas.drawRect(this.helpBox, this.helpBoxPaint);
                canvas.drawBitmap(LSOLayerTouchView.deleteBmp, this.helpToolsRect, this.deleteRect, (Paint) null);
                canvas.drawBitmap(LSOLayerTouchView.scaleBmp, this.helpToolsRect, this.rotateRect, (Paint) null);
                if (LSOLayerTouchView.this.isShowMirrorIcon) {
                    canvas.drawBitmap(LSOLayerTouchView.mirrorBmp, this.helpToolsRect, this.mirrorRect, (Paint) null);
                }
            }
            canvas.restore();
        }

        public void init(m1 m1Var, View view) {
            this.lsoLayer = m1Var;
            v D = m1Var.D();
            this.srcRect = new Rect(0, 0, (int) D.c, (int) D.d);
            int i = (int) D.c;
            int i2 = (int) D.d;
            this.dstRect = new RectF((int) D.a, (int) D.b, r3 + i, r5 + i2);
            Matrix matrix = new Matrix();
            this.matrix = matrix;
            RectF rectF = this.dstRect;
            matrix.postTranslate(rectF.left, rectF.top);
            Matrix matrix2 = this.matrix;
            float f2 = i / ((int) D.c);
            float f3 = i2 / ((int) D.d);
            RectF rectF2 = this.dstRect;
            matrix2.postScale(f2, f3, rectF2.left, rectF2.top);
            this.initWidth = view.getWidth();
            LSOLayerTouchView.drawSelect = true;
            this.helpBox = new RectF(this.dstRect);
            computeHelpBoxRect();
            this.helpToolsRect = new Rect(0, 0, LSOLayerTouchView.deleteBmp.getWidth(), LSOLayerTouchView.deleteBmp.getHeight());
            RectF rectF3 = this.helpBox;
            float f4 = rectF3.left;
            float f5 = rectF3.top;
            this.deleteRect = new RectF(f4 - 30.0f, f5 - 30.0f, f4 + 30.0f, f5 + 30.0f);
            RectF rectF4 = this.helpBox;
            float f6 = rectF4.right;
            float f7 = rectF4.bottom;
            this.rotateRect = new RectF(f6 - 30.0f, f7 - 30.0f, f6 + 30.0f, f7 + 30.0f);
            RectF rectF5 = this.helpBox;
            float f8 = rectF5.left;
            float f9 = rectF5.bottom;
            this.mirrorRect = new RectF(f8 - 30.0f, f9 - 30.0f, f8 + 30.0f, f9 + 30.0f);
            this.detectRotateRect = new RectF(this.rotateRect);
            this.detectDeleteRect = new RectF(this.deleteRect);
            this.detectMirrorRect = new RectF(this.mirrorRect);
            float Q = m1Var.Q();
            this.rotateAngle = Q;
            this.matrix.postRotate(Q, this.dstRect.centerX(), this.dstRect.centerY());
            rotateAllRect();
        }

        public void reset() {
            this.startSpace = 0.0f;
        }

        public void rotateRect(RectF rectF, float f2, float f3, float f4) {
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            double d = f4;
            float sin = (float) Math.sin(Math.toRadians(d));
            float cos = (float) Math.cos(Math.toRadians(d));
            float f5 = centerX - f2;
            float f6 = centerY - f3;
            rectF.offset(((f2 + (f5 * cos)) - (f6 * sin)) - centerX, ((f3 + (f6 * cos)) + (f5 * sin)) - centerY);
        }

        public void scaleRect(RectF rectF, float f2) {
            float width = rectF.width();
            float height = rectF.height();
            float f3 = ((f2 * width) - width) / 2.0f;
            float f4 = ((f2 * height) - height) / 2.0f;
            rectF.left -= f3;
            rectF.top -= f4;
            rectF.right += f3;
            rectF.bottom += f4;
        }

        public void updatePointMoveEvent(float f2, float f3) {
            float centerX = f2 - this.dstRect.centerX();
            float centerY = f3 - this.dstRect.centerY();
            float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
            if (this.startSpace == 0.0f) {
                this.startSpace = sqrt;
                this.lastSpace = sqrt;
                this.scaleWidth = this.lsoLayer.S();
                this.scaleHeight = this.lsoLayer.R();
            }
            float f4 = sqrt / this.lastSpace;
            float width = this.dstRect.width() * f4;
            float f5 = this.initWidth;
            if (width / f5 < MIN_SCALE) {
                Log.i(LSOLayerTouchView.TAG, "The minimum value has already been reached");
                return;
            }
            if (width / f5 > MAX_SCALE) {
                Log.i(LSOLayerTouchView.TAG, "The maximum value has already been reached");
                return;
            }
            this.lastSpace = sqrt;
            float f6 = this.startSpace;
            if (f6 != 0.0f) {
                float f7 = sqrt / f6;
                this.lsoLayer.D0(this.scaleWidth * f7, this.scaleHeight * f7);
            }
            this.matrix.postScale(f4, f4, this.dstRect.centerX(), this.dstRect.centerY());
            scaleRect(this.dstRect, f4);
            this.helpBox.set(this.dstRect);
            computeHelpBoxRect();
            updateRectPosition();
            rotateAllRect();
        }

        public void updatePosition(float f2, float f3) {
            this.matrix.postTranslate(f2, f3);
            this.dstRect.offset(f2, f3);
            this.helpBox.offset(f2, f3);
            this.deleteRect.offset(f2, f3);
            this.rotateRect.offset(f2, f3);
            this.mirrorRect.offset(f2, f3);
            this.detectRotateRect.offset(f2, f3);
            this.detectDeleteRect.offset(f2, f3);
            this.detectMirrorRect.offset(f2, f3);
            RectF rectF = this.dstRect;
            float width = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.dstRect;
            float height = rectF2.top + (rectF2.height() / 2.0f);
            if (this.lsoLayer != null && LSOLayerTouchView.this.cameraLive != null) {
                this.lsoLayer.k0(width, height);
                LSOLayerTouchView.this.cameraLive.forceRenderUpdate();
            } else {
                Log.e(LanSoEditor.TAG, "----lsoLayer is null----:");
            }
        }

        public void updateRotate(float f2) {
            if (this.lsoLayer != null && LSOLayerTouchView.this.cameraLive != null) {
                m1 m1Var = this.lsoLayer;
                m1Var.B0(m1Var.Q() + f2);
                LSOLayerTouchView.this.cameraLive.forceRenderUpdate();
            }
            this.rotateAngle += f2;
            this.matrix.postRotate(f2, this.dstRect.centerX(), this.dstRect.centerY());
            rotateAllRect();
        }

        public boolean updateRotateAndScale(float f2, float f3, float f4, float f5) {
            float centerX = this.dstRect.centerX();
            float centerY = this.dstRect.centerY();
            float centerX2 = this.detectRotateRect.centerX();
            float centerY2 = this.detectRotateRect.centerY();
            float f6 = f4 + centerX2;
            float f7 = f5 + centerY2;
            float f8 = centerX2 - centerX;
            float f9 = centerY2 - centerY;
            float f10 = f6 - centerX;
            float f11 = f7 - centerY;
            float sqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
            float sqrt2 = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            float f12 = sqrt2 / sqrt;
            float width = this.dstRect.width() * f12;
            float f13 = this.initWidth;
            if (width / f13 >= MIN_SCALE && width / f13 <= MAX_SCALE) {
                m1 m1Var = this.lsoLayer;
                if (m1Var != null) {
                    m1Var.D0(m1Var.S() * f12, this.lsoLayer.R() * f12);
                }
                this.matrix.postScale(f12, f12, this.dstRect.centerX(), this.dstRect.centerY());
                scaleRect(this.dstRect, f12);
            } else {
                Log.i(LSOLayerTouchView.TAG, "scale have match max value or min value");
            }
            this.helpBox.set(this.dstRect);
            computeHelpBoxRect();
            updateRectPosition();
            double d = ((f8 * f10) + (f9 * f11)) / (sqrt * sqrt2);
            if (d > 1.0d || d < -1.0d) {
                return false;
            }
            updateRotate(((f8 * f11) - (f10 * f9) > 0.0f ? 1 : -1) * ((float) Math.toDegrees(Math.acos(d))));
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface OnLayerTouchListener {
        void onLayerDeleted(m1 m1Var);

        void onLayerMirror(m1 m1Var);

        void onLayerMove(m1 m1Var, float f2, float f3);

        void onLayerScaleRotate(m1 m1Var, float f2, float f3, float f4);

        void onLayerSelected(m1 m1Var);

        void onLayerTouchUp();

        void onTouchOutSide();
    }

    public LSOLayerTouchView(Context context) {
        super(context);
        this.rectPaint = new Paint();
        this.layerMaps = new LinkedHashMap<>();
        this.mPoint = new Point(0, 0);
        this.isShowMirrorIcon = false;
        this.onLayerTouchListener = null;
        this.touchEnable = true;
        init(context);
    }

    private boolean detectInItemContent(LayerItem layerItem, float f2, float f3) {
        this.mPoint.set((int) f2, (int) f3);
        rotatePoint(this.mPoint, layerItem.helpBox.centerX(), layerItem.helpBox.centerY(), -layerItem.rotateAngle);
        RectF rectF = layerItem.helpBox;
        Point point = this.mPoint;
        return rectF.contains(point.x, point.y);
    }

    private void init(Context context) {
        this.mContext = context;
        this.currentStatus = STATUS_IDLE;
        this.rectPaint.setColor(-65536);
        this.rectPaint.setAlpha(100);
        forceDisableSelectLine = false;
    }

    public static void rotatePoint(Point point, float f2, float f3, float f4) {
        double d = f4;
        float sin = (float) Math.sin(Math.toRadians(d));
        float cos = (float) Math.cos(Math.toRadians(d));
        int i = point.x;
        int i2 = point.y;
        point.set((int) ((((i - f2) * cos) + f2) - ((i2 - f3) * sin)), (int) (f3 + ((i2 - f3) * cos) + ((i - f2) * sin)));
    }

    private void sendDeleteListener(final m1 m1Var) {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.2
                @Override // java.lang.Runnable
                public void run() {
                    LSOLayerTouchView.this.onLayerTouchListener.onLayerDeleted(m1Var);
                }
            });
        }
    }

    private void sendMirrorListener(final m1 m1Var) {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.5
                @Override // java.lang.Runnable
                public void run() {
                    LSOLayerTouchView.this.onLayerTouchListener.onLayerMirror(m1Var);
                }
            });
        }
    }

    private void sendMoveListener(final m1 m1Var) {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.3
                @Override // java.lang.Runnable
                public void run() {
                    u B = m1Var.B();
                    LSOLayerTouchView.this.onLayerTouchListener.onLayerMove(m1Var, B.a, B.b);
                }
            });
        }
    }

    private void sendOutSideListener() {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.6
                @Override // java.lang.Runnable
                public void run() {
                    LSOLayerTouchView.this.onLayerTouchListener.onTouchOutSide();
                }
            });
        }
    }

    private void sendScaleRotateListener(final m1 m1Var) {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.4
                @Override // java.lang.Runnable
                public void run() {
                    v D = m1Var.D();
                    OnLayerTouchListener onLayerTouchListener = LSOLayerTouchView.this.onLayerTouchListener;
                    m1 m1Var2 = m1Var;
                    onLayerTouchListener.onLayerScaleRotate(m1Var2, D.c, D.d, m1Var2.Q());
                }
            });
        }
    }

    private void sendSelectedListener(final m1 m1Var) {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.1
                @Override // java.lang.Runnable
                public void run() {
                    LSOLayerTouchView.this.onLayerTouchListener.onLayerSelected(m1Var);
                }
            });
        }
    }

    private void sendTouchUpListener() {
        if (this.onLayerTouchListener != null) {
            post(new Runnable() { // from class: com.lansosdk.box.LSOLayerTouchView.7
                @Override // java.lang.Runnable
                public void run() {
                    LSOLayerTouchView.this.onLayerTouchListener.onLayerTouchUp();
                }
            });
        }
    }

    public void clearAllLayers() {
        this.layerMaps.clear();
        invalidate();
    }

    public boolean contains(RectF rectF, float f2, float f3) {
        float f4 = rectF.left;
        float f5 = rectF.right;
        if (f4 < f5) {
            float f6 = rectF.top;
            float f7 = rectF.bottom;
            if (f6 < f7 && f2 >= f4 - 10.0f && f2 < f5 + 10.0f && f3 >= f6 - 10.0f && f3 < f7 + 10.0f) {
                return true;
            }
        }
        return false;
    }

    public boolean isTouchEnable() {
        return this.touchEnable;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<Integer> it = this.layerMaps.keySet().iterator();
        while (it.hasNext()) {
            this.layerMaps.get(it.next()).draw(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m1 touchPointLayer;
        int i;
        int i2;
        LSOCameraLive lSOCameraLive;
        LayerItem layerItem;
        boolean z = false;
        if (!this.touchEnable) {
            return false;
        }
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int i3 = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        boolean z2 = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = this.currentStatus;
                    if (i4 == STATUS_MOVE) {
                        float f2 = x - this.startX;
                        float f3 = y - this.startY;
                        LayerItem layerItem2 = this.currentItem;
                        if (layerItem2 != null) {
                            layerItem2.updatePosition(f2, f3);
                            sendMoveListener(this.currentItem.lsoLayer);
                            invalidate();
                            z = true;
                        }
                        this.startX = x;
                        this.startY = y;
                        return z;
                    }
                    if (i4 == STATUS_ROTATE) {
                        float f4 = this.startX;
                        float f5 = x - f4;
                        float f6 = this.startY;
                        float f7 = y - f6;
                        LayerItem layerItem3 = this.currentItem;
                        if (layerItem3 != null) {
                            layerItem3.updateRotateAndScale(f4, f6, f5, f7);
                            sendScaleRotateListener(this.currentItem.lsoLayer);
                            invalidate();
                            z = true;
                        }
                        this.startX = x;
                        this.startY = y;
                        return z;
                    }
                    if (i4 != STATUS_POINT_MOVE || (layerItem = this.currentItem) == null) {
                        return false;
                    }
                    layerItem.updatePointMoveEvent(x, y);
                    sendScaleRotateListener(this.currentItem.lsoLayer);
                    invalidate();
                    return true;
                }
                if (i3 != 3) {
                    if (i3 == 5) {
                        this.currentStatus = STATUS_POINT_MOVE;
                        if (this.currentItem != null) {
                            return false;
                        }
                        Iterator<Integer> it = this.layerMaps.keySet().iterator();
                        boolean z3 = false;
                        while (it.hasNext()) {
                            LayerItem layerItem4 = this.layerMaps.get(it.next());
                            if (detectInItemContent(layerItem4, x, y)) {
                                if (this.currentItem != null) {
                                    drawSelect = false;
                                }
                                this.currentItem = layerItem4;
                                drawSelect = true;
                                this.currentStatus = STATUS_MOVE;
                                this.startX = x;
                                this.startY = y;
                                z3 = true;
                            }
                        }
                        if (!z3 && this.currentItem != null && this.currentStatus == STATUS_IDLE) {
                            drawSelect = false;
                            this.currentItem = null;
                            invalidate();
                        }
                        return z3;
                    }
                    if (i3 != 6) {
                        return false;
                    }
                }
            }
            LayerItem layerItem5 = this.currentItem;
            if (layerItem5 != null) {
                layerItem5.reset();
                z = true;
            }
            sendTouchUpListener();
            this.currentStatus = STATUS_IDLE;
            return z;
        }
        int i5 = -1;
        if (this.layerMaps.isEmpty() && (lSOCameraLive = this.cameraLive) != null) {
            m1 touchPointLayer2 = lSOCameraLive.getTouchPointLayer(x, y);
            if (touchPointLayer2 != null) {
                setLayer(this.cameraLive, touchPointLayer2);
                sendSelectedListener(touchPointLayer2);
            } else {
                z2 = false;
            }
        } else {
            Iterator<Integer> it2 = this.layerMaps.keySet().iterator();
            boolean z4 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Integer next = it2.next();
                LayerItem layerItem6 = this.layerMaps.get(next);
                if (layerItem6.detectDeleteRect.contains(x, y)) {
                    i5 = next.intValue();
                    this.currentStatus = STATUS_DELETE;
                    sendDeleteListener(layerItem6.lsoLayer);
                    break;
                }
                if (contains(layerItem6.detectRotateRect, x, y)) {
                    this.currentItem = layerItem6;
                    drawSelect = true;
                    this.currentStatus = STATUS_ROTATE;
                    this.startX = x;
                    this.startY = y;
                    break;
                }
                if (layerItem6.detectMirrorRect.contains(x, y) && this.isShowMirrorIcon) {
                    this.currentItem = layerItem6;
                    drawSelect = true;
                    this.startX = x;
                    this.startY = y;
                    this.currentStatus = STATUS_MIRROR;
                    sendMirrorListener(layerItem6.lsoLayer);
                    invalidate();
                    break;
                }
                if (detectInItemContent(layerItem6, x, y)) {
                    this.currentItem = layerItem6;
                    drawSelect = true;
                    this.currentStatus = STATUS_MOVE;
                    this.startX = x;
                    this.startY = y;
                    invalidate();
                    break;
                }
                sendOutSideListener();
                z4 = true;
            }
            z2 = false;
            LSOCameraLive lSOCameraLive2 = this.cameraLive;
            if (lSOCameraLive2 != null && this.currentLayer != null && (touchPointLayer = lSOCameraLive2.getTouchPointLayer(x, y)) != null && touchPointLayer != this.currentLayer && (i = this.currentStatus) != STATUS_DELETE && i != STATUS_ROTATE) {
                clearAllLayers();
                sendOutSideListener();
                return false;
            }
            if (z4) {
                clearAllLayers();
            }
        }
        if (!z2 && this.currentItem != null && this.currentStatus == STATUS_IDLE) {
            drawSelect = false;
            this.currentItem = null;
            invalidate();
        }
        if (i5 > 0 && ((i2 = this.currentStatus) == STATUS_DELETE || i2 == STATUS_MIRROR)) {
            this.layerMaps.remove(Integer.valueOf(i5));
            this.currentStatus = STATUS_IDLE;
            invalidate();
        }
        return z2;
    }

    public void resetLayerTouchView() {
        if (this.cameraLive != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams.height == this.cameraLive.getViewHeight() && layoutParams.width == this.cameraLive.getViewWidth()) {
                return;
            }
            layoutParams.height = this.cameraLive.getViewHeight();
            layoutParams.width = this.cameraLive.getViewWidth();
            setLayoutParams(layoutParams);
        }
    }

    public void setDeleteScaleIcon(Bitmap bitmap, Bitmap bitmap2) {
        deleteBmp = bitmap;
        scaleBmp = bitmap2;
    }

    public void setDisableSelectLine(boolean z) {
        forceDisableSelectLine = z;
    }

    public void setLayer(LSOCameraLive lSOCameraLive, m1 m1Var) {
        this.cameraLive = lSOCameraLive;
        this.currentLayer = m1Var;
        clearAllLayers();
        LayerItem layerItem = new LayerItem(getContext(), getWidth(), getHeight());
        layerItem.init(m1Var, this);
        LinkedHashMap<Integer, LayerItem> linkedHashMap = this.layerMaps;
        int i = this.imageCount + 1;
        this.imageCount = i;
        linkedHashMap.put(Integer.valueOf(i), layerItem);
        invalidate();
    }

    public void setOnLayerTouchListener(OnLayerTouchListener onLayerTouchListener) {
        this.onLayerTouchListener = onLayerTouchListener;
    }

    public void setShowMirrorIcon(boolean z) {
        this.isShowMirrorIcon = z;
        invalidate();
    }

    public void setTouchEnable(boolean z) {
        this.touchEnable = z;
    }

    public void setTouchPlayer(LSOCameraLive lSOCameraLive) {
        this.cameraLive = lSOCameraLive;
        resetLayerTouchView();
    }

    public void updatePos(float f2, float f3) {
        LayerItem layerItem = this.currentItem;
        if (layerItem != null) {
            layerItem.updatePosition(f2, f3);
            invalidate();
        }
    }

    public void updateRotate(float f2) {
        LayerItem layerItem = this.currentItem;
        if (layerItem != null) {
            layerItem.updateRotate(f2);
        }
        invalidate();
    }

    public void setTouchPlayer(LSOCameraLive lSOCameraLive, boolean z) {
        this.cameraLive = lSOCameraLive;
        if (z) {
            resetLayerTouchView();
        }
    }

    public LSOLayerTouchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rectPaint = new Paint();
        this.layerMaps = new LinkedHashMap<>();
        this.mPoint = new Point(0, 0);
        this.isShowMirrorIcon = false;
        this.onLayerTouchListener = null;
        this.touchEnable = true;
        init(context);
    }

    public LSOLayerTouchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rectPaint = new Paint();
        this.layerMaps = new LinkedHashMap<>();
        this.mPoint = new Point(0, 0);
        this.isShowMirrorIcon = false;
        this.onLayerTouchListener = null;
        this.touchEnable = true;
        init(context);
    }
}
