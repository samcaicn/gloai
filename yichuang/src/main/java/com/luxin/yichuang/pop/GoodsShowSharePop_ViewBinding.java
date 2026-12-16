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
public class GoodsShowSharePop_ViewBinding implements Unbinder {
    public GoodsShowSharePop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ GoodsShowSharePop a;

        public a(GoodsShowSharePop_ViewBinding goodsShowSharePop_ViewBinding, GoodsShowSharePop goodsShowSharePop) {
            this.a = goodsShowSharePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ GoodsShowSharePop a;

        public b(GoodsShowSharePop_ViewBinding goodsShowSharePop_ViewBinding, GoodsShowSharePop goodsShowSharePop) {
            this.a = goodsShowSharePop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public GoodsShowSharePop_ViewBinding(GoodsShowSharePop goodsShowSharePop, View view) {
        this.a = goodsShowSharePop;
        goodsShowSharePop.ivLsHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_ls_head, "field 'ivLsHead'", ImageView.class);
        goodsShowSharePop.tvLsName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_ls_name, "field 'tvLsName'", TextView.class);
        goodsShowSharePop.ivGoodsCover = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_goods_cover, "field 'ivGoodsCover'", ImageView.class);
        goodsShowSharePop.tvGoodsIntroduce = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_goods_introduce, "field 'tvGoodsIntroduce'", TextView.class);
        goodsShowSharePop.tvBuyGoodsPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_goods_price, "field 'tvBuyGoodsPrice'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_look, "field 'tvLook' and method 'onClick'");
        goodsShowSharePop.tvLook = (TextView) Utils.castView(findRequiredView, R.id.tv_look, "field 'tvLook'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, goodsShowSharePop));
        View findRequiredView2 = Utils.findRequiredView(view, 2131362658, "method 'onClick'");
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, goodsShowSharePop));
    }

    @CallSuper
    public void unbind() {
        GoodsShowSharePop goodsShowSharePop = this.a;
        if (goodsShowSharePop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        goodsShowSharePop.ivLsHead = null;
        goodsShowSharePop.tvLsName = null;
        goodsShowSharePop.ivGoodsCover = null;
        goodsShowSharePop.tvGoodsIntroduce = null;
        goodsShowSharePop.tvBuyGoodsPrice = null;
        goodsShowSharePop.tvLook = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
