package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.bean.GcSetBean;
import glide.w_.a.m.c;
import glide.w_.a.m.e;
import glide.w_.a.m.f;
import java.io.File;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LrcView extends View {
    public Paint a;
    public String b;
    public String c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f184f;
    public float g;
    public float h;
    public int i;
    public String j;
    public int k;
    public int l;
    public GcSetBean m;
    public String n;
    public int o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                LrcView.this.e = motionEvent.getRawX();
                LrcView.this.f184f = motionEvent.getRawY();
            } else if (action == 1) {
                LrcView lrcView = LrcView.this;
                lrcView.g = lrcView.getTranslationX();
                LrcView lrcView2 = LrcView.this;
                lrcView2.h = lrcView2.getTranslationY();
            } else if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                LrcView lrcView3 = LrcView.this;
                float f2 = (rawX - lrcView3.e) + lrcView3.g;
                LrcView lrcView4 = LrcView.this;
                float f3 = (rawY - lrcView4.f184f) + lrcView4.h;
                if (f2 != 0.0f) {
                    LrcView.this.setTranslationX(f2);
                }
                if (f3 != 0.0f) {
                    LrcView.this.setTranslationY(f3);
                }
            }
            return true;
        }
    }

    public LrcView(@NonNull Context context) {
        this(context, null);
    }

    public LrcView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LrcView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = "";
        this.c = "";
        this.d = 0.0f;
        this.k = 60;
        String z = e.z(getContext().getExternalFilesDir("data_info") + File.separator + "gc_config.txt");
        if (TextUtils.isEmpty(z)) {
            this.m = new GcSetBean();
        } else {
            this.m = (GcSetBean) glide.c().fromJson(z, GcSetBean.class);
        }
        this.i = this.m.getGcLineType();
        this.k = this.m.getGcTextSize();
        this.l = this.m.getGcColor();
        this.j = this.m.getGcTextType();
        this.n = this.m.getTTFPath(getContext(), this.j);
        setGcShowType(this.m.getGcShowType());
        g();
    }

    public final void e(Canvas canvas) {
        canvas.save();
        this.a.setColor(Color.parseColor("#FFFFFF"));
        if (e.r(this.n)) {
            this.a.setTypeface(Typeface.createFromFile(this.n));
        } else {
            this.a.setTypeface(null);
        }
        ArrayList<String> arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.b)) {
            arrayList.add(this.b);
        }
        if (this.i == 1 && !TextUtils.isEmpty(this.c)) {
            arrayList.add(this.c);
        }
        if (this.o == 0) {
            int i = 1;
            for (String str : arrayList) {
                int measuredWidth = getMeasuredWidth();
                int measureText = (int) this.a.measureText(str);
                Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
                float f2 = fontMetrics.bottom;
                float f3 = fontMetrics.top;
                float f4 = f2 - f3;
                float f5 = (measuredWidth / 2.0f) - (measureText / 2.0f);
                float abs = Math.abs(f3);
                if (i > 1) {
                    abs = Math.abs(fontMetrics.top) + (f4 * (i - 1)) + c.i(8.0f);
                }
                canvas.drawText(str, f5, abs, this.a);
                i++;
            }
        } else {
            int measureText2 = (int) this.a.measureText("测");
            Paint.FontMetrics fontMetrics2 = this.a.getFontMetrics();
            float f6 = fontMetrics2.bottom - fontMetrics2.top;
            int i2 = 0;
            for (String str2 : arrayList) {
                for (int i3 = 0; i3 < str2.length(); i3++) {
                    String valueOf = String.valueOf(str2.charAt(i3));
                    if (i2 == 0) {
                        canvas.drawText(valueOf, 0.0f, (i3 + 1) * f6, this.a);
                    } else {
                        canvas.drawText(valueOf, (measureText2 * i2) + c.i(15.0f), (i3 + 1) * f6, this.a);
                    }
                }
                i2++;
            }
        }
        canvas.restore();
    }

    public final void f(Canvas canvas) {
        this.a.setColor(this.l);
        if (e.r(this.n)) {
            this.a.setTypeface(Typeface.createFromFile(this.n));
        } else {
            this.a.setTypeface(null);
        }
        canvas.save();
        if (this.o == 0) {
            int measureText = (int) this.a.measureText(this.b);
            int measuredWidth = getMeasuredWidth();
            Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
            float f2 = fontMetrics.bottom;
            float f3 = fontMetrics.top;
            float f4 = f2 - f3;
            float f5 = measureText;
            float f6 = (measuredWidth / 2.0f) - (f5 / 2.0f);
            float abs = Math.abs(f3);
            canvas.clipRect(new RectF(f6, 0.0f, (f5 * this.d) + f6, f4));
            canvas.drawText(this.b, f6, abs, this.a);
        } else {
            Paint.FontMetrics fontMetrics2 = this.a.getFontMetrics();
            float f7 = fontMetrics2.bottom - fontMetrics2.top;
            canvas.clipRect(new RectF(0.0f, 0.0f, (int) this.a.measureText("测"), this.b.length() * f7 * this.d));
            int i = 0;
            while (i < this.b.length()) {
                String valueOf = String.valueOf(this.b.charAt(i));
                i++;
                canvas.drawText(valueOf, 0.0f, i * f7, this.a);
            }
        }
        canvas.restore();
    }

    public final void g() {
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setColor(Color.parseColor("#FFFFFF"));
        this.a.setTextSize((int) (((this.k / 100.0f) * 40.0f) + 30.0f));
        this.a.setStrokeWidth(2.0f);
        setOnTouchListener(new a());
    }

    public String getDefaultText() {
        return this.b;
    }

    public String getDefaultText2() {
        return this.c;
    }

    public float getPercent() {
        return this.d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        e(canvas);
        f(canvas);
    }

    public void setDefaultText(String str) {
        this.b = str;
    }

    public void setDefaultText2(String str) {
        this.c = str;
    }

    public void setGcLineType(int i) {
        this.i = i;
    }

    public void setGcShowType(int i) {
        this.o = i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (i == 0) {
                layoutParams.width = c.y();
                layoutParams.height = c.i(80.0f);
            } else {
                layoutParams.width = c.i(80.0f);
                layoutParams.height = c.y();
            }
        }
    }

    public void setGcTextColor(int i) {
        this.l = i;
        Paint paint = this.a;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    public void setGcTextSize(int i) {
        this.k = i;
        Paint paint = this.a;
        if (paint != null) {
            paint.setTextSize((int) (((i / 100.0f) * 40.0f) + 30.0f));
        }
    }

    public void setGcTextType(String str) {
        this.j = str;
        this.n = this.m.getTTFPath(getContext(), str);
    }

    public void setPercent(float f2) {
        this.d = f2;
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        ViewGroup.LayoutParams layoutParams;
        super.setVisibility(i);
        if (i != 0 || (layoutParams = getLayoutParams()) == null) {
            return;
        }
        if (this.o == 0) {
            layoutParams.width = c.y();
            layoutParams.height = c.i(80.0f);
        } else {
            layoutParams.width = c.i(80.0f);
            layoutParams.height = c.y();
        }
    }
}
