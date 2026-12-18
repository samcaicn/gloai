package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import com.luxin.yichuang.view.jgg.LockPatternViewShrink;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.g.v;
import glide.w_.a.b.b;
import glide.w_.a.m.c;
import glide.w_.a.m.f;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinAdapter extends BaseRecyclerAdapter<YunJinEntity> {
    public YunJinEntity a;
    public boolean b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<Integer>> {
        public a(YunJinAdapter yunJinAdapter) {
        }
    }

    public YunJinAdapter(@Nullable List<YunJinEntity> list, int i) {
        super(i, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, YunJinEntity yunJinEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_add_yun_jin);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_sel_no_yun_jin);
        LockPatternViewShrink lockPatternViewShrink = (LockPatternViewShrink) baseViewHolder.getView(R.id.lockPatternViewShrink);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_yun_jin_set);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_yun_jin_sel);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_yun_jin_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_ty);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_vip_tag);
        imageView.setVisibility(8);
        imageView2.setVisibility(8);
        lockPatternViewShrink.setVisibility(8);
        imageView3.setVisibility(8);
        frameLayout.setVisibility(8);
        textView2.setVisibility(8);
        imageView4.setVisibility(0);
        textView.setTextColor(c.p(2131099969));
        textView.setText(yunJinEntity.getYunJinName());
        if (!b.a) {
            imageView4.setVisibility(0);
        }
        if (yunJinEntity.getId() == null) {
            if (TextUtils.equals(v.e().b(), yunJinEntity.getYunJinName())) {
                imageView.setVisibility(0);
            }
            if (TextUtils.equals(v.e().f(), yunJinEntity.getYunJinName())) {
                imageView2.setVisibility(0);
                imageView4.setVisibility(8);
                if (this.a == null) {
                    frameLayout.setVisibility(0);
                    textView.setTextColor(c.p(2131099838));
                    return;
                }
                return;
            }
            return;
        }
        lockPatternViewShrink.setVisibility(0);
        lockPatternViewShrink.setSelList((List) glide.c().fromJson(yunJinEntity.getYunJinSelListJson(), new a(this).getType()));
        if (this.b) {
            imageView3.setVisibility(0);
            if (yunJinEntity.getPx() <= v.e().a) {
                imageView3.setVisibility(8);
            }
        }
        if (TextUtils.equals(v.e().c(), yunJinEntity.getYunJinName()) && !b.a) {
            textView2.setVisibility(0);
            if (b.f416f) {
                textView2.setText("限时体验");
                textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty);
            } else {
                textView2.setText("体验已过期");
                textView2.setBackgroundResource(R.drawable.shape_fen_shen_ty_un);
            }
        }
        if (this.a != null && yunJinEntity.getCreateTime() == this.a.getCreateTime() && yunJinEntity.getId().equals(this.a.getId())) {
            frameLayout.setVisibility(0);
            textView.setTextColor(c.p(2131099838));
        }
    }

    public YunJinEntity b() {
        return this.a;
    }

    public void c(YunJinEntity yunJinEntity) {
        this.a = yunJinEntity;
    }

    public void d(boolean z) {
        this.b = z;
    }
}
