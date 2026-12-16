package com.bytedance.android.live.liveinteract.multianchor.l;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLinkNoFollowedViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5730a;

    public c(View view) {
        super(view);
        this.f5730a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_no_followed_anchor_tips, "id", "tv_no_followed_anchor_tips")), TextView.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.f5730a.setText(str);
    }
}
