package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.luxin.yichuang.R;
import com.luxin.yichuang.adapter.FenShenAddAdapter;
import com.luxin.yichuang.template.db.entity.FenShenEntity;
import java.util.ArrayList;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenAddSelPop extends BasePopupWindow {
    public FenShenAddAdapter k;
    public b l;

    @BindView(R.id.recyclerView)
    public RecyclerView recyclerView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements glide.i_.a.a.a.g.b {
        public a() {
        }

        public void a(@NonNull BaseQuickAdapter baseQuickAdapter, @NonNull View view, int i) {
            FenShenEntity fenShenEntity = (FenShenEntity) FenShenAddSelPop.this.k.getItem(i);
            if (view.getId() == 2131363121 && FenShenAddSelPop.this.l != null) {
                FenShenAddSelPop.this.l.a(fenShenEntity);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(FenShenEntity fenShenEntity);
    }

    public FenShenAddSelPop(Context context) {
        super(context);
        W(17);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
        this.recyclerView.setLayoutManager(new GridLayoutManager(i(), 3));
        FenShenAddAdapter fenShenAddAdapter = new FenShenAddAdapter(new ArrayList());
        this.k = fenShenAddAdapter;
        fenShenAddAdapter.addChildClickViewIds(new int[]{R.id.ll_fen_shen_root_view});
        this.k.setOnItemChildClickListener(new a());
        this.recyclerView.setAdapter(this.k);
    }

    public void a0() {
        super.a0();
        ArrayList arrayList = new ArrayList();
        FenShenEntity fenShenEntity = new FenShenEntity();
        fenShenEntity.setFenShenName("镜像分身");
        fenShenEntity.setFenShenType(1);
        FenShenEntity fenShenEntity2 = new FenShenEntity();
        fenShenEntity2.setFenShenName("左右分身");
        fenShenEntity2.setFenShenType(2);
        FenShenEntity fenShenEntity3 = new FenShenEntity();
        fenShenEntity3.setFenShenName("幻影分身");
        fenShenEntity3.setFenShenType(5);
        arrayList.add(fenShenEntity3);
        arrayList.add(fenShenEntity2);
        arrayList.add(fenShenEntity);
        this.k.setList(arrayList);
    }

    public View b() {
        View e = e(R.layout.pop_fen_shen_add_sel);
        ButterKnife.bind(this, e);
        return e;
    }

    public void g0(b bVar) {
        this.l = bVar;
    }

    @OnClick({2131362404})
    public void onClick(View view) {
        b bVar;
        if (view.getId() == 2131362404 && (bVar = this.l) != null) {
            bVar.a(null);
        }
    }
}
