package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBuyPop_ViewBinding implements Unbinder {
    public TdScBuyPop a;
    public View b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ TdScBuyPop a;

        public a(TdScBuyPop_ViewBinding tdScBuyPop_ViewBinding, TdScBuyPop tdScBuyPop) {
            this.a = tdScBuyPop;
        }

        public void doClick(View view) {
            this.a.onViewClicked(view);
        }
    }

    @UiThread
    public TdScBuyPop_ViewBinding(TdScBuyPop tdScBuyPop, View view) {
        this.a = tdScBuyPop;
        tdScBuyPop.rvBuyItem = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rv_buy_item, "field 'rvBuyItem'", RecyclerView.class);
        tdScBuyPop.checkbox = (CheckBox) Utils.findRequiredViewAsType(view, 2131361977, "field 'checkbox'", CheckBox.class);
        tdScBuyPop.tvXy = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_xy, "field 'tvXy'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.tv_get, "field 'tvGet' and method 'onViewClicked'");
        tdScBuyPop.tvGet = (TextView) Utils.castView(findRequiredView, R.id.tv_get, "field 'tvGet'", TextView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, tdScBuyPop));
    }

    @CallSuper
    public void unbind() {
        TdScBuyPop tdScBuyPop = this.a;
        if (tdScBuyPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        tdScBuyPop.rvBuyItem = null;
        tdScBuyPop.checkbox = null;
        tdScBuyPop.tvXy = null;
        tdScBuyPop.tvGet = null;
        this.b.setOnClickListener(null);
        this.b = null;
    }
}
