package de.hdodenhof.circleimageview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class CircleImageView extends ImageView {
    public static final ImageView.ScaleType u = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config v = Bitmap.Config.ARGB_8888;
    public final RectF a;
    public final RectF b;
    public final Matrix c;
    public final Paint d;
    public final Paint e;

    /* renamed from: f, reason: collision with root package name */
    public final Paint f4f;

    /* renamed from: g, reason: collision with root package name */
    public int f5g;

    /* renamed from: h, reason: collision with root package name */
    public int f6h;

    /* renamed from: i, reason: collision with root package name */
    public int f7i;

    /* renamed from: j, reason: collision with root package name */
    public Bitmap f8j;

    /* renamed from: k, reason: collision with root package name */
    public BitmapShader f9k;

    /* renamed from: l, reason: collision with root package name */
    public int f10l;

    /* renamed from: m, reason: collision with root package name */
    public int f11m;

    /* renamed from: n, reason: collision with root package name */
    public float f12n;

    /* renamed from: o, reason: collision with root package name */
    public float f13o;

    /* renamed from: p, reason: collision with root package name */
    public ColorFilter f14p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f15q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f18t;

    @RequiresApi(api = 21)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircleImageView.this.f18t) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircleImageView.this.b.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Paint();
        this.e = new Paint();
        this.f4f = new Paint();
        this.f5g = -16777216;
        this.f6h = 0;
        this.f7i = 0;
        g();
    }

    public final void c() {
        Paint paint = this.d;
        if (paint != null) {
            paint.setColorFilter(this.f14p);
        }
    }

    public final RectF d() {
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((r0 - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((r1 - min) / 2.0f);
        float f2 = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f2, f2 + paddingTop);
    }

    public final Bitmap e(Drawable drawable) {
        Bitmap createBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                createBitmap = Bitmap.createBitmap(2, 2, v);
            } else {
                createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), v);
            }
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean f(float f2, float f3) {
        return this.b.isEmpty() || Math.pow((double) (f2 - this.b.centerX()), 2.0d) + Math.pow((double) (f3 - this.b.centerY()), 2.0d) <= Math.pow((double) this.f13o, 2.0d);
    }

    public final void g() {
        super.setScaleType(u);
        this.f15q = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new b());
        }
        if (this.f16r) {
            i();
            this.f16r = false;
        }
    }

    public int getBorderColor() {
        return this.f5g;
    }

    public int getBorderWidth() {
        return this.f6h;
    }

    public int getCircleBackgroundColor() {
        return this.f7i;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f14p;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return u;
    }

    public final void h() {
        if (this.f18t) {
            this.f8j = null;
        } else {
            this.f8j = e(getDrawable());
        }
        i();
    }

    public final void i() {
        int i2;
        if (!this.f15q) {
            this.f16r = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.f8j == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.f8j;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f9k = new BitmapShader(bitmap, tileMode, tileMode);
        this.d.setAntiAlias(true);
        this.d.setDither(true);
        this.d.setFilterBitmap(true);
        this.d.setShader(this.f9k);
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setAntiAlias(true);
        this.e.setColor(this.f5g);
        this.e.setStrokeWidth(this.f6h);
        this.f4f.setStyle(Paint.Style.FILL);
        this.f4f.setAntiAlias(true);
        this.f4f.setColor(this.f7i);
        this.f11m = this.f8j.getHeight();
        this.f10l = this.f8j.getWidth();
        this.b.set(d());
        this.f13o = Math.min((this.b.height() - this.f6h) / 2.0f, (this.b.width() - this.f6h) / 2.0f);
        this.a.set(this.b);
        if (!this.f17s && (i2 = this.f6h) > 0) {
            this.a.inset(i2 - 1.0f, i2 - 1.0f);
        }
        this.f12n = Math.min(this.a.height() / 2.0f, this.a.width() / 2.0f);
        c();
        j();
        invalidate();
    }

    public final void j() {
        float width;
        float height;
        this.c.set(null);
        float f2 = 0.0f;
        if (this.f10l * this.a.height() > this.a.width() * this.f11m) {
            width = this.a.height() / this.f11m;
            f2 = (this.a.width() - (this.f10l * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = this.a.width() / this.f10l;
            height = (this.a.height() - (this.f11m * width)) * 0.5f;
        }
        this.c.setScale(width, width);
        Matrix matrix = this.c;
        RectF rectF = this.a;
        matrix.postTranslate(((int) (f2 + 0.5f)) + rectF.left, ((int) (height + 0.5f)) + rectF.top);
        this.f9k.setLocalMatrix(this.c);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f18t) {
            super.onDraw(canvas);
            return;
        }
        if (this.f8j == null) {
            return;
        }
        if (this.f7i != 0) {
            canvas.drawCircle(this.a.centerX(), this.a.centerY(), this.f12n, this.f4f);
        }
        canvas.drawCircle(this.a.centerX(), this.a.centerY(), this.f12n, this.d);
        if (this.f6h > 0) {
            canvas.drawCircle(this.b.centerX(), this.b.centerY(), this.f13o, this.e);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        i();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f18t) {
            return super.onTouchEvent(motionEvent);
        }
        return f(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i2) {
        if (i2 == this.f5g) {
            return;
        }
        this.f5g = i2;
        this.e.setColor(i2);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.f17s) {
            return;
        }
        this.f17s = z;
        i();
    }

    public void setBorderWidth(int i2) {
        if (i2 == this.f6h) {
            return;
        }
        this.f6h = i2;
        i();
    }

    public void setCircleBackgroundColor(@ColorInt int i2) {
        if (i2 == this.f7i) {
            return;
        }
        this.f7i = i2;
        this.f4f.setColor(i2);
        invalidate();
    }

    public void setCircleBackgroundColorResource(@ColorRes int i2) {
        setCircleBackgroundColor(getContext().getResources().getColor(i2));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f14p) {
            return;
        }
        this.f14p = colorFilter;
        c();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.f18t == z) {
            return;
        }
        this.f18t = z;
        h();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i2) {
        super.setImageResource(i2);
        h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        h();
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        i();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
        i();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != u) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Paint();
        this.e = new Paint();
        this.f4f = new Paint();
        this.f5g = -16777216;
        this.f6h = 0;
        this.f7i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleImageView, i2, 0);
        this.f6h = obtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleImageView_civ_border_width, 0);
        this.f5g = obtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_border_color, -16777216);
        this.f17s = obtainStyledAttributes.getBoolean(R.styleable.CircleImageView_civ_border_overlay, false);
        this.f7i = obtainStyledAttributes.getColor(R.styleable.CircleImageView_civ_circle_background_color, 0);
        obtainStyledAttributes.recycle();
        g();
    }
}
