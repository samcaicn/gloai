package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.HomeRvHelpBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomeRvHelpAdapter extends BaseRecyclerAdapter<HomeRvHelpBean> {
    public HomeRvHelpAdapter(@Nullable List<HomeRvHelpBean> list) {
        super(R.layout.item_home_rv_help, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, HomeRvHelpBean homeRvHelpBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_help_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_help_title);
        View view = baseViewHolder.getView(2131365774);
        if (baseViewHolder.getAdapterPosition() == getData().size() - 1) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
        textView.setText(homeRvHelpBean.getHelpTitle());
        imageView.setImageResource(homeRvHelpBean.getHelpCoverId());
    }
}
