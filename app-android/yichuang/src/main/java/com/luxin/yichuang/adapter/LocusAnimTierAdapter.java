package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.PendantTierBean;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.p.d0;
import glide.w_.a.m.a;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusAnimTierAdapter extends BaseRecyclerAdapter<PendantTierBean> {
    public String a;
    public int b;
    public String c;
    public String d;

    public LocusAnimTierAdapter(int i, @Nullable List<PendantTierBean> list) {
        super(i, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, PendantTierBean pendantTierBean) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_p);
        TextView textView2 = (TextView) baseViewHolder.getView(R.id.tv_tier_pendant);
        TextView textView3 = (TextView) baseViewHolder.getView(R.id.tv_tier_pendant_default_show);
        FrameLayout frameLayout = (FrameLayout) baseViewHolder.getView(R.id.fl_tier_pendant);
        View view = baseViewHolder.getView(2131365774);
        textView.setVisibility(8);
        frameLayout.setVisibility(8);
        if (TextUtils.equals("P", pendantTierBean.getTierName())) {
            textView.setText(d0.a(pendantTierBean.getTierName()) + "-人像");
            textView.setVisibility(0);
        } else {
            frameLayout.setVisibility(0);
            textView2.setText(d0.b(pendantTierBean.getTierName()) + "挂件");
        }
        if (TextUtils.equals("D", pendantTierBean.getTierName())) {
            textView.setVisibility(8);
            frameLayout.setVisibility(8);
            view.setVisibility(8);
        }
        textView.setBackgroundResource(R.drawable.shape_524e66_r4);
        frameLayout.setBackgroundResource(R.drawable.shape_524e66_r4);
        if (TextUtils.equals("P", this.a)) {
            textView.setBackgroundResource(R.drawable.shape_6b5fff_r4);
        } else if (textView2.getText().toString().contains(String.valueOf(this.b))) {
            frameLayout.setBackgroundResource(R.drawable.shape_6b5fff_r4);
        }
        textView3.setVisibility(8);
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public void d(String str) {
        this.a = str;
        int i = 0;
        while (true) {
            if (i >= getData().size()) {
                break;
            }
            if (TextUtils.equals(str, ((PendantTierBean) getData().get(i)).getTierName())) {
                this.b = i + 2;
                break;
            }
            i++;
        }
        if (TextUtils.equals("P", str)) {
            this.c = d0.a(str) + "-人像";
        } else {
            this.d = d0.a(str) + "-挂件";
        }
        a.b("aaat", "selIndex:" + this.b);
    }
}
