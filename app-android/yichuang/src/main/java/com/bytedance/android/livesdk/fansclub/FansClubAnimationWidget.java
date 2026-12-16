package com.bytedance.android.livesdk.fansclub;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FansClubAnimationWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
    }

    public void a(Object[] objArr) {
    }

    public void a_() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        this.dataCenter.a("data_fans_club_anim_view", this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.join_fans_portrait_anim, "id", "join_fans_portrait_anim")));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_join_fans_club_anim_portrait, "layout", "ttlive_join_fans_club_anim_portrait");
    }
}
