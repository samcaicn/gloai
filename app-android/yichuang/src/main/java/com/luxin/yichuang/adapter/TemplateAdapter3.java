package com.luxin.yichuang.adapter;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.bean.TgScMainBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateAdapter3 extends BaseRecyclerAdapter<TemplateEntity> {
    public int a;
    public final List<LiveThemeBean> b;
    public final List<TgScMainBean> c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TemplateAdapter3 templateAdapter3) {
        }
    }

    public TemplateAdapter3(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_template3, list);
        this.a = -1;
        this.b = new ArrayList();
        this.c = new ArrayList();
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
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageView2);
        arrayList.add(imageView3);
        arrayList.add(imageView4);
        arrayList.add(imageView5);
        View view = baseViewHolder.getView(R.id.ll_bg_list);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_add_bg_sel);
        FrameLayout frameLayout2 = (FrameLayout) baseViewHolder.getView(R.id.fl_sc_no_tg);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.td_sc);
        frameLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        List list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setText(list.size() + "个场景");
        e i = new e().Z(2131099688).i(2131232369);
        if (list.size() > 1) {
            view.setVisibility(0);
            imageView.setVisibility(8);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                try {
                    if (i2 >= list.size()) {
                        ((ImageView) arrayList.get(i2)).setImageResource(2131099688);
                    } else {
                        b.u(getContext()).t(((BgBean) list.get(i2)).getBgPath()).q0(i).A0((ImageView) arrayList.get(i2));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            view.setVisibility(8);
            b.u(getContext()).t(((BgBean) list.get(0)).getBgPath()).q0(i).A0(imageView);
            imageView.setVisibility(0);
        }
        frameLayout2.setVisibility(0);
        if (templateEntity.getServiceId() == 0) {
            frameLayout2.setVisibility(8);
        } else if (TextUtils.equals(templateEntity.getUserId(), glide.w_.a.b.b.i())) {
            frameLayout2.setVisibility(8);
        }
        if (templateEntity.getServiceId() == 0) {
            textView3.setText("自定义场景组");
        } else if (templateEntity.getServiceId() == 99999) {
            textView3.setText("导入的场景组");
            if (TextUtils.equals(templateEntity.getUserId(), glide.w_.a.b.b.i())) {
                textView3.setText("导入本人的场景组");
            }
        } else if (templateEntity.getServiceId() <= 100000) {
            textView3.setText("官方素材");
        } else if (templateEntity.getZtType() == 1) {
            textView3.setText("投稿素材");
            Iterator<LiveThemeBean> it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().getId() == templateEntity.getServiceId()) {
                        textView3.setText("本人-团队素材");
                        break;
                    }
                } else {
                    break;
                }
            }
            Iterator<TgScMainBean> it2 = this.c.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getId() == templateEntity.getServiceId()) {
                        textView3.setText("本人-投稿素材");
                        break;
                    }
                } else {
                    break;
                }
            }
        } else {
            textView3.setText("团队素材");
            Iterator<LiveThemeBean> it3 = this.b.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().getId() == templateEntity.getServiceId()) {
                        textView3.setText("本人-团队素材");
                        break;
                    }
                } else {
                    break;
                }
            }
            Iterator<TgScMainBean> it4 = this.c.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (it4.next().getId() == templateEntity.getServiceId()) {
                    textView3.setText("本人-投稿素材");
                    if (templateEntity.getZtType() != 1) {
                        templateEntity.setZtType(1);
                        s.i().H(templateEntity);
                    }
                }
            }
        }
        if (this.a == baseViewHolder.getAdapterPosition()) {
            frameLayout.setVisibility(0);
        }
        ((TextView) baseViewHolder.getView(R.id.tv_order_num)).setText((baseViewHolder.getAdapterPosition() + 1) + "");
    }

    public int b() {
        return this.a;
    }

    public void c(List<TgScMainBean> list) {
        this.c.clear();
        this.c.addAll(list);
    }

    public void d(int i) {
        this.a = i;
        notifyDataSetChanged();
    }

    public void e(List<LiveThemeBean> list) {
        this.b.clear();
        this.b.addAll(list);
    }
}
