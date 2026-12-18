package com.luxin.yichuang.view.controller;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.LocusAllAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.n.g.k;
import glide.r_.a.p.e0;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerLocusAllView extends FrameLayout {
    public boolean a;
    public LocusAllAdapter b;
    public ControllerLocusRxSetView c;
    public final List<LocusEntity> d;
    public LocusEntity e;

    @BindView(R.id.rv_rx_all_locus)
    public RecyclerView rvRxAllLocus;

    @BindView(R.id.tv_locus_use)
    public TextView tvLocusUse;

    @BindView(R.id.tv_no_data)
    public TextView tvNoData;

    @BindView(R.id.tv_tc_title)
    public TextView tvTcTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            ControllerLocusAllView controllerLocusAllView = ControllerLocusAllView.this;
            controllerLocusAllView.e = (LocusEntity) controllerLocusAllView.b.getItem(i);
            int id = view.getId();
            if (id == 2131362454) {
                ControllerLocusAllView.this.f("E37-" + ControllerLocusAllView.this.e.getId() + "-0");
                return;
            }
            if (id != 2131363221) {
                return;
            }
            if (TextUtils.equals(ControllerLocusAllView.this.e.getLocusAnimName(), k.c().b())) {
                ControllerLocusAllView.this.c.setVisibility(0);
                ControllerLocusAllView.this.f("E36-100000");
            } else {
                if (TextUtils.equals(ControllerLocusAllView.this.e.getLocusAnimName(), k.c().d())) {
                    ControllerLocusAllView.this.f("E36-0");
                    return;
                }
                ControllerLocusAllView.this.f("E36-" + ControllerLocusAllView.this.e.getId());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<LocusEntity>> {
        public b(ControllerLocusAllView controllerLocusAllView) {
        }
    }

    public ControllerLocusAllView(Context context) {
        this(context, null);
    }

    public final void f(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public long getClickLocusEntityId() {
        LocusEntity locusEntity = this.e;
        if (locusEntity == null || locusEntity.getId() == null) {
            return 0L;
        }
        return this.e.getId().longValue();
    }

    @OnClick({R.id.tv_locus_use, R.id.tv_locus_close_tc})
    public void onClick(View view) {
        e0.a(view.getContext(), 90);
        int id = view.getId();
        if (id == 2131364982) {
            if (this.a) {
                this.b.c(null);
                f("E36-0");
            }
            setVisibility(8);
            return;
        }
        if (id != 2131365001) {
            return;
        }
        if (this.e == null) {
            c.c().l(new j("请先选择轨迹"));
            return;
        }
        f("E37-" + this.e.getId() + "-0");
    }

    public void setControllerLocusRxSetView(ControllerLocusRxSetView controllerLocusRxSetView) {
        this.c = controllerLocusRxSetView;
    }

    public void setIsSelLocus(boolean z) {
        this.a = z;
        ArrayList arrayList = new ArrayList();
        if (z) {
            this.tvTcTitle.setText("人像层 选择轨迹");
            this.tvLocusUse.setVisibility(0);
            if (this.e != null) {
                this.tvLocusUse.setBackgroundResource(2131232576);
            } else {
                this.tvLocusUse.setBackgroundResource(R.drawable.sel_login_btn_un2);
            }
        } else {
            this.tvTcTitle.setText("人像轨迹模板");
            this.tvLocusUse.setVisibility(8);
            LocusEntity locusEntity = new LocusEntity();
            locusEntity.setLocusAnimName(k.c().b());
            arrayList.add(locusEntity);
            LocusEntity locusEntity2 = new LocusEntity();
            locusEntity2.setLocusAnimName(k.c().d());
            arrayList.add(locusEntity2);
        }
        arrayList.addAll(this.d);
        this.b.d(z);
        LocusAllAdapter locusAllAdapter = this.b;
        if (locusAllAdapter != null) {
            locusAllAdapter.setList(arrayList);
        }
        this.tvNoData.setVisibility(8);
        if (z && arrayList.size() == 0) {
            this.tvNoData.setVisibility(0);
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String c = wVar.c();
        int d = wVar.d();
        if (d == 36 && !TextUtils.isEmpty(c)) {
            this.d.clear();
            List list = (List) glide.c().fromJson(c, new b(this).getType());
            if (list != null && list.size() > 0) {
                this.d.addAll(list);
                ArrayList arrayList = new ArrayList();
                if (!this.a) {
                    LocusEntity locusEntity = new LocusEntity();
                    locusEntity.setLocusAnimName(k.c().b());
                    arrayList.add(locusEntity);
                    LocusEntity locusEntity2 = new LocusEntity();
                    locusEntity2.setLocusAnimName(k.c().d());
                    arrayList.add(locusEntity2);
                }
                arrayList.addAll(this.d);
                this.b.d(this.a);
                this.b.c(null);
                LocusAllAdapter locusAllAdapter = this.b;
                if (locusAllAdapter != null) {
                    locusAllAdapter.setList(arrayList);
                }
                this.tvNoData.setVisibility(8);
                if (this.a && arrayList.size() == 0) {
                    this.tvNoData.setVisibility(0);
                }
            }
        }
        if (d != 37 || TextUtils.isEmpty(c)) {
            return;
        }
        String[] split = c.split("-");
        if (TextUtils.equals("36", split[0])) {
            int parseInt = Integer.parseInt(split[1]);
            if (parseInt == 0) {
                if (this.a) {
                    return;
                }
                this.b.c(null);
                return;
            }
            for (LocusEntity locusEntity3 : this.d) {
                if (locusEntity3.getId().longValue() == parseInt) {
                    this.e = locusEntity3;
                    this.tvLocusUse.setBackgroundResource(2131232576);
                    this.b.c(locusEntity3);
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ControllerLocusAllView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ControllerLocusAllView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_locus_all, (ViewGroup) this, true));
        this.rvRxAllLocus.setLayoutManager(new GridLayoutManager(getContext(), 4));
        LocusAllAdapter locusAllAdapter = new LocusAllAdapter(new ArrayList());
        this.b = locusAllAdapter;
        locusAllAdapter.e(true);
        this.b.addChildClickViewIds(new int[]{R.id.ll_locus_root, R.id.iv_edit_change});
        this.b.setOnItemChildClickListener(new a());
        this.rvRxAllLocus.setAdapter(this.b);
    }
}
