package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.pop.ScTgBhTipPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.f;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjMainAdapter extends BaseRecyclerAdapter<TemplateEntity> {
    public c a;
    public BgBean b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(TgCjMainAdapter tgCjMainAdapter) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ TgCjSonAdapter a;
        public final /* synthetic */ TemplateEntity b;

        public b(TgCjSonAdapter tgCjSonAdapter, TemplateEntity templateEntity) {
            this.a = tgCjSonAdapter;
            this.b = templateEntity;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            BgBean bgBean = (BgBean) this.a.getItem(i);
            int id = view.getId();
            if (id == 2131362248) {
                ScTgBhTipPop scTgBhTipPop = new ScTgBhTipPop(TgCjMainAdapter.this.getContext());
                scTgBhTipPop.e0(bgBean);
                scTgBhTipPop.a0();
            } else {
                if (id != 2131362795) {
                    return;
                }
                if (TextUtils.equals(TgCjMainAdapter.this.e(), glide.a(this.b))) {
                    TgCjMainAdapter.this.b = null;
                    if (TgCjMainAdapter.this.a != null) {
                        TgCjMainAdapter.this.a.a(null);
                        return;
                    }
                    return;
                }
                TgCjMainAdapter.this.b = bgBean;
                if (TgCjMainAdapter.this.a != null) {
                    TgCjMainAdapter.this.a.a(bgBean);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(BgBean bgBean);
    }

    public TgCjMainAdapter(@Nullable List<TemplateEntity> list) {
        super(R.layout.item_live_theme_scene_main, list);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, TemplateEntity templateEntity) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_theme_name);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_bg_num);
        RecyclerView view = baseViewHolder.getView(R.id.recycler_view);
        List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new a(this).getType());
        textView.setText(templateEntity.getTemplateName());
        textView2.setText("共" + list.size() + "个场景");
        view.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        TgCjSonAdapter tgCjSonAdapter = new TgCjSonAdapter(list);
        tgCjSonAdapter.c(this);
        tgCjSonAdapter.addChildClickViewIds(new int[]{R.id.fl_sc_bh, R.id.iv_theme_scene_cover});
        tgCjSonAdapter.setOnItemChildClickListener(new b(tgCjSonAdapter, templateEntity));
        view.setAdapter(tgCjSonAdapter);
    }

    public String e() {
        BgBean bgBean = this.b;
        return bgBean == null ? "" : glide.a(bgBean);
    }

    public void f(c cVar) {
        this.a = cVar;
    }
}
