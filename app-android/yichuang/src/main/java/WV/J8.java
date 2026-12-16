package WV;

import android.print.PageRange;
import android.print.PrintDocumentAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class J8 {
    public final /* synthetic */ PrintDocumentAdapter.WriteResultCallback a;
    public final /* synthetic */ PageRange[] b;

    public /* synthetic */ J8(PrintDocumentAdapter.WriteResultCallback writeResultCallback, PageRange[] pageRangeArr) {
        this.a = writeResultCallback;
        this.b = pageRangeArr;
    }

    public final void a(int i) {
        PrintDocumentAdapter.WriteResultCallback writeResultCallback = this.a;
        if (i > 0) {
            PageRange[] pageRangeArr = this.b;
            if (pageRangeArr.length == 1) {
                if (PageRange.ALL_PAGES.equals(pageRangeArr[0])) {
                    pageRangeArr = new PageRange[]{new PageRange(0, i - 1)};
                }
            }
            writeResultCallback.onWriteFinished(pageRangeArr);
            return;
        }
        writeResultCallback.onWriteFailed(null);
    }
}
