package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import glide.g_.a.b;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatPendantLayersInnerAdapter extends BaseQuickAdapter<BgBean.RelevancePendantBean, BaseViewHolder> {
    public Context a;
    public long b;
    public String c;

    public FloatPendantLayersInnerAdapter(List<BgBean.RelevancePendantBean> list, Context context) {
        super(R.layout.item_float_pendant_layers_inner, list);
        this.b = -1L;
        this.c = "已选中";
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean.RelevancePendantBean relevancePendantBean) {
        if (relevancePendantBean.isSel()) {
            baseViewHolder.getAdapterPosition();
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            baseViewHolder.getView(R.id.v_select_no).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
            baseViewHolder.setText(R.id.tv_use, this.c);
        } else {
            if (this.b == relevancePendantBean.getPendantId()) {
                baseViewHolder.getView(R.id.iv_unuse).setVisibility(0);
            } else {
                baseViewHolder.getView(R.id.iv_unuse).setVisibility(8);
            }
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            baseViewHolder.getView(R.id.v_select_no).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
        }
        baseViewHolder.setText(R.id.tv_bottom_name, relevancePendantBean.getPendantName());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        if (relevancePendantBean.isSvga()) {
            if (!TextUtils.isEmpty(relevancePendantBean.getThumbnailUrl())) {
                b.u(this.a).t(relevancePendantBean.getThumbnailUrl()).A0(imageView);
            } else {
                imageView.setImageResource(R.drawable.icon_svga_cover);
            }
        } else {
            b.u(this.a).t(relevancePendantBean.getThumbnailUrl()).A0(imageView);
        }
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_effect_show_switch);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_effect_auto_play_switch);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_effect_sound_switch);
        if (relevancePendantBean.getPlayType() == 1) {
            imageView2.setImageResource(R.drawable.icon_pendant_show);
        } else if (relevancePendantBean.getPlayType() == 3) {
            imageView2.setImageResource(R.drawable.icon_pendant_hide);
        }
        if (relevancePendantBean.isAutoPlay()) {
            imageView3.setImageResource(R.drawable.icon_pendant_auto_cut);
        } else {
            imageView3.setImageResource(R.drawable.icon_pendant_manual_cut);
        }
        if (relevancePendantBean.isOpenVoice()) {
            imageView4.setImageResource(R.drawable.icon_pendant_voice_on);
        } else {
            imageView4.setImageResource(R.drawable.icon_pendant_voice_off);
        }
    }

    public void b(String str) {
        this.c = str;
    }
}
