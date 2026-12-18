package com.luxin.yichuang.pop;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveThemeBean;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import glide.w_.a.m.f;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TdScBhSetPop extends BasePopupWindow {

    @BindView(R.id.iv_cover1)
    public ImageView ivCover1;

    @BindView(R.id.iv_cover2)
    public ImageView ivCover2;

    @BindView(R.id.iv_cover3)
    public ImageView ivCover3;

    @BindView(R.id.iv_cover4)
    public ImageView ivCover4;
    public glide.w_.a.i.b.a k;
    public boolean l;

    @BindView(R.id.switch_sc_bh)
    public Switch switchScBh;

    @BindView(R.id.tv_cjz_name)
    public TextView tvCjzName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a(TdScBhSetPop tdScBhSetPop) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (!compoundButton.isPressed()) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends TypeToken<List<BgBean>> {
        public b(TdScBhSetPop tdScBhSetPop) {
        }
    }

    public TdScBhSetPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099698));
        this.switchScBh.setOnCheckedChangeListener(new a(this));
    }

    public View b() {
        View e = e(R.layout.pop_sc_bh_set);
        ButterKnife.bind(this, e);
        return e;
    }

    public boolean e0() {
        return this.switchScBh.isChecked();
    }

    public void f0(LiveThemeBean liveThemeBean) {
        this.tvCjzName.setText(liveThemeBean.getName());
        Activity i = i();
        for (int i2 = 0; i2 < liveThemeBean.getList().size(); i2++) {
            if (i2 == 0) {
                glide.g_.a.b.t(i).t(liveThemeBean.getList().get(i2).getPicUrl()).A0(this.ivCover1);
            }
            if (i2 == 1) {
                glide.g_.a.b.t(i).t(liveThemeBean.getList().get(i2).getPicUrl()).A0(this.ivCover2);
            }
            if (i2 == 2) {
                glide.g_.a.b.t(i).t(liveThemeBean.getList().get(i2).getPicUrl()).A0(this.ivCover3);
            }
            if (i2 == 3) {
                glide.g_.a.b.t(i).t(liveThemeBean.getList().get(i2).getPicUrl()).A0(this.ivCover4);
            }
        }
        if (TextUtils.isEmpty(liveThemeBean.getThemejson())) {
            return;
        }
        List list = (List) glide.c().fromJson(((TemplateEntity) glide.b(liveThemeBean.getThemejson(), TemplateEntity.class)).getBgBeanJson(), new b(this).getType());
        if (list == null || list.size() <= 0) {
            return;
        }
        boolean isProtect = ((BgBean) list.get(0)).isProtect();
        this.l = isProtect;
        this.switchScBh.setChecked(isProtect);
    }

    public void g0(glide.w_.a.i.b.a aVar) {
        this.k = aVar;
    }

    @OnClick({2131364299, 2131364579, 2131362404})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131362404) {
            f();
            return;
        }
        if (id != 2131364299) {
            if (id != 2131364579) {
                return;
            }
            glide.w_.a.i.b.a aVar = this.k;
            if (aVar != null) {
                aVar.cancel();
            }
            f();
            return;
        }
        if (this.l != this.switchScBh.isChecked()) {
            glide.w_.a.i.b.a aVar2 = this.k;
            if (aVar2 != null) {
                aVar2.affirm();
            }
        } else {
            glide.w_.a.m.b.f("保护状态未改变");
        }
        f();
    }
}
