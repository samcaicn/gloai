package org.chromium.android_webview;

import WV.J8;
import android.print.PrintAttributes;
import android.util.Log;
import android.view.ViewGroup;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwPdfExporter {
    public long a;
    public J8 b;
    public PrintAttributes c;
    public ViewGroup d;

    public final void didExportPdf(int i) {
        this.b.a(i);
        this.b = null;
        this.c = null;
    }

    public final int getBottomMargin() {
        return this.c.getMinMargins().getBottomMils();
    }

    public final int getDpi() {
        PrintAttributes printAttributes = this.c;
        int horizontalDpi = printAttributes.getResolution().getHorizontalDpi();
        int verticalDpi = printAttributes.getResolution().getVerticalDpi();
        if (horizontalDpi != verticalDpi) {
            Log.w("AwPdfExporter", "Horizontal and vertical DPIs differ. Using horizontal DPI  hDpi=" + horizontalDpi + " vDPI=" + verticalDpi);
        }
        return horizontalDpi;
    }

    public final int getLeftMargin() {
        return this.c.getMinMargins().getLeftMils();
    }

    public final int getPageHeight() {
        return this.c.getMediaSize().getHeightMils();
    }

    public final int getPageWidth() {
        return this.c.getMediaSize().getWidthMils();
    }

    public final int getRightMargin() {
        return this.c.getMinMargins().getRightMils();
    }

    public final int getTopMargin() {
        return this.c.getMinMargins().getTopMils();
    }

    public final void setNativeAwPdfExporter(long j) {
        J8 j8;
        this.a = j;
        if (j == 0 && (j8 = this.b) != null) {
            try {
                j8.a(0);
                this.b = null;
            } catch (IllegalStateException unused) {
            }
        }
    }
}
