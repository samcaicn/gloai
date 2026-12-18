package com.luxin.yichuang.adapter;

import android.view.View;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.g.e;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PendantTierSelAdapter extends BaseRecyclerAdapter<PendantTierBean> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a(PendantTierSelAdapter pendantTierSelAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.n("多层体验");
        }
    }

    public PendantTierSelAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_pendant_tier_sel, list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
    
        if (r8.equals("V") == false) goto L21;
     */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r12, com.luxin.yichuang.bean.PendantTierBean r13) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.PendantTierSelAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.luxin.yichuang.bean.PendantTierBean):void");
    }
}
