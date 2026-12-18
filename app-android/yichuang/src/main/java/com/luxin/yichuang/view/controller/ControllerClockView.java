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
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.ClockAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.ClockEntity;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerClockView extends LinearLayout {
    public final List<ClockEntity> a;
    public final ClockAdapter b;

    @BindView(R.id.rv_fen_shen)
    public RecyclerView rvClock;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            ClockEntity clockEntity = (ClockEntity) ControllerClockView.this.b.getItem(i);
            String clockName = clockEntity.getClockName();
            if (TextUtils.equals(clockName, "不使用时钟")) {
                ControllerClockView.this.c("T");
                return;
            }
            boolean z = true;
            if (!glide.w_.a.b.b.a && !TextUtils.equals(clockName, "无边框白字") && !TextUtils.equals(clockName, "无边框黑字") && (!glide.w_.a.b.b.d || (!TextUtils.equals(clockName, "常规-蓝色") && !TextUtils.equals(clockName, "常规-金属")))) {
                z = false;
            }
            if (z) {
                ClockEntity b = ControllerClockView.this.b.b();
                if (b != null && TextUtils.equals(b.getClockName(), clockEntity.getClockName())) {
                    ControllerClockView.this.c("T");
                    return;
                }
                ControllerClockView.this.c('T' + glide.a(clockEntity));
                return;
            }
            c.c().l(new j("该时钟需要直播端账号开通SVIP才可以使用！"));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<ClockEntity>> {
        public b(ControllerClockView controllerClockView) {
        }
    }

    public ControllerClockView(@NonNull Context context) {
        this(context, null);
    }

    public final void c(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String c = wVar.c();
        if (wVar.d() == 26 && !TextUtils.isEmpty(c)) {
            List list = (List) glide.c().fromJson(c, new b(this).getType());
            this.a.clear();
            this.a.addAll(list);
            this.b.notifyDataSetChanged();
            return;
        }
        if (wVar.d() == 27) {
            if (TextUtils.isEmpty(c)) {
                this.b.c(null);
            } else {
                this.b.c((ClockEntity) glide.c().fromJson(c, ClockEntity.class));
            }
            this.b.notifyDataSetChanged();
        }
    }

    public ControllerClockView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerClockView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_fen_shen, (ViewGroup) this, true));
        this.rvClock.setLayoutManager(new GridLayoutManager(getContext(), 4));
        ClockAdapter clockAdapter = new ClockAdapter(arrayList);
        this.b = clockAdapter;
        clockAdapter.setOnItemClickListener(new a());
        this.rvClock.setAdapter(clockAdapter);
    }
}
