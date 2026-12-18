package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ActivityNotifyBean;
import glide.w_.a.i.b.a;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class CustomBasePop extends BasePopupWindow {

    @BindView(R.id.iv_pic)
    public ImageView ivPic;
    public a k;
    public ActivityNotifyBean l;

    @BindView(2131364299)
    public TextView tvBtn;

    @BindView(2131365531)
    public TextView tvTitle;

    public CustomBasePop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
    }

    public View b() {
        View e = e(e0());
        ButterKnife.bind(this, e);
        return e;
    }

    public abstract int e0();

    public void f0(ActivityNotifyBean activityNotifyBean) {
        this.l = activityNotifyBean;
    }

    public void g0(a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364579, 2131364299})
    public void onViewClicked(View view) {
        a aVar;
        int id = view.getId();
        if (id == 2131364299) {
            a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.affirm();
            }
        } else if (id == 2131364579 && (aVar = this.k) != null) {
            aVar.cancel();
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
