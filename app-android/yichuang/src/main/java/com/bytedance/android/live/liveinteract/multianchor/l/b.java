package com.bytedance.android.live.liveinteract.multianchor.l;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLinkFootViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5729a;

    public b(View view) {
        super(view);
        this.f5729a = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.f5729a.setText(str);
    }
}
