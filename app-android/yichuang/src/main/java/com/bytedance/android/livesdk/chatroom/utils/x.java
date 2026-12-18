package com.bytedance.android.livesdk.chatroom.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.lighten.a.a_.a;
import com.bytedance.lighten.a.c_.i;
import com.bytedance.lighten.a.e;
import com.bytedance.lighten.a.p;
import com.bytedance.lighten.a.s;
import com.bytedance.lighten.a.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SmartImageLoadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class x {
    public static void a(ImageView imageView, ImageModel imageModel, int i) {
        a(imageView, imageModel, 0, 0, i, null);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, int i3, i iVar) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        if (a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            s a = p.a(a(imageModel)).a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(t.g).a(e.a().a(true).a()).a("SmartImageLoadUtils").a(i3).a(imageView);
            if (i > 0 && i2 > 0) {
                a.a(i, i2);
            }
            a.a(iVar2);
        }
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        if (!ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            if (ZeusTransformUtils.instanceOf(context2, Application.class) || !ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
                return true;
            }
            return a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
            return !activity.isFinishing();
        }
        return false;
    }

    private static a a(ImageModel imageModel) {
        if (imageModel == null) {
            return null;
        }
        return new a(imageModel.getUrls());
    }
}
