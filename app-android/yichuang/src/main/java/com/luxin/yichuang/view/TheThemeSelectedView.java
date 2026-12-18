package com.luxin.yichuang.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TabFragmentAdapter;
import com.luxin.yichuang.pop.LocusAnimPop;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.ui.act.AddThemeBgActivity;
import com.luxin.yichuang.ui.act.MyFragmentActivity;
import com.luxin.yichuang.ui.act.TemplateManageActivity;
import com.luxin.yichuang.ui.fragment.TemplateSelFragment2;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import com.six.common.base.BaseActivity;
import glide.r_.a.d.i0;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import q.a.a.l;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TheThemeSelectedView extends RelativeLayout {
    public f a;
    public final List<Fragment> b;
    public int c;
    public TemplateSelFragment2 d;

    @BindView(R.id.tv_theme_name)
    public TextView tvThemeName;

    @BindView(R.id.view_pager)
    public ViewPager viewPager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ i0 a;

        public a(i0 i0Var) {
            this.a = i0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.d() != 1) {
                return;
            }
            TheThemeSelectedView.this.d.Z();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TheThemeSelectedView theThemeSelectedView = TheThemeSelectedView.this;
            theThemeSelectedView.c = theThemeSelectedView.getHeight();
            TheThemeSelectedView.this.n();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TheThemeSelectedView theThemeSelectedView = TheThemeSelectedView.this;
            theThemeSelectedView.c = theThemeSelectedView.getHeight();
            TheThemeSelectedView.this.g();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            TheThemeSelectedView.this.setVisibility(8);
            if (TheThemeSelectedView.this.a != null) {
                TheThemeSelectedView.this.a.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.r_.a.f.b {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // glide.r_.a.f.b
        public void a(boolean z) {
            if (!z && !glide.w_.a.b.b.o()) {
                glide.r_.a.g.e.m();
                return;
            }
            TemplateEntity templateEntity = new TemplateEntity();
            templateEntity.setIsYanBo(true);
            String f2 = TheThemeSelectedView.this.f(this.a);
            glide.w_.a.m.a.b("aaat", "name:" + f2);
            templateEntity.setTemplateName(f2);
            glide.w_.a.h.c.c(true, false, true);
            glide.w_.a.h.c.d = 100;
            glide.r_.a.n.c.n(1);
            AddThemeBgActivity.n0((Activity) TheThemeSelectedView.this.getContext(), templateEntity);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a();
    }

    public TheThemeSelectedView(Context context) {
        this(context, null);
    }

    public TheThemeSelectedView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TheThemeSelectedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new ArrayList();
        h(context);
    }

    public final String f(int i) {
        boolean z;
        int i2 = i + 1;
        String str = "新建场景组" + i2;
        Iterator<TemplateEntity> it = s.i().m().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (TextUtils.equals(str, it.next().getTemplateName())) {
                z = true;
                break;
            }
        }
        return z ? f(i2 + 1) : str;
    }

    public void g() {
        if (getVisibility() != 8) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", 0.0f, this.c);
            ofFloat.setDuration(200L);
            ofFloat.addListener(new d());
            ofFloat.start();
        }
    }

    public TemplateEntity getNextTemplate() {
        return this.d.Q();
    }

    public final void h(Context context) {
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_the_theme_selected_layout, (ViewGroup) this, true));
        TemplateSelFragment2 X = TemplateSelFragment2.X();
        this.d = X;
        this.b.add(X);
        this.viewPager.setAdapter(new TabFragmentAdapter(((BaseActivity) getContext()).getSupportFragmentManager(), this.b, new String[0]));
        this.viewPager.setOffscreenPageLimit(this.b.size());
    }

    public void i(boolean z, boolean z2) {
        this.d.W(z, z2);
    }

    public void j(boolean z) {
        this.d.Y(z);
    }

    public void k() {
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.Z();
        }
    }

    public void l() {
        if (getVisibility() != 0) {
            setVisibility(0);
            if (this.c > 0) {
                n();
            } else {
                post(new b());
            }
        }
    }

    public void m() {
        if (getVisibility() != 0) {
            setVisibility(4);
            if (this.c > 0) {
                g();
            } else {
                post(new c());
            }
        }
    }

    public final void n() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "translationY", this.c, 0.0f);
        ofFloat.setDuration(200L);
        ofFloat.start();
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.c0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (q.a.a.c.c().j(this)) {
            return;
        }
        q.a.a.c.c().p(this);
    }

    @OnClick({R.id.tv_close, R.id.fl_add_zt, R.id.fl_zt_xz, R.id.fl_zt_gl})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fl_add_zt /* 2131362140 */:
                int e2 = (int) s.i().e();
                if (e2 >= glide.w_.a.b.b.j) {
                    glide.r_.a.h.c.b(new e(e2));
                    return;
                }
                TemplateEntity templateEntity = new TemplateEntity();
                templateEntity.setIsYanBo(true);
                templateEntity.setTemplateName(f(e2));
                glide.w_.a.h.c.c(true, false, true);
                glide.w_.a.h.c.d = 100;
                glide.r_.a.n.c.n(1);
                AddThemeBgActivity.n0((Activity) getContext(), templateEntity);
                return;
            case R.id.fl_zt_gl /* 2131362309 */:
                TemplateManageActivity.O(getContext());
                return;
            case R.id.fl_zt_xz /* 2131362310 */:
                MyFragmentActivity.H(getContext(), 3);
                return;
            case R.id.tv_close /* 2131364615 */:
                g();
                return;
            default:
                return;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q.a.a.c.c().r(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void refreshSelThemeEvent(i0 i0Var) {
        if (this.tvThemeName == null) {
            return;
        }
        postDelayed(new a(i0Var), 200L);
    }

    public void setCurUse(String str, String str2) {
        TextView textView = this.tvThemeName;
        if (textView == null) {
            return;
        }
        textView.setText("当前使用:" + str + "(" + str2 + ")");
    }

    public void setIHideViewCallback(f fVar) {
        this.a = fVar;
    }

    public void setISelTemplateCallBack(glide.r_.a.f.e eVar) {
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.d0(eVar);
        }
    }

    public void setLmZbManager(glide.r_.a.g.d dVar, LocusAnimPop locusAnimPop) {
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.e0(dVar, locusAnimPop);
        }
    }

    public void setSelTemplateEntityOrBgIndex(TemplateEntity templateEntity, int i) {
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.f0(templateEntity, i);
        }
    }

    public void setShootVideoCamera(LSOSegmentLiveTest lSOSegmentLiveTest) {
        TemplateSelFragment2 templateSelFragment2 = this.d;
        if (templateSelFragment2 != null) {
            templateSelFragment2.g0(lSOSegmentLiveTest);
        }
    }
}
