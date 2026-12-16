package com.luxin.yichuang.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.AddressInfoBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class AddressAdapter extends BaseRecyclerAdapter<AddressInfoBean> {
    public boolean a;

    public AddressAdapter(@Nullable List<AddressInfoBean> list) {
        super(R.layout.item_address, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, AddressInfoBean addressInfoBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_user_and_phone);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_default_use);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_detailed_address);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_check_default);
        View view = baseViewHolder.getView(2131365774);
        View view2 = baseViewHolder.getView(R.id.ll_bottom);
        textView.setText("收货人：" + addressInfoBean.getName() + "  " + addressInfoBean.getPhone());
        textView2.setVisibility(8);
        if (this.a) {
            view.setVisibility(8);
            view2.setVisibility(8);
        }
        imageView.setImageResource(2131231241);
        if (addressInfoBean.getStatus() == 0) {
            textView2.setVisibility(0);
            imageView.setImageResource(2131231240);
        }
        textView3.setText(addressInfoBean.getPcc() + addressInfoBean.getAddress());
    }

    public void b(boolean z) {
        this.a = z;
    }
}
