package WV;

import android.view.KeyEvent;
import org.chromium.content.browser.input.ImeAdapterImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SU implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent b;
    public final /* synthetic */ WU c;

    public /* synthetic */ SU(WU wu, KeyEvent keyEvent, int i) {
        this.a = i;
        this.b = keyEvent;
        this.c = wu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                WU wu = this.c;
                KeyEvent keyEvent = this.b;
                int action = keyEvent.getAction();
                int unicodeChar = keyEvent.getUnicodeChar();
                ImeAdapterImpl imeAdapterImpl = wu.d;
                if (action == 0) {
                    if (keyEvent.getKeyCode() == 67) {
                        wu.h = 0;
                    } else {
                        if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                            int i = Integer.MAX_VALUE & unicodeChar;
                            int i2 = wu.h;
                            if (i2 != 0) {
                                if (i == i2) {
                                    wu.b(i2, 0);
                                    return;
                                } else {
                                    wu.b(i2, i);
                                    return;
                                }
                            }
                            wu.h = i;
                            return;
                        }
                        int i3 = wu.h;
                        if (i3 != 0 && unicodeChar != 0) {
                            int deadChar = KeyEvent.getDeadChar(i3, unicodeChar);
                            if (deadChar != 0) {
                                wu.b(deadChar, 0);
                                return;
                            } else {
                                wu.b(wu.h, 0);
                                if (imeAdapterImpl.c()) {
                                    J.N.VJO(105, imeAdapterImpl.a, imeAdapterImpl);
                                }
                            }
                        }
                    }
                }
                imeAdapterImpl.m(keyEvent);
                return;
            default:
                this.c.sendKeyEvent(this.b);
                return;
        }
    }
}
