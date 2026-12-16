package com.six.common.photos;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.six.common.R;
import com.six.common.base.BaseRecyclerAdapter;
import f.g.a.e;
import f.w.a.h.d;
import f.w.a.m.j;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhotosAdapter extends BaseRecyclerAdapter<PhotoBean> {
    public Context a;
    public c b;
    public int c;
    public boolean d;
    public boolean e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ PhotoBean a;

        public a(PhotoBean photoBean) {
            this.a = photoBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotosAdapter.this.b != null) {
                PhotosAdapter.this.b.a(PhotosAdapter.this.getItemPosition(this.a));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ PhotoBean a;
        public final /* synthetic */ TextView b;

        public b(PhotoBean photoBean, TextView textView) {
            this.a = photoBean;
            this.b = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PhotoBean photoBean = this.a;
            if (!photoBean.i) {
                if (PhotosAdapter.this.d) {
                    d.b();
                }
                if (d.c() >= PhotosAdapter.this.c) {
                    return;
                }
                d.a(this.a);
                this.b.setBackgroundResource(R.drawable.shape_photo_check_cir_1);
            } else {
                d.g(photoBean);
                this.b.setBackgroundResource(R.drawable.shape_photo_check_cir_1);
            }
            this.a.i = !r3.i;
            PhotosAdapter photosAdapter = PhotosAdapter.this;
            photosAdapter.notifyItemRangeChanged(0, photosAdapter.getData().size());
            if (PhotosAdapter.this.b != null) {
                PhotosAdapter.this.b.b("");
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(int i);

        void b(String str);
    }

    public PhotosAdapter(@Nullable List<PhotoBean> list, Context context, int i, boolean z) {
        super(R.layout.item_photo, list);
        this.a = context;
        this.c = i;
        this.e = z;
        if (i == 1) {
            this.d = true;
        }
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PhotoBean photoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_photo);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_type);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_time);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_file_name);
        baseViewHolder.getView(R.id.rl_selector);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_preview);
        e Z = f.g.a.b.u(this.a).i().Z(R.drawable.img_placeholder);
        Z.G0(photoBean.b);
        Z.A0(imageView);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_selector);
        boolean contains = photoBean.c.contains("video");
        boolean contains2 = photoBean.c.contains("image");
        if (contains) {
            imageView2.setImageResource(R.drawable.icon_photo_video);
            if (photoBean.g > 0) {
                textView.setVisibility(0);
                textView.setText(j.j(photoBean.g));
            }
        }
        if (contains2) {
            if (photoBean.b.toLowerCase().endsWith("gif")) {
                imageView2.setImageResource(R.drawable.icon_photo_img);
                textView.setVisibility(0);
                textView.setText("GIF");
            } else {
                imageView2.setImageResource(R.drawable.icon_photo_img);
                textView.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(photoBean.a)) {
            textView2.setText(photoBean.a);
        }
        textView4.setBackgroundResource(R.drawable.shape_photo_check_cir_0);
        textView4.setText("");
        Iterator<PhotoBean> it = d.d().iterator();
        while (it.hasNext()) {
            if (it.next().b.equals(photoBean.b)) {
                textView4.setBackgroundResource(R.drawable.shape_photo_check_cir_1);
                textView4.setText(d.e(photoBean));
                photoBean.i = true;
            } else if (this.d) {
                photoBean.i = false;
            }
        }
        textView3.setVisibility(8);
        if (this.e) {
            textView3.setVisibility(0);
        }
        textView3.setOnClickListener(new a(photoBean));
        imageView.setOnClickListener(new b(photoBean, textView4));
    }

    public void e(c cVar) {
        this.b = cVar;
    }
}
