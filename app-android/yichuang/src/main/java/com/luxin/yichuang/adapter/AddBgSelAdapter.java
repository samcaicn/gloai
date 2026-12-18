package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddBgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.r_.a.n.c;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddBgSelAdapter extends BaseRecyclerAdapter<AddBgBean> {
    public AddBgSelAdapter(@Nullable List<AddBgBean> list) {
        super(R.layout.item_add_bg_sel, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, AddBgBean addBgBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(2131362642);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_num);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_name);
        textView.setText(c.k(addBgBean));
        String addBgOrQgLocalPath = addBgBean.getAddBgOrQgLocalPath();
        if (TextUtils.isEmpty(addBgOrQgLocalPath)) {
            addBgOrQgLocalPath = addBgBean.getAddBgOrQgDownloadPath();
        } else {
            File file = new File(addBgOrQgLocalPath);
            if (!file.exists() || file.length() <= 0) {
                addBgOrQgLocalPath = addBgBean.getAddBgOrQgDownloadPath();
            }
        }
        e Z = b.u(getContext()).i().Z(2131232369);
        Z.G0(addBgOrQgLocalPath);
        Z.A0(imageView);
        textView2.setText(addBgBean.getBgOrQgName());
    }
}
