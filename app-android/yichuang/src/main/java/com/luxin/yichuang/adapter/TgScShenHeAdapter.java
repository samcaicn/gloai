package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.TgScMainBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import glide.r_.a.a.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgScShenHeAdapter extends BaseRecyclerAdapter<TgScMainBean> {
    public boolean a;
    public List<c> b;

    public TgScShenHeAdapter(@Nullable List<TgScMainBean> list) {
        super(R.layout.item_tg_sc_shen_he, list);
        this.b = new ArrayList();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TgScMainBean tgScMainBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_tg_xg_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tg_type);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bean_id);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tg_state);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_tg_state);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_tg_sc_name);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_del_shen_he);
        e i = b.u(getContext()).i();
        i.G0(tgScMainBean.getCover());
        i.Z(2131232369).i(2131232369).A0(imageView);
        textView2.setText(tgScMainBean.getId() + "");
        int type = tgScMainBean.getType();
        if (type == 1) {
            textView.setText("场景组");
        } else if (type == 2) {
            textView.setText("场景");
        } else if (type == 3) {
            if (glide.w_.a.m.e.v(tgScMainBean.getUrl())) {
                textView.setText("视频挂件");
            } else {
                textView.setText("图片挂件");
            }
        }
        textView3.setText("未审核");
        frameLayout.setBackgroundColor(Color.parseColor("#FFB640"));
        textView5.setVisibility(8);
        if (this.a) {
            textView5.setVisibility(0);
            textView3.setText("已审核");
            frameLayout.setBackgroundColor(Color.parseColor("#349EFD"));
        } else {
            Iterator<c> it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().b() == tgScMainBean.getId()) {
                    textView3.setText("已审核");
                    frameLayout.setBackgroundColor(Color.parseColor("#349EFD"));
                    break;
                }
            }
        }
        textView4.setText(tgScMainBean.getName());
    }

    public void b(boolean z) {
        this.a = z;
    }

    public void c(List<c> list) {
        this.b.clear();
        this.b.addAll(list);
    }
}
