package com.bytedance.sdk.open.aweme.c.b.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.c.b.a.b;
import com.bytedance.sdk.open.aweme.core.net.OpenHostRequest;
import com.bytedance.sdk.open.aweme.core.net.OpenHostResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements b.a {
    private final List<b> a;
    private final int b;
    private final OpenHostRequest c;

    public e(List<b> list, int i, OpenHostRequest openHostRequest) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = i;
        this.c = openHostRequest;
    }

    @Override // com.bytedance.sdk.open.aweme.c.b.a.b.a
    public OpenHostRequest a() {
        return this.c;
    }

    @Override // com.bytedance.sdk.open.aweme.c.b.a.b.a
    public OpenHostResponse a(OpenHostRequest openHostRequest) throws Exception {
        if (this.b >= this.a.size()) {
            throw new AssertionError();
        }
        e eVar = new e(this.a, this.b + 1, openHostRequest);
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(this.b), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            throw new NullPointerException("interceptor " + this.b + " is null");
        }
        OpenHostResponse a = bVar.a(eVar);
        if (a == null) {
            throw new NullPointerException("interceptor " + bVar + " returned null");
        }
        if (a.body != null) {
            return a;
        }
        throw new IllegalStateException("interceptor " + bVar + " returned a ssResponse with no body");
    }
}
