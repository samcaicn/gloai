package org.chromium.content_public.browser;

import WV.C1508mv;
import WV.C2288z6;
import WV.DY;
import WV.FR;
import WV.H6;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import org.chromium.ui.base.EventForwarder;
import org.chromium.ui.base.ViewAndroidDelegate;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.GURL;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface WebContents extends Parcelable {
    void C(Rect rect);

    boolean F();

    ViewAndroidDelegate H();

    EventForwarder I();

    void K(int i);

    WindowAndroid O();

    boolean P();

    void Q(int i, int i2, int i3, int i4);

    void a();

    RenderFrameHost b();

    void c(String str, ViewAndroidDelegate viewAndroidDelegate, DY dy, WindowAndroid windowAndroid, H6 h6);

    boolean e();

    String getTitle();

    GURL h();

    void i(String str, C2288z6 c2288z6);

    boolean isAudioMuted();

    NavigationController k();

    void m(MessagePayload messagePayload, String str, MessagePort[] messagePortArr);

    void n(FR fr);

    GURL s();

    void setAudioMuted(boolean z);

    void setSmartClipResultHandler(Handler handler);

    float t();

    void w(int i);

    C1508mv x();

    void y();

    boolean z();
}
