package com.luxin.yichuang.pop;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.LocusEntity;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusEditPop extends BasePopupWindow {
    public a k;

    @BindView(R.id.tv_locus_change_index)
    public TextView tvLocusChangeIndex;

    @BindView(R.id.tv_locus_locus_del)
    public TextView tvLocusDel;

    @BindView(R.id.tv_locus_edit)
    public TextView tvLocusEdit;

    @BindView(R.id.tv_locus_name)
    public TextView tvLocusName;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(int i);
    }

    public LocusEditPop(Context context) {
        super(context);
        W(80);
        P(false);
        T(false);
        Q(context.getResources().getColor(2131099961));
        N(false);
        l().setFocusable(false);
        U(true);
    }

    public void a0() {
        super.a0();
    }

    public View b() {
        View e = e(R.layout.pop_locus_edit);
        ButterKnife.bind(this, e);
        return e;
    }

    public void e0(a aVar) {
        this.k = aVar;
    }

    public void f0(LocusEntity locusEntity) {
        this.tvLocusName.setText(locusEntity.getLocusAnimName());
    }

    @OnClick({R.id.tv_rename, R.id.tv_fold, R.id.tv_locus_edit, R.id.tv_locus_locus_use_cj, R.id.tv_locus_locus_copy, R.id.tv_locus_change_index, R.id.tv_locus_locus_del})
    public void onClick(View view) {
        if (view.getId() == 2131364787) {
            f();
            return;
        }
        a aVar = this.k;
        if (aVar != null) {
            aVar.a(view.getId());
        }
    }
}
