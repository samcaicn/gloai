package WV;

import android.os.Debug;
import org.chromium.android_webview.AwContents;
import org.chromium.base.memory.MemoryInfoBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.y6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2224y6 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        String str = AwContents.C0;
        Debug.MemoryInfo activityManagerMemoryInfoForSelf = MemoryInfoBridge.getActivityManagerMemoryInfoForSelf();
        if (activityManagerMemoryInfoForSelf == null) {
            return;
        }
        FW.a.f(2, "Android.WebView.Memory.FunctorReclaim.OtherPss", activityManagerMemoryInfoForSelf.otherPss / 1024, 1, 4000, 100);
        FW.a.f(2, "Android.WebView.Memory.FunctorReclaim.OtherPrivateDirty", activityManagerMemoryInfoForSelf.otherPrivateDirty / 1024, 1, 4000, 100);
    }
}
