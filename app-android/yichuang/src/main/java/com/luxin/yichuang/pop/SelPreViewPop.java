package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SelPreViewPop extends BasePopupWindow {

    @BindView(R.id.iv_sel_dy)
    public ImageView ivSelDy;

    @BindView(R.id.iv_sel_ks)
    public ImageView ivSelKs;
    public a k;

    @BindView(R.id.tv_ks)
    public TextView tvKs;

    @BindView(R.id.tv_sel_dy)
    public TextView tvSelDy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(String str);
    }

    public SelPreViewPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_sel_preview);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    public void f0(String str) {
        this.ivSelDy.setVisibility(8);
        this.ivSelKs.setVisibility(8);
        this.tvSelDy.setTextColor(i().getResources().getColor(2131099975));
        this.tvSelDy.setTypeface(Typeface.defaultFromStyle(0));
        this.tvKs.setTextColor(i().getResources().getColor(2131099975));
        this.tvKs.setTypeface(Typeface.defaultFromStyle(0));
        if (str.equals("抖音")) {
            this.ivSelDy.setVisibility(0);
            this.tvSelDy.setTextColor(i().getResources().getColor(2131099814));
        } else if (str.equals("快手")) {
            this.ivSelKs.setVisibility(0);
            this.tvKs.setTextColor(i().getResources().getColor(2131099814));
        }
    }

    @OnClick({R.id.ll_sel_dy, R.id.ll_sel_ks, 2131364579})
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id == 2131363415) {
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.a("抖音");
            }
        } else if (id == 2131363421 && (aVar = this.k) != null) {
            aVar.a("快手");
        }
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
