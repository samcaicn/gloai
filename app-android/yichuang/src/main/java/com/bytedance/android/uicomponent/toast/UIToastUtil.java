package com.bytedance.android.uicomponent.toast;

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
import androidx.core.app.NotificationManagerCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UIToastUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J4\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002J*\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002J4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ4\u0010\u0017\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ,\u0010\u001a\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fJ,\u0010\u001a\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/uicomponent/toast/UIToastUtil;", "", "()V", "SHOW_INTERVAL", "", "sLastImageToastTime", "", "sLastImgStr", "", "sLastStr", "sLastToastTime", "areNotificationsEnabled", "", "context", "Landroid/content/Context;", "innerShowImageToast", "", "msg", FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.IMG_MODEL, "Landroid/graphics/drawable/Drawable;", Api.KEY_DURATION, "forceShow", "innerShowTextToast", "showImageToast", "msgId", "imgId", "showTextToast", "resId", "uicomponent_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.uicomponent.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UIToastUtil {
    public static final UIToastUtil a = new UIToastUtil();
    private static String b;
    private static long c;
    private static String d;
    private static long e;

    private UIToastUtil() {
    }

    public static /* synthetic */ void a(UIToastUtil uIToastUtil, Context context, String str, int i, boolean z, int i2, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        uIToastUtil.a(context2, str, i, z);
    }

    public final void a(Context context, String str, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "msg");
        if (context2 != null) {
            a.b(context2, str, i, z);
        }
    }

    private final void b(Context context, String str, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        if ((!l.a(str, b)) || System.currentTimeMillis() - c >= 2500) {
            b = str;
            c = System.currentTimeMillis();
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(new ContextThemeWrapper(context2, ZeusTransformUtils.mapRes(R.style.uicomponent_toast_text_style, "style", "uicomponent_toast_text_style")), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            textView.setBackground(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDrawable(ZeusTransformUtils.mapRes(R.drawable.uicomponent_toast_bg, "drawable", "uicomponent_toast_bg")));
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (!a.a(context2)) {
                if (z) {
                    new FakeToast(context2, (View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), FakeToast.a.a()).a();
                }
            } else {
                Toast toast = new Toast(context2);
                toast.setGravity(17, 0, 0);
                toast.setView((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                toast.setDuration(i);
                toast.show();
            }
        }
    }

    public final void a(Context context, String str, Drawable drawable, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "msg");
        l.d(drawable, FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.IMG_MODEL);
        if (context2 != null) {
            a.b(context2, str, drawable, i, z);
        }
    }

    private final void b(Context context, String str, Drawable drawable, int i, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        if ((!l.a(str, d)) || System.currentTimeMillis() - e >= 2500) {
            d = str;
            e = System.currentTimeMillis();
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.uicomponent_text_img_toast, "layout", "uicomponent_text_img_toast"), (ViewGroup) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (inflate != null) {
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.toast_img, "id", "toast_img"));
                l.b(findViewById, "it.findViewById(R.id.toast_img)");
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.toast_text, "id", "toast_text"));
                l.b(findViewById2, "it.findViewById(R.id.toast_text)");
                ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                imageView.setImageDrawable(drawable);
                if (!a.a(context2)) {
                    if (z) {
                        new FakeToast(context2, inflate, FakeToast.a.a()).a();
                    }
                } else {
                    Toast toast = new Toast(context2);
                    toast.setGravity(17, 0, 0);
                    toast.setView(inflate);
                    toast.setDuration(i);
                    toast.show();
                }
            }
        }
    }

    private final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 19) {
            return NotificationManagerCompat.from(context2).areNotificationsEnabled();
        }
        return true;
    }
}
