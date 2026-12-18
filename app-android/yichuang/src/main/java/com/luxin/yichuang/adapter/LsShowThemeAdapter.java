package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.SuoLueTuEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import glide.r_.a.n.g.r;
import glide.w_.a.b.b;
import glide.w_.a.m.e;
import glide.w_.a.m.i;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LsShowThemeAdapter extends BaseQuickAdapter<TemplateEntity, BaseViewHolder> {
    public Context a;
    public boolean b;

    public LsShowThemeAdapter(List<TemplateEntity> list, Context context) {
        super(R.layout.item_ls_show_theme, list);
        this.a = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        if (templateEntity.getTemplateIsSel()) {
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            baseViewHolder.getView(R.id.tv_current_theme).setVisibility(0);
            baseViewHolder.getView(R.id.iv_sel).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
        } else {
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            baseViewHolder.getView(R.id.tv_current_theme).setVisibility(4);
            baseViewHolder.getView(R.id.iv_sel).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
        }
        if (i.d("ykq_sel_cj_cunt", 0) >= 5) {
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
        }
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
        imageView2.setVisibility(8);
        if (templateEntity.getServiceId() > 100000 && templateEntity.getZtType() != 1 && !b.a && !b.d && !b.c && !b.b && !b.g) {
            imageView2.setImageResource(R.drawable.icon_td_sc_ty);
            imageView2.setVisibility(0);
        }
        if (templateEntity.getServiceId() == 99999 && !b.a) {
            imageView2.setImageResource(R.drawable.icon_dao_ru_ty);
            long currentTimeMillis = System.currentTimeMillis() - templateEntity.getCreateTime();
            if (b.e) {
                if (((float) currentTimeMillis) / (this.b ? 86400.0f : 8.64E7f) > b.h * 1.0f) {
                    imageView2.setVisibility(0);
                }
            } else if (b.d || b.c || b.b) {
                if (((float) currentTimeMillis) / (this.b ? 86400.0f : 8.64E7f) > b.i * 1.0f) {
                    imageView2.setVisibility(0);
                }
            } else {
                imageView2.setVisibility(0);
            }
        }
        String templateThumbnailUrl = templateEntity.getTemplateThumbnailUrl();
        SuoLueTuEntity d = TextUtils.isEmpty(templateThumbnailUrl) ? null : r.b().d(templateThumbnailUrl);
        if (d != null && e.r(d.getSltPath())) {
            templateThumbnailUrl = d.getSltPath();
        }
        glide.g_.a.b.u(this.a).t(templateThumbnailUrl).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0(imageView);
        baseViewHolder.setText(R.id.tv_bottom_name, templateEntity.getTemplateName());
    }

    public void b(boolean z) {
        this.b = z;
    }
}
