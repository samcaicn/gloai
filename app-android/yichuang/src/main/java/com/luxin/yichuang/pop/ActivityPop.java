package com.luxin.yichuang.pop;

import android.content.Context;
import android.widget.TextView;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.six.common.app.CommonApp;
import glide.g_.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ActivityPop extends CustomBasePop {

    @BindView(R.id.tv_content)
    public TextView tvContent;

    public ActivityPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
    }

    @Override // com.luxin.yichuang.pop.CustomBasePop
    public int e0() {
        return R.layout.pop_activity;
    }

    public boolean o() {
        this.tvTitle.setText(this.l.getTitle());
        this.tvContent.setText(this.l.getContent());
        this.tvBtn.setText(this.l.getAnniu_text());
        b.u(CommonApp.e()).t(this.l.getPic_url()).Z(2131232369).A0(this.ivPic);
        return super.o();
    }
}
