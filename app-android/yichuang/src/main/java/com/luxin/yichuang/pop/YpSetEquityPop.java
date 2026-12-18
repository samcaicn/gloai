package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.net.requestBean.CommonRequest;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.w_.a.f.f_;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YpSetEquityPop extends BasePopupWindow {

    @BindView(R.id.fl_equity1)
    public FrameLayout flEquity1;

    @BindView(R.id.fl_equity2)
    public FrameLayout flEquity2;

    @BindView(R.id.fl_equity3)
    public FrameLayout flEquity3;

    @BindView(R.id.fl_equity_pt)
    public FrameLayout flEquityPt;

    @BindView(R.id.iv_equity_sel1)
    public ImageView ivEquitySel1;

    @BindView(R.id.iv_equity_sel2)
    public ImageView ivEquitySel2;

    @BindView(R.id.iv_equity_sel3)
    public ImageView ivEquitySel3;

    @BindView(R.id.iv_equity_sel_pt)
    public ImageView ivEquitySelPt;
    public LiveThemeBean k;
    public int l;
    public b m;
    public int n;

    @BindView(2131365529)
    public TextView tvTipTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<Object>> {
        public final /* synthetic */ int d;

        public a(int i) {
            this.d = i;
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            if (YpSetEquityPop.this.flEquity1 == null) {
                return;
            }
            glide.w_.a.m.b.f(str);
            YpSetEquityPop.this.f();
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<Object> baseObjectResponse) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
            YpSetEquityPop ypSetEquityPop = YpSetEquityPop.this;
            if (ypSetEquityPop.flEquity1 == null) {
                return;
            }
            if (ypSetEquityPop.m != null) {
                YpSetEquityPop.this.m.a(this.d);
            }
            glide.w_.a.m.b.f("修改成功");
            YpSetEquityPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(int i);
    }

    public YpSetEquityPop(Context context) {
        super(context);
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099698));
        f0();
    }

    public View b() {
        View e = e(R.layout.pop_yp_set_equity);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void f0() {
        this.flEquity1.setBackgroundResource(R.drawable.shape_yp_set_equity_sel_un);
        this.flEquity2.setBackgroundResource(R.drawable.shape_yp_set_equity_sel_un);
        this.flEquityPt.setBackgroundResource(R.drawable.shape_yp_set_equity_sel_un);
        this.flEquity3.setBackgroundResource(R.drawable.shape_yp_set_equity_sel_un);
        this.ivEquitySel1.setVisibility(8);
        this.ivEquitySel2.setVisibility(8);
        this.ivEquitySelPt.setVisibility(8);
        this.ivEquitySel3.setVisibility(8);
    }

    public void g0(LiveThemeBean liveThemeBean) {
        this.k = liveThemeBean;
        if (liveThemeBean.getAuth() == 1) {
            f0();
            this.flEquity3.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
            this.ivEquitySel3.setVisibility(0);
            this.l = 1;
        } else if (liveThemeBean.getAuth() == 3) {
            f0();
            this.flEquity2.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
            this.ivEquitySel2.setVisibility(0);
            this.l = 3;
        } else if (liveThemeBean.getAuth() == 5) {
            f0();
            this.flEquity1.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
            this.ivEquitySel1.setVisibility(0);
            this.l = 5;
        } else if (liveThemeBean.getAuth() == 2) {
            f0();
            this.flEquityPt.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
            this.ivEquitySelPt.setVisibility(0);
            this.l = 2;
        }
        this.n = this.l;
    }

    public void h0(b bVar) {
        this.m = bVar;
    }

    public final void i0(int i) {
        CommonRequest commonRequest = new CommonRequest();
        commonRequest.setAuth(i);
        commonRequest.setId(this.k.getId());
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).R(commonRequest).f(((BaseActivity) i()).k()), new a(i));
    }

    @OnClick({R.id.fl_equity1, R.id.fl_equity2, R.id.fl_equity_pt, R.id.fl_equity3, 2131364579, 2131364299})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364299) {
            int i = this.n;
            int i2 = this.l;
            if (i != i2) {
                i0(i2);
                return;
            } else {
                glide.w_.a.m.b.f("设置未改变");
                f();
                return;
            }
        }
        if (id == 2131364579) {
            f();
            return;
        }
        switch (id) {
            case R.id.fl_equity1 /* 2131362180 */:
                f0();
                this.flEquity1.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
                this.ivEquitySel1.setVisibility(0);
                this.l = 5;
                return;
            case R.id.fl_equity2 /* 2131362181 */:
                f0();
                this.flEquity2.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
                this.ivEquitySel2.setVisibility(0);
                this.l = 3;
                return;
            case R.id.fl_equity3 /* 2131362182 */:
                if (this.n == 1) {
                    f0();
                    this.flEquity3.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
                    this.ivEquitySel3.setVisibility(0);
                    this.l = 1;
                    return;
                }
                f0();
                this.flEquity3.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
                this.ivEquitySel3.setVisibility(0);
                this.l = 1;
                return;
            case R.id.fl_equity_pt /* 2131362183 */:
                f0();
                this.flEquityPt.setBackgroundResource(R.drawable.shape_yp_set_equity_sel);
                this.ivEquitySelPt.setVisibility(0);
                this.l = 2;
                return;
            default:
                return;
        }
    }
}
