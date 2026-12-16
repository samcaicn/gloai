package com.facebook.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseDataSubscriber.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b<T> implements e<T> {
    @Override // com.facebook.b.e
    public void onCancellation(c<T> cVar) {
    }

    public abstract void onFailureImpl(c<T> cVar);

    public abstract void onNewResultImpl(c<T> cVar);

    @Override // com.facebook.b.e
    public void onProgressUpdate(c<T> cVar) {
    }

    @Override // com.facebook.b.e
    public void onNewResult(c<T> cVar) {
        c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean b = cVar2.b();
        try {
            onNewResultImpl(cVar2);
        } finally {
            if (b) {
                cVar2.h();
            }
        }
    }

    @Override // com.facebook.b.e
    public void onFailure(c<T> cVar) {
        c<T> cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            onFailureImpl(cVar2);
        } finally {
            cVar2.h();
        }
    }
}
