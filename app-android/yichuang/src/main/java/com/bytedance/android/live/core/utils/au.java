package com.bytedance.android.live.core.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* compiled from: ToastUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class au {

    /* renamed from: a, reason: collision with root package name */
    private static String f3618a = "";

    /* renamed from: b, reason: collision with root package name */
    private static long f3619b;

    public static void a(Context context, int i) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, 0);
    }

    public static void a(Context context, String str) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, 0);
    }

    public static void a(Context context, int i, int i2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        a(context2, context2.getString(i), i2);
    }

    public static void a(Context context, String str, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.android.live.m.e.a(IHostApp.class) != null) {
            ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).systemToast(context2, str, i);
        } else {
            Toast.makeText(context2, str, i).show();
        }
    }

    public static void a(int i) {
        a(i, 0);
    }

    public static void a(String str) {
        a(str, 0);
    }

    public static void a(int i, int i2) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        a(context.getString(i), i2);
    }

    public static void a(String str, int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.android.live.m.e.a(IHostApp.class) != null) {
            ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).centerToast(context, str, i);
            return;
        }
        Toast makeText = Toast.makeText(context, str, i);
        makeText.setGravity(17, 0, 0);
        makeText.show();
    }

    public static void a(int i, int i2, boolean z) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        a(context.getString(i), i2, z);
    }

    public static void a(String str, int i, boolean z) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (com.bytedance.android.live.m.e.a(IHostApp.class) != null) {
            ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).centerToast(context, str, i, z);
            return;
        }
        Toast makeText = Toast.makeText(context, str, i);
        makeText.setGravity(17, 0, 0);
        makeText.show();
    }

    public static void b(String str) {
        b(str, 1);
    }

    public static void b(String str, int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        View inflate = ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(context.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_custom_toast_tob, "layout", "ttlive_view_live_custom_toast_tob"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(inflate, TextView.class)) {
            ((TextView) ZeusTransformUtils.preCheckCast(inflate, TextView.class, "com.byted.broadcast.lite")).setText(str);
            Toast toast = new Toast(context);
            toast.setGravity(17, 0, 0);
            toast.setView(inflate);
            toast.setDuration(i);
            toast.show();
        }
    }

    public static void c(String str) {
        c(str, 1);
    }

    public static void c(String str, int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        View inflate = ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(context.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_custom_toast_douyin, "layout", "ttlive_view_live_custom_toast_douyin"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(inflate, TextView.class)) {
            ((TextView) ZeusTransformUtils.preCheckCast(inflate, TextView.class, "com.byted.broadcast.lite")).setText(str);
            Toast toast = new Toast(context);
            toast.setGravity(17, 0, 0);
            toast.setView(inflate);
            toast.setDuration(i);
            toast.show();
        }
    }

    public static void a(String str, String str2) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        View inflate = ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(context.getSystemService("layout_inflater"), LayoutInflater.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_custom_toast_douyin_with_title, "layout", "ttlive_view_live_custom_toast_douyin_with_title"), (ViewGroup) null, "com.byted.broadcast.lite");
        View findViewById = inflate == null ? null : inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_message, "id", "tv_message"));
        View findViewById2 = inflate != null ? inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")) : null;
        if (ZeusTransformUtils.instanceOf(findViewById, TextView.class) && ZeusTransformUtils.instanceOf(findViewById2, TextView.class)) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite")).setText(str);
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setText(str2);
            Toast toast = new Toast(context);
            toast.setGravity(17, 0, 0);
            toast.setView(inflate);
            toast.setDuration(1);
            toast.show();
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            a(context2, str, str2, str3, 0);
        }
    }

    public static void a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            a(context2, null, str, str2, 0);
        }
    }

    private static void a(Context context, String str, String str2, String str3, int i) {
        View view;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        String str4 = str2 + str3;
        if (!str4.equals(f3618a) || System.currentTimeMillis() - f3619b > 2500) {
            f3618a = str4;
            f3619b = System.currentTimeMillis();
            if (TextUtils.isEmpty(str)) {
                view = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_two_rows_text_toast, "layout", "ttlive_two_rows_text_toast"), (ViewGroup) null, "com.byted.broadcast.lite");
            } else {
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context2), ZeusTransformUtils.mapRes(R.layout.ttlive_two_rows_text_img_toast, "layout", "ttlive_two_rows_text_img_toast"), (ViewGroup) null, "com.byted.broadcast.lite");
                if (inflate != null) {
                    com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.toast_img, "id", "toast_img")), HSImageView.class, "com.byted.broadcast.lite"), new ImageModel(null, Arrays.asList(str)));
                }
                view = inflate;
            }
            if (view == null) {
                return;
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.toast_text, "id", "toast_text")), TextView.class, "com.byted.broadcast.lite");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.toast_subtext, "id", "toast_subtext")), TextView.class, "com.byted.broadcast.lite");
            textView.setText(str2);
            textView2.setText(str3);
            Toast toast = new Toast(context2);
            toast.setView(view);
            toast.setGravity(17, 0, 0);
            toast.setDuration(i);
            toast.show();
        }
    }
}
