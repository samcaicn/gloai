package com.luxin.yichuang.adapter;

import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.g_.a.b;
import glide.g_.a.n.e;
import glide.t_.a.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TemplateManageAdapter extends BaseRecyclerAdapter<TemplateEntity> {
    public final List<LiveThemeBean> a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TemplateManageAdapter templateManageAdapter) {
        }
    }

    public TemplateManageAdapter(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_template_manage, list);
        this.a = new ArrayList();
    }

    public void a(boolean z) {
        glide.b("isCheckAll:" + z);
        Iterator it = getData().iterator();
        while (it.hasNext()) {
            ((TemplateEntity) it.next()).setCheck(z);
        }
        notifyDataSetChanged();
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_template_cover);
        TextView textView = (TextView) baseViewHolder.getView(2131365057);
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(R.id.checkbox_is_sel);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_bg_list);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg0);
        ImageView imageView3 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg1);
        ImageView imageView4 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg2);
        ImageView imageView5 = (ImageView) baseViewHolder.getView(R.id.iv_template_bg3);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.td_sc);
        textView3.setVisibility(8);
        Iterator<LiveThemeBean> it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Iterator<LiveThemeBean> it2 = it;
            if (it.next().getId() == templateEntity.getServiceId()) {
                textView3.setVisibility(0);
                break;
            }
            it = it2;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageView2);
        arrayList.add(imageView3);
        arrayList.add(imageView4);
        arrayList.add(imageView5);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        imageView4.setVisibility(4);
        imageView5.setVisibility(4);
        textView.setText(templateEntity.getTemplateName());
        e i = new e().Z(2131099688).i(2131232369);
        b.u(getContext()).t(templateEntity.getTemplateCoverPath()).q0(i).A0(imageView);
        checkBox.setChecked(templateEntity.isCheck());
        List list = (List) new Gson().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        int size = list.size();
        textView2.setText(size + "个场景");
        linearLayout.setVisibility(8);
        imageView.setVisibility(8);
        if (size <= 1) {
            imageView.setVisibility(0);
            return;
        }
        linearLayout.setVisibility(0);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            try {
                if (i2 < list.size()) {
                    b.u(getContext()).t(((BgBean) list.get(i2)).getBgPath()).q0(i).A0((ImageView) arrayList.get(i2));
                    ((ImageView) arrayList.get(i2)).setVisibility(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void c(List<LiveThemeBean> list) {
        this.a.clear();
        this.a.addAll(list);
    }
}
