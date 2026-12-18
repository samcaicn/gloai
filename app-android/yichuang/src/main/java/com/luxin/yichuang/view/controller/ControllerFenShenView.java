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
import com.luxin.yichuang.adapter.FenShenAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import glide.i_.a.a.a.g.d;
import glide.r_.a.d.j;
import glide.r_.a.d.w;
import glide.r_.a.n.g.g;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;
import q.a.a.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerFenShenView extends LinearLayout {
    public List<FenShenEntity> a;
    public FenShenAdapter b;

    @BindView(R.id.rv_fen_shen)
    public RecyclerView rvFenShen;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            FenShenEntity fenShenEntity = (FenShenEntity) ControllerFenShenView.this.b.getItem(i);
            if (fenShenEntity.getId() == null) {
                ControllerFenShenView.this.c("Q");
                return;
            }
            int fenShenType = fenShenEntity.getFenShenType();
            boolean z = false;
            boolean z2 = fenShenType == 7 || fenShenType == 9;
            if (!glide.w_.a.b.b.a) {
                if (!glide.w_.a.b.b.d || (fenShenType != 3 && fenShenType != 4 && fenShenType != 6 && fenShenType != 7)) {
                    z = true;
                }
                if (z) {
                    if (z2) {
                        if (!glide.w_.a.b.b.f416f) {
                            c.c().l(new j("分身功能需要直播端账号开通SVIP才可以使用！"));
                            return;
                        }
                    } else {
                        c.c().l(new j("分身功能需要直播端账号开通SVIP才可以使用！"));
                        return;
                    }
                }
            }
            FenShenEntity b = ControllerFenShenView.this.b.b();
            if (b != null && b.getId().equals(fenShenEntity.getId())) {
                ControllerFenShenView.this.c("Q");
                return;
            }
            ControllerFenShenView.this.c('Q' + glide.a(fenShenEntity));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<FenShenEntity>> {
        public b(ControllerFenShenView controllerFenShenView) {
        }
    }

    public ControllerFenShenView(@NonNull Context context) {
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
        if (wVar.d() == 24 && !TextUtils.isEmpty(c)) {
            List list = (List) glide.c().fromJson(c, new b(this).getType());
            this.a.clear();
            FenShenEntity fenShenEntity = new FenShenEntity();
            fenShenEntity.setFenShenName(g.c().d());
            this.a.add(fenShenEntity);
            this.a.addAll(list);
            this.b.notifyDataSetChanged();
            return;
        }
        if (wVar.d() == 25) {
            if (TextUtils.isEmpty(c)) {
                this.b.c(null);
            } else {
                this.b.c((FenShenEntity) glide.c().fromJson(c, FenShenEntity.class));
            }
            this.b.notifyDataSetChanged();
        }
    }

    public ControllerFenShenView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerFenShenView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_fen_shen, (ViewGroup) this, true));
        this.rvFenShen.setLayoutManager(new GridLayoutManager(getContext(), 4));
        FenShenAdapter fenShenAdapter = new FenShenAdapter(this.a);
        this.b = fenShenAdapter;
        fenShenAdapter.d(true);
        this.b.setOnItemClickListener(new a());
        this.rvFenShen.setAdapter(this.b);
    }
}
