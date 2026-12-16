package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: BaseStatefulMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class e<P, R> extends c<P, R> {
    private g callContext;
    private a callback;
    private boolean isValid = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseStatefulMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(Object obj);

        void a(Throwable th);

        void a(JSONObject jSONObject);
    }

    /* compiled from: BaseStatefulMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        e provideMethod();
    }

    public abstract void invoke(P p, g gVar) throws Exception;

    public abstract void onTerminate();

    @Override // com.bytedance.ies.web.jsbridge2.c
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    public final g getCallContext() {
        return this.callContext;
    }

    public final void finishWithResult(R r) {
        if (checkInvalid()) {
            this.callback.a(r);
            onDestroy();
        }
    }

    public final void finishWithRawResult(JSONObject jSONObject) {
        if (checkInvalid()) {
            this.callback.a(jSONObject);
            onDestroy();
        }
    }

    public final void finishWithSuccess() {
        finishWithResult(null);
    }

    public final void finishWithFailure(Throwable th) {
        if (checkInvalid()) {
            this.callback.a(th);
            onDestroy();
        }
    }

    public final void finishWithFailure() {
        finishWithFailure(null);
    }

    public void onDestroy() {
        this.isValid = false;
        this.callContext = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void invokeActual(P p, g gVar, a aVar) throws Exception {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.callContext = gVar;
        this.callback = aVar2;
        invoke(p, gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void terminateActual() {
        onTerminate();
        onDestroy();
    }

    private boolean checkInvalid() {
        if (this.isValid) {
            return true;
        }
        j.a(new IllegalStateException("Jsb async call already finished: " + getName() + ", hashcode: " + hashCode()));
        return false;
    }
}
