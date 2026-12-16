package com.facebook.imagepipeline.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.facebook.common.internal.h;
import com.facebook.imagepipeline.g.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;

/* compiled from: SimpleProgressiveJpegConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements e {
    private final b a;

    /* compiled from: SimpleProgressiveJpegConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        List<Integer> a();

        int b();
    }

    /* compiled from: SimpleProgressiveJpegConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a implements b {
        @Override // com.facebook.imagepipeline.e.g.b
        public int b() {
            return 0;
        }

        private a() {
        }

        @Override // com.facebook.imagepipeline.e.g.b
        public List<Integer> a() {
            return Collections.EMPTY_LIST;
        }
    }

    public g() {
        this(new a());
    }

    public g(b bVar) {
        this.a = (b) ZeusTransformUtils.preCheckCast(h.a((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.e.e
    public int a(int i) {
        List<Integer> a2 = this.a.a();
        if (a2 == null || a2.isEmpty()) {
            return i + 1;
        }
        for (int i2 = 0; i2 < a2.size(); i2++) {
            if (((Integer) ZeusTransformUtils.preCheckCast(a2.get(i2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() > i) {
                return ((Integer) ZeusTransformUtils.preCheckCast(a2.get(i2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            }
        }
        return CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
    }

    @Override // com.facebook.imagepipeline.e.e
    public i b(int i) {
        return com.facebook.imagepipeline.g.g.a(i, i >= this.a.b(), false);
    }
}
