package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusSaveTipPop extends BasePopupWindow {
    public a k;

    @BindView(2131365528)
    public TextView tvTipContent;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public LocusSaveTipPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(false);
        Q(context.getResources().getColor(2131099961));
    }

    public View b() {
        View e = e(R.layout.pop_locus_save_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    public void f0(String str) {
        String str2 = "当前场景 原来已有飞行轨迹，是否用 轨迹“" + str + "”替换？";
        SpannableString spannableString = new SpannableString(str2);
        int indexOf = str2.indexOf(str);
        if (indexOf == -1) {
            this.tvTipContent.setText(str2);
        } else {
            spannableString.setSpan(new ForegroundColorSpan(c.p(2131099838)), indexOf, str.length() + indexOf, 17);
            this.tvTipContent.setText(spannableString);
        }
    }

    @OnClick({R.id.tv_use_to_cj, R.id.tv_no_use_to_cj})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131365090) {
            a aVar = this.k;
            if (aVar != null) {
                aVar.a(R.id.tv_no_use_to_cj);
            }
            f();
            return;
        }
        if (id != 2131365580) {
            return;
        }
        a aVar2 = this.k;
        if (aVar2 != null) {
            aVar2.a(R.id.tv_use_to_cj);
        }
        f();
    }
}
