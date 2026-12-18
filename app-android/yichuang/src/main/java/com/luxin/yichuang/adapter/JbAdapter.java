package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.base.BaseRecyclerAdapter;
import glide.w_.a.m.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class JbAdapter extends BaseRecyclerAdapter<String> {
    public List<String> a;

    public JbAdapter(@Nullable List<String> list) {
        super(R.layout.item_jb, list);
        this.a = new ArrayList();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        Drawable build;
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_jb_tb);
        textView.setText(str);
        float i = c.i(8.0f);
        if (this.a.contains(str)) {
            build = new DrawableCreator.Builder().setCornersRadius(i, i, i, i).setSolidColor(Color.parseColor("#349EFD")).build();
            textView.setTextColor(Color.parseColor("#FFFFFF"));
        } else {
            build = new DrawableCreator.Builder().setCornersRadius(i, i, i, i).setSolidColor(Color.parseColor("#FFFFFF")).setStrokeColor(Color.parseColor("#E5E5E5")).setStrokeWidth(c.i(1.0f)).build();
            textView.setTextColor(Color.parseColor("#000000"));
        }
        textView.setBackground(build);
    }

    public List<String> b() {
        return this.a;
    }

    public void c(String str) {
        if (this.a.contains(str)) {
            this.a.remove(str);
        } else {
            this.a.add(str);
        }
    }
}
