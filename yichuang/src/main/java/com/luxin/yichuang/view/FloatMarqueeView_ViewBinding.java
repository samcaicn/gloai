package com.luxin.yichuang.view;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatMarqueeView_ViewBinding implements Unbinder {
    public FloatMarqueeView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f179f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public final /* synthetic */ FloatMarqueeView a;

        public a(FloatMarqueeView_ViewBinding floatMarqueeView_ViewBinding, FloatMarqueeView floatMarqueeView) {
            this.a = floatMarqueeView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouch(view, motionEvent);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnTouchListener {
        public final /* synthetic */ FloatMarqueeView a;

        public b(FloatMarqueeView_ViewBinding floatMarqueeView_ViewBinding, FloatMarqueeView floatMarqueeView) {
            this.a = floatMarqueeView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.a.onTouch(view, motionEvent);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ FloatMarqueeView a;

        public c(FloatMarqueeView_ViewBinding floatMarqueeView_ViewBinding, FloatMarqueeView floatMarqueeView) {
            this.a = floatMarqueeView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ FloatMarqueeView a;

        public d(FloatMarqueeView_ViewBinding floatMarqueeView_ViewBinding, FloatMarqueeView floatMarqueeView) {
            this.a = floatMarqueeView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ FloatMarqueeView a;

        public e(FloatMarqueeView_ViewBinding floatMarqueeView_ViewBinding, FloatMarqueeView floatMarqueeView) {
            this.a = floatMarqueeView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    @UiThread
    public FloatMarqueeView_ViewBinding(FloatMarqueeView floatMarqueeView, View view) {
        this.a = floatMarqueeView;
        floatMarqueeView.recyclerView = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.recycler_View, "field 'recyclerView'", RecyclerView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_btn_marquee_top, "field 'tvBtnMarqueeTop' and method 'onTouch'");
        floatMarqueeView.tvBtnMarqueeTop = (TextView) Utils.castView(findRequiredView, R.id.tv_btn_marquee_top, "field 'tvBtnMarqueeTop'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnTouchListener(new a(this, floatMarqueeView));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_marquee_down, "field 'tvBtnMarqueeDown' and method 'onTouch'");
        floatMarqueeView.tvBtnMarqueeDown = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_marquee_down, "field 'tvBtnMarqueeDown'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnTouchListener(new b(this, floatMarqueeView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_btn_marquee_switch, "field 'tvBtnMarqueeSwitch' and method 'onClick'");
        floatMarqueeView.tvBtnMarqueeSwitch = (TextView) Utils.castView(findRequiredView3, R.id.tv_btn_marquee_switch, "field 'tvBtnMarqueeSwitch'", TextView.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, floatMarqueeView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.tv_close_pmd, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, floatMarqueeView));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_pendant_adjust, "method 'onClick'");
        this.f179f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, floatMarqueeView));
    }

    @CallSuper
    public void unbind() {
        FloatMarqueeView floatMarqueeView = this.a;
        if (floatMarqueeView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        floatMarqueeView.recyclerView = null;
        floatMarqueeView.tvBtnMarqueeTop = null;
        floatMarqueeView.tvBtnMarqueeDown = null;
        floatMarqueeView.tvBtnMarqueeSwitch = null;
        this.b.setOnTouchListener(null);
        this.b = null;
        this.c.setOnTouchListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f179f.setOnClickListener(null);
        this.f179f = null;
    }
}
