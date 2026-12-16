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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SharePop_ViewBinding implements Unbinder {
    public SharePop a;
    public View b;
    public View c;
    public View d;
    public View e;

    /* renamed from: f, reason: collision with root package name */
    public View f65f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ SharePop a;

        public a(SharePop_ViewBinding sharePop_ViewBinding, SharePop sharePop) {
            this.a = sharePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ SharePop a;

        public b(SharePop_ViewBinding sharePop_ViewBinding, SharePop sharePop) {
            this.a = sharePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ SharePop a;

        public c(SharePop_ViewBinding sharePop_ViewBinding, SharePop sharePop) {
            this.a = sharePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends DebouncingOnClickListener {
        public final /* synthetic */ SharePop a;

        public d(SharePop_ViewBinding sharePop_ViewBinding, SharePop sharePop) {
            this.a = sharePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends DebouncingOnClickListener {
        public final /* synthetic */ SharePop a;

        public e(SharePop_ViewBinding sharePop_ViewBinding, SharePop sharePop) {
            this.a = sharePop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public SharePop_ViewBinding(SharePop sharePop, View view) {
        this.a = sharePop;
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_code_copy, "field 'tvCodeCopy' and method 'onViewClicked'");
        sharePop.tvCodeCopy = (TextView) Utils.castView(findRequiredView, R.id.tv_code_copy, "field 'tvCodeCopy'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, sharePop));
        sharePop.ivPromotionImage = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_promotion_image, "field 'ivPromotionImage'", ImageView.class);
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_share_wechat_pyq, "field 'llShareWechatPyq' and method 'onViewClicked'");
        sharePop.llShareWechatPyq = (LinearLayout) Utils.castView(findRequiredView2, R.id.ll_share_wechat_pyq, "field 'llShareWechatPyq'", LinearLayout.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, sharePop));
        View findRequiredView3 = Utils.findRequiredView(view, R.id.ll_share_copy, "field 'llShareCopy' and method 'onViewClicked'");
        sharePop.llShareCopy = (LinearLayout) Utils.castView(findRequiredView3, R.id.ll_share_copy, "field 'llShareCopy'", LinearLayout.class);
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, sharePop));
        View findRequiredView4 = Utils.findRequiredView(view, R.id.ll_share_wechat, "method 'onViewClicked'");
        this.e = findRequiredView4;
        findRequiredView4.setOnClickListener(new d(this, sharePop));
        View findRequiredView5 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.f65f = findRequiredView5;
        findRequiredView5.setOnClickListener(new e(this, sharePop));
    }

    @CallSuper
    public void unbind() {
        SharePop sharePop = this.a;
        if (sharePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        sharePop.tvCodeCopy = null;
        sharePop.ivPromotionImage = null;
        sharePop.llShareWechatPyq = null;
        sharePop.llShareCopy = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
        this.e.setOnClickListener(null);
        this.e = null;
        this.f65f.setOnClickListener(null);
        this.f65f = null;
    }
}
