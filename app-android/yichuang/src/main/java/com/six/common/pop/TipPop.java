package com.six.common.pop;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.six.common.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TipPop extends BasePopupWindow {
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public ImageView p;
    public ImageView q;
    public LinearLayout r;
    public boolean s;
    public glide.w_.a.i.b.a t;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TipPop.this.t != null) {
                TipPop.this.t.cancel();
            }
            TipPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TipPop.this.s) {
                TipPop.this.f();
            }
            if (TipPop.this.t != null) {
                TipPop.this.t.affirm();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TipPop.this.s) {
                TipPop.this.f();
            }
            if (TipPop.this.t != null) {
                TipPop.this.t.affirm();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TipPop.this.f();
        }
    }

    public TipPop(Context context) {
        super(context);
        this.s = true;
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(R.color.black_40));
    }

    public View b() {
        View e = e(R.layout.pop_tip_layout);
        this.k = (TextView) e.findViewById(R.id.tv_tip_title);
        this.l = (TextView) e.findViewById(R.id.tv_tip_content);
        this.r = (LinearLayout) e.findViewById(R.id.ll_cancel_affirm);
        this.m = (TextView) e.findViewById(R.id.tv_cancel);
        this.n = (TextView) e.findViewById(R.id.tv_affirm);
        this.o = (TextView) e.findViewById(R.id.tv_affirm1);
        this.p = (ImageView) e.findViewById(R.id.iv_tip);
        this.q = (ImageView) e.findViewById(R.id.iv_pop_close);
        this.m.setOnClickListener(new a());
        this.n.setOnClickListener(new b());
        this.o.setOnClickListener(new c());
        this.q.setOnClickListener(new d());
        return e;
    }

    public TipPop g0() {
        this.r.setVisibility(8);
        return this;
    }

    public TipPop h0(String str) {
        this.o.setText(str);
        return this;
    }

    public TipPop i0(String str) {
        this.n.setText(str);
        return this;
    }

    public TipPop j0(String str) {
        this.m.setText(str);
        return this;
    }

    public void k0(String str) {
        this.p.setVisibility(0);
        if (str.equals(glide.w_.a.b.a.a)) {
            this.p.setImageResource(R.drawable.icon_floating_window_xm_tip);
        } else if (str.equals(glide.w_.a.b.a.b)) {
            this.p.setImageResource(R.drawable.icon_floating_window_hw_tip);
        } else {
            this.p.setImageResource(R.drawable.icon_floating_window_ov_tip);
        }
    }

    public TipPop l0(CharSequence charSequence) {
        this.l.setText(charSequence);
        return this;
    }

    public TipPop m0(int i) {
        this.l.setTextColor(i().getResources().getColor(i));
        return this;
    }

    public TipPop n0(int i) {
        this.l.setGravity(i);
        return this;
    }

    public void o0(int i) {
        this.p.setVisibility(0);
        ((LinearLayout.LayoutParams) this.p.getLayoutParams()).setMargins(glide.w_.a.m.c.i(14.0f), glide.w_.a.m.c.i(19.0f), glide.w_.a.m.c.i(14.0f), 26);
        this.p.setImageResource(i);
        this.l.setVisibility(8);
    }

    public void p0(glide.w_.a.i.b.a aVar) {
        this.t = aVar;
    }

    public TipPop q0(String str) {
        this.k.setText(str);
        return this;
    }

    public TipPop r0() {
        this.o.setVisibility(0);
        return this;
    }

    public void s0() {
        this.q.setVisibility(0);
    }

    public TipPop t0(float f2) {
        ((LinearLayout.LayoutParams) this.n.getLayoutParams()).weight = f2;
        return this;
    }
}
