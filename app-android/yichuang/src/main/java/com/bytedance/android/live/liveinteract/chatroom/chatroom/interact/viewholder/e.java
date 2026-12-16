package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PKNoMutualFollowedViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f5174a;

    public e(View view) {
        super(view);
        this.f5174a = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_live_no_mutual_concern_user_list_tip, "id", "tv_live_no_mutual_concern_user_list_tip")), TextView.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.f5174a.setText(str);
    }
}
