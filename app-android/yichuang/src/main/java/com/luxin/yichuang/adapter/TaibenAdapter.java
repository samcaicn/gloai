package com.luxin.yichuang.adapter;

import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.i.e;
import glide.w_.a.m.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenAdapter extends BaseRecyclerAdapter<LiveTaibenBean> implements e {
    public boolean a;
    public int b;

    public TaibenAdapter(int i, @Nullable List<LiveTaibenBean> list) {
        super(i == 1 ? R.layout.item_taiben_custom : R.layout.item_taiben, list);
        this.a = true;
        this.b = i;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveTaibenBean liveTaibenBean) {
        if (this.b == 1) {
            TextView textView = (TextView) baseViewHolder.getView(R.id.tv_edt_tc);
            TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_del_tc);
            RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_more_set);
            TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_start_tc);
            relativeLayout.setVisibility(this.a ? 0 : 8);
            if (liveTaibenBean.isSelect()) {
                baseViewHolder.getView(R.id.iv_taiben_unselect).setBackgroundResource(R.drawable.icon_taiben_select);
            } else {
                baseViewHolder.getView(R.id.iv_taiben_unselect).setBackgroundResource(R.drawable.icon_taiben_unselect);
            }
            baseViewHolder.setText(2131365518, j.a(liveTaibenBean.getCreateDate() + ""));
            textView2.setVisibility(0);
            if (liveTaibenBean.getStatus() == 3) {
                textView3.setText("提词体验");
                textView2.setVisibility(8);
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView3.setText("开始提词");
            }
        }
        baseViewHolder.getView(R.id.tv_type).setVisibility(8);
        if (liveTaibenBean.getStatus() == 3) {
            baseViewHolder.getView(R.id.tv_type).setVisibility(0);
        }
        baseViewHolder.setText(2131365531, liveTaibenBean.getTitle());
        if (liveTaibenBean.getScriptList().size() > 0) {
            baseViewHolder.setText(R.id.tv_content, liveTaibenBean.getScriptList().get(0).getContent());
        }
    }

    public void b(boolean z) {
        this.a = z;
        notifyDataSetChanged();
    }
}
