package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TdzInfoBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.j.k.h;
import glide.w_.a.m.a;
import glide.w_.a.m.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdzAdapter extends BaseRecyclerAdapter<TdzInfoBean> {
    public TdzAdapter(@Nullable List<TdzInfoBean> list) {
        super(R.layout.item_tdz, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TdzInfoBean tdzInfoBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tdz_tx);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_yet_buy);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_ls);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tdz_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_zt_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_fc1);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_video_type1);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_fc2);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_video_type2);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_have_fc);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_no_fc);
        StringBuilder sb = new StringBuilder();
        sb.append("bean.getTouXiang():");
        sb.append(tdzInfoBean == null);
        a.b("aaat", sb.toString());
        if (tdzInfoBean == null) {
            return;
        }
        b.u(getContext()).t(tdzInfoBean.getTouXiang()).Z(R.drawable.icon_default_user_head).i(R.drawable.icon_default_user_head).A0(imageView);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        if (TextUtils.equals(glide.w_.a.b.b.j().getUpUserId(), String.valueOf(tdzInfoBean.getUserId()))) {
            textView2.setVisibility(0);
        } else if (tdzInfoBean.getPayState() > 0) {
            textView.setVisibility(0);
        }
        textView3.setText(tdzInfoBean.getNickName());
        textView4.setText(String.valueOf(tdzInfoBean.getCount()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageView2);
        arrayList.add(imageView4);
        imageView2.setVisibility(0);
        imageView4.setVisibility(0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(imageView3);
        arrayList2.add(imageView5);
        imageView3.setVisibility(8);
        imageView5.setVisibility(8);
        linearLayout.setVisibility(8);
        linearLayout2.setVisibility(8);
        ArrayList arrayList3 = new ArrayList();
        for (TdzInfoBean.FilesDTO filesDTO : tdzInfoBean.getFiles()) {
            if (TextUtils.isEmpty(filesDTO.getReason())) {
                arrayList3.add(filesDTO);
            }
        }
        if (arrayList3.size() == 0) {
            linearLayout2.setVisibility(0);
        } else {
            linearLayout.setVisibility(0);
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList3.size() > i) {
                TdzInfoBean.FilesDTO filesDTO2 = (TdzInfoBean.FilesDTO) arrayList3.get(i);
                if (filesDTO2.getType() == 2) {
                    ((ImageView) arrayList2.get(i)).setVisibility(0);
                }
                String url = filesDTO2.getUrl();
                if (e.v(url)) {
                    glide.g_.a.e i2 = b.u(getContext()).i();
                    i2.G0(url);
                    i2.q0(new glide.g_.a.n.e().l(0L).g(h.c).Y(400, 400).Z(2131232369).i(2131232369)).a0(Priority.LOW).A0((ImageView) arrayList.get(i));
                } else {
                    b.u(getContext()).t(url).Z(2131232369).i(2131232369).A0((ImageView) arrayList.get(i));
                }
            } else {
                ((ImageView) arrayList.get(i)).setVisibility(8);
            }
        }
    }
}
