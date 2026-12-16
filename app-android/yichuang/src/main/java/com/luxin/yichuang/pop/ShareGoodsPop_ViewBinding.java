package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ShareGoodsPop_ViewBinding implements Unbinder {
    public ShareGoodsPop a;
    public View b;
    public View c;
    public View d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ShareGoodsPop a;

        public a(ShareGoodsPop_ViewBinding shareGoodsPop_ViewBinding, ShareGoodsPop shareGoodsPop) {
            this.a = shareGoodsPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ShareGoodsPop a;

        public b(ShareGoodsPop_ViewBinding shareGoodsPop_ViewBinding, ShareGoodsPop shareGoodsPop) {
            this.a = shareGoodsPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends DebouncingOnClickListener {
        public final /* synthetic */ ShareGoodsPop a;

        public c(ShareGoodsPop_ViewBinding shareGoodsPop_ViewBinding, ShareGoodsPop shareGoodsPop) {
            this.a = shareGoodsPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public ShareGoodsPop_ViewBinding(ShareGoodsPop shareGoodsPop, View view) {
        this.a = shareGoodsPop;
        shareGoodsPop.ivGoodsCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_goods_cover, "field 'ivGoodsCover'", ImageView.class);
        shareGoodsPop.tvGoodsIntroduce = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_introduce, "field 'tvGoodsIntroduce'", TextView.class);
        shareGoodsPop.tvBuyGoodsPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_goods_price, "field 'tvBuyGoodsPrice'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.ll_share_wechat, "method 'onViewClicked'");
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, shareGoodsPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.ll_share_copy, "method 'onViewClicked'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, shareGoodsPop));
        View findRequiredView3 = Utils.findRequiredView(view, 2131364579, "method 'onViewClicked'");
        this.d = findRequiredView3;
        findRequiredView3.setOnClickListener(new c(this, shareGoodsPop));
    }

    @CallSuper
    public void unbind() {
        ShareGoodsPop shareGoodsPop = this.a;
        if (shareGoodsPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        shareGoodsPop.ivGoodsCover = null;
        shareGoodsPop.tvGoodsIntroduce = null;
        shareGoodsPop.tvBuyGoodsPrice = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
        this.d.setOnClickListener(null);
        this.d = null;
    }
}
