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
public class FenShenAdapter extends BaseRecyclerAdapter<FenShenEntity> {
    public FenShenEntity a;
    public boolean b;

    public FenShenAdapter(@Nullable List<FenShenEntity> list) {
        super(R.layout.item_fen_shen, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, FenShenEntity fenShenEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel_no_fen_shen);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_fen_shen_type);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_fen_shen_name);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_add_fen_shen);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_use);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_ty);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_edit_change);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_edit_delete);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView4.setVisibility(8);
        imageView5.setVisibility(8);
        frameLayout.setVisibility(8);
        textView2.setVisibility(8);
        imageView6.setVisibility(0);
        textView.setTextColor(c.p(2131099969));
        textView.setText(fenShenEntity.getFenShenName());
        imageView6.setImageResource(2131232048);
        if (fenShenEntity.getId() != null) {
            if (fenShenEntity.getFenShenType() == 8 && !this.b) {
                imageView4.setVisibility(0);
                imageView5.setVisibility(0);
            }
            if (!b.a) {
                imageView6.setVisibility(0);
            }
            imageView2.setVisibility(0);
            switch (fenShenEntity.getFenShenType()) {
                case 1:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_mirror_x);
                    break;
                case 2:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_left_right);
                    break;
                case 3:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_left_back);
                    imageView6.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 4:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_right_back);
                    imageView6.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 5:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_hy);
                    break;
                case 6:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_left_top_hy);
                    imageView6.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 7:
                    if (!b.a && !b.d) {
                        textView2.setVisibility(0);
                        if (b.f416f) {
                            textView2.setText("限时体验");
                            textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty);
                        } else {
                            textView2.setText("体验已过期");
                            textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty_un);
                        }
                    }
                    imageView2.setImageResource(R.drawable.icon_fen_shen_right_top_hy);
                    imageView6.setImageResource(R.drawable.icon_pt_vip_mark_tag);
                    break;
                case 8:
                    if (fenShenEntity.getAddFenShenType() != 1) {
                        if (fenShenEntity.getAddFenShenType() != 2) {
                            if (fenShenEntity.getAddFenShenType() == 3) {
                                imageView2.setImageResource(R.drawable.icon_fen_shen_hy);
                                break;
                            }
                        } else {
                            imageView2.setImageResource(R.drawable.icon_fen_shen_left_right);
                            break;
                        }
                    } else {
                        imageView2.setImageResource(R.drawable.icon_fen_shen_mirror_x);
                        break;
                    }
                    break;
                case 9:
                    if (!b.a) {
                        textView2.setVisibility(0);
                        if (b.f416f) {
                            textView2.setText("限时体验");
                            textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty);
                        } else {
                            textView2.setText("体验已过期");
                            textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty_un);
                        }
                    }
                    imageView2.setImageResource(R.drawable.icon_fen_shen_left_middle_right);
                    break;
                case 10:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_left_middle_right_hy);
                    break;
                case 11:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_sbt2);
                    break;
                case 12:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_five);
                    break;
                case 13:
                    imageView2.setImageResource(R.drawable.icon_fen_shen_five2);
                    break;
            }
        } else {
            if (TextUtils.equals(g.c().b(), fenShenEntity.getFenShenName())) {
                imageView3.setVisibility(0);
                if (!b.a) {
                    imageView6.setVisibility(0);
                }
            }
            if (TextUtils.equals(g.c().d(), fenShenEntity.getFenShenName())) {
                imageView.setVisibility(0);
                imageView6.setVisibility(8);
            }
        }
        if (this.a == null) {
            if (TextUtils.equals(g.c().d(), fenShenEntity.getFenShenName())) {
                textView.setTextColor(c.p(2131099838));
                frameLayout.setVisibility(0);
                return;
            }
            return;
        }
        if (fenShenEntity.getId() == null || this.a.getId() == null || fenShenEntity.getCreateTime() != this.a.getCreateTime() || !fenShenEntity.getId().equals(this.a.getId())) {
            return;
        }
        textView.setTextColor(c.p(2131099838));
        frameLayout.setVisibility(0);
    }

    public FenShenEntity b() {
        return this.a;
    }

    public void c(FenShenEntity fenShenEntity) {
        this.a = fenShenEntity;
    }

    public void d(boolean z) {
        this.b = z;
    }
}
