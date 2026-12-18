package com.luxin.yichuang.adapter;

import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAdapter extends BaseRecyclerAdapter<BgBean.locusAnimBean> {
    public boolean a;

    public LocusAdapter(@Nullable List<BgBean.locusAnimBean> list) {
        super(R.layout.item_locus, list);
        c.i(60.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0113  */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r18, com.luxin.yichuang.template.db.entity.BgBean.locusAnimBean r19) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.LocusAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.luxin.yichuang.template.db.entity.BgBean$locusAnimBean):void");
    }

    public void b(boolean z) {
        this.a = z;
    }
}
