package com.bytedance.android.live.liveinteract.multianchor.l;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLinkTitleViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5731a;

    public d(View view) {
        super(view);
        this.f5731a = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.f5731a.setText(str);
    }
}
