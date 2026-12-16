package org.chromium.content.browser.picker;

import android.text.TextUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class DateTimeSuggestion {
    public final double a;
    public final String b;
    public final String c;

    public DateTimeSuggestion(double d, String str, String str2) {
        this.a = d;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DateTimeSuggestion)) {
            return false;
        }
        DateTimeSuggestion dateTimeSuggestion = (DateTimeSuggestion) obj;
        if (this.a != dateTimeSuggestion.a || !TextUtils.equals(this.b, dateTimeSuggestion.b) || !TextUtils.equals(this.c, dateTimeSuggestion.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((1147 + ((int) this.a)) * 37)) * 37);
    }
}
