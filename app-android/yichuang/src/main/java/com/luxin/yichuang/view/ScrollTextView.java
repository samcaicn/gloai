package com.luxin.yichuang.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScrollTextView extends LinearLayout {
    public TextView a;
    public TextView b;
    public Handler c;
    public boolean d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f194f;
    public int g;
    public int h;
    public Runnable i;
    public List<String> j;
    public int k;
    public int l;
    public long m;
    public c n;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollTextView.this.d = !r0.d;
            if (ScrollTextView.this.k == ScrollTextView.this.j.size() - 1) {
                ScrollTextView.this.k = 0;
            }
            if (ScrollTextView.this.d) {
                ScrollTextView.this.a.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.f(ScrollTextView.this)));
                ScrollTextView.this.b.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.this.k));
            } else {
                ScrollTextView.this.b.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.f(ScrollTextView.this)));
                ScrollTextView.this.a.setText((CharSequence) ScrollTextView.this.j.get(ScrollTextView.this.k));
            }
            ScrollTextView scrollTextView = ScrollTextView.this;
            scrollTextView.e = scrollTextView.d ? 0 : ScrollTextView.this.l;
            ScrollTextView scrollTextView2 = ScrollTextView.this;
            scrollTextView2.f194f = scrollTextView2.d ? -ScrollTextView.this.l : 0;
            ObjectAnimator.ofFloat(ScrollTextView.this.a, "translationY", ScrollTextView.this.e, ScrollTextView.this.f194f).setDuration(300L).start();
            ScrollTextView scrollTextView3 = ScrollTextView.this;
            scrollTextView3.g = scrollTextView3.d ? ScrollTextView.this.l : 0;
            ScrollTextView scrollTextView4 = ScrollTextView.this;
            scrollTextView4.h = scrollTextView4.d ? 0 : -ScrollTextView.this.l;
            ObjectAnimator.ofFloat(ScrollTextView.this.b, "translationY", ScrollTextView.this.g, ScrollTextView.this.h).setDuration(300L).start();
            ScrollTextView.this.c.postDelayed(ScrollTextView.this.i, ScrollTextView.this.m);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScrollTextView scrollTextView = ScrollTextView.this;
            c cVar = scrollTextView.n;
            if (cVar != null) {
                cVar.onItemClick(scrollTextView.k);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void onItemClick(int i);
    }

    public ScrollTextView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ int f(ScrollTextView scrollTextView) {
        int i = scrollTextView.k;
        scrollTextView.k = i + 1;
        return i;
    }

    public List<String> getList() {
        return this.j;
    }

    public void setList(List<String> list) {
        this.j = list;
        if (list.size() > 1) {
            list.add(list.get(0));
        }
    }

    public void setMillon(long j) {
        this.m = j;
    }

    public void setOnItemClickListener(c cVar) {
        this.n = cVar;
    }

    public ScrollTextView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = false;
        this.k = 0;
        this.l = 100;
        this.m = 1000L;
        View inflate = LayoutInflater.from(context).inflate(R.layout.widget_scroll_text_layout, this);
        this.a = (TextView) inflate.findViewById(R.id.tv_banner1);
        this.b = (TextView) inflate.findViewById(R.id.tv_banner2);
        this.c = new Handler();
        this.i = new a();
        setOnClickListener(new b());
    }
}
