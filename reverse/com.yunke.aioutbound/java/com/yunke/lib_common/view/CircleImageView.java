package com.yunke.lib_common.view;
public class CircleImageView extends androidx.appcompat.widget.AppCompatImageView {
    private static final android.graphics.Bitmap$Config BITMAP_CONFIG = None;
    private static final int COLORDRAWABLE_DIMENSION = 2;
    private static final int DEFAULT_BORDER_COLOR = 4278190080;
    private static final boolean DEFAULT_BORDER_OVERLAY = False;
    private static final int DEFAULT_BORDER_WIDTH;
    private static final int DEFAULT_CIRCLE_BACKGROUND_COLOR;
    private static final android.widget.ImageView$ScaleType SCALE_TYPE;
    private android.graphics.Bitmap mBitmap;
    private int mBitmapHeight;
    private final android.graphics.Paint mBitmapPaint;
    private android.graphics.BitmapShader mBitmapShader;
    private int mBitmapWidth;
    private int mBorderColor;
    private boolean mBorderOverlay;
    private final android.graphics.Paint mBorderPaint;
    private float mBorderRadius;
    private final android.graphics.RectF mBorderRect;
    private int mBorderWidth;
    private int mCircleBackgroundColor;
    private final android.graphics.Paint mCircleBackgroundPaint;
    private android.graphics.ColorFilter mColorFilter;
    private boolean mDisableCircularTransformation;
    private float mDrawableRadius;
    private final android.graphics.RectF mDrawableRect;
    private boolean mReady;
    private boolean mSetupPending;
    private final android.graphics.Matrix mShaderMatrix;

    static CircleImageView()
    {
        com.yunke.lib_common.view.CircleImageView.SCALE_TYPE = android.widget.ImageView$ScaleType.CENTER_CROP;
        com.yunke.lib_common.view.CircleImageView.BITMAP_CONFIG = android.graphics.Bitmap$Config.ARGB_8888;
        return;
    }

    public CircleImageView(android.content.Context p1)
    {
        super(p1);
        super.mDrawableRect = new android.graphics.RectF();
        super.mBorderRect = new android.graphics.RectF();
        super.mShaderMatrix = new android.graphics.Matrix();
        super.mBitmapPaint = new android.graphics.Paint();
        super.mBorderPaint = new android.graphics.Paint();
        super.mCircleBackgroundPaint = new android.graphics.Paint();
        super.mBorderColor = -16777216;
        super.mBorderWidth = 0;
        super.mCircleBackgroundColor = 0;
        super.init();
        return;
    }

    public CircleImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public CircleImageView(android.content.Context p4, android.util.AttributeSet p5, int p6)
    {
        super(p4, p5, p6);
        super.mDrawableRect = new android.graphics.RectF();
        super.mBorderRect = new android.graphics.RectF();
        super.mShaderMatrix = new android.graphics.Matrix();
        super.mBitmapPaint = new android.graphics.Paint();
        super.mBorderPaint = new android.graphics.Paint();
        super.mCircleBackgroundPaint = new android.graphics.Paint();
        super.mBorderColor = -16777216;
        super.mBorderWidth = 0;
        super.mCircleBackgroundColor = 0;
        android.content.res.TypedArray v4_1 = p4.obtainStyledAttributes(p5, com.yunke.lib_common.R$styleable.CircleImageView, p6, 0);
        super.mBorderWidth = v4_1.getDimensionPixelSize(com.yunke.lib_common.R$styleable.CircleImageView_civ_border_width, 0);
        super.mBorderColor = v4_1.getColor(com.yunke.lib_common.R$styleable.CircleImageView_civ_border_color, -16777216);
        super.mBorderOverlay = v4_1.getBoolean(com.yunke.lib_common.R$styleable.CircleImageView_civ_border_overlay, 0);
        super.mCircleBackgroundColor = v4_1.getColor(com.yunke.lib_common.R$styleable.CircleImageView_civ_circle_background_color, 0);
        v4_1.recycle();
        super.init();
        return;
    }

    public static bridge synthetic android.graphics.RectF a(com.yunke.lib_common.view.CircleImageView p0)
    {
        return p0.mBorderRect;
    }

    private void applyColorFilter()
    {
        this.mBitmapPaint.setColorFilter(this.mColorFilter);
        return;
    }

    private android.graphics.RectF calculateBounds()
    {
        float v0_6 = ((this.getWidth() - this.getPaddingLeft()) - this.getPaddingRight());
        float v1_1 = ((this.getHeight() - this.getPaddingTop()) - this.getPaddingBottom());
        float v2_2 = Math.min(v0_6, v1_1);
        float v0_4 = ((((float) (v0_6 - v2_2)) / 1073741824) + ((float) this.getPaddingLeft()));
        float v1_6 = ((((float) (v1_1 - v2_2)) / 1073741824) + ((float) this.getPaddingTop()));
        android.graphics.RectF v5_3 = new android.graphics.RectF;
        float v2_3 = ((float) v2_2);
        v5_3(v0_4, v1_6, (v0_4 + v2_3), (v2_3 + v1_6));
        return v5_3;
    }

