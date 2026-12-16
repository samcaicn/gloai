package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.ZbReservationBean;
import com.six.common.base.BaseRecyclerAdapter;
import f.g.a.b;
import f.g.a.n.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZbReservationAdapter extends BaseRecyclerAdapter<ZbReservationBean> {
    public ZbReservationAdapter(@Nullable List<ZbReservationBean> list) {
        super(R.layout.item_zb_reservation, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, ZbReservationBean zbReservationBean) {
        View view = baseViewHolder.getView(2131365774);
        View view2 = baseViewHolder.getView(R.id.view_line2);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_zb_time);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_zb_cover);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_zb_teacher);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_zb_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_zb_content);
        view.setVisibility(0);
        view2.setVisibility(0);
        if (baseViewHolder.getAdapterPosition() == 0) {
            view.setVisibility(4);
        }
        if (baseViewHolder.getAdapterPosition() == getItemCount() - 1) {
            view2.setVisibility(8);
        }
        textView.setText("直播时间：" + zbReservationBean.getDate() + " " + zbReservationBean.getTimeStart() + "-" + zbReservationBean.getTimeEnd());
        if (!TextUtils.isEmpty(zbReservationBean.getSuoluetu())) {
            b.u(getContext()).t(zbReservationBean.getSuoluetu()).q0(new e().Z(2131232369).i(2131232369)).A0(imageView);
        }
        textView2.setText("讲师：" + zbReservationBean.getJiangshi());
        textView3.setText(zbReservationBean.getTitle());
        textView4.setText(zbReservationBean.getContent());
    }
}
