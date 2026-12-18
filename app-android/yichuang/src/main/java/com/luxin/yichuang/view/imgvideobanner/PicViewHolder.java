package com.luxin.yichuang.view.imgvideobanner;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.luxin.yichuang.R;
import glide.g_.a.b;
import glide.r_.a.q.u.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PicViewHolder extends BaseViewHolder {
    public final ImageView a;
    public boolean b;
    public boolean c;

    public PicViewHolder(@NonNull View view, int i) {
        super(view, i);
        this.a = (ImageView) view.findViewById(R.id.iv_img);
    }

    public void d(a aVar) {
        try {
            if (TextUtils.isEmpty(aVar.b)) {
                this.a.setImageResource(aVar.a.intValue());
            } else if (this.b) {
                b.u(this.a.getContext()).t(aVar.b).Z(R.drawable.img_placeholder_banner).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.a);
            } else {
                b.u(this.a.getContext()).t(aVar.b).Y(Integer.MIN_VALUE, Integer.MIN_VALUE).A0(this.a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void e(boolean z) {
        this.b = z;
    }

    public void f(boolean z) {
        this.c = z;
    }
}
