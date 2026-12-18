package com.luxin.yichuang.adapter;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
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
import glide.g_.a.n.e;
import glide.w_.a.b.b;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateAdapter2 extends BaseRecyclerAdapter<TemplateEntity> {
    public int a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TemplateAdapter2 templateAdapter2) {
        }
    }

    public TemplateAdapter2(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_template, list);
        this.a = -1;
    }

    @RequiresApi(api = 23)
    @SuppressLint({"ResourceType"})
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg0);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg1);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg2);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg3);
        ImageView imageView6 = (ImageView) baseViewHolder.getView(R.id.iv_edite);
        ImageView imageView7 = (ImageView) baseViewHolder.getView(R.id.iv_ty);
        ((TextView) baseViewHolder.getView(R.id.td_sc)).setVisibility(8);
        imageView6.setVisibility(8);
        imageView7.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageView2);
        arrayList.add(imageView3);
        arrayList.add(imageView4);
        arrayList.add(imageView5);
        View view = baseViewHolder.getView(R.id.ll_bg_list);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        List list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setText(list.size() + "个场景");
        baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel_un);
        baseViewHolder.getView(R.id.tv_order).setBackgroundResource(R.drawable.bg_zt_bg_order_sel_un);
        baseViewHolder.getView(R.id.tv_is_loop).setVisibility(8);
        if (templateEntity.getServiceId() > 100000 && templateEntity.getZtType() != 1 && !b.v() && !b.g) {
            imageView7.setVisibility(0);
        }
        e i = new e().Z(2131099688).i(2131099688);
        if (list.size() > 1) {
            view.setVisibility(0);
            imageView.setVisibility(8);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    if (i2 >= list.size()) {
                        ((ImageView) arrayList.get(i2)).setImageResource(2131099688);
                    } else {
                        glide.g_.a.b.u(getContext()).t(((BgBean) list.get(i2)).getBgPath()).q0(i).A0((ImageView) arrayList.get(i2));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            view.setVisibility(8);
            glide.g_.a.b.u(getContext()).t(((BgBean) list.get(0)).getBgPath()).q0(i).A0(imageView);
            imageView.setVisibility(0);
        }
        if (this.a == baseViewHolder.getAdapterPosition()) {
            baseViewHolder.getView(R.id.fl_frame).setBackgroundResource(R.drawable.bg_zt_frame_sel);
            baseViewHolder.getView(R.id.tv_order).setBackgroundResource(R.drawable.bg_zt_bg_order_sel);
        }
        ((TextView) baseViewHolder.getView(R.id.tv_order)).setText((baseViewHolder.getAdapterPosition() + 1) + "");
        if (templateEntity.getTemplateCarouselSwitch()) {
            baseViewHolder.getView(R.id.tv_is_loop).setVisibility(0);
        }
    }

    public int b() {
        return this.a;
    }

    public void c(int i) {
        this.a = i;
        notifyDataSetChanged();
    }
}
