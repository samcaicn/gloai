package com.bytedance.android.live.browser.webview;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import com.bytedance.android.live.core.utils.ai;
import com.bytedance.common.utility.Logger;
import com.ss.android.common.util.ToolUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;

/* compiled from: WebViewTweaker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    static Handler f3258a;

    /* renamed from: b, reason: collision with root package name */
    static final HashSet<String> f3259b;

    /* renamed from: c, reason: collision with root package name */
    static final HashSet<String> f3260c;
    private static final boolean d;
    private static final boolean e;
    private static int f;
    private static int g;
    private static int h;

    static {
        d = Build.VERSION.SDK_INT >= 16 && ToolUtils.isMiui();
        e = a();
        f = -1;
        g = -1;
        h = -1;
        f3258a = null;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("HUAWEI C8812");
        hashSet.add("HUAWEI C8812E");
        hashSet.add("HUAWEI C8825D");
        hashSet.add("HUAWEI U8825D");
        hashSet.add("HUAWEI C8950D");
        hashSet.add("HUAWEI U8950D");
        f3259b = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("ZTE V955");
        hashSet2.add("ZTE N881E");
        hashSet2.add("ZTE N881F");
        hashSet2.add("ZTE N880G");
        hashSet2.add("ZTE N880F");
        hashSet2.add("ZTE V889F");
        f3260c = hashSet2;
    }

    public static void a(Context context, d dVar, WebView webView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (context2 == null || webView == null || dVar2 == null) {
            return;
        }
        if (dVar2.a() == 0) {
            int i = f;
            if (i < 0 && e) {
                i = 1;
            }
            if (i <= 0) {
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
            if (activity.isFinishing()) {
                try {
                    ai.a(webView, "about:blank");
                    if (h > 0) {
                        View rootView = webView.getRootView();
                        if (ZeusTransformUtils.instanceOf(rootView, ViewGroup.class)) {
                            View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(rootView, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(0);
                            childAt.setDrawingCacheEnabled(true);
                            Bitmap createBitmap = Bitmap.createBitmap(childAt.getDrawingCache());
                            childAt.setDrawingCacheEnabled(false);
                            ImageView imageView = new ImageView(activity);
                            imageView.setImageBitmap(createBitmap);
                            imageView.setVisibility(0);
                            ((ViewGroup) ZeusTransformUtils.preCheckCast(rootView, ViewGroup.class, "com.byted.broadcast.lite")).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                        }
                    }
                } catch (Exception unused) {
                }
                if (Logger.debug()) {
                    Logger.v("WebViewTweaker", "tweak webview pause when finishing");
                }
            }
        }
    }

    private static boolean a() {
        if (d) {
            return true;
        }
        return Build.VERSION.SDK_INT == 16 && "ZTE N5".equals(Build.MODEL);
    }
}
