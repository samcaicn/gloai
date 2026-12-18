package com.luxin.yichuang.adapter;

import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import com.six.common.photos.PhotoBean;
import glide.g_.a.n.e;
import glide.g_.a.n.h.h;
import glide.g_.a.n.i.b;
import glide.w_.a.m.j;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PhoneListAdapter extends BaseRecyclerAdapter<PhotoBean> {
    public String a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends h<Bitmap> {
        public final /* synthetic */ ImageView d;

        public a(PhoneListAdapter phoneListAdapter, ImageView imageView) {
            this.d = imageView;
        }

        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void b(@NonNull Bitmap bitmap, @Nullable b<? super Bitmap> bVar) {
            this.d.setImageBitmap(bitmap);
        }
    }

    public PhoneListAdapter(@Nullable List<PhotoBean> list) {
        super(R.layout.item_phone_list, list);
        this.a = "";
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PhotoBean photoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(2131362730);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_video_time);
        e Y = new e().Y(Integer.MIN_VALUE, Integer.MIN_VALUE);
        glide.g_.a.e i = glide.g_.a.b.u(getContext()).i();
        i.G0(photoBean.b);
        i.q0(Y).x0(new a(this, imageView));
        if (glide.w_.a.m.e.v(photoBean.b)) {
            textView.setVisibility(0);
            MediaPlayer mediaPlayer = new MediaPlayer();
            try {
                mediaPlayer.setDataSource(new File(photoBean.b).getPath());
                mediaPlayer.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            textView.setText(j.j(mediaPlayer.getDuration()));
        } else {
            textView.setVisibility(8);
        }
        if (TextUtils.equals(this.a, photoBean.a)) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
    }

    public void b(String str) {
        this.a = str;
        notifyDataSetChanged();
    }
}
