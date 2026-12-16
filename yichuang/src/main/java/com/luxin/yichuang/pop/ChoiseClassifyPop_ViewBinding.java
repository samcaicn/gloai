package com.luxin.yichuang.pop;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ChoiseClassifyPop_ViewBinding implements Unbinder {
    public ChoiseClassifyPop a;
    public View b;
    public View c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends DebouncingOnClickListener {
        public final /* synthetic */ ChoiseClassifyPop a;

        public a(ChoiseClassifyPop_ViewBinding choiseClassifyPop_ViewBinding, ChoiseClassifyPop choiseClassifyPop) {
            this.a = choiseClassifyPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends DebouncingOnClickListener {
        public final /* synthetic */ ChoiseClassifyPop a;

        public b(ChoiseClassifyPop_ViewBinding choiseClassifyPop_ViewBinding, ChoiseClassifyPop choiseClassifyPop) {
            this.a = choiseClassifyPop;
        }

        public void doClick(View view) {
            this.a.onClick(view);
        }
    }

    @UiThread
    public ChoiseClassifyPop_ViewBinding(ChoiseClassifyPop choiseClassifyPop, View view) {
        this.a = choiseClassifyPop;
        View findRequiredView = Utils.findRequiredView(view, R.id.rv_classify, "field 'rvClassify' and method 'onClick'");
        choiseClassifyPop.rvClassify = (RecyclerView) Utils.castView(findRequiredView, R.id.rv_classify, "field 'rvClassify'", RecyclerView.class);
        this.b = findRequiredView;
        findRequiredView.setOnClickListener(new a(this, choiseClassifyPop));
        View findRequiredView2 = Utils.findRequiredView(view, R.id.tv_btn_cancle, "field 'tvBtnCancle' and method 'onClick'");
        choiseClassifyPop.tvBtnCancle = (TextView) Utils.castView(findRequiredView2, R.id.tv_btn_cancle, "field 'tvBtnCancle'", TextView.class);
        this.c = findRequiredView2;
        findRequiredView2.setOnClickListener(new b(this, choiseClassifyPop));
        choiseClassifyPop.tvTitle = (TextView) Utils.findRequiredViewAsType(view, 2131365531, "field 'tvTitle'", TextView.class);
    }

    @CallSuper
    public void unbind() {
        ChoiseClassifyPop choiseClassifyPop = this.a;
        if (choiseClassifyPop == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.a = null;
        choiseClassifyPop.rvClassify = null;
        choiseClassifyPop.tvBtnCancle = null;
        choiseClassifyPop.tvTitle = null;
        this.b.setOnClickListener(null);
        this.b = null;
        this.c.setOnClickListener(null);
        this.c = null;
    }
}
