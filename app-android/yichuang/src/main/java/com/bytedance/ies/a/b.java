package com.bytedance.ies.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.a.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: Presenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b<T extends a> {
    private T mView;

    public T getViewInterface() {
        return this.mView;
    }

    public void attachView(T t) {
        this.mView = (T) ZeusTransformUtils.wrapperContextForParams(t, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void detachView() {
        this.mView = null;
    }
}
