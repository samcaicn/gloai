package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.UseCjDetailBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseCjAlAdapter extends BaseRecyclerAdapter<UseCjDetailBean.HomePageFile> {
    public UseCjAlAdapter(@Nullable List<UseCjDetailBean.HomePageFile> list) {
        super(R.layout.item_use_cj_al, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, UseCjDetailBean.HomePageFile homePageFile) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_video_type);
        if (!TextUtils.isEmpty(homePageFile.getUrl())) {
            b.u(getContext()).t(homePageFile.getUrl()).Z(2131232369).i(2131232369).A0(imageView);
        }
        imageView2.setVisibility(8);
        if (homePageFile.getType() == 2) {
            imageView2.setVisibility(0);
        }
    }
}
