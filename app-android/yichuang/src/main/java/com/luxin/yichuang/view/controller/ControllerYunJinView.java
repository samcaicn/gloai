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
import com.luxin.yichuang.adapter.YunJinAdapter;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.luxin.yichuang.template.db.entity.YunJinEntity;
import glide.r_.a.d.w;
import glide.r_.a.n.g.v;
import glide.r_.a.p.e0;
import glide.w_.a.m.f;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ControllerYunJinView extends LinearLayout {
    public List<YunJinEntity> a;
    public YunJinAdapter b;
    public c c;

    @BindView(R.id.rv_yun_jin)
    public RecyclerView rvYunJin;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            YunJinEntity yunJinEntity = (YunJinEntity) ControllerYunJinView.this.b.getItem(i);
            if (view.getId() != 2131363540) {
                return;
            }
            if (yunJinEntity.getId() == null) {
                if (TextUtils.equals(v.e().f(), yunJinEntity.getYunJinName())) {
                    ControllerYunJinView.this.d("O");
                    return;
                }
                return;
            }
            boolean z = true;
            if (!glide.w_.a.b.b.a && (!TextUtils.equals(v.e().c(), yunJinEntity.getYunJinName()) || !glide.w_.a.b.b.f416f)) {
                z = false;
            }
            if (!z) {
                if (ControllerYunJinView.this.c != null) {
                    ControllerYunJinView.this.c.a("该运镜需要直播端账号开通SVIP才可以操作！");
                }
            } else {
                ControllerYunJinView.this.d('O' + glide.a(yunJinEntity));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<YunJinEntity>> {
        public b(ControllerYunJinView controllerYunJinView) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a(String str);

        void onClose();
    }

    public ControllerYunJinView(@NonNull Context context) {
        this(context, null);
    }

    public final void d(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @OnClick({R.id.tv_yun_jin_close})
    public void onClick(View view) {
        c cVar;
        e0.a(getContext(), 90);
        if (view.getId() == 2131365679 && (cVar = this.c) != null) {
            cVar.onClose();
        }
    }

    public void setLiveCmdEvent(w wVar) {
        String c2 = wVar.c();
        if (wVar.d() == 22 && !TextUtils.isEmpty(c2)) {
            List list = (List) glide.c().fromJson(c2, new b(this).getType());
            this.a.clear();
            YunJinEntity yunJinEntity = new YunJinEntity();
            yunJinEntity.setYunJinName(v.e().f());
            this.a.add(yunJinEntity);
            this.a.addAll(list);
            this.b.notifyDataSetChanged();
            return;
        }
        if (wVar.d() == 23) {
            if (TextUtils.isEmpty(c2)) {
                this.b.c(null);
            } else {
                this.b.c((YunJinEntity) glide.c().fromJson(c2, YunJinEntity.class));
            }
            this.b.notifyDataSetChanged();
        }
    }

    public void setOnCloseCallback(c cVar) {
        this.c = cVar;
    }

    public ControllerYunJinView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ControllerYunJinView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_controller_yun_jin, (ViewGroup) this, true));
        this.rvYunJin.setLayoutManager(new GridLayoutManager(getContext(), 4));
        YunJinEntity yunJinEntity = new YunJinEntity();
        yunJinEntity.setYunJinName(v.e().f());
        this.a.add(yunJinEntity);
        YunJinAdapter yunJinAdapter = new YunJinAdapter(this.a, R.layout.item_yun_jin);
        this.b = yunJinAdapter;
        yunJinAdapter.addChildClickViewIds(new int[]{R.id.ll_yun_jin_root_view, R.id.iv_yun_jin_set});
        this.b.setOnItemChildClickListener(new a());
        this.rvYunJin.setAdapter(this.b);
    }
}
