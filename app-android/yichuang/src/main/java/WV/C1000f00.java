package WV;

import android.webkit.WebChromeClient;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.f00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1000f00 extends WebChromeClient.FileChooserParams {
    public final /* synthetic */ C1008f7 a;

    public C1000f00(C1008f7 c1008f7) {
        this.a = c1008f7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    @Override // android.webkit.WebChromeClient.FileChooserParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent createIntent() {
        /*
            r7 = this;
            WV.f7 r7 = r7.a
            WV.a8 r0 = WV.C0686a8.b
            java.lang.String r1 = "WebViewFileSystemAccess"
            boolean r0 = r0.b(r1)
            int r1 = r7.a
            if (r0 == 0) goto L26
            r0 = 2
            if (r1 != r0) goto L19
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.OPEN_DOCUMENT_TREE"
            r7.<init>(r0)
            return r7
        L19:
            r0 = 3
            if (r1 != r0) goto L1f
            java.lang.String r0 = "android.intent.action.CREATE_DOCUMENT"
            goto L28
        L1f:
            boolean r0 = r7.b
            if (r0 == 0) goto L26
            java.lang.String r0 = "android.intent.action.OPEN_DOCUMENT"
            goto L28
        L26:
            java.lang.String r0 = "android.intent.action.GET_CONTENT"
        L28:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r0)
            java.lang.String r0 = "android.intent.category.OPENABLE"
            r2.addCategory(r0)
            r0 = 1
            if (r1 != r0) goto L3a
            java.lang.String r1 = "android.intent.extra.ALLOW_MULTIPLE"
            r2.putExtra(r1, r0)
        L3a:
            java.lang.String r0 = r7.c
        */
        //  java.lang.String r1 = "*/*"
        /*
            if (r0 == 0) goto Lb7
            java.lang.String r0 = r0.trim()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb7
            java.lang.String r0 = r7.c
            java.lang.String r3 = ","
            r4 = 0
            if (r0 != 0) goto L54
            java.lang.String[] r0 = new java.lang.String[r4]
            goto L58
        L54:
            java.lang.String[] r0 = r0.split(r3)
        L58:
            int r0 = r0.length
            if (r0 <= 0) goto Lb7
            java.lang.String r7 = r7.c
            if (r7 != 0) goto L62
            java.lang.String[] r7 = new java.lang.String[r4]
            goto L66
        L62:
            java.lang.String[] r7 = r7.split(r3)
        L66:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3 = r4
        L6c:
            int r5 = r7.length
            if (r3 >= r5) goto L95
            java.util.HashMap r5 = WV.C1008f7.g
            r6 = r7[r3]
            boolean r6 = r5.containsKey(r6)
            if (r6 == 0) goto L85
            r6 = r7[r3]
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            r0.add(r5)
            goto L92
        L85:
            r6 = r7[r3]
            boolean r5 = r5.containsValue(r6)
            if (r5 == 0) goto L92
            r5 = r7[r3]
            r0.add(r5)
        L92:
            int r3 = r3 + 1
            goto L6c
        L95:
            int r7 = r0.size()
            java.lang.String[] r7 = new java.lang.String[r7]
            java.lang.Object[] r7 = r0.toArray(r7)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r0 = r7.length
            if (r0 <= 0) goto Lb7
            r0 = r7[r4]
            java.lang.String r0 = r0.trim()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb2
            r1 = r7[r4]
        Lb2:
            java.lang.String r0 = "android.intent.extra.MIME_TYPES"
            r2.putExtra(r0, r7)
        Lb7:
            r2.setType(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1000f00.createIntent():android.content.Intent");
    }

    @Override // android.webkit.WebChromeClient.FileChooserParams
    public final String[] getAcceptTypes() {
        String str = this.a.c;
        if (str == null) {
            return new String[0];
        }
        return str.split(",");
    }

    @Override // android.webkit.WebChromeClient.FileChooserParams
    public final String getFilenameHint() {
        return this.a.e;
    }

    @Override // android.webkit.WebChromeClient.FileChooserParams
    public final int getMode() {
        return this.a.a;
    }

    public final int getPermissionMode() {
        return this.a.b ? 1 : 0;
    }

    @Override // android.webkit.WebChromeClient.FileChooserParams
    public final CharSequence getTitle() {
        return this.a.d;
    }

    @Override // android.webkit.WebChromeClient.FileChooserParams
    public final boolean isCaptureEnabled() {
        return this.a.f;
    }
}
