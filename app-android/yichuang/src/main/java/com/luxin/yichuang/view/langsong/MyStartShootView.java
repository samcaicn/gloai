package com.luxin.yichuang.view.langsong;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyStartShootView extends View {
    public List<String> a;
    public final Paint b;
    public int c;
    public int d;
    public RectF e;

    /* renamed from: f, reason: collision with root package name */
    public int f242f;
    public int g;
    public int h;
    public int i;
    public int j;
    public String k;
    public boolean l;
    public ValueAnimator m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public f r;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            glide.t_.a.f.b("getWidth:" + MyStartShootView.this.getWidth());
            glide.t_.a.f.b("getHeight:" + MyStartShootView.this.getHeight());
            glide.t_.a.f.b("dip100:" + glide.w_.a.m.c.i(100.0f));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MyStartShootView.this.i = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            glide.t_.a.f.b("start_cirWidth:" + MyStartShootView.this.i);
            MyStartShootView.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (MyStartShootView.this.r != null) {
                MyStartShootView.this.r.onStart();
            }
            MyStartShootView.this.k();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MyStartShootView.this.i = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            glide.t_.a.f.b("stop_cirWidth:" + MyStartShootView.this.i);
            MyStartShootView.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (MyStartShootView.this.r != null) {
                MyStartShootView.this.r.onStop();
            }
            MyStartShootView.this.k();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void onStart();

        void onStop();
    }

    public MyStartShootView(Context context) {
        this(context, null);
    }

    public MyStartShootView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyStartShootView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        this.j = 8;
        this.k = "拍15秒";
        this.n = 50;
        this.o = 30;
        this.h = glide.w_.a.m.c.i(6.0f);
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.h);
        this.i = glide.w_.a.m.c.i(50.0f);
        post(new a());
    }

    public void d(int i) {
        this.j = i;
        if (i == 0) {
            this.k = "拍照";
            setStartRecord(false);
        }
        int i2 = this.j;
        if (i2 == 7) {
            this.k = "素材";
        }
        if (i2 == 6) {
            this.k = "自定义时长";
        }
        if (i2 == 1) {
            this.k = "拍15秒";
        }
        if (i2 == 8) {
            this.k = "拍30秒";
        }
        if (i2 == 2) {
            this.k = "拍60秒";
        }
        if (i2 == 3) {
            this.k = "拍3分钟";
        }
        if (i2 == 4) {
            this.k = "拍15分钟";
        }
        if (i2 == 5) {
            this.k = "拍60分钟";
        }
        invalidate();
    }

    public void e(String str) {
        this.k = str;
        if (str.contains("拍照")) {
            this.j = 0;
        }
        if (str.contains("素材")) {
            this.j = 7;
        }
        if (str.contains("自定义")) {
            this.j = 6;
        }
        if (str.contains("拍15秒")) {
            this.j = 1;
        }
        if (str.contains("拍30秒")) {
            this.j = 8;
        }
        if (str.contains("拍60秒")) {
            this.j = 2;
        }
        if (str.contains("拍3分钟")) {
            this.j = 3;
        }
        if (str.contains("拍15分钟")) {
            this.j = 4;
        }
        if (str.contains("拍60分钟")) {
            this.j = 5;
        }
        if (this.j == 0) {
            setStartRecord(false);
        }
        invalidate();
    }

    public void f() {
        this.i = glide.w_.a.m.c.i(this.n);
        invalidate();
    }

    public boolean g() {
        return this.j != 0;
    }

    public int getCmd() {
        switch (this.j) {
            case 1:
                return 801;
            case 2:
                return 802;
            case 3:
                return 803;
            case 4:
                return 804;
            case 5:
                return 805;
            case 6:
                return 813;
            case 7:
                return 810;
            case 8:
                return 811;
            default:
                return 800;
        }
    }

    public int getCurrentType() {
        return this.j;
    }

    public int getIndex() {
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).contains(this.k)) {
                return i;
            }
        }
        return 0;
    }

    public int getRecordTime() {
        switch (this.j) {
            case 1:
                return 15;
            case 2:
                return 60;
            case 3:
                return 180;
            case 4:
                return 900;
            case 5:
                return 3600;
            case 6:
                return 86400000;
            case 7:
                long j = this.q;
                int i = (int) (j / 1000);
                return j % 1000 != 0 ? i + 1 : i;
            case 8:
                return 30;
            default:
                return 0;
        }
    }

    public boolean h() {
        return this.p;
    }

    public boolean i() {
        return this.l;
    }

    public void j() {
        if (this.m == null) {
            this.m = ValueAnimator.ofInt(glide.w_.a.m.c.i(this.n), glide.w_.a.m.c.i(this.o));
        }
        this.m.setDuration(300L);
        this.m.setRepeatMode(2);
        this.m.addUpdateListener(new b());
        this.m.start();
        this.m.addListener(new c());
    }

    public void k() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.m.cancel();
            }
            this.m = null;
        }
    }

    public void l() {
        invalidate();
        if (this.m == null) {
            this.m = ValueAnimator.ofInt(glide.w_.a.m.c.i(this.o), glide.w_.a.m.c.i(this.n));
        }
        this.m.setDuration(300L);
        this.m.setRepeatMode(2);
        this.m.addUpdateListener(new d());
        this.m.start();
        this.m.addListener(new e());
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        glide.t_.a.f.b("onDraw");
        if (this.e == null) {
            int i = this.h;
            this.e = new RectF(i / 2.0f, i / 2.0f, this.f242f - (i / 2.0f), this.g - (i / 2.0f));
        }
        this.b.setStyle(Paint.Style.STROKE);
        if (g()) {
            this.b.setColor(getResources().getColor(R.color.bg_FF1D3D_30));
        } else {
            this.b.setColor(getResources().getColor(2131099973));
        }
        canvas.drawCircle(this.c, this.d, (this.f242f / 2.0f) - (this.h / 2.0f), this.b);
        if (!this.l) {
            this.b.setStyle(Paint.Style.FILL);
            if (g()) {
                this.b.setColor(getResources().getColor(R.color.bg_FF1D3D));
            } else {
                this.b.setColor(getResources().getColor(2131099969));
            }
            canvas.drawCircle(this.c, this.d, this.i / 2.0f, this.b);
            return;
        }
        this.b.setStyle(Paint.Style.FILL);
        float i2 = glide.w_.a.m.c.i(this.n / 1.7f) / 2.0f;
        float i3 = glide.w_.a.m.c.i(5.0f);
        this.b.setColor(getResources().getColor(R.color.bg_FF1D3D));
        int i4 = this.c;
        int i5 = this.d;
        canvas.drawRoundRect(i4 - i2, i5 - i2, i4 + i2, i5 + i2, i3, i3, this.b);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        glide.t_.a.f.b("onLayout");
        this.f242f = getMeasuredWidth();
        this.g = getMeasuredHeight();
        glide.t_.a.f.b("viewWidth:" + this.f242f);
        glide.t_.a.f.b("viewHeight:" + this.g);
        this.c = this.f242f / 2;
        this.d = this.g / 2;
        if (this.e == null) {
            int i5 = this.h;
            this.e = new RectF(i5 / 2.0f, i5 / 2.0f, this.f242f - (i5 / 2.0f), this.g - (i5 / 2.0f));
        }
    }

    public void setCirWidthMax(int i) {
        this.n = i;
    }

    public void setCirWidthMin(int i) {
        this.o = i;
    }

    public void setOnStartListener(f fVar) {
        this.r = fVar;
    }

    public void setRecordNoTip(boolean z) {
        this.p = z;
    }

    public void setShineeTime(long j) {
        this.q = j;
    }

    public void setStartRecord(boolean z) {
        this.l = z;
    }

    public void setTabText(List<String> list) {
        this.a.clear();
        this.a.addAll(list);
    }
}
