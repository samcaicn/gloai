package com.luxin.yichuang.adapter;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.w_.a.m.c;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateZbjAdapter extends BaseRecyclerAdapter<TemplateEntity> {
    public TemplateEntity a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TemplateZbjAdapter templateZbjAdapter) {
        }
    }

    public TemplateZbjAdapter(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_template_zbj, list);
    }

    @RequiresApi(api = 23)
    @SuppressLint({"ResourceType"})
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(R.id.rl_content_view);
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_use);
        List list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setVisibility(8);
        textView3.setVisibility(8);
        if (templateEntity.getTemplateIsSel()) {
            textView3.setVisibility(0);
            textView3.setTextColor(c.p(2131099838));
            textView.setTextColor(c.p(2131099838));
            TemplateEntity templateEntity2 = this.a;
            if (templateEntity2 != null && Objects.equals(templateEntity2.getId(), templateEntity.getId())) {
                textView3.setTextColor(c.p(2131099969));
                textView.setTextColor(c.p(2131099969));
            }
        } else {
            textView2.setText(list.size() + "个场景");
            textView2.setVisibility(0);
            textView.setTextColor(c.p(2131099969));
        }
        TemplateEntity templateEntity3 = this.a;
        if (templateEntity3 == null || !Objects.equals(templateEntity3.getId(), templateEntity.getId())) {
            relativeLayout.setBackgroundResource(2131099698);
        } else {
            relativeLayout.setBackgroundResource(2131099838);
        }
        if (list.size() > 0) {
            b.u(getContext()).t(((BgBean) list.get(0)).getBgPath()).Z(2131099688).i(2131232369).A0(imageView);
        }
    }

    public TemplateEntity b() {
        return this.a;
    }

    public void c(TemplateEntity templateEntity) {
        this.a = templateEntity;
    }
}
