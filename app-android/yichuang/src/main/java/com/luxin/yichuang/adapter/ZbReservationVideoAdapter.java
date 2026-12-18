package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationVideoAdapter extends BaseRecyclerAdapter<String> {
    public ZbReservationVideoAdapter(int i, @Nullable List<String> list) {
        super(i, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_video_type);
        if (!TextUtils.isEmpty(str)) {
            b.u(getContext()).t(str).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        }
        imageView2.setVisibility(8);
        if (glide.w_.a.m.e.v(str)) {
            imageView2.setVisibility(0);
        }
    }
}
