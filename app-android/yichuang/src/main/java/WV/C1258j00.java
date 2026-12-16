package WV;

import android.net.Uri;
import android.webkit.PermissionRequest;
import java.util.ArrayList;
import org.chromium.android_webview.permission.AwPermissionRequest;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.j00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1258j00 extends PermissionRequest {
    public final AwPermissionRequest a;
    public final String[] b;
    public final long c;

    public C1258j00(AwPermissionRequest awPermissionRequest) {
        this.a = awPermissionRequest;
        long j = awPermissionRequest.b;
        ArrayList arrayList = new ArrayList();
        if ((2 & j) != 0) {
            arrayList.add("android.webkit.resource.VIDEO_CAPTURE");
        }
        if ((4 & j) != 0) {
            arrayList.add("android.webkit.resource.AUDIO_CAPTURE");
        }
        if ((8 & j) != 0) {
            arrayList.add("android.webkit.resource.PROTECTED_MEDIA_ID");
        }
        if ((j & 16) != 0) {
            arrayList.add("android.webkit.resource.MIDI_SYSEX");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        this.b = strArr;
        this.c = System.currentTimeMillis();
        AbstractC1663pK.e(strArr.length, "Android.WebView.OnPermissionRequest.RequestedResourceCount");
        AbstractC1663pK.j((int) awPermissionRequest.b, "Android.WebView.OnPermissionRequest.RequestedResources");
    }

    @Override // android.webkit.PermissionRequest
    public final void deny() {
        AbstractC1663pK.k(System.currentTimeMillis() - this.c, "Android.WebView.OnPermissionRequest.ResponseTime");
        AbstractC1663pK.c("Android.WebView.OnPermissionRequest.Granted", false);
        this.a.a();
    }

    @Override // android.webkit.PermissionRequest
    public final Uri getOrigin() {
        return this.a.a;
    }

    @Override // android.webkit.PermissionRequest
    public final String[] getResources() {
        return (String[]) this.b.clone();
    }

    @Override // android.webkit.PermissionRequest
    public final void grant(String[] strArr) {
        long j;
        AbstractC1663pK.k(System.currentTimeMillis() - this.c, "Android.WebView.OnPermissionRequest.ResponseTime");
        AwPermissionRequest awPermissionRequest = this.a;
        long j2 = awPermissionRequest.b;
        long j3 = 0;
        for (String str : strArr) {
            if (str.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                j = 2;
            } else if (str.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                j = 4;
            } else if (str.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                j = 8;
            } else if (str.equals("android.webkit.resource.MIDI_SYSEX")) {
                j = 16;
            }
            j3 |= j;
        }
        if ((j2 & j3) == j2) {
            AbstractC1663pK.c("Android.WebView.OnPermissionRequest.Granted", true);
            if (ThreadUtils.f()) {
                if (!awPermissionRequest.c) {
                    long j4 = awPermissionRequest.d;
                    if (j4 != 0) {
                        J.N.VJOZ(5, j4, awPermissionRequest, true);
                        awPermissionRequest.destroyNative();
                    }
                    awPermissionRequest.c = true;
                    return;
                }
                throw new IllegalStateException("Either grant() or deny() has been already called.");
            }
            throw new IllegalStateException("Either grant() or deny() should be called on UI thread");
        }
        AbstractC1663pK.c("Android.WebView.OnPermissionRequest.Granted", false);
        awPermissionRequest.a();
    }
}
