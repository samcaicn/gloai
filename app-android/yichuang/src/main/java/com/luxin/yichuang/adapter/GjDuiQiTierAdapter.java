package com.luxin.yichuang.adapter;

import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.six.common.base.BaseRecyclerAdapter;
import glide.r_.a.n.d;
import glide.r_.a.p.d0;
import glide.w_.a.m.c;
import glide.w_.a.m.i;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GjDuiQiTierAdapter extends BaseRecyclerAdapter<String> {
    public String a;
    public String b;

    public GjDuiQiTierAdapter(@Nullable List<String> list) {
        super(R.layout.item_gj_dui_tier, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R.id.ll_root_view);
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_tier_name);
        linearLayout.setBackgroundColor(c.p(R.color.white_20));
        if (TextUtils.equals(this.a, str)) {
            linearLayout.setBackgroundColor(c.p(2131099838));
        }
        if ("ABCUVW".contains(str)) {
            textView.setText(c(str) + "挂件");
            return;
        }
        if (TextUtils.equals("P", str)) {
            textView.setText(c(str) + "人像");
            return;
        }
        if (TextUtils.equals("D", str)) {
            textView.setText(c(str) + "多机位");
            return;
        }
        textView.setText(c(str) + "背景");
    }

    public String b() {
        return this.a;
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("背景") || str.contains("H")) {
            return "1层-";
        }
        List<String> d = d0.d(this.b);
        if (!str.contains("前景") && !str.contains("F")) {
            ControllerService s = MyApp.q().s();
            if (s != null && s.v() == 2) {
                if (!d.v) {
                    d.remove("D");
                }
            } else if (!i.a("djw_is_gl_set")) {
                d.remove("D");
            }
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= d.size()) {
                    break;
                }
                if (TextUtils.equals(str, d.get(i2))) {
                    i = i2 + 2;
                    break;
                }
                i2++;
            }
            return i + "层-";
        }
        return (d.size() + 1) + "层-";
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.a = str;
    }
}
