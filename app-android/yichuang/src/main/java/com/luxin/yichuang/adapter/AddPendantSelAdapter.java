package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddPendantBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddPendantSelAdapter extends BaseRecyclerAdapter<AddPendantBean> {
    public AddPendantSelAdapter(@Nullable List<AddPendantBean> list) {
        super(R.layout.item_add_bg_sel, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, AddPendantBean addPendantBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(2131362642);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_name);
        textView.setText(b.f(addPendantBean));
        String localPath = addPendantBean.getLocalPath();
        if (TextUtils.isEmpty(localPath) && addPendantBean.getListDTO() != null) {
            localPath = addPendantBean.getListDTO().getCoverUrl();
        }
        if (TextUtils.isEmpty(localPath) && addPendantBean.getPendantCustomEntity() != null) {
            localPath = addPendantBean.getPendantCustomEntity().getPendantBgPath();
            addPendantBean.getPendantCustomEntity().isSvga();
        }
        if (TextUtils.isEmpty(localPath) && !TextUtils.isEmpty(addPendantBean.getBuyGjUrl())) {
            localPath = addPendantBean.getBuyGjUrl();
        }
        if (!TextUtils.isEmpty(localPath)) {
            if (localPath.toLowerCase().endsWith(".svga")) {
                imageView.setImageResource(R.drawable.icon_svga_cover);
            } else {
                glide.g_.a.b.u(getContext()).t(localPath).A0(imageView);
            }
        }
        textView2.setText(addPendantBean.getPendantBeanName());
    }
}
