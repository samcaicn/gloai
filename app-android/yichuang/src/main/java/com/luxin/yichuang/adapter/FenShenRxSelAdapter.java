package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.g.g;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenRxSelAdapter extends BaseRecyclerAdapter<FenShenEntity> {
    public FenShenEntity a;

    public FenShenRxSelAdapter(@Nullable List<FenShenEntity> list) {
        super(R.layout.item_fen_shen3, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FenShenEntity fenShenEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_fen_shen_type);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel_no_fen_shen);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_use);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_ty);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_fen_shen_name);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        frameLayout.setVisibility(8);
        textView.setVisibility(8);
        imageView3.setVisibility(0);
        textView2.setTextColor(c.p(2131099969));
        textView2.setText(fenShenEntity.getFenShenName());
        if (fenShenEntity.getId() == null) {
            imageView.setVisibility(8);
            if (TextUtils.equals(g.c().d(), fenShenEntity.getFenShenName())) {
                imageView2.setVisibility(0);
            }
            imageView3.setVisibility(8);
        } else {
            imageView3.setImageResource(2131232048);
            if (!b.s()) {
                imageView3.setVisibility(0);
            }
            imageView.setVisibility(0);
            switch (fenShenEntity.getFenShenType()) {
                case 1:
                    imageView.setImageResource(R.drawable.icon_fen_shen_mirror_x);
                    break;
                case 2:
                    imageView.setImageResource(R.drawable.icon_fen_shen_left_right);
                    break;
                case 3:
                    imageView.setImageResource(R.drawable.icon_fen_shen_left_back);
                    imageView3.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 4:
                    imageView.setImageResource(R.drawable.icon_fen_shen_right_back);
                    imageView3.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 5:
                    imageView.setImageResource(R.drawable.icon_fen_shen_hy);
                    break;
                case 6:
                    imageView.setImageResource(R.drawable.icon_fen_shen_left_top_hy);
                    imageView3.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 7:
                    if (!b.a && !b.d) {
                        textView.setVisibility(0);
                        if (b.f416f) {
                            textView.setText("限时体验");
                            textView.setBackgroundResource(R.drawable.shape_fen_shen_ty);
                        } else {
                            textView.setText("体验已过期");
                            textView.setBackgroundResource(R.drawable.shape_fen_shen_ty_un);
                        }
                    }
                    imageView.setImageResource(R.drawable.icon_fen_shen_right_top_hy);
                    imageView3.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 8:
                    if (fenShenEntity.getAddFenShenType() == 1) {
                        imageView.setImageResource(R.drawable.icon_fen_shen_mirror_x);
                        break;
                    } else if (fenShenEntity.getAddFenShenType() == 2) {
                        imageView.setImageResource(R.drawable.icon_fen_shen_left_right);
                        break;
                    } else if (fenShenEntity.getAddFenShenType() == 3) {
                        imageView.setImageResource(R.drawable.icon_fen_shen_hy);
                        break;
                    }
                    break;
                case 9:
                    if (!b.a) {
                        textView.setVisibility(0);
                        if (b.f416f) {
                            textView.setText("限时体验");
                            textView.setBackgroundResource(R.drawable.shape_fen_shen_ty);
                        } else {
                            textView.setText("体验已过期");
                            textView.setBackgroundResource(R.drawable.shape_fen_shen_ty_un);
                        }
                    }
                    imageView.setImageResource(R.drawable.icon_fen_shen_left_middle_right);
                    break;
                case 10:
                    imageView.setImageResource(R.drawable.icon_fen_shen_left_middle_right_hy);
                    break;
                case 11:
                    imageView.setImageResource(R.drawable.icon_fen_shen_sbt2);
                    break;
                case 12:
                    imageView.setImageResource(R.drawable.icon_fen_shen_five);
                    break;
                case 13:
                    imageView.setImageResource(R.drawable.icon_fen_shen_five2);
                    break;
            }
        }
        if (this.a != null) {
            if (fenShenEntity.getId() == null || this.a.getId() == null || fenShenEntity.getCreateTime() != this.a.getCreateTime() || !fenShenEntity.getId().equals(this.a.getId())) {
                return;
            }
            textView2.setTextColor(c.p(2131099838));
            frameLayout.setVisibility(0);
            return;
        }
        if (TextUtils.equals(g.c().d(), fenShenEntity.getFenShenName())) {
            textView2.setTextColor(c.p(2131099838));
            frameLayout.setVisibility(0);
        }
    }

    public FenShenEntity b() {
        return this.a;
    }

    public void c(FenShenEntity fenShenEntity) {
        this.a = fenShenEntity;
    }
}
