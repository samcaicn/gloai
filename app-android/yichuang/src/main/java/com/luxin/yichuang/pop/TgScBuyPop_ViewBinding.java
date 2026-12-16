package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScBuyPop_ViewBinding implements Unbinder {
    public TgScBuyPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TgScBuyPop a;

        public a(TgScBuyPop_ViewBinding tgScBuyPop_ViewBinding, TgScBuyPop tgScBuyPop) {
            this.a = tgScBuyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public TgScBuyPop_ViewBinding(TgScBuyPop tgScBuyPop, View view) {
        this.a = tgScBuyPop;
        tgScBuyPop.llRootView = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_root_view, "field 'llRootView'", LinearLayout.class);
        tgScBuyPop.tvBuyTgType = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_buy_tg_type, "field 'tvBuyTgType'", TextView.class);
        tgScBuyPop.ivTgUserHead = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_tg_user_head, "field 'ivTgUserHead'", ImageView.class);
        tgScBuyPop.tvTgUserName = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_user_name, "field 'tvTgUserName'", TextView.class);
        tgScBuyPop.tvTgScPrice = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_tg_sc_price, "field 'tvTgScPrice'", TextView.class);
        tgScBuyPop.llTypCjz = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.ll_typ_cjz, "field 'llTypCjz'", LinearLayout.class);
        tgScBuyPop.tvCjzCjNum = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_cjz_cj_num, "field 'tvCjzCjNum'", TextView.class);
        tgScBuyPop.rvCjzCj = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_cjz_cj, "field 'rvCjzCj'", RecyclerView.class);
        tgScBuyPop.viewTypCjzNo = Utils.findRequiredView(view, R.id.view_typ_cjz_no, "field 'viewTypCjzNo'");
        tgScBuyPop.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        tgScBuyPop.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_buy, "field 'tvBuy' and method 'onViewClicked'");
        tgScBuyPop.tvBuy = (TextView) Utils.castView(findRequiredView, R.id.tv_buy, "field 'tvBuy'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tgScBuyPop));
    }

    @CallSuper
    public void unbind() {
        TgScBuyPop tgScBuyPop = this.a;
        if (tgScBuyPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tgScBuyPop.llRootView = null;
        tgScBuyPop.tvBuyTgType = null;
        tgScBuyPop.ivTgUserHead = null;
        tgScBuyPop.tvTgUserName = null;
        tgScBuyPop.tvTgScPrice = null;
        tgScBuyPop.llTypCjz = null;
        tgScBuyPop.tvCjzCjNum = null;
        tgScBuyPop.rvCjzCj = null;
        tgScBuyPop.viewTypCjzNo = null;
        tgScBuyPop.checkbox = null;
        tgScBuyPop.tvXy = null;
        tgScBuyPop.tvBuy = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
