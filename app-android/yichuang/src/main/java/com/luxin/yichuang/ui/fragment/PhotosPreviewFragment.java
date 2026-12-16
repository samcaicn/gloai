package com.luxin.yichuang.ui.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.MaterialHotListBean;
import com.luxin.yichuang.ui.act.MaterialThemeActivity;
import com.luxin.yichuang.view.VideoPlayView2;
import com.six.common.base.BaseFragment;
import f.g.a.n.h.h;
import f.t.a.f;
import f.w.a.m.c;
import f.w.a.m.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosPreviewFragment extends BaseFragment {
    public MaterialHotListBean.HotListBean g;
    public String h = "";
    public MaterialThemeActivity i;

    @BindView(R.id.iv_photo_details)
    public ImageView ivPhotoDetails;

    @BindView(R.id.videoPlayView)
    public VideoPlayView2 videoPlayView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VideoPlayView2.l {
        public a() {
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.l
        public void a() {
            if (!TextUtils.isEmpty(PhotosPreviewFragment.this.g.getForePic())) {
                PhotosPreviewFragment photosPreviewFragment = PhotosPreviewFragment.this;
                photosPreviewFragment.videoPlayView.setVideoForegroundPath(photosPreviewFragment.g.getForePic());
            }
            PhotosPreviewFragment.this.videoPlayView.setVisibility(0);
            if (PhotosPreviewFragment.this.i != null) {
                PhotosPreviewFragment.this.i.F0(2000);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends h<Drawable> {
        public b() {
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Drawable drawable, @Nullable f.g.a.n.i.b<? super Drawable> bVar) {
            ImageView imageView = PhotosPreviewFragment.this.ivPhotoDetails;
            if (imageView == null) {
                return;
            }
            imageView.setImageDrawable(drawable);
            PhotosPreviewFragment.this.ivPhotoDetails.setVisibility(0);
            if (PhotosPreviewFragment.this.i != null) {
                PhotosPreviewFragment.this.i.F0(1000);
            }
        }
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_photo_preview;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        this.h = ((MaterialThemeActivity) e()).C0();
    }

    @Override // com.six.common.base.BaseFragment
    public void k(Bundle bundle) {
        super.k(bundle);
        this.g = (MaterialHotListBean.HotListBean) bundle.getParcelable("hotListBean");
    }

    @Override // com.six.common.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroy() {
        super.onDestroy();
        f.b("onDestroy");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onDestroyView() {
        super.onDestroyView();
        f.b("onDestroyView");
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onPause() {
        super.onPause();
        this.videoPlayView.v();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        f.b("onResume");
        this.i = (MaterialThemeActivity) e();
        q();
    }

    public final void p(String str) {
        f.g.a.b.w(e()).t(str).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).x0(new b());
    }

    public void q() {
        String picUrlTwo;
        boolean z;
        if (this.g == null) {
            return;
        }
        MaterialThemeActivity materialThemeActivity = this.i;
        if (materialThemeActivity != null) {
            materialThemeActivity.z0();
            this.i.N0();
        }
        this.videoPlayView.setLlBtnHideOrShow(8);
        if (e.q(this.h)) {
            picUrlTwo = this.h + this.g.getVideoUrl().substring(this.g.getVideoUrl().lastIndexOf("/"));
            z = true;
        } else {
            picUrlTwo = this.g.getPicUrlTwo();
            z = false;
        }
        f.b("path:" + picUrlTwo);
        this.ivPhotoDetails.setVisibility(8);
        this.videoPlayView.setVisibility(8);
        if (this.g.getType() == 2) {
            if (e.v(picUrlTwo)) {
                if (!z) {
                    picUrlTwo = MyApp.r().j(picUrlTwo);
                }
                this.videoPlayView.setILoadCompleteCallback(new a());
                this.videoPlayView.setLlBtnBottomMargin(c.i(185.0f));
                f.w.a.m.a.c("playUrl:" + picUrlTwo);
                this.videoPlayView.D(picUrlTwo);
                return;
            }
            p(picUrlTwo);
            return;
        }
        p(picUrlTwo);
    }
}
