package com.six.common.photos;

import android.content.Context;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.six.common.R;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.w_.a.h.a;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AlbumItemsAdapter extends BaseRecyclerAdapter<a> {
    public AlbumItemsAdapter(@Nullable List<a> list, Context context) {
        super(R.layout.item_album, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, a aVar) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_album_cover);
        e i = b.u(getContext()).i();
        i.G0(aVar.a());
        i.A0(imageView);
        baseViewHolder.setText(R.id.tv_album_name, aVar.b());
        baseViewHolder.setText(R.id.tv_album_photos_count, aVar.c().size() + "");
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_selected);
        if (aVar.d()) {
            imageView2.setImageResource(R.drawable.icon_sound_effect_sel_1);
        } else {
            imageView2.setImageResource(R.drawable.icon_sound_effect_sel_0);
        }
    }
}
