package com.luxin.yichuang.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.bean.PendantTierBean;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.luxin.yichuang.view.SpeedRecyclerView;
import com.luxin.yichuang.view.XLinearLayoutManager;
import glide.r_.a.p.e0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FloatPendantLayersAdapter extends BaseQuickAdapter<PendantTierBean, BaseViewHolder> {
    public Context a;
    public BgBean b;
    public Map<String, SpeedRecyclerView> c;
    public Map<String, Integer> d;
    public TemplateEntity e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;
        public final /* synthetic */ BaseViewHolder b;

        /* renamed from: com.luxin.yichuang.adapter.FloatPendantLayersAdapter$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class RunnableC0000a implements Runnable {
            public RunnableC0000a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(620);
            }
        }

        public a(PendantTierBean pendantTierBean, BaseViewHolder baseViewHolder) {
            this.a = pendantTierBean;
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i(6 + glide.w_.a.m.f.a(this.a.getUsePendantCustomEntity()));
            this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new RunnableC0000a(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;

        public b(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            glide.r_.a.p.n.W().A0(this.a.getUsePendantCustomEntity());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;
        public final /* synthetic */ String b;

        public c(PendantTierBean pendantTierBean, String str) {
            this.a = pendantTierBean;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            if (this.a.getUsePendantCustomEntity() != null && this.a.getUsePendantCustomEntity().getIsFullScreen()) {
                q.a.a.c.c().l(new glide.r_.a.d.j("全屏挂件不支持跟随人像"));
                return;
            }
            FloatPendantLayersAdapter floatPendantLayersAdapter = FloatPendantLayersAdapter.this;
            StringBuilder sb = new StringBuilder();
            sb.append('C');
            sb.append(this.b);
            sb.append("-");
            sb.append(!this.a.isTierFollow());
            floatPendantLayersAdapter.i(sb.toString());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends RecyclerView.OnScrollListener {
        public final /* synthetic */ XLinearLayoutManager a;
        public final /* synthetic */ BaseViewHolder b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;

        public d(XLinearLayoutManager xLinearLayoutManager, BaseViewHolder baseViewHolder, String str, boolean z) {
            this.a = xLinearLayoutManager;
            this.b = baseViewHolder;
            this.c = str;
            this.d = z;
        }

        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                int findFirstVisibleItemPosition = this.a.findFirstVisibleItemPosition();
                if (this.b.getAdapterPosition() < 0 || findFirstVisibleItemPosition < 0) {
                    return;
                }
                FloatPendantLayersAdapter.this.d.put(this.c, Integer.valueOf(findFirstVisibleItemPosition));
                FloatPendantLayersAdapter.this.r(!((PendantTierBean) FloatPendantLayersAdapter.this.getData().get(this.b.getAdapterPosition())).getRelevancePedantList().get(findFirstVisibleItemPosition).isSel(), this.b, this.d);
            }
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            FloatPendantLayersAdapter.this.d(recyclerView);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements glide.i_.a.a.a.g.b {
        public final /* synthetic */ FloatPendantLayersInnerAdapter a;
        public final /* synthetic */ PendantTierBean b;
        public final /* synthetic */ String c;

        public e(FloatPendantLayersInnerAdapter floatPendantLayersInnerAdapter, PendantTierBean pendantTierBean, String str) {
            this.a = floatPendantLayersInnerAdapter;
            this.b = pendantTierBean;
            this.c = str;
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            if (((BgBean.RelevancePendantBean) this.a.getItem(i)).isSel()) {
                FloatPendantLayersAdapter.this.i("Z15" + this.b.getTierName());
                return;
            }
            BgBean.RelevancePendantBean relevancePendantBean = (BgBean.RelevancePendantBean) this.a.getItem(i);
            FloatPendantLayersAdapter.this.d.put(this.c, Integer.valueOf(i));
            glide.r_.a.p.n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(relevancePendantBean), PendantCustomEntity.class));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements View.OnClickListener {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;

        public f(List list, String str) {
            this.a = list;
            this.b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            glide.r_.a.p.n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.a.get(FloatPendantLayersAdapter.this.d.get(this.b).intValue())), PendantCustomEntity.class));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements View.OnClickListener {
        public final /* synthetic */ List a;
        public final /* synthetic */ SpeedRecyclerView b;
        public final /* synthetic */ BaseViewHolder c;
        public final /* synthetic */ boolean d;

        public g(List list, SpeedRecyclerView speedRecyclerView, BaseViewHolder baseViewHolder, boolean z) {
            this.a = list;
            this.b = speedRecyclerView;
            this.c = baseViewHolder;
            this.d = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < this.a.size(); i++) {
                if (((BgBean.RelevancePendantBean) this.a.get(i)).isSel()) {
                    this.b.smoothScrollToPosition(i);
                    FloatPendantLayersAdapter.this.r(false, this.c, this.d);
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;

        public h(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i("Z15" + this.a.getTierName());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;
        public final /* synthetic */ BaseViewHolder b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(621);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(621);
            }
        }

        public i(PendantTierBean pendantTierBean, BaseViewHolder baseViewHolder) {
            this.a = pendantTierBean;
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i(6 + glide.w_.a.m.f.a(this.a.getUsePendantCustomEntity()));
            if (!this.a.getUsePendantCustomEntity().getIsVideo()) {
                glide.r_.a.p.n.W().W0("当前挂件是图片，不可播放/暂停");
            } else {
                if (!this.a.getUsePendantCustomEntity().isSel()) {
                    glide.r_.a.p.n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.a.getUsePendantCustomEntity()), PendantCustomEntity.class));
                    this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new a(), 120L);
                    return;
                }
                this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new b(), 120L);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;
        public final /* synthetic */ BaseViewHolder b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(620);
            }
        }

        public j(PendantTierBean pendantTierBean, BaseViewHolder baseViewHolder) {
            this.a = pendantTierBean;
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i(6 + glide.w_.a.m.f.a(this.a.getUsePendantCustomEntity()));
            this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new a(), 120L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;

        public k(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i('q' + this.a.getTierName());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements View.OnClickListener {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ String b;
        public final /* synthetic */ PendantTierBean c;

        public l(PendantCustomEntity pendantCustomEntity, String str, PendantTierBean pendantTierBean) {
            this.a = pendantCustomEntity;
            this.b = str;
            this.c = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            PendantCustomEntity pendantCustomEntity = this.a;
            if (pendantCustomEntity != null && pendantCustomEntity.getIsFullScreen()) {
                q.a.a.c.c().l(new glide.r_.a.d.j("全屏挂件不支持跟随人像"));
                return;
            }
            FloatPendantLayersAdapter floatPendantLayersAdapter = FloatPendantLayersAdapter.this;
            StringBuilder sb = new StringBuilder();
            sb.append('C');
            sb.append(this.b);
            sb.append("-");
            sb.append(!this.c.isTierFollow());
            floatPendantLayersAdapter.i(sb.toString());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements glide.g_.a.n.d<Drawable> {
        public m(FloatPendantLayersAdapter floatPendantLayersAdapter) {
        }

        public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<Drawable> jVar, boolean z) {
            return false;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable drawable, Object obj, glide.g_.a.n.h.j<Drawable> jVar, DataSource dataSource, boolean z) {
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;

        public n(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            glide.r_.a.p.n.W().A0(this.a.getUsePendantCustomEntity());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class o implements View.OnClickListener {
        public final /* synthetic */ PendantCustomEntity a;
        public final /* synthetic */ BaseViewHolder b;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(621);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FloatPendantLayersAdapter.this.h(621);
            }
        }

        public o(PendantCustomEntity pendantCustomEntity, BaseViewHolder baseViewHolder) {
            this.a = pendantCustomEntity;
            this.b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i(6 + glide.w_.a.m.f.a(this.a));
            if (!this.a.getIsVideo()) {
                glide.r_.a.p.n.W().W0("当前挂件是图片，不可播放/暂停");
            } else {
                if (!this.a.isSel()) {
                    glide.r_.a.p.n.W().A0((PendantCustomEntity) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.a), PendantCustomEntity.class));
                    this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new a(), 120L);
                    return;
                }
                this.b.getView(R.id.ll_pendant_layers_container).postDelayed(new b(), 120L);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class p implements View.OnClickListener {
        public final /* synthetic */ PendantTierBean a;

        public p(PendantTierBean pendantTierBean) {
            this.a = pendantTierBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e0.a(FloatPendantLayersAdapter.this.a, 90);
            FloatPendantLayersAdapter.this.i('q' + this.a.getTierName());
        }
    }

    public FloatPendantLayersAdapter(List<PendantTierBean> list, Context context) {
        super(R.layout.item_float_pendant_layers, list);
        new ArrayList();
        this.c = new HashMap();
        this.d = new HashMap();
        this.a = context;
    }

    public final void d(@NonNull RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            float min = 1.0f - (Math.min(1.0f, (Math.abs(childAt.getLeft() - recyclerView.getPaddingStart()) * 1.0f) / childAt.getWidth()) * 0.25f);
            childAt.setScaleY(min);
            childAt.setScaleX(min);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x06a3  */
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r34, com.luxin.yichuang.bean.PendantTierBean r35) {
        /*
            Method dump skipped, instructions count: 2782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.FloatPendantLayersAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.luxin.yichuang.bean.PendantTierBean):void");
    }

    public BgBean f() {
        return this.b;
    }

    public final void g(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        int i2;
        int i3;
        FloatPendantLayersInnerAdapter floatPendantLayersInnerAdapter;
        List<BgBean.RelevancePendantBean> relevancePedantList = pendantTierBean.getRelevancePedantList();
        TemplateEntity templateEntity = this.e;
        boolean isYanBo = templateEntity != null ? templateEntity.getIsYanBo() : false;
        String tierName = pendantTierBean.getTierName();
        int i4 = 0;
        while (true) {
            if (i4 >= relevancePedantList.size()) {
                i2 = 0;
                i3 = -1;
                break;
            } else {
                if (relevancePedantList.get(i4).getId() == pendantTierBean.getUsePendantCustomEntity().getId().longValue()) {
                    i2 = i4;
                    i3 = i2;
                    break;
                }
                i4++;
            }
        }
        SpeedRecyclerView speedRecyclerView = (SpeedRecyclerView) baseViewHolder.getView(R.id.rv_pendant);
        FloatPendantLayersInnerAdapter floatPendantLayersInnerAdapter2 = new FloatPendantLayersInnerAdapter(relevancePedantList, this.a);
        if (pendantTierBean.isShowGjLayer()) {
            floatPendantLayersInnerAdapter2.b("已选中");
        } else {
            floatPendantLayersInnerAdapter2.b("已隐藏");
        }
        floatPendantLayersInnerAdapter2.b = pendantTierBean.getUsePendantCustomEntity().getPendantId();
        this.c.put(tierName, speedRecyclerView);
        if (speedRecyclerView.getLayoutManager() == null) {
            XLinearLayoutManager xLinearLayoutManager = new XLinearLayoutManager(this.a, 0, false);
            speedRecyclerView.setLayoutManager(xLinearLayoutManager);
            new PagerSnapHelper().attachToRecyclerView(speedRecyclerView);
            floatPendantLayersInnerAdapter = floatPendantLayersInnerAdapter2;
            speedRecyclerView.addOnScrollListener(new d(xLinearLayoutManager, baseViewHolder, tierName, isYanBo));
        } else {
            floatPendantLayersInnerAdapter = floatPendantLayersInnerAdapter2;
        }
        FloatPendantLayersInnerAdapter floatPendantLayersInnerAdapter3 = floatPendantLayersInnerAdapter;
        floatPendantLayersInnerAdapter3.addChildClickViewIds(new int[]{R.id.ll_item_container});
        floatPendantLayersInnerAdapter3.setOnItemChildClickListener(new e(floatPendantLayersInnerAdapter3, pendantTierBean, tierName));
        speedRecyclerView.setAdapter(floatPendantLayersInnerAdapter3);
        this.d.put(tierName, Integer.valueOf(i2));
        speedRecyclerView.scrollToPosition(i2);
        d(speedRecyclerView);
        r(false, baseViewHolder, isYanBo);
        baseViewHolder.getView(R.id.tv_btn_use_pendant).setOnClickListener(new f(relevancePedantList, tierName));
        baseViewHolder.getView(R.id.tv_btn_unselect).setOnClickListener(new g(relevancePedantList, speedRecyclerView, baseViewHolder, isYanBo));
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_current_sel_counts);
        if (i3 != -1) {
            textView.setVisibility(0);
            textView.setText((i2 + 1) + "/" + relevancePedantList.size());
            return;
        }
        textView.setVisibility(4);
    }

    public final void h(int i2) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i2);
        }
    }

    public final void i(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void j(BgBean bgBean) {
        this.b = bgBean;
        this.h = bgBean.isProtect();
        if (glide.r_.a.n.d.v) {
            for (int i2 = 0; i2 < getData().size(); i2++) {
                if (TextUtils.equals(((PendantTierBean) getData().get(i2)).getTierName(), "D")) {
                    notifyItemChanged(i2);
                }
            }
        }
        notifyItemChanged(getData().size() - 1);
    }

    public void k(TemplateEntity templateEntity) {
        this.e = templateEntity;
    }

    public void l(boolean z) {
        this.i = z;
    }

    public void m(int i2) {
    }

    public void n(int i2) {
        this.j = i2;
    }

    public void o(boolean z) {
        this.g = z;
        notifyDataSetChanged();
    }

    public void p(boolean z) {
        this.f21f = z;
        notifyDataSetChanged();
    }

    public void q(boolean z) {
        this.k = z;
    }

    public void r(boolean z, BaseViewHolder baseViewHolder, boolean z2) {
        if (z) {
            baseViewHolder.getView(R.id.ll_pop_container).setVisibility(0);
            baseViewHolder.getView(R.id.iv_arrow).setVisibility(0);
            baseViewHolder.getView(R.id.tv_pendant_relevance_desc).setVisibility(8);
        } else {
            baseViewHolder.getView(R.id.ll_pop_container).setVisibility(8);
            baseViewHolder.getView(R.id.iv_arrow).setVisibility(4);
            if (z2) {
                baseViewHolder.getView(R.id.tv_pendant_relevance_desc).setVisibility(0);
            } else {
                baseViewHolder.getView(R.id.tv_pendant_relevance_desc).setVisibility(8);
            }
        }
    }
}
