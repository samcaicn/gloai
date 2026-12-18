package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TkmBean;
import com.six.common.base.BaseActivity;
import glide.g_.a.n.e;
import glide.r_.a.p.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TkmActivity extends BaseActivity {
    public glide.w_.a.g.c g;
    public String h;
    public List<TkmBean> i = new ArrayList();

    @BindView(R.id.iv_dls_qr_code)
    public ImageView ivDlsQrCode;

    @BindView(R.id.iv_gf_qr_code)
    public ImageView ivGfQrCode;
    public String j;
    public String k;
    public String l;

    @BindView(R.id.ll_dls)
    public LinearLayout llDls;

    @BindView(R.id.ll_gf)
    public LinearLayout llGf;

    @BindView(R.id.ll_qr_code_dls)
    public LinearLayout llQrCodeDls;

    @BindView(R.id.ll_qr_code_gf)
    public LinearLayout llQrCodeGf;
    public String m;

    @BindView(R.id.tv_dls_title)
    public TextView tvDlsTitle;

    @BindView(R.id.tv_gf_tkm_title)
    public TextView tvGfTkmTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<TkmBean>> {
        public a(TkmActivity tkmActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e i = new e().Z(2131232369).i(2131232369);
            if (!TextUtils.isEmpty(TkmActivity.this.l)) {
                TkmActivity tkmActivity = TkmActivity.this;
                tkmActivity.l();
                glide.g_.a.b.w(tkmActivity).t(TkmActivity.this.l).q0(i).A0(TkmActivity.this.ivDlsQrCode);
            }
            if (TextUtils.isEmpty(TkmActivity.this.m)) {
                return;
            }
            TkmActivity tkmActivity2 = TkmActivity.this;
            tkmActivity2.l();
            glide.g_.a.b.w(tkmActivity2).t(TkmActivity.this.m).q0(i).A0(TkmActivity.this.ivGfQrCode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.w_.a.g.e {
        public final /* synthetic */ int a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements m.b {
            public a(c cVar) {
            }

            @Override // glide.r_.a.p.m.b
            public void a(boolean z) {
                if (z) {
                    glide.w_.a.m.b.f("听课码海报保存成功！");
                } else {
                    glide.w_.a.m.b.f("听课码海报保存失败！");
                }
            }
        }

        public c(int i) {
            this.a = i;
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.TkmActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            String str = this.a == 1 ? TkmActivity.this.m : TkmActivity.this.l;
            StringBuilder sb = new StringBuilder();
            sb.append(glide.w_.a.m.e.i());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(glide.w_.a.m.c.m());
            sb.append(str2);
            sb.append("听课码");
            sb.append(str2);
            sb.append(System.currentTimeMillis());
            sb.append(".jpg");
            String sb2 = sb.toString();
            var r2 = TkmActivity.this;
            r2.l();
            m.c(r2, str, sb2, new a(this));
        }
    }

    public static void I(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) TkmActivity.class);
        intent.putExtra("myTkmJson", str);
        context.startActivity(intent);
    }

    public final void H(int i) {
        this.g.b(new c(i), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_tkm;
    }

    @OnClick({R.id.tv_save_dls_tkm, R.id.tv_copy_dls_tkm, R.id.tv_save_gf_tkm, R.id.tv_copy_gf_tkm})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.tv_copy_dls_tkm /* 2131364637 */:
                if (TextUtils.isEmpty(this.j)) {
                    return;
                }
                glide.w_.a.m.c.b(this.j);
                return;
            case R.id.tv_copy_gf_tkm /* 2131364638 */:
                if (TextUtils.isEmpty(this.k)) {
                    return;
                }
                glide.w_.a.m.c.b(this.k);
                return;
            case R.id.tv_save_dls_tkm /* 2131365283 */:
                if (TextUtils.isEmpty(this.l)) {
                    return;
                }
                H(2);
                return;
            case R.id.tv_save_gf_tkm /* 2131365284 */:
                if (TextUtils.isEmpty(this.m)) {
                    return;
                }
                H(1);
                return;
            default:
                return;
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        l();
        this.g = new glide.w_.a.g.c(this);
        m().postDelayed(new b(), 100L);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        A();
        this.e.setTitle("我的学员听课码", 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.llDls.setVisibility(8);
        this.llGf.setVisibility(8);
        for (TkmBean tkmBean : this.i) {
            if (tkmBean.getType() == 1) {
                this.llGf.setVisibility(0);
                this.k = tkmBean.getTingkeUrl();
                this.m = tkmBean.getHaibao();
                this.tvGfTkmTitle.setText("我的学员【易创官方】听课码");
            }
            if (tkmBean.getType() == 2) {
                this.llDls.setVisibility(0);
                this.j = tkmBean.getTingkeUrl();
                this.l = tkmBean.getHaibao();
                this.tvDlsTitle.setText("我的学员【" + tkmBean.getAgentName() + "】听课码");
            }
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        String stringExtra = intent.getStringExtra("myTkmJson");
        this.h = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        List list = (List) new Gson().fromJson(this.h, new a(this).getType());
        this.i.clear();
        this.i.addAll(list);
    }
}
