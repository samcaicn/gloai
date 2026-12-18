package com.luxin.yichuang.adapter;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.photos.PhotoBean;
import glide.g_.a.n.e;
import glide.g_.a.n.h.h;
import glide.g_.a.n.i.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PreviewBottomAdapter extends BaseRecyclerAdapter<PhotoBean> {
    public int a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends h<Bitmap> {
        public final /* synthetic */ ImageView d;

        public a(PreviewBottomAdapter previewBottomAdapter, ImageView imageView) {
            this.d = imageView;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable b<? super Bitmap> bVar) {
            this.d.setImageBitmap(bitmap);
        }
    }

    public PreviewBottomAdapter(@Nullable List<PhotoBean> list) {
        super(R.layout.item_preview_bottom, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PhotoBean photoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        View view = baseViewHolder.getView(R.id.view_select);
        e Y = new e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
        glide.g_.a.e i = glide.g_.a.b.u(getContext()).i();
        i.G0(photoBean.b);
        i.q0(Y).x0(new a(this, imageView));
        view.setVisibility(8);
        if (this.a == baseViewHolder.getAdapterPosition()) {
            view.setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
        notifyDataSetChanged();
    }
}
