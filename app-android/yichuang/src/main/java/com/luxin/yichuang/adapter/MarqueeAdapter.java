package com.luxin.yichuang.adapter;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.noober.background.drawable.DrawableCreator;
import com.six.common.app.CommonApp;
import glide.r_.a.p.j;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MarqueeAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
    public String a;
    public String b;
    public int c;
    public float d;

    public MarqueeAdapter(@Nullable List<String> list) {
        super(R.layout.item_marquee, list);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, String str) {
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_marquee_text);
        baseViewHolder.setText(R.id.tv_marquee_text, str);
        Drawable build = new DrawableCreator.Builder().setCornersRadius(j.a(CommonApp.e(), 15.0f)).setSolidColor(Color.parseColor(this.a)).build();
        build.setAlpha((int) (this.d * 255.0f));
        textView.setBackgroundDrawable(build);
        textView.setTextColor(Color.parseColor(this.b));
        textView.setTextSize(this.c);
    }

    public void b(float f2) {
        this.d = f2;
    }

    public void c(String str) {
        this.a = str;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(int i) {
        this.c = i;
    }
}
