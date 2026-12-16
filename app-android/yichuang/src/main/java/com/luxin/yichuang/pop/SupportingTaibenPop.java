package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SupportingTaibenPop extends BasePopupWindow {

    @BindView(R.id.tv_content)
    public TextView tvContent;

    @BindView(2131365531)
    public TextView tvTiTle;

    public SupportingTaibenPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099930));
        this.tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
    }

    public View b() {
        View e = e(R.layout.pop_supporting_taiben);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(LiveTaibenBean.WordsBean wordsBean) {
        this.tvTiTle.setText(wordsBean.getWordsName());
        this.tvContent.setText(wordsBean.getContent());
    }

    @OnClick({2131364299})
    public void onClick(View view) {
        f();
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
