package com.android.ttcjpaysdk.base.ui.Utils;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.ContextCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: SpannableTextUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/SpannableTextUtils;", "", "()V", "getSpannableText", "Landroid/text/SpannableString;", "context", "Landroid/content/Context;", "text", "", "params", "color", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SpannableTextUtils {
    public static final SpannableTextUtils INSTANCE = new SpannableTextUtils();

    private SpannableTextUtils() {
    }

    public final SpannableString getSpannableText(Context context, String text, String params, int color) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(params, "params");
        SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite"));
        try {
            String spannableString2 = spannableString.toString();
            l.b(spannableString2, "spannableString.toString()");
            int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(spannableString2, CharSequence.class, "com.byted.broadcast.lite"), params, 0, false, 6, (Object) null);
            if (a2 >= 0) {
                if (context2 == null) {
                    l.a();
                }
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context2, color)), a2, params.length() + a2, 33);
            }
        } catch (Exception unused) {
        }
        return spannableString;
    }
}
