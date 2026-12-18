package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
import com.luxin.yichuang.adapter.RxTsAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.RxTsEntity;
import glide.r_.a.d.w;
import glide.r_.a.p.e0;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerRxTsView extends LinearLayout {
    public List<RxTsEntity> a;
    public RxTsAdapter b;
    public c c;

    @BindView(R.id.rv_ts)
    public RecyclerView rvTs;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            RxTsEntity rxTsEntity = (RxTsEntity) ControllerRxTsView.this.b.getItem(i);
            if (view.getId() != 2131362285) {
                return;
            }
            if (ControllerRxTsView.this.b.c() == rxTsEntity.getCreateTime()) {
                ControllerRxTsView.this.b.d(null);
                ControllerRxTsView.this.d("Z02");
                return;
            }
            ControllerRxTsView.this.d("Z02" + glide.a(rxTsEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<RxTsEntity>> {
        public b(ControllerRxTsView controllerRxTsView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void onClose();
    }

    public ControllerRxTsView(@NonNull Context context) {
        this(context, null);
    }

    public final void c(int i) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.E(i);
        }
    }

    public final void d(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.tv_yun_jin_close, R.id.tv_ts_pz})
    public void onClick(View view) {
        c cVar;
        e0.a(getContext(), 90);
        int id = view.getId();
        if (id == 2131365550) {
            c(920);
        } else if (id == 2131365679 && (cVar = this.c) != null) {
            cVar.onClose();
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String c2 = wVar.c();
        if (wVar.d() == 32 && !TextUtils.isEmpty(c2)) {
            List list = (List) glide.c().fromJson(c2, new b(this).getType());
            this.a.clear();
            this.a.addAll(list);
            RxTsAdapter rxTsAdapter = this.b;
            if (rxTsAdapter != null) {
                rxTsAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (wVar.d() != 33 || this.b == null) {
            return;
        }
        if (TextUtils.isEmpty(c2)) {
            this.b.d(null);
        } else {
            this.b.d((RxTsEntity) glide.c().fromJson(c2, RxTsEntity.class));
        }
    }

    public void setOnCloseCallback(c cVar) {
        this.c = cVar;
    }

    public ControllerRxTsView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerRxTsView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_rx_ts, (ViewGroup) this, true));
        this.rvTs.setLayoutManager(new GridLayoutManager(getContext(), 4));
        RxTsAdapter rxTsAdapter = new RxTsAdapter(this.a);
        this.b = rxTsAdapter;
        rxTsAdapter.e(true);
        this.b.addChildClickViewIds(new int[]{R.id.fl_ts_root});
        this.b.setOnItemChildClickListener(new a());
        this.rvTs.setAdapter(this.b);
    }
}
