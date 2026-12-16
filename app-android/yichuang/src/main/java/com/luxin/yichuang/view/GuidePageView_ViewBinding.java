package com.luxin.yichuang.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.six.common.view.TitleBar;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuidePageView_ViewBinding implements Unbinder {
    public GuidePageView a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f182f;
    public View g;
    public View h;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public a(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public b(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public c(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public d(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public e(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public f(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g extends DebouncingOnClickListener {
        public final /* synthetic */ GuidePageView a;

        public g(GuidePageView_ViewBinding guidePageView_ViewBinding, GuidePageView guidePageView) {
            this.a = guidePageView;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GuidePageView_ViewBinding(GuidePageView guidePageView, View view) {
        this.a = guidePageView;
        guidePageView.titleBar = (TitleBar) Utils.findRequiredViewAsType(view, R.id.title_bar_view, "field 'titleBar'", TitleBar.class);
        guidePageView.rlGuide1 = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_guide1, "field 'rlGuide1'", RelativeLayout.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_enter, "field 'tvEnter' and method 'onClick'");
        guidePageView.tvEnter = (TextView) Utils.castView(findRequiredView, R.id.tv_enter, "field 'tvEnter'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, guidePageView));
        guidePageView.ivImg = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_img, "field 'ivImg'", ImageView.class);
        guidePageView.rlGuide3 = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_guide3, "field 'rlGuide3'", RelativeLayout.class);
        guidePageView.rlGuide4 = (GuideGestureHelpView) Utils.findRequiredViewAsType(view, R.id.rl_guide4, "field 'rlGuide4'", GuideGestureHelpView.class);
        guidePageView.rlGuide5 = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.rl_guide5, "field 'rlGuide5'", RelativeLayout.class);
        guidePageView.tvSetDefaultShow1 = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_set_default_show_1, "field 'tvSetDefaultShow1'", TextView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.rl_guide_root, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, guidePageView));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_me_know1, "method 'onClick'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, guidePageView));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.ll_add_new_cjz, "method 'onClick'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, guidePageView));
        View findRequiredView5 = Utils.findRequiredView(view, R.id.tv_me_know3, "method 'onClick'");
        this.f182f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, guidePageView));
        View findRequiredView6 = Utils.findRequiredView(view, R.id.card_view, "method 'onClick'");
        this.g = findRequiredView6;
        findRequiredView6.setOnClickListener(new f(this, guidePageView));
        View findRequiredView7 = Utils.findRequiredView(view, R.id.tv_me_know5, "method 'onClick'");
        this.h = findRequiredView7;
        findRequiredView7.setOnClickListener(new g(this, guidePageView));
    }

    @CallSuper
    public void unbind() {
        GuidePageView guidePageView = this.a;
        if (guidePageView == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        guidePageView.titleBar = null;
        guidePageView.rlGuide1 = null;
        guidePageView.tvEnter = null;
        guidePageView.ivImg = null;
        guidePageView.rlGuide3 = null;
        guidePageView.rlGuide4 = null;
        guidePageView.rlGuide5 = null;
        guidePageView.tvSetDefaultShow1 = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f182f.setOnClickListener(null);
        this.f182f = null;
        this.g.setOnClickListener(null);
        this.g = null;
        this.h.setOnClickListener(null);
        this.h = null;
    }
}
