package com.bytedance.android.live.emoji.d;

import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostEmoji;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: HostDataLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements b {
    @Override // com.bytedance.android.live.emoji.d.b
    public List<com.bytedance.android.live.base.model.d_.a> a() {
        return ((IHostEmoji) ZeusTransformUtils.preCheckCast(e.a(IHostEmoji.class), IHostEmoji.class, "com.byted.broadcast.lite")).loadAllBaseEmoji();
    }
}
