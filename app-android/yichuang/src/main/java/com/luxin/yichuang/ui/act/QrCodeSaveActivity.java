package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindBitmap;
import butterknife.BindView;
import butterknife.OnClick;
import cn.sharesdk.wechat.friends.Wechat;
import com.luxin.yichuang.R;
import com.six.common.base.BaseActivity;
import com.six.common.bean.ShareInfoBean;
import com.six.common.bean.UserBean;
import com.six.common.pop.TipPop;
import glide.r_.a.p.c0;
import glide.w_.a.g.e;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class QrCodeSaveActivity extends BaseActivity {

    @BindView(R.id.fl_title)
    public FrameLayout flTitle;
    public String g;
    public String h;
    public glide.w_.a.g.c i;

    @BindView(R.id.iv_qr_code)
    public ImageView ivQrCode;

    @BindView(R.id.iv_user_head)
    public ImageView ivUserHead;

    @BindView(R.id.ll_btn)
    public LinearLayout llBtn;

    @BindView(R.id.ll_img)
    public LinearLayout llImg;

    @BindBitmap(R.drawable.icon_login_logo)
    public Bitmap qrcodeLogo;

    @BindView(R.id.tv_smfs)
    public TextView tvSmfs;

    @BindView(2131365531)
    public TextView tvTitle;

    @BindView(R.id.tv_user_name)
    public TextView tvUserName;

    @BindView(R.id.tv_yqm)
    public TextView tvYqm;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a implements glide.w_.a.i.b.a {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            BindWxValidateActivity.b0(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QrCodeSaveActivity.this.ivQrCode.setImageBitmap(glide.m_.c.n.a.b(QrCodeSaveActivity.this.h, QrCodeSaveActivity.this.ivQrCode.getWidth(), QrCodeSaveActivity.this.ivQrCode.getHeight(), QrCodeSaveActivity.this.qrcodeLogo));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends e {
        public c() {
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [android.content.Context, com.six.common.base.BaseActivity, com.luxin.yichuang.ui.act.QrCodeSaveActivity] */
        @Override // glide.w_.a.g.d
        public void c() {
            QrCodeSaveActivity.this.llBtn.setVisibility(4);
            QrCodeSaveActivity.this.tvSmfs.setVisibility(4);
            QrCodeSaveActivity.this.flTitle.setVisibility(4);
            if (!QrCodeSaveActivity.this.llImg.isDrawingCacheEnabled()) {
                QrCodeSaveActivity.this.llImg.setDrawingCacheEnabled(true);
            }
            QrCodeSaveActivity.this.llImg.buildDrawingCache();
            Bitmap drawingCache = QrCodeSaveActivity.this.llImg.getDrawingCache();
            StringBuilder sb = new StringBuilder();
            sb.append(glide.w_.a.m.e.i());
            String str = File.separator;
            sb.append(str);
            sb.append(glide.w_.a.m.c.m());
            sb.append(str);
            sb.append("易创推广二维码");
            sb.append(str);
            sb.append(System.currentTimeMillis());
            sb.append(".jpg");
            String sb2 = sb.toString();
            boolean M = glide.w_.a.m.c.M(drawingCache, sb2);
            var r2 = QrCodeSaveActivity.this;
            r2.l();
            glide.w_.a.m.e.B(r2, sb2);
            if (M) {
                glide.w_.a.m.b.f("二维码已保存到相册");
            } else {
                glide.w_.a.m.b.f("二维码保存失败");
            }
            QrCodeSaveActivity.this.llBtn.setVisibility(0);
            QrCodeSaveActivity.this.tvSmfs.setVisibility(0);
            QrCodeSaveActivity.this.flTitle.setVisibility(0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements glide.w_.a.i.b.a {
        public final /* synthetic */ String a;

        public d(QrCodeSaveActivity qrCodeSaveActivity, String str) {
            this.a = str;
        }

        @Override // glide.w_.a.i.b.a
        public void affirm() {
            glide.w_.a.m.c.b(this.a);
        }

        @Override // glide.w_.a.i.b.a
        public void cancel() {
        }
    }

    public static void G(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(glide.w_.a.b.b.j().getOpenid())) {
            Intent intent = new Intent(context, (Class<?>) QrCodeSaveActivity.class);
            intent.putExtra("title", str);
            intent.putExtra("url", str2);
            context.startActivity(intent);
            return;
        }
        TipPop tipPop = new TipPop(context);
        tipPop.l0("分享需要先绑定微信");
        tipPop.i0("去绑定");
        tipPop.p0(new a(context));
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_qr_code_save;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.ll_share, 2131364299, R.id.tv_copy_link})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363440) {
            ShareInfoBean shareInfoBean = new ShareInfoBean();
            shareInfoBean.setTitle("易创相机 轻创业注册邀请");
            shareInfoBean.setRemark("邀请你注册易创相机，开启轻创业之旅，娱乐与赚钱两不误！玩赚百变虚拟场景！");
            shareInfoBean.setUrl(this.h);
            shareInfoBean.setImageUrl("http://api.ycxj.top/yc/yclogo.png");
            c0.g(Wechat.NAME, shareInfoBean.getTitle(), shareInfoBean.getRemark(), shareInfoBean.getImageUrl(), shareInfoBean.getUrl(), 4);
            return;
        }
        if (id == 2131364299) {
            this.i.b(new c(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
            return;
        }
        if (id != 2131364639) {
            return;
        }
        String str = "邀请你注册易创相机，开启轻创业之旅，娱乐与赚钱两不误！玩赚百变虚拟场景！\n" + this.h;
        l();
        TipPop tipPop = new TipPop(this);
        tipPop.q0("邀请连接");
        tipPop.l0(str);
        tipPop.i0("复制连接");
        tipPop.p0(new d(this, str));
        tipPop.a0();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        l();
        this.i = new glide.w_.a.g.c(this);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("专属分享二维码", 2131099969);
        this.e.setIvBg(2131099961);
        this.e.f(8);
        A();
        this.tvTitle.setText(this.g);
        UserBean j = glide.w_.a.b.b.j();
        l();
        glide.g_.a.e i = glide.g_.a.b.w(this).i().Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head);
        i.G0(j.getHeadImage());
        i.A0(this.ivUserHead);
        this.tvUserName.setText(j.getName());
        this.tvYqm.setText(j.getDiscountCode());
        m().postDelayed(new b(), 100L);
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("title");
        this.h = intent.getStringExtra("url");
    }
}
