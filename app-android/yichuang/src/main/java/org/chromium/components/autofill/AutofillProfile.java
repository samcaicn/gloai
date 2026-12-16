package org.chromium.components.autofill;

import WV.AbstractC0719af;
import WV.M5;
import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class AutofillProfile {
    public final String a;
    public final int b;
    public final HashMap c = new HashMap();
    public final String d;

    public AutofillProfile(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.d = str2;
    }

    public final String getCountryCode() {
        return getInfo(36);
    }

    public final int[] getFieldTypes() {
        return AbstractC0719af.a(this.c.keySet());
    }

    public final String getGUID() {
        return this.a;
    }

    public final String getInfo(int i) {
        HashMap hashMap = this.c;
        if (!hashMap.containsKey(Integer.valueOf(i))) {
            return "";
        }
        return ((M5) hashMap.get(Integer.valueOf(i))).a;
    }

    public final int getInfoStatus(int i) {
        HashMap hashMap = this.c;
        if (!hashMap.containsKey(Integer.valueOf(i))) {
            return 0;
        }
        return ((M5) hashMap.get(Integer.valueOf(i))).b;
    }

    public final String getLanguageCode() {
        return this.d;
    }

    public final int getRecordType() {
        return this.b;
    }

    public final void setInfo(int i, String str, int i2) {
        if (str == null) {
            str = "";
        }
        this.c.put(Integer.valueOf(i), new M5(i2, str));
    }

    public final String toString() {
        return null;
    }
}
