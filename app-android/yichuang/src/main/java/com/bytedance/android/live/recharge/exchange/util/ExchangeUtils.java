package com.bytedance.android.live.recharge.exchange.util;

import android.app.Activity;
import android.os.Build;
import android.widget.EditText;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.w;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ExchangeUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0018\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/util/ExchangeUtils;", "", "()V", "CASH_EXCHANGE_RATE_10F", "", "CHARGE_100F", "CHARGE_INT_100", "", "getExchangePrice", "", "price", "getExchangePriceNew", "hildeIME", "", "editText", "Landroid/widget/EditText;", "activity", "Landroid/app/Activity;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ExchangeUtils {
    public static final ExchangeUtils a = new ExchangeUtils();

    private ExchangeUtils() {
    }

    public final String a(int i) {
        if (i == 0) {
            return String.valueOf(i);
        }
        String a2 = w.a("%.2f", new Object[]{Float.valueOf(i / 100.0f)});
        l.b(a2, "FormatUtils.format(\"%.2f…Float().div(CHARGE_100F))");
        return a2;
    }

    public final void a(EditText editText, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        if (Build.VERSION.SDK_INT <= 10) {
            if (editText != null) {
                editText.setInputType(0);
                return;
            }
            return;
        }
        ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").setSoftInputMode(3);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            l.b(method, "cls.getMethod(\"setShowSo…:class.javaPrimitiveType)");
            method.setAccessible(true);
            method.invoke(editText, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
