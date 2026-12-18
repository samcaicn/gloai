package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantControlAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public PendantControlAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_pendant_control, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        int i;
        int i2;
        int i3;
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_tier_portrait);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_portrait);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.rl_tier_pendant);
        RelativeLayout relativeLayout2 = (RelativeLayout) baseViewHolder.getView(R.id.rl_pendant_root);
        LinearLayout linearLayout2 = (LinearLayout) baseViewHolder.getView(R.id.ll_qh);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_yet_relevance);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_pendant);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_pendant_type);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_pendant_name);
        TextView textView4 = (TextView) baseViewHolder.getView(R.id.tv_relevance_num);
        TextView textView5 = (TextView) baseViewHolder.getView(R.id.tv_pendant_last);
        TextView textView6 = (TextView) baseViewHolder.getView(R.id.tv_pendant_next);
        View view = baseViewHolder.getView(R.id.view_sel);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_no_sel);
        TextView textView7 = (TextView) baseViewHolder.getView(R.id.tv_pendant_img_or_video);
        TextView textView8 = (TextView) baseViewHolder.getView(R.id.tv_pendant_video_time);
        LinearLayout linearLayout3 = (LinearLayout) baseViewHolder.getView(R.id.ll_pendant_show_hide);
        TextView textView9 = (TextView) baseViewHolder.getView(R.id.tv_pendant_add);
        TextView textView10 = (TextView) baseViewHolder.getView(R.id.tv_pendant_show_hide);
        TextView textView11 = (TextView) baseViewHolder.getView(R.id.tv_pendant_setting);
        TextView textView12 = (TextView) baseViewHolder.getView(R.id.tv_num_size);
        TextView textView13 = (TextView) baseViewHolder.getView(R.id.tv_ty);
        View view2 = baseViewHolder.getView(R.id.view_no_permission);
        relativeLayout.setVisibility(8);
        String tierName = pendantTierBean.getTierName();
        linearLayout.setVisibility(8);
        textView12.setVisibility(8);
        if (TextUtils.equals(tierName, "P")) {
            relativeLayout.setVisibility(0);
            textView.setText(d0.a(tierName) + "-人像");
        } else {
            linearLayout.setVisibility(0);
            textView2.setText(d0.a(pendantTierBean.getTierName()));
            textView13.setVisibility(8);
            view2.setVisibility(8);
            if (!b.y() && pendantTierBean.isPendant()) {
                textView13.setVisibility(0);
                if (b.f416f) {
                    textView13.setText("限时体验");
                } else {
                    textView13.setText("体验已经过期");
                    view2.setVisibility(0);
                }
            }
        }
        if (linearLayout.getVisibility() == 0) {
            frameLayout.setVisibility(4);
            textView8.setVisibility(8);
            linearLayout3.setVisibility(8);
            textView9.setVisibility(8);
            imageView.setVisibility(8);
            textView4.setVisibility(8);
            textView5.setVisibility(8);
            textView6.setVisibility(8);
            imageView3.setVisibility(8);
            imageView4.setVisibility(8);
            view.setVisibility(8);
            textView7.setVisibility(8);
            textView11.setVisibility(8);
            if (pendantTierBean.getRelevancePedantList().size() > 0) {
                imageView.setVisibility(0);
            }
            relativeLayout2.getLayoutParams().height = c.i(50.0f);
            linearLayout2.setVisibility(8);
            PendantCustomEntity usePendantCustomEntity = pendantTierBean.getUsePendantCustomEntity();
            if (usePendantCustomEntity != null) {
                relativeLayout2.getLayoutParams().height = c.i(86.0f);
                linearLayout2.setVisibility(0);
                frameLayout.setVisibility(0);
                linearLayout3.setVisibility(0);
                if (TextUtils.isEmpty(usePendantCustomEntity.getCoverUrl())) {
                    usePendantCustomEntity.getPendantBgPath();
                }
                textView3.setText(usePendantCustomEntity.getPendantName());
                textView7.setVisibility(0);
                textView7.setText("[图片]");
                textView8.setVisibility(8);
                if (usePendantCustomEntity.getIsVideo()) {
                    textView7.setText("[视频]");
                }
                if (b(usePendantCustomEntity)) {
                    i2 = 0;
                    imageView3.setVisibility(0);
                    view.setVisibility(0);
                    textView10.setText("隐藏它");
                    textView11.setVisibility(0);
                } else {
                    i2 = 0;
                    imageView4.setVisibility(0);
                    textView10.setText("显示它");
                }
                if (pendantTierBean.getRelevancePedantList().size() <= 1 || !usePendantCustomEntity.isRelevance()) {
                    i3 = 0;
                } else {
                    textView4.setVisibility(i2);
                    textView4.setText("共" + pendantTierBean.getRelevancePedantList().size() + "个");
                    i3 = 0;
                    textView5.setVisibility(0);
                    textView6.setVisibility(0);
                }
                if (pendantTierBean.getRelevancePedantList().size() > 0) {
                    textView12.setVisibility(i3);
                    int indexOf = pendantTierBean.getRelevancePedantList().indexOf((BgBean.RelevancePendantBean) glide.b(glide.a(usePendantCustomEntity), BgBean.RelevancePendantBean.class));
                    if (indexOf != -1) {
                        textView12.setText((indexOf + 1) + "/" + pendantTierBean.getRelevancePedantList().size());
                    }
                }
                if (!usePendantCustomEntity.isRelevance()) {
                    textView12.setText("1/1");
                }
                if (d.g) {
                    textView12.setText("1/1");
                }
                imageView2.setVisibility(0);
                if (usePendantCustomEntity.getIsFullScreen()) {
                    imageView2.setImageResource(R.drawable.icon_pendant_full_screen);
                } else if (usePendantCustomEntity.getIsPickGreen()) {
                    imageView2.setImageResource(R.drawable.icon_pendant_pick_green);
                } else {
                    imageView2.setVisibility(8);
                    i = 0;
                }
                i = 0;
            } else {
                i = 0;
                textView9.setVisibility(0);
            }
            FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_follow_container);
            if (tierName.equals("A")) {
                if (d.k) {
                    frameLayout2.setVisibility(i);
                    return;
                } else {
                    frameLayout2.setVisibility(8);
                    return;
                }
            }
            if (tierName.equals("B")) {
                if (d.l) {
                    frameLayout2.setVisibility(i);
                    return;
                } else {
                    frameLayout2.setVisibility(8);
                    return;
                }
            }
            if (tierName.equals("C")) {
                if (d.m) {
                    frameLayout2.setVisibility(i);
                    return;
                } else {
                    frameLayout2.setVisibility(8);
                    return;
                }
            }
            if (tierName.equals("U")) {
                if (d.n) {
                    frameLayout2.setVisibility(i);
                    return;
                } else {
                    frameLayout2.setVisibility(8);
                    return;
                }
            }
            if (tierName.equals("V")) {
                if (d.o) {
                    frameLayout2.setVisibility(i);
                    return;
                } else {
                    frameLayout2.setVisibility(8);
                    return;
                }
            }
            if (tierName.equals("W")) {
                if (d.p) {
                    frameLayout2.setVisibility(i);
                } else {
                    frameLayout2.setVisibility(8);
                }
            }
        }
    }

    public final boolean b(PendantCustomEntity pendantCustomEntity) {
        Iterator<PendantCustomEntity> it = d.g().iterator();
        while (it.hasNext()) {
            if (pendantCustomEntity.getId().equals(it.next().getId())) {
                pendantCustomEntity.setSel(true);
                return true;
            }
        }
        pendantCustomEntity.setSel(false);
        pendantCustomEntity.setPlay(pendantCustomEntity.getIsAutoPlay());
        return false;
    }
}
