package com.luxin.yichuang.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import f.w.a.m.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VerticalScroll extends ScrollView {
    public TextView a;
    public View b;
    public boolean c;
    public boolean d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public float f197f;
    public float g;
    public boolean h;
    public boolean i;
    public b j;
    public c k;
    public Runnable l;
    public Handler m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            int parseInt = Integer.parseInt(i.i("taiben_scroll_speed", "150")) / 3;
            VerticalScroll.this.scrollBy(0, 1);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void onClick();
    }

    public VerticalScroll(Context context) {
        super(context);
        this.d = false;
        this.e = false;
        this.h = true;
        this.i = false;
        this.l = new a();
        this.m = new Handler();
        c();
    }

    public void c() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.float_taiben_vertical_content, (ViewGroup) null);
        this.a = (TextView) inflate.findViewById(R.id.tv_content);
        this.b = inflate.findViewById(R.id.view_placeholder);
        addView(inflate);
    }

    public void d() {
        this.c = true;
        if (this.i) {
            scrollTo(0, 0);
        }
        b bVar = this.j;
        if (bVar == null) {
            b bVar2 = new b(this, null);
            this.j = bVar2;
            bVar2.start();
            return;
        }
        bVar.b();
    }

    public void e() {
        this.c = false;
        b bVar = this.j;
        if (bVar != null) {
            bVar.a();
        }
    }

    public boolean getScroll() {
        return this.c;
    }

    public boolean getScrolledToTop() {
        return this.h;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (getScrollY() == 0) {
            this.h = true;
            this.i = false;
            return;
        }
        if (((getScrollY() + getHeight()) - getPaddingTop()) - getPaddingBottom() == getChildAt(0).getHeight()) {
            this.i = true;
            this.h = false;
            if (this.c) {
                scrollTo(0, 0);
                e();
                c cVar = this.k;
                if (cVar != null) {
                    cVar.onClick();
                    return;
                }
                return;
            }
            return;
        }
        this.h = false;
        this.i = false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams.height = i2 - 100;
        this.b.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "onTouchEvent"
            f.w.a.m.a.c(r0)
            int r0 = r4.getAction()
            r1 = 1
            if (r0 == 0) goto L48
            if (r0 == r1) goto L31
            r1 = 2
            if (r0 == r1) goto L15
            r1 = 3
            if (r0 == r1) goto L31
            goto L5f
        L15:
            float r0 = r4.getX()
            float r1 = r3.f197f
            float r0 = r0 - r1
            r1 = 1084227584(0x40a00000, float:5.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L2d
            float r0 = r4.getY()
            float r2 = r3.g
            float r0 = r0 - r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5f
        L2d:
            r0 = 0
            r3.d = r0
            goto L5f
        L31:
            boolean r0 = r3.d
            if (r0 == 0) goto L3c
            com.luxin.yichuang.view.VerticalScroll$c r0 = r3.k
            if (r0 == 0) goto L3c
            r0.onClick()
        L3c:
            boolean r0 = r3.e
            if (r0 == 0) goto L5f
            boolean r0 = r3.d
            if (r0 != 0) goto L5f
            r3.d()
            goto L5f
        L48:
            r3.d = r1
            boolean r0 = r3.c
            r3.e = r0
            if (r0 == 0) goto L53
            r3.e()
        L53:
            float r0 = r4.getX()
            r3.f197f = r0
            float r0 = r4.getY()
            r3.g = r0
        L5f:
            boolean r4 = super.onTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.VerticalScroll.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setOnClickListener(c cVar) {
        this.k = cVar;
    }

    public void setTaiben(LiveTaibenBean.WordsBean wordsBean) {
        this.a.setText(wordsBean.getContent());
    }

    public void setTextColor(String str) {
        this.a.setTextColor(Color.parseColor(str));
    }

    public void setTextSize() {
        this.a.setTextSize(Float.parseFloat(i.i("taiben_words_size", "15")));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {
        public boolean a;
        public boolean b;

        public b() {
            this.a = false;
            this.b = false;
        }

        public synchronized void a() {
            this.b = true;
        }

        public synchronized void b() {
            this.b = false;
            notify();
        }

        public final void c() {
            try {
                synchronized (this) {
                    wait();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.a && !isInterrupted()) {
                try {
                    if (!VerticalScroll.this.i && !this.b) {
                        VerticalScroll verticalScroll = VerticalScroll.this;
                        verticalScroll.m.post(verticalScroll.l);
                        Thread.sleep(Integer.parseInt(i.i("taiben_scroll_speed", "150")) / 3);
                    } else {
                        c();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                }
            }
        }

        public /* synthetic */ b(VerticalScroll verticalScroll, a aVar) {
            this();
        }
    }

    public VerticalScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = false;
        this.e = false;
        this.h = true;
        this.i = false;
        this.l = new a();
        this.m = new Handler();
        c();
    }

    public VerticalScroll(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = false;
        this.e = false;
        this.h = true;
        this.i = false;
        this.l = new a();
        this.m = new Handler();
        c();
    }
}
