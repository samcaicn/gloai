package com.bytedance.android.annie.c.fragment;

import android.app.Activity;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.android.annie.util.g;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnnieFragmentHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0007J\u0018\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0012\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u0019H\u0007J\u001c\u0010$\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0007J<\u0010(\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0007J\u001c\u0010-\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010/\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010.H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/AnnieFragmentHelper;", "", "()V", "BLACK_URL", "", "BLOCK_WV_NETWORK_DELAY_MILLIS", "", "COLOR_BLACK", "COLOR_TRANSPARENT", "COLOR_TRANSPARENT_SCHEMA", "COLOR_WHITE", "CONTENT_SCRIPT", "DARK_INDICATOR", "IMAGE_URL_SCRIPT", "MSG_BLOCK_WEBVIEW_NETWORK", "", "TITLE_SCRIPT", "VISIBLE_EVENT", "compatibleColorParam", "webBgColor", "bundleWebBgColor", "defaultValue", "getAdaptedColor", "nowColor", "isLight", "", "getAdaptedWebBgColor", "isCompatibleTheme", "url", "processInvalidChar", "value", "sendVisibleChangeEvent", "", "card", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "visible", "setStatusBarBgColor", "activity", "Landroid/app/Activity;", "colorString", "setStatusBarStyle", "statusBarColor", "statusBarBgColor", "isHideStatusBar", "isTransStatusBar", "setTransparencyBar", "Landroidx/fragment/app/FragmentActivity;", "transparencyBar", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieFragmentHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieFragmentHelper f1335a = new AnnieFragmentHelper();

    private AnnieFragmentHelper() {
    }

    @JvmStatic
    public static final int a(String str, int i, int i2) {
        if (i == -1) {
            i = i2;
        }
        try {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return i;
            }
            if (str != null && !n.b(str, "#", false, 2, (Object) null) && (!l.a("white", str)) && (!l.a("black", str))) {
                str = '#' + str;
            }
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    @JvmStatic
    public static final void a(FragmentActivity fragmentActivity, String str) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        f1335a.a(fragmentActivity2);
        if (l.a("white", str)) {
            g.b((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity2, Activity.class, "com.byted.broadcast.lite"));
        } else if (l.a("black", str)) {
            g.a((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity2, Activity.class, "com.byted.broadcast.lite"));
        }
    }

    private final void a(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2 == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = fragmentActivity2.getWindow();
            window.clearFlags(67108864);
            l.b(window, "window");
            View decorView = window.getDecorView();
            l.b(decorView, "window.decorView");
            decorView.setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            fragmentActivity2.getWindow().setFlags(67108864, 67108864);
        }
    }

    @JvmStatic
    public static final String a(String str) {
        String a2;
        return (str == null || (a2 = n.a(str, "\"", "", false, 4, (Object) null)) == null) ? "" : a2;
    }

    @Deprecated(message = "")
    public final boolean b(String str) {
        l.d(str, "url");
        d<List<String>> dVar = a.d;
        l.b(dVar, "AnnieConfigSettingKeys.LIVE_THEME_LIGHT_ALLOW_LIST");
        List<String> a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.L…ME_LIGHT_ALLOW_LIST.value");
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(a2, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (!n.b(str2, "http", false, 2, (Object) null)) {
                str2 = "http://" + str2;
            }
            Uri parse = Uri.parse(str2);
            if (parse != null) {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(parse.getPath(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                    String path = parse.getPath();
                    if (path == null) {
                        l.a();
                    }
                    if (!n.c(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(path, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        continue;
                    }
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(parse.getHost(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                    String host = parse.getHost();
                    if (host == null) {
                        l.a();
                    }
                    if (n.c(charSequence2, (CharSequence) ZeusTransformUtils.preCheckCast(host, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void a(Activity activity, boolean z, String str, String str2, boolean z2, boolean z3) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        l.d(str, "statusBarColor");
        if (activity2 != null) {
            if (z) {
                g.a(activity2);
                g.c(activity2);
                a(activity2, "white");
                return;
            }
            if (l.a("white", str)) {
                g.b(activity2);
                g.c(activity2);
            } else if (l.a("black", str)) {
                g.a(activity2);
                if (!z2 && !z3) {
                    g.c(activity2);
                }
            }
            a(activity2, str2);
        }
    }

    @JvmStatic
    public static final void a(Activity activity, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || StringUtils.isEmpty(str)) {
            return;
        }
        g.a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"));
        g.c(activity2);
        try {
            g.a(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite"), Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    @JvmStatic
    public static final void a(IHybridComponent iHybridComponent, boolean z) {
        IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            if (iHybridComponent2 != null) {
                iHybridComponent2.a("H5_visibilityChange", (String) jSONObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final String a(String str, boolean z) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        return charSequence == null || n.a(charSequence) ? z ? "black" : "white" : str;
    }

    public final int a(int i, boolean z) {
        if (i == Color.parseColor("#00ffffff") || i == -1) {
            return Color.parseColor(z ? "white" : "#00000000");
        }
        return i;
    }
}
