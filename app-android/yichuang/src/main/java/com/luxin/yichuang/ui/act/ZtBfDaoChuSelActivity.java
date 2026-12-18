package com.luxin.yichuang.ui.act;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.TemplateManageAdapter;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.TemplateEntity;
import com.six.common.base.BaseActivity;
import com.six.common.view.NoDataView;
import glide.r_.a.n.g.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ZtBfDaoChuSelActivity extends BaseActivity {
    public boolean g;
    public TemplateManageAdapter h;
    public final Gson i = new Gson();

    @BindView(R.id.iv_checkbox)
    public ImageView ivCheckbox;

    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;

    @BindView(R.id.tv_sel_num)
    public TextView tvSelNum;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TypeToken<List<BgBean>> {
        public a(ZtBfDaoChuSelActivity ztBfDaoChuSelActivity) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements glide.i_.a.a.a.g.b {
        public b() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            TemplateEntity templateEntity = (TemplateEntity) ZtBfDaoChuSelActivity.this.h.getData().get(i);
            boolean z = !templateEntity.isCheck();
            templateEntity.setCheck(z);
            Iterator it = ZtBfDaoChuSelActivity.this.h.getData().iterator();
            boolean z2 = true;
            int i2 = 0;
            while (it.hasNext()) {
                if (((TemplateEntity) it.next()).isCheck()) {
                    i2++;
                } else {
                    z2 = false;
                }
            }
            if (!z) {
                ZtBfDaoChuSelActivity.this.ivCheckbox.setImageResource(2131231249);
                ZtBfDaoChuSelActivity.this.g = false;
            } else if (z2) {
                ZtBfDaoChuSelActivity.this.ivCheckbox.setImageResource(2131231248);
                ZtBfDaoChuSelActivity.this.g = true;
            }
            ZtBfDaoChuSelActivity.this.tvSelNum.setText(i2 + "个\n场景组");
            ZtBfDaoChuSelActivity.this.h.notifyItemChanged(i);
        }
    }

    public static void H(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ZtBfDaoChuSelActivity.class));
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return R.layout.activity_zt_bf_dao_chu_sel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnClick({R.id.ll_checkbox, R.id.tv_go, R.id.tv_me_bf})
    public void onClick(View view) {
        int id = view.getId();
        if (id == 2131363064) {
            boolean z = !this.g;
            this.g = z;
            if (z) {
                this.ivCheckbox.setImageResource(2131231248);
                this.tvSelNum.setText(this.h.getData().size() + "个\n场景组");
            } else {
                this.ivCheckbox.setImageResource(2131231249);
                this.tvSelNum.setText("0个\n场景组");
            }
            this.h.a(this.g);
            return;
        }
        if (id != 2131364845) {
            if (id != 2131365034) {
                return;
            }
            l();
            ZtBfMyBfActivity.I(this);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TemplateEntity templateEntity : this.h.getData()) {
            if (templateEntity.isCheck()) {
                arrayList.add(Integer.valueOf(a.a(templateEntity.getId().longValue())));
            }
        }
        if (arrayList.size() == 0) {
            glide.w_.a.m.b.f("请先选择需要导出的场景组");
        } else {
            l();
            ZtBfDaoChuActivity.h0(this, arrayList);
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.e.setTitle("选择需要导出的场景组");
        this.e.f(0);
        this.e.setIvBg(2131099969);
        this.e.a();
        this.tvSelNum.setText("0个\n场景组");
        RecyclerView recyclerView = this.recyclerView;
        l();
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        List<TemplateEntity> m = s.i().m();
        TemplateEntity y = s.i().y();
        if (y != null && ((List) this.i.fromJson(y.getBgBeanJson(), new a(this).getType())).size() > 0) {
            m.add(0, y);
        }
        TemplateManageAdapter templateManageAdapter = new TemplateManageAdapter(m);
        this.h = templateManageAdapter;
        templateManageAdapter.addChildClickViewIds(new int[]{R.id.card_content});
        this.h.addChildClickViewIds(new int[]{R.id.checkbox_is_sel});
        this.h.setOnItemChildClickListener(new b());
        this.recyclerView.setAdapter(this.h);
        l();
        this.h.setEmptyView(new NoDataView(this));
    }
}
