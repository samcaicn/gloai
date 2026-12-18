package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MainNoticeBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoticeNewAdapter extends BaseRecyclerAdapter<MainNoticeBean> {
    public int a;

    public NoticeNewAdapter(@Nullable List<MainNoticeBean> list, int i) {
        super(R.layout.item_notice_new, list);
        this.a = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MainNoticeBean mainNoticeBean) {
        TextView textView = (TextView) baseViewHolder.getView(2131365531);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_content);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_content);
        textView2.setVisibility(8);
        imageView.setVisibility(8);
        textView.setText(mainNoticeBean.getTitle());
        if (mainNoticeBean.getType() == 1) {
            if (this.a == 1) {
                textView2.setMaxHeight(c.i(100.0f));
            }
            textView2.setVisibility(0);
            textView2.setText(mainNoticeBean.getContent());
        }
        if (mainNoticeBean.getType() == 2) {
            if (this.a == 1) {
                textView.setVisibility(8);
            }
            imageView.setVisibility(0);
            b.u(getContext()).t(mainNoticeBean.getContent()).A0(imageView);
        }
    }
}
