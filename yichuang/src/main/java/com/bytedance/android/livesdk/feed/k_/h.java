package com.bytedance.android.livesdk.feed.k_;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveRankItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h implements com.bytedance.android.live.base.model.d {
    private com.bytedance.android.live.base.model.b_.c a;

    public long getId() {
        return ZeusTransformUtils.mapRes(R.id.ttlive_core_live_rank, "id", "ttlive_core_live_rank");
    }

    public String getMixId() {
        return String.valueOf(getId());
    }

    public com.bytedance.android.live.base.model.b_.c a() {
        return this.a;
    }
}
