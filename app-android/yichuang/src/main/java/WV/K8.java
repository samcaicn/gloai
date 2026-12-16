package WV;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import java.util.ArrayList;
import org.chromium.android_webview.AwPdfExporter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class K8 extends PrintDocumentAdapter {
    public AwPdfExporter a;
    public PrintAttributes b;
    public String c;

    @Override // android.print.PrintDocumentAdapter
    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        this.b = printAttributes2;
        layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.c).build(), true);
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        int[] iArr;
        if (pageRangeArr != null && pageRangeArr.length != 0) {
            PrintAttributes printAttributes = this.b;
            if (pageRangeArr.length == 1 && PageRange.ALL_PAGES.equals(pageRangeArr[0])) {
                iArr = new int[0];
            } else {
                ArrayList arrayList = new ArrayList();
                for (PageRange pageRange : pageRangeArr) {
                    for (int start = pageRange.getStart(); start <= pageRange.getEnd(); start++) {
                        arrayList.add(Integer.valueOf(start));
                    }
                }
                int[] iArr2 = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr2[i] = ((Integer) arrayList.get(i)).intValue();
                }
                iArr = iArr2;
            }
            J8 j8 = new J8(writeResultCallback, pageRangeArr);
            AwPdfExporter awPdfExporter = this.a;
            awPdfExporter.getClass();
            if (parcelFileDescriptor != null) {
                if (awPdfExporter.b == null) {
                    if (printAttributes.getMediaSize() != null) {
                        if (printAttributes.getResolution() != null) {
                            if (printAttributes.getMinMargins() != null) {
                                long j = awPdfExporter.a;
                                if (j == 0) {
                                    j8.a(0);
                                    return;
                                }
                                awPdfExporter.b = j8;
                                awPdfExporter.c = printAttributes;
                                J.N.VIJOOO(1, parcelFileDescriptor.getFd(), j, awPdfExporter, iArr, cancellationSignal);
                                return;
                            }
                            throw new IllegalArgumentException("attributes must specify margins");
                        }
                        throw new IllegalArgumentException("attributes must specify print resolution");
                    }
                    throw new IllegalArgumentException("attributes must specify a media size");
                }
                throw new IllegalStateException("printing is already pending");
            }
            throw new IllegalArgumentException("fd cannot be null");
        }
        writeResultCallback.onWriteFailed(null);
    }
}
