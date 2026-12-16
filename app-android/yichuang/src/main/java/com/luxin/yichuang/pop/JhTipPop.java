package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class JhTipPop extends BasePopupWindow {
    public a k;

    @BindView(2131364299)
    public TextView tvAffirm;

    @BindView(R.id.tv_success_text)
    public TextView tvSuccessText;

    @BindView(R.id.tv_success_tip)
    public TextView tvSuccessTip;

    @BindView(2131365528)
    public TextView tvTipContent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    public JhTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099698));
        this.tvSuccessTip.setVisibility(8);
    }

    public View b() {
        View e = e(R.layout.pop_jh_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(String str) {
        this.tvTipContent.setText(str);
    }

    public void f0(a aVar) {
        this.k = aVar;
    }

    public void g0(String str) {
        this.tvSuccessText.setText(str);
    }

    public void h0(String str) {
        this.tvSuccessTip.setVisibility(0);
        this.tvSuccessTip.setText(str);
    }

    @OnClick({2131364299})
    public void onClick(View view) {
        if (view.getId() != 2131364299) {
            return;
        }
        a aVar = this.k;
        if (aVar != null) {
            aVar.a();
        }
        f();
    }
}
