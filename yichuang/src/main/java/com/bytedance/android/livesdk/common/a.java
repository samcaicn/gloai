package com.bytedance.android.livesdk.common;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: AbsViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends RecyclerView.ViewHolder {
    protected int a;

    public abstract <T> void a(T t);

    public a(View view, int i) {
        super(view);
        this.a = 0;
        this.a = i;
        Log.d("type", i + "");
    }
}
