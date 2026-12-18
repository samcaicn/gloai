package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.PendantClassifyAdapter;
import com.luxin.yichuang.template.db.entity.PendantClassifyEntity;
import glide.r_.a.n.d;
import java.util.List;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ChoiseClassifyPop extends BasePopupWindow {
    public Context k;
    public List<PendantClassifyEntity> l;
    public b m;

    @BindView(R.id.rv_classify)
    public RecyclerView rvClassify;

    @BindView(R.id.tv_btn_cancle)
    public TextView tvBtnCancle;

    @BindView(2131365531)
    public TextView tvTitle;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            if (view.getId() != 2131363184) {
                return;
            }
            b bVar = ChoiseClassifyPop.this.m;
            if (bVar != null) {
                bVar.a(i);
            }
            ChoiseClassifyPop.this.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(int i);
    }

    public ChoiseClassifyPop(Context context, List<PendantClassifyEntity> list) {
        super(context);
        this.k = context;
        W(17);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
        this.l = list;
        e0();
        this.tvTitle.setText("将挂件移动到哪个分类");
        if (d.e) {
            this.tvTitle.setText("将贴纸移动到哪个分类");
        }
    }

    public View b() {
        View e = e(R.layout.pop_choise_classify);
        ButterKnife.bind(this, e);
        return e;
    }

    public final void e0() {
        this.rvClassify.setLayoutManager(new LinearLayoutManager(this.k));
        PendantClassifyAdapter pendantClassifyAdapter = new PendantClassifyAdapter(this.l);
        this.rvClassify.setAdapter(pendantClassifyAdapter);
        pendantClassifyAdapter.addChildClickViewIds(new int[]{R.id.ll_item_container});
        pendantClassifyAdapter.setOnItemChildClickListener(new a());
    }

    public void f0(b bVar) {
        this.m = bVar;
    }

    @OnClick({R.id.rv_classify, R.id.tv_btn_cancle})
    public void onClick(View view) {
        if (view.getId() != 2131364424) {
            return;
        }
        f();
    }
}
