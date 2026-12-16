package org.chromium.android_webview;

import WV.YO;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwTracingController {
    public static final ArrayList c = new ArrayList(Arrays.asList(new ArrayList(Arrays.asList("*")), new ArrayList(Arrays.asList("android_webview", "Java", "toplevel")), new ArrayList(Arrays.asList("blink", "cc", "netlog", "renderer.scheduler", "toplevel", "v8")), new ArrayList(Arrays.asList("benchmark", "input", "evdev", "renderer.scheduler", "toplevel")), new ArrayList(Arrays.asList("blink", "cc", "gpu", "toplevel")), new ArrayList(Arrays.asList("blink", "cc", "gpu", "renderer.scheduler", "v8", "toplevel")), new ArrayList(Arrays.asList("blink", "cc", "gpu", "renderer.scheduler", "v8", "toplevel", "disabled-by-default-cc.debug", "disabled-by-default-cc.debug.picture", "disabled-by-default-cc.debug.display_items"))));
    public YO a;
    public long b;

    public final void onTraceDataChunkReceived(byte[] bArr) {
        YO yo = this.a;
        if (yo != null) {
            yo.write(bArr);
        }
    }

    public final void onTraceDataComplete() {
        YO yo = this.a;
        if (yo != null) {
            yo.close();
        }
    }
}
