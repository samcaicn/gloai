package com.bytedance.android.live.uikit.b;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StatusBarUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 19) {
            ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").addFlags(67108864);
            ((ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getWindow(activity2, "com.byted.broadcast.lite").getDecorView(), ViewGroup.class, "com.byted.broadcast.lite")).addView(b(activity2, i));
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(activity2.findViewById(R.id.content), ViewGroup.class, "com.byted.broadcast.lite");
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.getChildAt(viewGroup.getChildCount() - 1), ViewGroup.class, "com.byted.broadcast.lite");
            viewGroup2.setFitsSystemWindows(true);
            viewGroup2.setClipToPadding(true);
        }
    }

    private static View b(Activity activity, int i) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        View view = new View(activity2);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, a(activity2)));
        view.setBackgroundColor(i);
        return view;
    }

    public static int a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite"), "status_bar_height", "dimen", "android", "com.byted.broadcast.lite"));
    }
}
