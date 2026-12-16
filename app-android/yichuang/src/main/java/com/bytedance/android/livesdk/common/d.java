package com.bytedance.android.livesdk.common;

import com.bytedance.android.livesdk.common.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d<T extends e> {
    protected T mView;

    public void attach(T t) {
        this.mView = (T) ZeusTransformUtils.wrapperContextForParams(t, e.class, "com.byted.broadcast.lite");
    }

    public void detach() {
        this.mView = null;
    }
}
