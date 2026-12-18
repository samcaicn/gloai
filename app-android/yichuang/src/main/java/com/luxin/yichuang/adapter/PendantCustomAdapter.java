package com.luxin.yichuang.adapter;

import android.widget.TextView;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.c;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantCustomAdapter extends BaseRecyclerAdapter<PendantCustomEntity> {
    public int a;

    public PendantCustomAdapter(@Nullable List<PendantCustomEntity> list) {
        super(R.layout.item_pendant_custom, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0258  */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r19, com.luxin.yichuang.template.db.entity.PendantCustomEntity r20) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.PendantCustomAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.luxin.yichuang.template.db.entity.PendantCustomEntity):void");
    }

    public final boolean b(PendantCustomEntity pendantCustomEntity, TextView textView) {
        for (BgBean.RelevancePendantBean relevancePendantBean : c.i) {
            if (pendantCustomEntity.getId().longValue() == relevancePendantBean.getId()) {
                String str = "已关联到\n第" + d0.a(relevancePendantBean.getTier());
                pendantCustomEntity.setTier(relevancePendantBean.getTier());
                textView.setText(str);
                textView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final void c(PendantCustomEntity pendantCustomEntity) {
        for (PendantCustomEntity pendantCustomEntity2 : d.g()) {
            if (pendantCustomEntity.equals(pendantCustomEntity2)) {
                pendantCustomEntity.setSel(true);
                pendantCustomEntity.setTier(pendantCustomEntity2.getTier());
                return;
            }
        }
        pendantCustomEntity.setSel(false);
    }

    public void d(int i) {
        this.a = i;
    }
}
