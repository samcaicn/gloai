package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.faceunity.fulivedemo.entity.MzTxBean;
import com.luxin.yichuang.R;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TxControllerAdapter extends BaseRecyclerAdapter<MzTxBean> {
    public String a;

    public TxControllerAdapter(@Nullable List<MzTxBean> list) {
        super(R.layout.item_tx_control, list);
    }

    public String getSelMzTxName() {
        return this.a;
    }

    public void setSelMzTxName(String str) {
        this.a = str;
        notifyDataSetChanged();
    }

    public void convert(BaseViewHolder baseViewHolder, MzTxBean mzTxBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.control_recycler_img);
        View view = baseViewHolder.getView(R.id.view_frame);
        TextView textView = (TextView) baseViewHolder.getView(R.id.control_recycler_text);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView.setImageResource(mzTxBean.getIconId());
        textView.setText(mzTxBean.getName());
        textView.setSelected(false);
        view.setVisibility(8);
        if (TextUtils.equals(this.a, mzTxBean.getName())) {
            view.setVisibility(0);
            textView.setSelected(true);
        }
        if (TextUtils.equals("无", mzTxBean.getName()) && TextUtils.isEmpty(this.a)) {
            view.setVisibility(0);
            textView.setSelected(true);
        }
        if (TextUtils.equals("花环", mzTxBean.getName())) {
            imageView2.setVisibility(8);
        } else {
            imageView2.setVisibility(0);
            if ("眼镜1_鳌拜_大发辫".contains(mzTxBean.getName())) {
                imageView2.setImageResource(R.drawable.icon_pt_vip_mark_tag);
            } else {
                imageView2.setImageResource(2131232048);
            }
        }
        if (TextUtils.equals("无", mzTxBean.getName())) {
            imageView2.setVisibility(8);
        }
    }
}
