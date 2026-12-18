package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.app.CommonApp;
import glide.w_.a.b.b;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ScTgBhTipPop extends BasePopupWindow {

    @BindView(R.id.tv_cj)
    public TextView tvCj;

    @BindView(R.id.tv_gj)
    public TextView tvGj;

    @BindView(2131365528)
    public TextView tvTipContent;

    @BindView(2131365529)
    public TextView tvTipTitle;

    @BindView(R.id.tv_xz_title)
    public TextView tvXzTitle;

    public ScTgBhTipPop(Context context) {
        super(context);
        W(17);
        Q(context.getResources().getColor(2131099698));
        P(true);
        T(true);
    }

    public View b() {
        View e = e(R.layout.pop_sc_tg_bh_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(BgBean bgBean) {
        String absolutePath = i().getExternalFilesDir("bg_file").getAbsolutePath();
        String absolutePath2 = CommonApp.e().getExternalFilesDir(null).getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append("场景：");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("挂件：");
        String bgPath = bgBean.getBgPath();
        if (!bgPath.contains(absolutePath) && bgPath.contains(absolutePath2) && !bgPath.contains("material/jie_ping") && !bgPath.contains(b.i())) {
            sb.append(bgBean.getBgName());
        }
        for (BgBean.RelevancePendantBean relevancePendantBean : bgBean.getRelevancePendantBeanList()) {
            String pendantBgPath = relevancePendantBean.getPendantBgPath();
            if (pendantBgPath.contains(absolutePath2) && !pendantBgPath.contains("xc_cp_") && !pendantBgPath.contains(b.i())) {
                sb2.append(relevancePendantBean.getPendantName());
                sb2.append("，");
            }
        }
        String sb3 = sb.toString();
        if (TextUtils.equals("场景：", sb3)) {
            this.tvCj.setVisibility(8);
        } else {
            SpannableString spannableString = new SpannableString(sb3);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#393953")), 0, 3, 17);
            this.tvCj.setText(spannableString);
        }
        String sb4 = sb2.toString();
        if (TextUtils.equals("挂件：", sb4)) {
            this.tvGj.setVisibility(8);
            return;
        }
        SpannableString spannableString2 = new SpannableString(sb4);
        spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#393953")), 0, 3, 17);
        this.tvGj.setText(spannableString2);
    }

    public void f0(String str) {
        this.tvTipContent.setText(str);
    }

    public void g0(String str) {
        this.tvTipTitle.setText(str);
    }

    public void h0(String str) {
        this.tvXzTitle.setText(str);
    }

    @OnClick({2131364299})
    public void onClick(View view) {
        if (view.getId() != 2131364299) {
            return;
        }
        f();
    }
}
