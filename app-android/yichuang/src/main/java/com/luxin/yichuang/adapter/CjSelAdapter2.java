package com.luxin.yichuang.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.e;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CjSelAdapter2 extends BaseRecyclerAdapter<BgBean> {
    public int a;
    public TemplateEntity b;
    public TemplateEntity c;

    public CjSelAdapter2(@Nullable List<BgBean> list) {
        super(R.layout.item_template_cj_zbj, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, BgBean bgBean) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_cj_cover);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_cj_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_order_num);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_use_ing);
        imageView2.setVisibility(8);
        textView.setText(bgBean.getBgName());
        e i = b.u(CommonApp.e()).i();
        i.G0(bgBean.getBgPath());
        i.Z(2131232369).i(2131232369).A0(imageView);
        textView2.setText(String.valueOf(baseViewHolder.getAdapterPosition() + 1));
        textView3.setVisibility(8);
        baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel_un);
        textView2.setBackgroundResource(R.drawable.bg_zt_bg_order_sel_un);
        TemplateEntity templateEntity = this.c;
        if (templateEntity != null && this.b != null && Objects.equals(templateEntity.getId(), this.b.getId()) && this.a == baseViewHolder.getAdapterPosition()) {
            baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel);
            textView2.setBackgroundResource(R.drawable.bg_zt_bg_order_sel);
            textView3.setVisibility(0);
        }
        TemplateEntity templateEntity2 = this.b;
        if (templateEntity2 != null) {
            if (templateEntity2.getServiceId() > 100000 && this.b.getZtType() != 1 && !glide.w_.a.b.b.v() && !glide.w_.a.b.b.g) {
                imageView2.setImageResource(R.drawable.icon_td_sc_ty);
                imageView2.setVisibility(0);
            }
            if (this.b.getServiceId() != 99999 || glide.w_.a.b.b.s()) {
                return;
            }
            imageView2.setImageResource(R.drawable.icon_dao_ru_ty);
            long currentTimeMillis = System.currentTimeMillis() - this.b.getCreateTime();
            if (glide.w_.a.b.b.r()) {
                if (((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.h * 1.0f) {
                    imageView2.setVisibility(0);
                }
            } else if (!glide.w_.a.b.b.v()) {
                imageView2.setVisibility(0);
            } else if (((float) currentTimeMillis) / 8.64E7f > glide.w_.a.b.b.i * 1.0f) {
                imageView2.setVisibility(0);
            }
        }
    }

    public TemplateEntity b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        TemplateEntity templateEntity = this.b;
        return (templateEntity == null || this.c == null || !Objects.equals(templateEntity.getId(), this.c.getId())) ? false : true;
    }

    public void e(TemplateEntity templateEntity) {
        this.b = templateEntity;
    }

    public void f(int i) {
        this.a = i;
    }

    public void g(TemplateEntity templateEntity) {
        this.c = templateEntity;
    }
}
