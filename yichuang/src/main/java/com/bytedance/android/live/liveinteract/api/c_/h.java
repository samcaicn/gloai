package com.bytedance.android.live.liveinteract.api.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: RxErrorConsumer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements Consumer<Throwable> {
    public /* synthetic */ void accept(Object obj) throws Exception {
        a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
    }

    public void a(Throwable th) throws Exception {
        if (th != null) {
            com.bytedance.android.live.core.b_.a.a(6, "RxErrorConsumer", th.getStackTrace());
        }
    }
}
