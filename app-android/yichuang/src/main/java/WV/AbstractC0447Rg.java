package WV;

import android.webkit.WebSettings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract /* synthetic */ class AbstractC0447Rg {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[WebSettings.LayoutAlgorithm.values().length];
        a = iArr;
        try {
            iArr[WebSettings.LayoutAlgorithm.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[WebSettings.LayoutAlgorithm.SINGLE_COLUMN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[WebSettings.LayoutAlgorithm.NARROW_COLUMNS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
