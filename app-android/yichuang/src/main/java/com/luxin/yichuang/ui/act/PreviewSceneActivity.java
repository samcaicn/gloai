package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.load.DecodeFormat;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;
import com.six.common.base.BaseActivity;
import glide.g_.a.n.h.h;
import glide.w_.a.m.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewSceneActivity extends BaseActivity {

    @BindView(R.id.rl_top)
    public RelativeLayout RlTop;

    @BindView(R.id.fl_material_img)
    public FrameLayout flMaterialImg;
    public String g;
    public String h;
    public String i;

    @BindView(R.id.iv_material_details)
    public ImageView ivMaterialDetails;

    @BindView(R.id.iv_material_foreground)
    public ImageView ivMaterialForeground;
    public boolean j = true;
    public int k = 2000;
    public final Runnable l = new a();

    @BindView(R.id.tv_show_or_hide_foreground)
    public TextView tvShowOrHideForeground;

    @BindView(R.id.videoPlayView)
    public VideoPlayView2 videoPlayView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewSceneActivity.this.I();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements VideoPlayView2.l {
        public b() {
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.l
        public void a() {
            PreviewSceneActivity.this.videoPlayView.setVisibility(0);
            if (!TextUtils.isEmpty(PreviewSceneActivity.this.h)) {
                PreviewSceneActivity previewSceneActivity = PreviewSceneActivity.this;
                previewSceneActivity.videoPlayView.setVideoForegroundPath(previewSceneActivity.h);
            }
            PreviewSceneActivity.this.J(2000);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements VideoPlayView2.n {
        public c() {
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.n
        public void a() {
            PreviewSceneActivity previewSceneActivity = PreviewSceneActivity.this;
            VideoPlayView2 videoPlayView2 = previewSceneActivity.videoPlayView;
            if (videoPlayView2 != null) {
                videoPlayView2.D(previewSceneActivity.g);
                PreviewSceneActivity.this.videoPlayView.setLlBtnBottomMargin(0);
                PreviewSceneActivity.this.videoPlayView.setNoAutoHide(true);
                PreviewSceneActivity.this.videoPlayView.r();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends h<Drawable> {
        public d() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Drawable drawable, @Nullable glide.g_.a.n.i.b<? super Drawable> bVar) {
            PreviewSceneActivity.this.ivMaterialDetails.setImageDrawable(drawable);
            PreviewSceneActivity.this.J(1000);
            PreviewSceneActivity.this.flMaterialImg.setVisibility(0);
            if (TextUtils.isEmpty(PreviewSceneActivity.this.h)) {
                return;
            }
            PreviewSceneActivity previewSceneActivity = PreviewSceneActivity.this;
            previewSceneActivity.l();
            glide.g_.a.b.w(previewSceneActivity).t(PreviewSceneActivity.this.h).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(PreviewSceneActivity.this.ivMaterialForeground);
        }
    }

    public static void L(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) PreviewSceneActivity.class);
        intent.putExtra("bgPath", str);
        intent.putExtra("forePath", str2);
        context.startActivity(intent);
    }

    public final void I() {
        m().removeCallbacks(this.l);
        if (this.RlTop.getVisibility() == 0) {
            this.RlTop.setVisibility(8);
            this.videoPlayView.setLlBtnHideOrShow(8);
            m().postDelayed(this.l, this.k);
        } else if (this.RlTop.getVisibility() == 8) {
            this.RlTop.setVisibility(0);
            this.videoPlayView.setLlBtnHideOrShow(0);
        }
    }

    public void J(int i) {
        this.k = i;
        m().removeCallbacks(this.l);
        m().postDelayed(this.l, this.k);
    }

    public final void K(int i, TextView textView) {
        Drawable drawable = getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, null, null);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_preview_scene;
    }

    @OnClick({R.id.tv_show_or_hide_foreground, R.id.rl_root_view})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363886) {
            I();
            return;
        }
        if (id != 2131365376) {
            return;
        }
        if (this.j) {
            K(R.drawable.icon_hide_foreground, this.tvShowOrHideForeground);
            this.videoPlayView.getIvVideoForeground().setVisibility(8);
            this.ivMaterialForeground.setVisibility(8);
            this.j = false;
            return;
        }
        K(R.drawable.icon_show_foreground, this.tvShowOrHideForeground);
        this.videoPlayView.getIvVideoForeground().setVisibility(0);
        this.ivMaterialForeground.setVisibility(0);
        this.j = true;
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        m().removeCallbacks(this.l);
        super.onDestroy();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        this.videoPlayView.v();
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
        A();
        if (TextUtils.isEmpty(this.i)) {
            this.e.setTitle("预览", 2131099969);
        } else {
            this.e.setTitle(this.i, 2131099969);
        }
        this.e.setIvBg(2131099961);
        this.e.f(8);
        this.e.e();
        this.e.setBackRes(2131231222);
        this.RlTop.setVisibility(8);
        this.videoPlayView.setVisibility(8);
        this.flMaterialImg.setVisibility(8);
        if (e.v(this.g)) {
            this.videoPlayView.setILoadCompleteCallback(new b());
            this.videoPlayView.setOnMediaPlayerInitCallBack(new c());
        } else {
            l();
            glide.g_.a.b.w(this).t(this.g).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).k(DecodeFormat.PREFER_RGB_565).x0(new d());
        }
        if (TextUtils.isEmpty(this.h)) {
            return;
        }
        this.tvShowOrHideForeground.setVisibility(0);
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.g = intent.getStringExtra("bgPath");
        this.h = intent.getStringExtra("forePath");
        this.i = intent.getStringExtra("title");
    }
}
