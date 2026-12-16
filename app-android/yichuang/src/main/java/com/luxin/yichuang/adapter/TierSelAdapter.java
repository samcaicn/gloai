package com.luxin.yichuang.adapter;

import androidx.annotation.Nullable;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TierSelAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public int f25f;
    public boolean g;

    public TierSelAdapter(@Nullable List<PendantTierBean> list) {
        super(R.layout.item_tier_sel, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e9  */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder r35, com.luxin.yichuang.bean.PendantTierBean r36) {
        /*
            Method dump skipped, instructions count: 1483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.adapter.TierSelAdapter.convert(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.luxin.yichuang.bean.PendantTierBean):void");
    }

    public PendantTierBean b() {
        return (PendantTierBean) getData().get(this.a);
    }

    public int c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public void e(boolean z) {
        this.g = z;
    }

    public void f(String str) {
        this.c = str;
        notifyItemChanged(getData().size() - 1);
    }

    public void g(int i) {
        this.f25f = i;
    }

    public void h(boolean z) {
        this.d = z;
        Iterator it = getData().iterator();
        int i = 0;
        while (it.hasNext()) {
            if ("P".contains(((PendantTierBean) it.next()).getTierName())) {
                notifyItemChanged(i);
                return;
            }
            i++;
        }
    }

    public void i(int i) {
        this.a = i;
        this.b = ((PendantTierBean) getData().get(i)).getTierName();
    }

    public void j(String str) {
        this.e = str;
    }
}
