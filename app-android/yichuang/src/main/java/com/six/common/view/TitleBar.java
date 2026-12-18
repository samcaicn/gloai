package com.six.common.view;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.six.common.R;
import glide.w_.a.m.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TitleBar extends LinearLayout implements View.OnClickListener {
    public final View a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;

    /* renamed from: f, reason: collision with root package name */
    public a f310f;
    public final View g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a();
    }

    public TitleBar(Context context) {
        this(context, null);
    }

    public TitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_title_bar, this);
        this.g = inflate;
        this.d = (TextView) inflate.findViewById(R.id.tv_bar_title);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_bar_title);
        this.e = imageView;
        this.a = inflate.findViewById(R.id.view_line);
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.iv_back);
        this.c = imageView2;
        this.b = (ImageView) inflate.findViewById(R.id.iv_bg);
        imageView2.setOnClickListener(this);
        imageView.setOnClickListener(this);
        inflate.findViewById(R.id.rl_title_bar_root).getLayoutParams().height = Build.VERSION.SDK_INT >= 19 ? getResources().getDimensionPixelSize(R.dimen.title_bar_content_h) + c.z() : getResources().getDimensionPixelSize(R.dimen.title_bar_content_h);
        a();
        setIvBg(R.color.white);
        f(0);
    }

    public void a() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.removeRule(15);
        layoutParams.addRule(13);
    }

    public void b() {
        this.c.setVisibility(8);
    }

    public void c() {
        this.g.findViewById(R.id.rl_title_bar_root).getLayoutParams().height = Build.VERSION.SDK_INT >= 19 ? getResources().getDimensionPixelSize(R.dimen.title_bar_content_h) + c.z() : getResources().getDimensionPixelSize(R.dimen.title_bar_content_h);
    }

    public void d(int i) {
        this.c.setVisibility(i);
    }

    public void e() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.addRule(15);
    }

    public void f(int i) {
        this.a.setVisibility(i);
    }

    public a getOnBackListener() {
        return this.f310f;
    }

    public String getTitle() {
        return this.d.getText().toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if ((view.getId() == R.id.iv_back || view.getId() == R.id.tv_bar_title || view.getId() == R.id.iv_bar_title) && (aVar = this.f310f) != null) {
            aVar.a();
        }
    }

    public void setBackRes(int i) {
        this.c.setImageResource(i);
    }

    public void setImageTitle(int i) {
        this.d.setVisibility(8);
        this.e.setImageResource(i);
        this.e.setVisibility(0);
    }

    public void setIvBg(int i) {
        setIvBg(i, false);
    }

    public void setIvBg(int i, boolean z) {
        if (z) {
            this.b.setBackgroundResource(i);
        } else {
            this.b.setBackgroundColor(getResources().getColor(i));
        }
        if (i == R.color.white) {
            this.d.setTextColor(getResources().getColor(R.color.bg_393953));
        }
    }

    public void setOnBackListener(a aVar) {
        this.f310f = aVar;
    }

    public void setRootViewHeight(int i) {
        this.g.findViewById(R.id.rl_title_bar_root).getLayoutParams().height = i;
    }

    public void setTitle(int i) {
        this.d.setText(getResources().getString(i));
    }

    public void setTitle(String str) {
        this.d.setText(str);
        if (TextUtils.isEmpty(str) || !str.contains("返回")) {
            return;
        }
        this.d.setOnClickListener(this);
    }

    public void setTitle(String str, int i) {
        this.d.setText(str);
        int i2 = R.color.white;
        if (i == i2) {
            this.c.setColorFilter(getResources().getColor(i2));
        }
        int i3 = R.color.black;
        if (i == i3) {
            this.c.setColorFilter(getResources().getColor(i3));
        }
        this.d.setTextColor(getResources().getColor(i));
    }
}
