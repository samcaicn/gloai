package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.MyVideoView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LanYaYkqHelpPop_ViewBinding implements Unbinder {
    public LanYaYkqHelpPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ LanYaYkqHelpPop a;

        public a(LanYaYkqHelpPop_ViewBinding lanYaYkqHelpPop_ViewBinding, LanYaYkqHelpPop lanYaYkqHelpPop) {
            this.a = lanYaYkqHelpPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ LanYaYkqHelpPop a;

        public b(LanYaYkqHelpPop_ViewBinding lanYaYkqHelpPop_ViewBinding, LanYaYkqHelpPop lanYaYkqHelpPop) {
            this.a = lanYaYkqHelpPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ LanYaYkqHelpPop a;

        public c(LanYaYkqHelpPop_ViewBinding lanYaYkqHelpPop_ViewBinding, LanYaYkqHelpPop lanYaYkqHelpPop) {
            this.a = lanYaYkqHelpPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public LanYaYkqHelpPop_ViewBinding(LanYaYkqHelpPop lanYaYkqHelpPop, View view) {
        this.a = lanYaYkqHelpPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_and, "field 'llAnd' and method 'onViewClicked'");
        lanYaYkqHelpPop.llAnd = (LinearLayout) Utils.castView(findRequiredView, R.id.ll_and, "field 'llAnd'", LinearLayout.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, lanYaYkqHelpPop));
        lanYaYkqHelpPop.ivAndIcon = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_and_icon, "field 'ivAndIcon'", ImageView.class);
        lanYaYkqHelpPop.tvAndText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_and_text, "field 'tvAndText'", TextView.class);
        lanYaYkqHelpPop.myVideoViewAnd = (MyVideoView) Utils.findRequiredViewAsType(view, R.id.myVideoView_and, "field 'myVideoViewAnd'", MyVideoView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_ios, "field 'llIos' and method 'onViewClicked'");
        lanYaYkqHelpPop.llIos = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_ios, "field 'llIos'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, lanYaYkqHelpPop));
        lanYaYkqHelpPop.ivIosIcon = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_ios_icon, "field 'ivIosIcon'", ImageView.class);
        lanYaYkqHelpPop.tvIosText = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ios_text, "field 'tvIosText'", TextView.class);
        lanYaYkqHelpPop.myVideoViewIos = (MyVideoView) Utils.findRequiredViewAsType(view, R.id.myVideoView_ios, "field 'myVideoViewIos'", MyVideoView.class);
        View findRequiredView3 = Utils.findRequiredView(view, R.id.tv_close_pop, "method 'onViewClicked'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, lanYaYkqHelpPop));
    }

    @CallSuper
    public void unbind() {
        LanYaYkqHelpPop lanYaYkqHelpPop = this.a;
        if (lanYaYkqHelpPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        lanYaYkqHelpPop.llAnd = null;
        lanYaYkqHelpPop.ivAndIcon = null;
        lanYaYkqHelpPop.tvAndText = null;
        lanYaYkqHelpPop.myVideoViewAnd = null;
        lanYaYkqHelpPop.llIos = null;
        lanYaYkqHelpPop.ivIosIcon = null;
        lanYaYkqHelpPop.tvIosText = null;
        lanYaYkqHelpPop.myVideoViewIos = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
