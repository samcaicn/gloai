package com.luxin.yichuang.adapter;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.view.VideoPlayView2;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.photos.PhotoBean;
import glide.g_.a.n.h.h;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewAdapter extends BaseRecyclerAdapter<PhotoBean> {
    public VideoPlayView2 a;
    public e b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements VideoPlayView2.o {
        public a() {
        }

        @Override // com.luxin.yichuang.view.VideoPlayView2.o
        public void onClick() {
            if (PreviewAdapter.this.b != null) {
                PreviewAdapter.this.b.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ VideoPlayView2 a;
        public final /* synthetic */ PhotoBean b;

        public b(PreviewAdapter previewAdapter, VideoPlayView2 videoPlayView2, PhotoBean photoBean) {
            this.a = videoPlayView2;
            this.b = photoBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.D(this.b.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends h<Bitmap> {
        public final /* synthetic */ ImageView d;

        public c(PreviewAdapter previewAdapter, ImageView imageView) {
            this.d = imageView;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable glide.g_.a.n.i.b<? super Bitmap> bVar) {
            this.d.setImageBitmap(bitmap);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PreviewAdapter.this.b != null) {
                PreviewAdapter.this.b.a();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a();
    }

    public PreviewAdapter(@Nullable List<PhotoBean> list) {
        super(R.layout.item_preview, list);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PhotoBean photoBean) {
        glide.w_.a.m.a.b("aaa", "holder.getAdapterPosition():" + baseViewHolder.getAdapterPosition());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_videoPlayView);
        imageView.setVisibility(8);
        frameLayout.setVisibility(8);
        if (!glide.w_.a.m.e.v(photoBean.b)) {
            imageView.setVisibility(0);
            glide.g_.a.n.e Y = new glide.g_.a.n.e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
            glide.g_.a.e i = glide.g_.a.b.u(getContext()).i();
            i.G0(photoBean.b);
            i.q0(Y).x0(new c(this, imageView));
            imageView.setOnClickListener(new d());
            return;
        }
        frameLayout.removeAllViews();
        VideoPlayView2 videoPlayView2 = new VideoPlayView2(getContext());
        this.a = videoPlayView2;
        videoPlayView2.setAddBg(true);
        if (!TextUtils.isEmpty(photoBean.k)) {
            videoPlayView2.setCoverPath(photoBean.k);
        }
        videoPlayView2.setOnRootViewClickListener(new a());
        frameLayout.addView(videoPlayView2);
        frameLayout.setVisibility(0);
        frameLayout.postDelayed(new b(this, videoPlayView2, photoBean), 100L);
    }

    public void c() {
        VideoPlayView2 videoPlayView2 = this.a;
        if (videoPlayView2 != null) {
            videoPlayView2.v();
        }
    }

    public void d(e eVar) {
        this.b = eVar;
    }
}
