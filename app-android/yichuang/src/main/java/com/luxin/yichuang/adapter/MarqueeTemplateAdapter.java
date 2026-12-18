package com.luxin.yichuang.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.MarqueeTemplateBean;
import com.luxin.yichuang.pop.InputMarqueeDialog;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseRecyclerAdapter;
import glide.i_.a.a.a.g.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MarqueeTemplateAdapter extends BaseRecyclerAdapter<MarqueeTemplateBean> {
    public c a;
    public Context b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements e {
        public a() {
        }

        public void a(RecyclerView.ViewHolder viewHolder, int i) {
            MarqueeTemplateAdapter.this.a.a();
        }

        public void b(RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder viewHolder2, int i2) {
        }

        public void c(RecyclerView.ViewHolder viewHolder, int i) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements View.OnClickListener {
            public final /* synthetic */ InputMarqueeDialog a;
            public final /* synthetic */ List b;
            public final /* synthetic */ int c;
            public final /* synthetic */ BaseQuickAdapter d;

            public a(InputMarqueeDialog inputMarqueeDialog, List list, int i, BaseQuickAdapter baseQuickAdapter) {
                this.a = inputMarqueeDialog;
                this.b = list;
                this.c = i;
                this.d = baseQuickAdapter;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String a = this.a.a();
                if (TextUtils.isEmpty(a)) {
                    glide.w_.a.m.b.f("内容不能为空");
                    return;
                }
                this.b.set(this.c, a);
                this.d.notifyDataSetChanged();
                glide.w_.a.m.b.f("内容修改成功");
                this.a.dismiss();
                c cVar = MarqueeTemplateAdapter.this.a;
                if (cVar != null) {
                    cVar.a();
                }
            }
        }

        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (!glide.w_.a.b.b.A()) {
                MarqueeTemplateAdapter.this.c();
                return;
            }
            int id = view.getId();
            if (id != 2131362429) {
                if (id != 2131364633) {
                    return;
                }
                List data = baseQuickAdapter.getData();
                InputMarqueeDialog inputMarqueeDialog = new InputMarqueeDialog(MarqueeTemplateAdapter.this.b);
                inputMarqueeDialog.h(new a(inputMarqueeDialog, data, i, baseQuickAdapter));
                inputMarqueeDialog.show();
                inputMarqueeDialog.k("请输入滚动字幕内容");
                inputMarqueeDialog.m((String) data.get(i));
                return;
            }
            List data2 = baseQuickAdapter.getData();
            if (data2.size() <= 1) {
                glide.w_.a.m.b.f("请至少保留一条内容");
                return;
            }
            data2.remove(i);
            baseQuickAdapter.notifyDataSetChanged();
            glide.w_.a.m.b.f("删除成功");
            c cVar = MarqueeTemplateAdapter.this.a;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();

        void b();
    }

    public MarqueeTemplateAdapter(@Nullable List<MarqueeTemplateBean> list, Context context) {
        super(R.layout.item_marquee_template, list);
        this.b = context;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, MarqueeTemplateBean marqueeTemplateBean) {
        baseViewHolder.setText(R.id.tv_template_name, marqueeTemplateBean.getTemplateName());
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_sel);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_use_ing);
        if (marqueeTemplateBean.isSel()) {
            imageView.setImageResource(2131231240);
            textView.setVisibility(0);
        } else {
            imageView.setImageResource(2131231241);
            textView.setVisibility(8);
        }
        RecyclerView findView = baseViewHolder.findView(R.id.rv_template);
        if (findView.getLayoutManager() != null) {
            BaseQuickAdapter adapter = findView.getAdapter();
            adapter.getData();
            adapter.setNewData(marqueeTemplateBean.getMarqueeTextList());
            adapter.notifyDataSetChanged();
            return;
        }
        MarqueeTemplateInnerAdapter marqueeTemplateInnerAdapter = new MarqueeTemplateInnerAdapter(marqueeTemplateBean.getMarqueeTextList(), this.b);
        findView.setLayoutManager(new LinearLayoutManager(CommonApp.e(), 0, false));
        findView.setAdapter(marqueeTemplateInnerAdapter);
        findView.setItemViewCacheSize(200);
        findView.setHasFixedSize(true);
        findView.setNestedScrollingEnabled(false);
        marqueeTemplateInnerAdapter.getDraggableModule().a(findView);
        marqueeTemplateInnerAdapter.getDraggableModule().q(true);
        marqueeTemplateInnerAdapter.getDraggableModule().r(new a());
        marqueeTemplateInnerAdapter.addChildClickViewIds(new int[]{R.id.tv_content, R.id.iv_delete, R.id.iv_sel});
        marqueeTemplateInnerAdapter.setOnItemChildClickListener(new b());
        marqueeTemplateInnerAdapter.setEmptyView(View.inflate(CommonApp.e(), R.layout.marquee_template_empty_view, null));
    }

    public void b(c cVar) {
        this.a = cVar;
    }

    public void c() {
        glide.r_.a.g.e.l();
    }
}
