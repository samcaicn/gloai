package glide.r_.a.p;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: LongClickThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class t extends Thread {
    public int a;
    public int b;
    public boolean c;
    public boolean d;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public View f383f = null;
    public View.OnClickListener g = null;
    public View.OnLongClickListener h = null;
    public Runnable i = new a();

    /* compiled from: LongClickThread.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (t.this.h != null) {
                t.this.h.onLongClick(t.this.f383f);
            }
        }
    }

    public boolean c(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        View view;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = x;
            this.b = y;
            this.d = false;
            this.c = false;
        } else if (action != 1) {
            if (action == 2 && !this.c && (Math.abs(this.a - x) > 20 || Math.abs(this.b - y) > 20)) {
                this.c = true;
            }
        } else {
            this.d = true;
            if (this.e == 0 && !this.c && (onClickListener = this.g) != null && (view = this.f383f) != null) {
                onClickListener.onClick(view);
            }
        }
        return false;
    }

    public void d() {
        this.d = true;
        this.c = true;
    }

    public void e(View view, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        this.f383f = view;
        this.g = onClickListener;
        this.h = onLongClickListener;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        View view;
        View view2;
        if (this.c || this.d) {
            return;
        }
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (this.c || this.d) {
            return;
        }
        this.e++;
        if (this.h != null && (view2 = this.f383f) != null) {
            view2.post(this.i);
        }
        while (!this.c && !this.d) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            if (this.c || this.d) {
                return;
            }
            this.e++;
            if (this.h != null && (view = this.f383f) != null) {
                view.post(this.i);
            }
        }
    }
}
