package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.luxin.yichuang.adapter.CjSelAdapter4;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.app.CommonApp;
import glide.g_.a.e;
import glide.i_.a.a.a.g.d;
import glide.r_.a.p.e0;
import glide.r_.a.p.n;
import glide.w_.a.m.f;
import glide.w_.a.m.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerSelCjzCjView extends LinearLayout {
    public CjSelAdapter4 a;
    public boolean b;
    public int c;

    @BindView(R.id.fl_one_use_show)
    public FrameLayout flOneUseShow;

    @BindView(R.id.iv_cj_cover_help)
    public ImageView ivCjCoverHelp;

    @BindView(R.id.rv_cjz_cj)
    public RecyclerView rvCjzCj;

    @BindView(R.id.tv_cj_name_help)
    public TextView tvCjNameHelp;

    @BindView(R.id.tv_cjz_name)
    public TextView tvCjzName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d {
        public a() {
        }

        public void onItemClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i) {
            if (!(ControllerSelCjzCjView.this.b && ControllerSelCjzCjView.this.c == i)) {
                int d = i.d("ykq_sel_cj_cunt", 0);
                if (d <= 5) {
                    i.k("ykq_sel_cj_cunt", d + 1);
                }
                ControllerSelCjzCjView.this.e('i' + glide.a(ControllerSelCjzCjView.this.a.getItem(i)));
            }
            n.W().V().m();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(ControllerSelCjzCjView controllerSelCjzCjView) {
        }
    }

    public ControllerSelCjzCjView(@NonNull Context context) {
        this(context, null);
    }

    public final void e(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.tv_close_pop, R.id.fl_one_use_show, R.id.iv_zd, R.id.iv_cj_cover_help})
    public void onClick(View view) {
        e0.a(getContext(), 90);
        int id = view.getId();
        if (id != 2131362401 && id != 2131362910) {
            if (id != 2131364622) {
                return;
            }
            n.W().V().m();
            return;
        }
        if (!(this.b && this.c == 0)) {
            e('i' + glide.a(this.a.getItem(0)));
        }
        n.W().V().m();
        this.flOneUseShow.setVisibility(8);
    }

    public void setTemplateEntity(TemplateEntity templateEntity, boolean z, int i) {
        this.b = z;
        this.c = i;
        this.tvCjzName.setText(templateEntity.getTemplateName());
        List list = (List) glide.c().fromJson(templateEntity.getBgBeanJson(), new b(this).getType());
        this.a.c(z);
        this.a.b(i);
        this.a.setList(list);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0 || i.d("is_show_cj_sel_ykq", 0) >= 1 || this.a.getData().size() <= 0) {
            return;
        }
        BgBean bgBean = (BgBean) this.a.getItem(0);
        this.flOneUseShow.setVisibility(0);
        this.tvCjNameHelp.setText(bgBean.getBgName());
        e i2 = glide.g_.a.b.u(CommonApp.e()).i();
        i2.G0(bgBean.getBgThumbnailUrl());
        i2.Z(2131232369).i(2131232369).A0(this.ivCjCoverHelp);
        i.k("is_show_cj_sel_ykq", 1);
    }

    public ControllerSelCjzCjView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerSelCjzCjView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_sel_cjz_cj, (ViewGroup) this, true));
        this.flOneUseShow.setVisibility(8);
        this.rvCjzCj.setLayoutManager(new GridLayoutManager(getContext(), 3));
        CjSelAdapter4 cjSelAdapter4 = new CjSelAdapter4(new ArrayList());
        this.a = cjSelAdapter4;
        cjSelAdapter4.setOnItemClickListener(new a());
        this.rvCjzCj.setAdapter(this.a);
    }
}
