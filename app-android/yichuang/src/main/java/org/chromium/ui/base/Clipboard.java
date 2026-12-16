package org.chromium.ui.base;

import WV.AbstractC0721ah;
import WV.ClipboardManagerOnPrimaryClipChangedListenerC0315Me;
import android.content.ClipboardManager;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class Clipboard {
    public static Clipboard b;
    public long a;

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, org.chromium.ui.base.Clipboard] */
    public static Clipboard getInstance() {
        if (b == null) {
            ClipboardManager clipboardManager = (ClipboardManager) AbstractC0721ah.a.getSystemService("clipboard");
            if (clipboardManager != null) {
                b = new ClipboardManagerOnPrimaryClipChangedListenerC0315Me(clipboardManager);
            } else {
                b = new Object();
            }
        }
        return b;
    }

    public boolean a() {
        return false;
    }

    public String getCoercedText() {
        return null;
    }

    public String[][] getFilenames() {
        return null;
    }

    public String getHTMLText() {
        return null;
    }

    public String getImageUriString() {
        return null;
    }

    public byte[] getPng() {
        return null;
    }

    public String getUrl() {
        return null;
    }

    public boolean hasCoercedText() {
        return false;
    }

    public boolean hasFilenames() {
        return false;
    }

    public boolean hasHTMLOrStyledText() {
        return false;
    }

    public boolean hasImage() {
        return false;
    }

    public boolean hasUrl() {
        return false;
    }

    public void setFilenames(String[] strArr) {
        Log.w("cr_Clipboard", "setFilenames is a no-op because Clipboard service isn't available");
    }

    public void setHTMLText(String str, String str2) {
        Log.w("cr_Clipboard", "setHTMLText is a no-op because Clipboard service isn't available");
    }

    public void setImage(byte[] bArr, String str) {
        Log.w("cr_Clipboard", "setImage is a no-op because Clipboard service isn't available");
    }

    public final void setNativePtr(long j) {
        this.a = j;
    }

    public void setPassword(String str) {
        Log.w("cr_Clipboard", "setPassword is a no-op because Clipboard service isn't available");
    }

    public void setText(String str) {
        Log.w("cr_Clipboard", "setText is a no-op because Clipboard service isn't available");
    }

    public void clear() {
    }

    public void b(boolean z) {
    }
}
