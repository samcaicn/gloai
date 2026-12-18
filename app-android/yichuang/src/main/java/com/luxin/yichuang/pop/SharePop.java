package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LinkPromotionBean;
import com.luxin.yichuang.net.requestBean.LinkPromotionRequest;
import com.six.common.app.CommonApp;
import com.six.common.bean.ShareInfoBean;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.c0;
import glide.w_.a.f.e_;
import glide.w_.a.f.f_;
import glide.w_.a.m.b;
import glide.w_.a.m.c;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SharePop extends BasePopupWindow {

    @BindView(R.id.iv_promotion_image)
    public ImageView ivPromotionImage;
    public int k;
    public ShareInfoBean l;

    @BindView(R.id.ll_share_copy)
    public LinearLayout llShareCopy;

    @BindView(R.id.ll_share_wechat_pyq)
    public LinearLayout llShareWechatPyq;
    public String m;

    @BindView(R.id.tv_code_copy)
    public TextView tvCodeCopy;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<LinkPromotionBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.a.c(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<LinkPromotionBean> baseObjectResponse) {
            if (baseObjectResponse.getData() == null) {
                b.f("数据获取失败！");
            } else {
                SharePop.this.tvCodeCopy.setText(baseObjectResponse.getData().getDiscountCode());
                glide.g_.a.b.u(CommonApp.e()).t(baseObjectResponse.getData().getPicUrl()).A0(SharePop.this.ivPromotionImage);
            }
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    public SharePop(Context context) {
        super(context);
        Q(context.getResources().getColor(2131099698));
        W(80);
        P(true);
        T(true);
    }

    public void I() {
        super.I();
        e0();
    }

    public View b() {
        View e = e(R.layout.pop_share);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void e0() {
        LinkPromotionRequest linkPromotionRequest = new LinkPromotionRequest();
        if (this.k == 1) {
            linkPromotionRequest.setKey("lianjie");
        } else {
            linkPromotionRequest.setKey("poster");
        }
        glide.a(((glide.r_.a.h.d.a) e.a().b(glide.r_.a.h.d.a_.class)).n2(linkPromotionRequest), new a());
    }

    public void f0(ShareInfoBean shareInfoBean) {
        this.l = shareInfoBean;
    }

    public void g0(int i) {
        this.k = i;
        if (i == 3) {
            this.llShareCopy.setVisibility(8);
            this.llShareWechatPyq.setVisibility(0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @OnClick({R.id.ll_share_wechat, R.id.ll_share_wechat_pyq, R.id.ll_share_copy, 2131364579, R.id.tv_code_copy})
    public void onViewClicked(View view) {
        int id = view.getId();
        boolean z = false;
        if (id != 2131364625) {
            switch (id) {
                case R.id.ll_share_copy /* 2131363441 */:
                    if (this.l != null) {
                        c.b(this.l.getRemark() + "\n\n" + this.l.getUrl());
                        break;
                    }
                    z = true;
                    break;
                case R.id.ll_share_wechat /* 2131363442 */:
                    int i = this.k;
                    if (i == 1) {
                        c0.g(Wechat.NAME, this.l.getTitle(), this.l.getRemark(), this.l.getImageUrl(), this.l.getUrl(), 4);
                    } else if (i == 2) {
                        if (TextUtils.isEmpty(this.m)) {
                            b.f("海报不存在!");
                        } else {
                            c0.g(Wechat.NAME, null, null, this.m, null, 2);
                        }
                    } else if (!TextUtils.isEmpty(this.m)) {
                        c0.g(Wechat.NAME, null, null, this.m, null, glide.w_.a.m.e.v(this.m) ? 6 : 2);
                    }
                    z = true;
                    break;
                case R.id.ll_share_wechat_pyq /* 2131363443 */:
                    int i2 = this.k;
                    if (i2 == 1) {
                        c0.g(WechatMoments.NAME, this.l.getTitle(), this.l.getRemark(), this.l.getImageUrl(), this.l.getUrl(), 4);
                    } else if (i2 == 2) {
                        if (TextUtils.isEmpty(this.m)) {
                            b.f("海报不存在!");
                        } else {
                            c0.g(Wechat.NAME, null, null, this.m, null, 2);
                        }
                    } else if (!TextUtils.isEmpty(this.m)) {
                        c0.g(Wechat.NAME, null, null, this.m, null, glide.w_.a.m.e.v(this.m) ? 6 : 2);
                    }
                    z = true;
                    break;
                default:
                    z = true;
                    break;
            }
        } else {
            c.b(this.tvCodeCopy.getText().toString());
        }
        if (z) {
            f();
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