    private android.graphics.Bitmap getBitmapFromDrawable(android.graphics.drawable.Drawable p6)
    {
        if (p6 != null) {
            if (!(p6 instanceof android.graphics.drawable.BitmapDrawable)) {
                android.graphics.Bitmap v0_0;
                if (!(p6 instanceof android.graphics.drawable.ColorDrawable)) {
                    v0_0 = android.graphics.Bitmap.createBitmap(p6.getIntrinsicWidth(), p6.getIntrinsicHeight(), com.yunke.lib_common.view.CircleImageView.BITMAP_CONFIG);
                } else {
                    v0_0 = android.graphics.Bitmap.createBitmap(2, 2, com.yunke.lib_common.view.CircleImageView.BITMAP_CONFIG);
                }
                android.graphics.Canvas v1_2 = new android.graphics.Canvas(v0_0);
                p6.setBounds(0, 0, v1_2.getWidth(), v1_2.getHeight());
                p6.draw(v1_2);
                return v0_0;
            } else {
                return ((android.graphics.drawable.BitmapDrawable) p6).getBitmap();
            }
        } else {
            return 0;
        }
    }

    private boolean inTouchableArea(float p7, float p8)
    {
        if (!this.mBorderRect.isEmpty()) {
            if ((Math.pow(((double) (p8 - this.mBorderRect.centerY())), 4611686018427387904) + Math.pow(((double) (p7 - this.mBorderRect.centerX())), 4611686018427387904)) > Math.pow(((double) this.mBorderRadius), 4611686018427387904)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private void init()
    {
        super.setScaleType(com.yunke.lib_common.view.CircleImageView.SCALE_TYPE);
        this.mReady = 1;
        this.setOutlineProvider(new com.yunke.lib_common.view.CircleImageView$OutlineProvider(this, 0));
        if (this.mSetupPending) {
            this.setup();
            this.mSetupPending = 0;
        }
        return;
    }

    private void initializeBitmap()
    {
        if (!this.mDisableCircularTransformation) {
            this.mBitmap = this.getBitmapFromDrawable(this.getDrawable());
        } else {
            this.mBitmap = 0;
        }
        this.setup();
        return;
    }

    private void setup()
    {
        if (this.mReady) {
            if ((this.getWidth() != 0) || (this.getHeight() != 0)) {
                if (this.mBitmap != null) {
                    this.mBitmapShader = new android.graphics.BitmapShader(this.mBitmap, android.graphics.Shader$TileMode.CLAMP, android.graphics.Shader$TileMode.CLAMP);
                    this.mBitmapPaint.setAntiAlias(1);
                    this.mBitmapPaint.setShader(this.mBitmapShader);
                    this.mBorderPaint.setStyle(android.graphics.Paint$Style.STROKE);
                    this.mBorderPaint.setAntiAlias(1);
                    this.mBorderPaint.setColor(this.mBorderColor);
                    this.mBorderPaint.setStrokeWidth(((float) this.mBorderWidth));
                    this.mCircleBackgroundPaint.setStyle(android.graphics.Paint$Style.FILL);
                    this.mCircleBackgroundPaint.setAntiAlias(1);
                    this.mCircleBackgroundPaint.setColor(this.mCircleBackgroundColor);
                    this.mBitmapHeight = this.mBitmap.getHeight();
                    this.mBitmapWidth = this.mBitmap.getWidth();
                    this.mBorderRect.set(this.calculateBounds());
                    this.mBorderRadius = Math.min(((this.mBorderRect.height() - ((float) this.mBorderWidth)) / 1073741824), ((this.mBorderRect.width() - ((float) this.mBorderWidth)) / 1073741824));
                    this.mDrawableRect.set(this.mBorderRect);
                    if (!this.mBorderOverlay) {
                        float v0_26 = this.mBorderWidth;
                        if (v0_26 > 0) {
                            this.mDrawableRect.inset((((float) v0_26) - 1065353216), (((float) v0_26) - 1065353216));
                        }
                    }
                    this.mDrawableRadius = Math.min((this.mDrawableRect.height() / 1073741824), (this.mDrawableRect.width() / 1073741824));
                    this.applyColorFilter();
                    this.updateShaderMatrix();
                    this.invalidate();
                    return;
                } else {
                    this.invalidate();
                    return;
                }
            } else {
                return;
            }
        } else {
            this.mSetupPending = 1;
            return;
        }
    }

    private void updateShaderMatrix()
    {
        float v1_7;
        android.graphics.BitmapShader v0_5;
        this.mShaderMatrix.set(0);
        float v1_1 = this.mDrawableRect;
        float v3_0 = 0;
        if ((this.mDrawableRect.height() * ((float) this.mBitmapWidth)) <= (this.mDrawableRect.width() * ((float) this.mBitmapHeight))) {
            v0_5 = (v1_1.width() / ((float) this.mBitmapWidth));
            v1_7 = ((this.mDrawableRect.height() - (((float) this.mBitmapHeight) * v0_5)) * 1056964608);
        } else {
            v0_5 = (v1_1.height() / ((float) this.mBitmapHeight));
            v3_0 = ((this.mDrawableRect.width() - (((float) this.mBitmapWidth) * v0_5)) * 1056964608);
            v1_7 = 0;
        }
        this.mShaderMatrix.setScale(v0_5, v0_5);
        android.graphics.RectF v4_7 = this.mDrawableRect;
        this.mShaderMatrix.postTranslate((((float) ((int) (v3_0 + 1056964608))) + v4_7.left), (((float) ((int) (v1_7 + 1056964608))) + v4_7.top));
        this.mBitmapShader.setLocalMatrix(this.mShaderMatrix);
        return;
    }

    public int getBorderColor()
    {
        return this.mBorderColor;
    }

    public int getBorderWidth()
    {
        return this.mBorderWidth;
    }

    public int getCircleBackgroundColor()
    {
        return this.mCircleBackgroundColor;
    }

    public android.graphics.ColorFilter getColorFilter()
    {
        return this.mColorFilter;
    }

    public android.widget.ImageView$ScaleType getScaleType()
    {
        return com.yunke.lib_common.view.CircleImageView.SCALE_TYPE;
    }

    public boolean isBorderOverlay()
    {
        return this.mBorderOverlay;
    }

    public boolean isDisableCircularTransformation()
    {
        return this.mDisableCircularTransformation;
    }

    public void onDraw(android.graphics.Canvas p5)
    {
        if (!this.mDisableCircularTransformation) {
            if (this.mBitmap != null) {
                if (this.mCircleBackgroundColor != 0) {
                    p5.drawCircle(this.mDrawableRect.centerX(), this.mDrawableRect.centerY(), this.mDrawableRadius, this.mCircleBackgroundPaint);
                }
                p5.drawCircle(this.mDrawableRect.centerX(), this.mDrawableRect.centerY(), this.mDrawableRadius, this.mBitmapPaint);
                if (this.mBorderWidth > 0) {
                    p5.drawCircle(this.mBorderRect.centerX(), this.mBorderRect.centerY(), this.mBorderRadius, this.mBorderPaint);
                }
            }
            return;
        } else {
            super.onDraw(p5);
            return;
        }
    }

    public void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.setup();
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p3)
    {
        if (!this.mDisableCircularTransformation) {
            if ((!this.inTouchableArea(p3.getX(), p3.getY())) || (!super.onTouchEvent(p3))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return super.onTouchEvent(p3);
        }
    }

    public void setAdjustViewBounds(boolean p1)
    {
        if (p1) {
            dw2.g("adjustViewBounds not supported.");
            return;
        } else {
            return;
        }
    }

    public void setBorderColor(int p2)
    {
        if (p2 != this.mBorderColor) {
            this.mBorderColor = p2;
            this.mBorderPaint.setColor(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setBorderOverlay(boolean p2)
    {
        if (p2 != this.mBorderOverlay) {
            this.mBorderOverlay = p2;
            this.setup();
            return;
        } else {
            return;
        }
    }

    public void setBorderWidth(int p2)
    {
        if (p2 != this.mBorderWidth) {
            this.mBorderWidth = p2;
            this.setup();
            return;
        } else {
            return;
        }
    }

    public void setCircleBackgroundColor(int p2)
    {
        if (p2 != this.mCircleBackgroundColor) {
            this.mCircleBackgroundColor = p2;
            this.mCircleBackgroundPaint.setColor(p2);
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setCircleBackgroundColorResource(int p2)
    {
        this.setCircleBackgroundColor(this.getContext().getResources().getColor(p2));
        return;
    }

    public void setColorFilter(android.graphics.ColorFilter p2)
    {
        if (p2 != this.mColorFilter) {
            this.mColorFilter = p2;
            this.applyColorFilter();
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public void setDisableCircularTransformation(boolean p2)
    {
        if (this.mDisableCircularTransformation != p2) {
            this.mDisableCircularTransformation = p2;
            this.initializeBitmap();
            return;
        } else {
            return;
        }
    }

    public void setImageBitmap(android.graphics.Bitmap p1)
    {
        super.setImageBitmap(p1);
        this.initializeBitmap();
        return;
    }

    public void setImageDrawable(android.graphics.drawable.Drawable p1)
    {
        super.setImageDrawable(p1);
        this.initializeBitmap();
        return;
    }

    public void setImageResource(int p1)
    {
        super.setImageResource(p1);
        this.initializeBitmap();
        return;
    }

    public void setImageURI(android.net.Uri p1)
    {
        super.setImageURI(p1);
        this.initializeBitmap();
        return;
    }

    public void setPadding(int p1, int p2, int p3, int p4)
    {
        super.setPadding(p1, p2, p3, p4);
        this.setup();
        return;
    }

    public void setPaddingRelative(int p1, int p2, int p3, int p4)
    {
        super.setPaddingRelative(p1, p2, p3, p4);
        this.setup();
        return;
    }

    public void setScaleType(android.widget.ImageView$ScaleType p2)
    {
        if (p2 != com.yunke.lib_common.view.CircleImageView.SCALE_TYPE) {
            dw2.f(p2, "ScaleType ", " not supported.");
            return;
        } else {
            return;
        }
    }
}
