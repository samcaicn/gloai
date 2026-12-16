package WV;

import org.chromium.ui.permissions.PermissionCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1198i2 implements Runnable {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ PermissionCallback b;
    public final /* synthetic */ L0 c;

    public RunnableC1198i2(L0 l0, String[] strArr, PermissionCallback permissionCallback) {
        this.a = strArr;
        this.b = permissionCallback;
        this.c = l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String[] strArr = this.a;
        int[] iArr = new int[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (this.c.a(strArr[i2])) {
                i = 0;
            } else {
                i = -1;
            }
            iArr[i2] = i;
        }
        this.b.a(iArr, strArr);
    }
}
