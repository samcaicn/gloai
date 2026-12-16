package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.RelativeLayout;
import f.r.a.m.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MyRe extends RelativeLayout {
    public boolean a;
    public int b;
    public int c;
    public final Runnable d;
    public long e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MyRe.this.b > 2) {
                int unused = MyRe.this.c;
                int unused2 = MyRe.this.c;
            } else {
                if (MyRe.this.c == 24) {
                    MyRe.this.g(108);
                }
                if (MyRe.this.c == 25) {
                    MyRe.this.g(109);
                }
            }
            MyRe.this.b = 0;
            MyRe.this.a = false;
        }
    }

    public MyRe(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 24 || keyCode == 25) {
            this.c = keyCode;
            this.b++;
            if (!this.a) {
                this.a = true;
                removeCallbacks(this.d);
                postDelayed(this.d, 400L);
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean f() {
        if (System.currentTimeMillis() - this.e < 600) {
            return true;
        }
        this.e = System.currentTimeMillis();
        return false;
    }

    public final void g(int i) {
        if (f()) {
            return;
        }
        d.e().l(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.d);
    }

    public MyRe(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyRe(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new a();
    }
}
