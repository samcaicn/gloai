package com.bytedance.android.openlive.platform;

import com.bytedance.android.livehostapi.platform.LiveHostContext;
import com.bytedance.android.openlive.LiveContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: ExternalLiveHostContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016J\u0016\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0016J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\nH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/openlive/platform/ExternalLiveHostContext;", "Lcom/bytedance/android/livehostapi/platform/LiveHostContext;", "liveContext", "Lcom/bytedance/android/openlive/LiveContext;", "(Lcom/bytedance/android/openlive/LiveContext;)V", "ecHostAppId", "", "gameId", "gameName", "getExtraParams", "", "getFEParamExtra", "hostAppId", "", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ExternalLiveHostContext extends LiveHostContext {
    private final LiveContext liveContext;

    public ExternalLiveHostContext(LiveContext liveContext) {
        l.d(liveContext, "liveContext");
        this.liveContext = liveContext;
    }

    public int hostAppId() {
        Integer c = n.c(this.liveContext.get$localGeneralAppId());
        if (c != null) {
            return c.intValue();
        }
        return 0;
    }

    public String ecHostAppId() {
        return this.liveContext.getEcHostAppId();
    }

    public String gameId() {
        return this.liveContext.getGameId();
    }

    public String gameName() {
        return this.liveContext.getGameName();
    }

    public Map<String, String> getExtraParams() {
        return this.liveContext.getInitExtra();
    }

    public Map<String, String> getFEParamExtra() {
        Map<String, String> feParamsExtra = this.liveContext.getFeParamsExtra();
        if (feParamsExtra != null) {
            return feParamsExtra;
        }
        Map<String, String> fEParamExtra = super.getFEParamExtra();
        l.b(fEParamExtra, "super.getFEParamExtra()");
        return fEParamExtra;
    }
}
