package com.six.common.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.six.common.R;
import glide.w_.a.f.h_.g;
import glide.w_.a.f.h_.j;
import java.io.File;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VersionUpdatePop extends BasePopupWindow {
    public TextView k;
    public TextView l;
    public TextView m;
    public ImageView n;
    public TextView o;
    public TextView p;
    public LinearLayout q;
    public TextView r;
    public ProgressBar s;
    public LinearLayout t;
    public String u;
    public f v;
    public int w;
    public glide.w_.a.e.a x;
    public boolean y;
    public k.a.q.b z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VersionUpdatePop.this.m.performClick();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.equals("温馨提示", VersionUpdatePop.this.k.getText())) {
                VersionUpdatePop.this.q.setVisibility(8);
            } else {
                VersionUpdatePop.this.m.setVisibility(8);
            }
            VersionUpdatePop.this.v0();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VersionUpdatePop.this.f();
            if (VersionUpdatePop.this.z != null && !VersionUpdatePop.this.z.isDisposed()) {
                VersionUpdatePop.this.z.dispose();
            }
            if (VersionUpdatePop.this.x != null) {
                VersionUpdatePop.this.x.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VersionUpdatePop.this.f();
            if (VersionUpdatePop.this.z != null && !VersionUpdatePop.this.z.isDisposed()) {
                VersionUpdatePop.this.z.dispose();
            }
            glide.w_.a.d.a aVar = new glide.w_.a.d.a(true);
            aVar.c(VersionUpdatePop.this.y);
            q.a.a.c.c().l(aVar);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements g {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                VersionUpdatePop.this.s.setProgress(this.a);
                VersionUpdatePop.this.r.setText(this.a + "%");
                if (VersionUpdatePop.this.w == 0) {
                    VersionUpdatePop versionUpdatePop = VersionUpdatePop.this;
                    versionUpdatePop.w = versionUpdatePop.t.getWidth();
                }
                int width = VersionUpdatePop.this.r.getWidth();
                if (this.a < 99) {
                    VersionUpdatePop.this.r.setTranslationX(((VersionUpdatePop.this.w - width) / 100.0f) * this.a);
                }
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.equals("温馨提示", VersionUpdatePop.this.k.getText())) {
                    VersionUpdatePop.this.q.setVisibility(0);
                } else {
                    VersionUpdatePop.this.m.setVisibility(0);
                }
                VersionUpdatePop.this.t.setVisibility(8);
                if (VersionUpdatePop.this.v != null) {
                    VersionUpdatePop.this.v.a();
                }
                VersionUpdatePop.this.f();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class c implements Runnable {
            public final /* synthetic */ String a;

            public c(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                glide.t_.a.f.b("errorInfo:" + this.a);
                glide.w_.a.m.b.f("下载失败，请重新下载");
                VersionUpdatePop.this.t.setVisibility(8);
                if (TextUtils.equals("温馨提示", VersionUpdatePop.this.k.getText())) {
                    VersionUpdatePop.this.q.setVisibility(0);
                } else {
                    VersionUpdatePop.this.m.setVisibility(0);
                }
                VersionUpdatePop.this.m.setText("点击重试");
            }
        }

        public e() {
        }

        @Override // glide.w_.a.f.h_.g
        public void a() {
        }

        @Override // glide.w_.a.f.h_.g
        public void b() {
            VersionUpdatePop.this.t.post(new b());
        }

        @Override // glide.w_.a.f.h_.g
        public void onFail(String str) {
            VersionUpdatePop.this.t.post(new c(str));
        }

        @Override // glide.w_.a.f.h_.g
        public void onProgress(int i) {
            VersionUpdatePop.this.s.post(new a(i));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a();
    }

    public VersionUpdatePop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(R.color.pop_bg_color));
    }

    public View b() {
        View e2 = e(R.layout.pop_version_update);
        this.k = (TextView) e2.findViewById(R.id.tv_title);
        this.l = (TextView) e2.findViewById(R.id.tv_update_explain);
        this.m = (TextView) e2.findViewById(R.id.tv_update);
        this.n = (ImageView) e2.findViewById(R.id.iv_close);
        this.p = (TextView) e2.findViewById(R.id.tv_cancel);
        this.o = (TextView) e2.findViewById(R.id.tv_update1);
        this.q = (LinearLayout) e2.findViewById(R.id.ll_cancel_affirm);
        this.r = (TextView) e2.findViewById(R.id.tv_progress);
        this.s = (ProgressBar) e2.findViewById(R.id.progress_bar);
        this.t = (LinearLayout) e2.findViewById(R.id.ll_progress);
        this.o.setOnClickListener(new a());
        this.m.setOnClickListener(new b());
        this.p.setOnClickListener(new c());
        this.n.setOnClickListener(new d());
        return e2;
    }

    public void l0() {
        this.q.setVisibility(0);
        this.m.setVisibility(8);
    }

    public void m0(glide.w_.a.e.a aVar) {
        this.x = aVar;
    }

    public void n0(f fVar) {
        this.v = fVar;
    }

    public void o0(int i) {
    }

    public void p0(boolean z) {
        this.y = z;
    }

    public void q0(String str) {
        this.k.setText(str);
    }

    public void r0(String str) {
        this.u = str;
    }

    public void s0(int i) {
        if (i == 1) {
            this.n.setVisibility(8);
        }
    }

    public void t0(String str) {
        this.l.setText(str);
    }

    public void u0(String str) {
    }

    public final void v0() {
        e eVar = new e();
        j.e().f(new File(glide.w_.a.b.a.e));
        j.e().g(eVar);
        glide.w_.a.f.h_.d dVar = new glide.w_.a.f.h_.d(eVar);
        if (TextUtils.isEmpty(this.u)) {
            glide.w_.a.m.b.f("未发现APK下载链接");
            return;
        }
        j.e().d(this.u, dVar);
        this.z = dVar.a();
        this.t.setVisibility(0);
        if (TextUtils.equals("温馨提示", this.k.getText())) {
            this.q.setVisibility(8);
        } else {
            this.m.setVisibility(8);
        }
    }
}
