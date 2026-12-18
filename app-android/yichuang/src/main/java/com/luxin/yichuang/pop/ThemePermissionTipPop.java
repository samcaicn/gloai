package com.luxin.yichuang.pop;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.bumptech.glide.load.DecodeFormat;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ServiceQRBean;
import com.luxin.yichuang.net.requestBean.ServiceQRRequest;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.g_.a.j.k.h;
import glide.r_.a.p.m;
import glide.w_.a.f.f_;
import glide.w_.a.g.c;
import glide.w_.a.g.e;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemePermissionTipPop extends BasePopupWindow {

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;
    public ServiceQRBean k;

    @BindView(R.id.tv_uid)
    public TextView tvUid;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<ServiceQRBean>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
            glide.w_.a.m.b.f(str);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<ServiceQRBean> baseObjectResponse) {
            ThemePermissionTipPop.this.k = baseObjectResponse.getData();
            glide.g_.a.b.t(ThemePermissionTipPop.this.i()).t(ThemePermissionTipPop.this.k.getPicUrl()).g(h.a).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).j().A0(ThemePermissionTipPop.this.ivQrCode);
            ThemePermissionTipPop.this.tvUid.setText("易创ID:" + glide.w_.a.b.b.j().getId());
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends e {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {

            /* renamed from: com.luxin.yichuang.pop.ThemePermissionTipPop$b$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class RunnableC0023a implements Runnable {
                public RunnableC0023a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    m.b(ThemePermissionTipPop.this.i());
                }
            }

            public a() {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    glide.w_.a.m.b.f("二维码保存成功！");
                    ((BaseActivity) ThemePermissionTipPop.this.i()).m().postDelayed(new RunnableC0023a(), 300L);
                } else {
                    glide.w_.a.m.b.f("二维码保存失败！");
                }
            }
        }

        public b() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            m.c(ThemePermissionTipPop.this.i(), ThemePermissionTipPop.this.k.getPicUrl(), m.a() + "客服.png", new a());
        }
    }

    public ThemePermissionTipPop(Context context) {
        super(context);
        W(80);
        P(true);
        T(true);
    }

    public void I() {
        super.I();
        if (this.k != null) {
            glide.g_.a.b.t(i()).t(this.k.getPicUrl()).g(h.a).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).j().A0(this.ivQrCode);
            this.tvUid.setText("UID:" + glide.w_.a.b.b.j().getId());
            return;
        }
        g0();
    }

    public View b() {
        View e = e(R.layout.pop_theme_permission_tip);
        ButterKnife.bind(this, e);
        return e;
    }

    public void g0() {
        ServiceQRRequest serviceQRRequest = new ServiceQRRequest();
        serviceQRRequest.setType(2);
        glide.a(((glide.r_.a.h.d.a) glide.w_.a.f.e_.a().b(glide.r_.a.h.d.a_.class)).z(serviceQRRequest), new a());
    }

    public void h0(ServiceQRBean serviceQRBean) {
        this.k = serviceQRBean;
    }

    @OnClick({2131364299, 2131364579})
    public void onViewClicked(View view) {
        if (view.getId() == 2131364299) {
            ServiceQRBean serviceQRBean = this.k;
            if (serviceQRBean != null && !TextUtils.isEmpty(serviceQRBean.getPicUrl())) {
                c cVar = new c((BaseActivity) i());
                b bVar = new b();
                cVar.b(bVar, "android.permission.WRITE_EXTERNAL_STORAGE");
            } else {
                glide.w_.a.m.b.f("二维码信息获取失败");
            }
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
