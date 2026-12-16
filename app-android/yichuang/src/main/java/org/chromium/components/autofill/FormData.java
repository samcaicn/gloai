package org.chromium.components.autofill;

import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FormData {
    public final int a;
    public final String b;
    public final String c;
    public final List d;

    public FormData(int i, String str, String str2, List list) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = list;
    }

    public static FormData createFormData(int i, String str, String str2, List list) {
        return new FormData(i, str, str2, list);
    }
}
