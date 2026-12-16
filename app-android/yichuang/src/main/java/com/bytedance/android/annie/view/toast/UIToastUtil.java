package com.bytedance.android.annie.view.toast;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UIToastUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002J*\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002J4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ,\u0010\u001a\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ,\u0010\u001a\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/view/toast/UIToastUtil;", "", "()V", "SHOW_INTERVAL", "", "sLastImageToastTime", "", "sLastImgStr", "", "sLastStr", "sLastToastTime", "areNotificationsEnabled", "", "context", "Landroid/content/Context;", "innerShowImageToast", "", NotificationCompat.CATEGORY_MESSAGE, "img", "Landroid/graphics/drawable/Drawable;", "duration", "forceShow", "innerShowTextToast", "showImageToast", "msgId", "imgId", "showTextToast", "resId", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.view.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class UIToastUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final UIToastUtil f1920a = new UIToastUtil();

    /* renamed from: b, reason: collision with root package name */
    private static String f1921b;

    /* renamed from: c, reason: collision with root package name */
    private static long f1922c;
    private static String d;
    private static long e;

    private UIToastUtil() {
    }

    public final void a(Context context, String str, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        if (context2 != null) {
            f1920a.b(context2, str, i, z);
        }
    }

    private final void b(Context context, String str, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if ((!l.a(str, f1921b)) || System.currentTimeMillis() - f1922c >= 2500) {
            f1921b = str;
            f1922c = System.currentTimeMillis();
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(new ContextThemeWrapper(context2, ZeusTransformUtils.mapRes(R.style.annie_toast_text_style, "style", "annie_toast_text_style")), Context.class, "com.byted.broadcast.lite"));
            textView.setBackground(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.annie_toast_bg, "drawable", "annie_toast_bg")));
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
            if (f1920a.a(context2)) {
                Toast toast = new Toast(context2);
                toast.setGravity(17, 0, 0);
                toast.setView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                toast.setDuration(i);
                toast.show();
                return;
            }
            if (z && ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                new FakeToast(context2, (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), FakeToast.f1916a.a()).a();
            }
        }
    }

    public final void a(Context context, String str, Drawable drawable, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(str, NotificationCompat.CATEGORY_MESSAGE);
        l.d(drawable, "img");
        if (context2 != null) {
            f1920a.b(context2, str, drawable, i, z);
        }
    }

    private final void b(Context context, String str, Drawable drawable, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if ((!l.a(str, d)) || System.currentTimeMillis() - e >= 2500) {
            d = str;
            e = System.currentTimeMillis();
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.annie_text_img_toast, "layout", "annie_text_img_toast"), (ViewGroup) null, "com.byted.broadcast.lite");
            if (inflate != null) {
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.toast_img, "id", "toast_img"));
                l.b(findViewById, "it.findViewById(R.id.toast_img)");
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
                View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.toast_text, "id", "toast_text"));
                l.b(findViewById2, "it.findViewById(R.id.toast_text)");
                ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
                imageView.setImageDrawable(drawable);
                if (f1920a.a(context2)) {
                    Toast toast = new Toast(context2);
                    toast.setGravity(17, 0, 0);
                    toast.setView(inflate);
                    toast.setDuration(i);
                    toast.show();
                    return;
                }
                if (z && ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                    new FakeToast(context2, inflate, FakeToast.f1916a.a()).a();
                }
            }
        }
    }

    private final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 19) {
            return NotificationManagerCompat.from(context2).areNotificationsEnabled();
        }
        return true;
    }
}
