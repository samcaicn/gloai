package com.luxin.yichuang.ui.act;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.load.DecodeFormat;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PtVipBean;
import com.six.common.base.BaseActivity;
import com.six.common.net.base.BaseObjectResponse;
import com.six.common.net.base.BaseObserver;
import glide.r_.a.p.f0;
import glide.r_.a.p.h0.g;
import glide.r_.a.p.r;
import glide.w_.a.f.f_;
import glide.w_.a.g.c;
import glide.w_.a.g.e;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TcQxActivity extends BaseActivity {
    public boolean g = false;

    @BindView(R.id.iv_help)
    public ImageView ivHelp;

    @BindView(R.id.tv_fz_qx)
    public TextView tvFzQx;

    @BindView(R.id.tv_ly_qx)
    public TextView tvLyQx;

    @BindView(R.id.tv_xf_qx)
    public TextView tvXfQx;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends BaseObserver<BaseObjectResponse<List<PtVipBean>>> {
        public a() {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void a(int i, String str) {
        }

        @Override // com.six.common.net.base.BaseObserver
        public void d(String str, BaseObjectResponse<List<PtVipBean>> baseObjectResponse) {
            String str2 = "";
            String str3 = "";
            for (PtVipBean ptVipBean : baseObjectResponse.getData()) {
                if (TextUtils.equals(ptVipBean.getKey123(), "fuzuliucheng_vivo")) {
                    str3 = ptVipBean.getValue123();
                }
                if (g.i() && TextUtils.equals(ptVipBean.getKey123(), "fuzuliucheng_oppo")) {
                    str2 = ptVipBean.getValue123();
                }
                if (g.k() && TextUtils.equals(ptVipBean.getKey123(), "fuzuliucheng_xiaomi")) {
                    str2 = ptVipBean.getValue123();
                }
                if (g.h() && TextUtils.equals(ptVipBean.getKey123(), "fuzuliucheng_huawei")) {
                    str2 = ptVipBean.getValue123();
                }
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = str3;
            }
            TcQxActivity tcQxActivity = TcQxActivity.this;
            tcQxActivity.l();
            glide.g_.a.b.w(tcQxActivity).t(str2).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).A0(TcQxActivity.this.ivHelp);
        }

        @Override // com.six.common.net.base.BaseObserver
        public void e(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends e {
        public b() {
        }

        @Override // glide.w_.a.g.d
        public void c() {
            TcQxActivity.this.tvLyQx.setText("已开启");
            TcQxActivity.this.tvLyQx.setTextColor(Color.parseColor("#A3A3A3"));
            TcQxActivity.this.tvLyQx.setBackgroundResource(0);
        }
    }

    public static void H(Context context) {
        context.startActivity(new Intent(context, (Class<?>) TcQxActivity.class));
    }

    public final void F(Context context) {
        this.g = true;
        Intent intent = new Intent("android.settings.ACCESSIBILITY_SETTINGS");
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent("android.settings.SETTINGS");
            intent2.addFlags(268435456);
            context.startActivity(intent2);
        }
    }

    public final boolean G(Context context) {
        Iterator<AccessibilityServiceInfo> it = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(-1).iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            if (id.contains(context.getPackageName()) && id.contains("AccessibilityKeepAliveService")) {
                return true;
            }
        }
        return false;
    }

    @Override // com.six.common.base.BaseActivity
    public void finish() {
        super.finish();
        if (r.s().C()) {
            r.s().P();
            r.s().x();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_tc_qx;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.tv_xf_qx, R.id.tv_ly_qx, R.id.tv_fz_qx})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131364800) {
            if (TextUtils.equals("去开启", this.tvFzQx.getText().toString())) {
                l();
                F(this);
                return;
            }
            return;
        }
        if (id != 2131365030) {
            if (id != 2131365655) {
                return;
            }
            TextUtils.equals("去开启", this.tvXfQx.getText().toString());
        } else if (TextUtils.equals("去开启", this.tvLyQx.getText().toString())) {
            l();
            new c(this).b(new b(), "android.permission.RECORD_AUDIO");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        f0 c = f0.c();
        l();
        if (c.d(this)) {
            this.tvXfQx.setText("已开启");
            this.tvXfQx.setTextColor(Color.parseColor("#A3A3A3"));
            this.tvXfQx.setBackgroundResource(0);
        } else {
            this.tvXfQx.setText("去开启");
            this.tvXfQx.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvXfQx.setBackgroundResource(R.drawable.shape_349efd_r4);
        }
        if (glide.w_.a.g.b.c("android.permission.RECORD_AUDIO")) {
            this.tvLyQx.setText("已开启");
            this.tvLyQx.setTextColor(Color.parseColor("#A3A3A3"));
            this.tvLyQx.setBackgroundResource(0);
        } else {
            this.tvLyQx.setText("去开启");
            this.tvLyQx.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvLyQx.setBackgroundResource(R.drawable.shape_349efd_r4);
        }
        l();
        if (G(this)) {
            this.tvFzQx.setText("已开启");
            this.tvFzQx.setTextColor(Color.parseColor("#A3A3A3"));
            this.tvFzQx.setBackgroundResource(0);
            if (this.g && r.s().C()) {
                r.s().P();
                r.s().x();
            }
        } else {
            this.tvFzQx.setText("去开启");
            this.tvFzQx.setTextColor(Color.parseColor("#FFFFFF"));
            this.tvFzQx.setBackgroundResource(R.drawable.shape_349efd_r4);
        }
        this.g = false;
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        PtVipBean ptVipBean = new PtVipBean();
        ptVipBean.setKey123("fuzuliucheng");
        glide.a(((glide.r_.a.h.d.a) glide.r_.a.h.a.a().b(glide.r_.a.h.d.a_.class)).q(ptVipBean).f(k()), new a());
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("AI悬浮题词需要开启以下权限");
        this.e.setIvBg(2131099961);
        this.e.f(8);
    }
}
