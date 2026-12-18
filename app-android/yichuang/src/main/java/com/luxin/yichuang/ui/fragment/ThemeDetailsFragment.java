package com.luxin.yichuang.ui.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.ui.act.MaterialThemeActivity;
import com.luxin.yichuang.view.VideoPlayView2;
import com.luxin.yichuang.view.imgvideobanner.MyImgVideoBannerView;
import com.six.common.base.BaseFragment;
import glide.g_.a.n.h.h;
import glide.t_.a.f;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ThemeDetailsFragment extends BaseFragment {
    public MaterialHotListBean.HotListBean g;
    public String h = "";
    public MaterialThemeActivity i;

    @BindView(R.id.iv_material_details)
    public ImageView ivMaterialDetails;

    @BindView(R.id.iv_material_foreground)
    public ImageView ivMaterialForeground;

    @BindView(R.id.myImgVideoBannerView)
    public MyImgVideoBannerView myImgVideoBannerView;

    @BindView(R.id.videoPlayView)
    public VideoPlayView2 videoPlayView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VideoPlayView2.l {
        public a() {
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.l
        public void a() {
            if (!TextUtils.isEmpty(ThemeDetailsFragment.this.g.getForePic())) {
                ThemeDetailsFragment themeDetailsFragment = ThemeDetailsFragment.this;
                themeDetailsFragment.videoPlayView.setVideoForegroundPath(themeDetailsFragment.g.getForePic());
            }
            ThemeDetailsFragment.this.videoPlayView.setVisibility(0);
            if (ThemeDetailsFragment.this.i != null) {
                ThemeDetailsFragment.this.i.F0(2000);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends h<Drawable> {
        public b() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Drawable drawable, @Nullable glide.g_.a.n.i.b<? super Drawable> bVar) {
            ImageView imageView = ThemeDetailsFragment.this.ivMaterialDetails;
            if (imageView == null) {
                return;
            }
            imageView.setImageDrawable(drawable);
            ThemeDetailsFragment.this.ivMaterialDetails.setVisibility(0);
            if (ThemeDetailsFragment.this.i != null) {
                ThemeDetailsFragment.this.i.F0(1000);
            }
            if (TextUtils.isEmpty(ThemeDetailsFragment.this.g.getForePic())) {
                return;
            }
            glide.g_.a.b.w(ThemeDetailsFragment.this.e()).t(ThemeDetailsFragment.this.g.getForePic()).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(ThemeDetailsFragment.this.ivMaterialForeground);
        }
    }

    public static ThemeDetailsFragment t(MaterialHotListBean.HotListBean hotListBean) {
        ThemeDetailsFragment themeDetailsFragment = new ThemeDetailsFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("hotListBean", hotListBean);
        themeDetailsFragment.setArguments(bundle);
        return themeDetailsFragment;
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_theme_page;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.h = ((MaterialThemeActivity) e()).C0();
        this.myImgVideoBannerView.j();
        this.myImgVideoBannerView.getLayoutParams().height = (int) (c.y() * 0.625f);
        this.myImgVideoBannerView.k(false);
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = (MaterialHotListBean.HotListBean) bundle.getParcelable("hotListBean");
    }

    @OnClick({R.id.rl_root_view})
    public void onClick() {
        MaterialThemeActivity materialThemeActivity = this.i;
        if (materialThemeActivity != null) {
            materialThemeActivity.E0();
        }
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        glide.b("onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        glide.b("onDestroyView");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onPause() {
        super.onPause();
        this.videoPlayView.v();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        glide.b("onResume");
        this.i = (MaterialThemeActivity) e();
        u();
    }

    public VideoPlayView2 q() {
        return this.videoPlayView;
    }

    public void r(boolean z) {
        VideoPlayView2 videoPlayView2 = this.videoPlayView;
        if (videoPlayView2 == null) {
            return;
        }
        videoPlayView2.C(z);
        this.myImgVideoBannerView.setVisibility(z ? 0 : 8);
        if (z) {
            this.videoPlayView.getIvVideoForeground().setVisibility(0);
            this.ivMaterialForeground.setVisibility(0);
        } else {
            this.videoPlayView.getIvVideoForeground().setVisibility(8);
            this.ivMaterialForeground.setVisibility(8);
        }
    }

    public final void s(String str) {
        glide.g_.a.b.w(e()).t(str).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).x0(new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u() {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.ui.fragment.ThemeDetailsFragment.u():void");
    }
}
