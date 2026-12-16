package org.chromium.components.ukm;

import java.util.ArrayList;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UkmRecorder {
    public WebContents a;
    public ArrayList b;

    /* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
    public final class Metric {
        public String a;
        public int b;
    }

    public static String getNameFromMetric(Metric metric) {
        return metric.a;
    }

    public static int getValueFromMetric(Metric metric) {
        return metric.b;
    }
}
