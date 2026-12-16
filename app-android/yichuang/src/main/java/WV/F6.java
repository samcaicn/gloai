package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.base.Callback;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class F6 implements Callback {
    public final /* synthetic */ AwContents a;

    public /* synthetic */ F6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        String[] strArr = (String[]) obj;
        String str = AwContents.C0;
        AwContents awContents = this.a;
        awContents.getClass();
        if (strArr != null) {
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i] == null) {
                    strArr[i] = "";
                }
            }
        }
        PostTask.d(7, new RunnableC2096w6(awContents, strArr, 0));
    }
}
