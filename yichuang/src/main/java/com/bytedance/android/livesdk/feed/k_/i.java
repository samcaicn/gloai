package com.bytedance.android.livesdk.feed.k_;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LiveSubTabItem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i implements com.bytedance.android.live.base.model.d {
    private List<f> a;

    public long getId() {
        return ZeusTransformUtils.mapRes(R.id.ttlive_core_live_sub_tab, "id", "ttlive_core_live_sub_tab");
    }

    public String getMixId() {
        return String.valueOf(getId());
    }

    public List<f> a() {
        return this.a;
    }

    public void a(List<f> list) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }
}
