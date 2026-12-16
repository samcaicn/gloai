package com.luxin.yichuang.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import f.g.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatThemeAdapter extends BaseQuickAdapter<TemplateEntity, BaseViewHolder> {
    public Context a;

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        if (templateEntity.getTemplateIsSel()) {
            baseViewHolder.getView(R.id.v_select).setVisibility(0);
            baseViewHolder.getView(R.id.iv_current_theme).setVisibility(0);
            baseViewHolder.getView(R.id.tv_use).setVisibility(8);
        } else {
            baseViewHolder.getView(R.id.v_select).setVisibility(8);
            baseViewHolder.getView(R.id.iv_current_theme).setVisibility(8);
            baseViewHolder.getView(R.id.tv_use).setVisibility(0);
        }
        b.u(this.a).t(templateEntity.getTemplateThumbnailUrl()).Z(R.drawable.ic_float_loading).i(R.drawable.ic_float_loading).A0((ImageView) baseViewHolder.getView(R.id.iv_img));
        baseViewHolder.setText(R.id.tv_bottom_name, templateEntity.getTemplateName());
        if (templateEntity.getIsYanBo()) {
            baseViewHolder.getView(R.id.iv_yanbo).setVisibility(0);
        } else {
            baseViewHolder.getView(R.id.iv_yanbo).setVisibility(8);
        }
    }
}
