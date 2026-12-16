package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ImageUtil.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class z {

    /* compiled from: ImageUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(ImageModel imageModel);

        void a(ImageModel imageModel, int i, int i2, boolean z);

        void a(ImageModel imageModel, Exception exc);
    }

    /* compiled from: ImageUtil.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(Bitmap bitmap);

        void a(Exception exc);
    }

    public static void a(ImageView imageView, ImageModel imageModel) {
        if (imageView == null || !a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(imageModel).a().a(ImageView.ScaleType.CENTER_CROP).a(new x.b(null, null)).a(imageView);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, int i3, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.core.utils.fresco.a a2 = com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(imageModel).a().a(ImageView.ScaleType.CENTER_CROP);
            if (i > 0 && i2 > 0) {
                a2.a(i, i2);
            }
            if (i3 > 0) {
                a2.b(i3);
            }
            if (aVar2 != null) {
                a2.a(new x.b(imageModel, aVar2));
            } else {
                a2.a(new x.b(null, null));
            }
            a2.a(imageView);
        }
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, int i3, int i4, float f, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.core.utils.fresco.a a2 = com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(imageModel).a().a(i4, f).a(ImageView.ScaleType.CENTER_CROP);
            if (i > 0 && i2 > 0) {
                a2.a(i, i2);
            }
            if (i3 > 0) {
                a2.b(i3);
            }
            if (aVar2 != null) {
                a2.a(new x.b(imageModel, aVar2));
            } else {
                a2.a(new x.b(null, null));
            }
            a2.a(imageView);
        }
    }

    public static void a(ImageView imageView, int i, int i2, int i3) {
        if (a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.core.utils.fresco.a a2 = com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(i).a().a(ImageView.ScaleType.CENTER_CROP).a(new x.b(null, null));
            if (i2 > 0 && i3 > 0) {
                a2.a(i2, i3);
            }
            a2.a(imageView);
        }
    }

    public static void b(ImageView imageView, ImageModel imageModel) {
        if (imageModel == null || CollectionUtils.isEmpty(imageModel.getUrls())) {
            return;
        }
        a(imageView, imageModel, 0);
    }

    public static void a(ImageView imageView, ImageModel imageModel, a aVar) {
        a(imageView, imageModel, 0, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, a aVar) {
        b(imageView, imageModel, -1, -1, i, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (imageModel == null || CollectionUtils.isEmpty(imageModel.getUrls()) || !a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        b(imageView, imageModel, i, i2, -1, aVar2);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i) {
        b(imageView, imageModel, -1, -1, i, null);
    }

    public static void b(ImageView imageView, ImageModel imageModel, int i, int i2, int i3, a aVar) {
        a(imageView, imageModel, i, i2, false, i3, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, boolean z, int i3, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (imageView == null) {
            return;
        }
        if (imageModel == null) {
            if (aVar2 != null) {
                aVar2.a(imageModel, new IllegalArgumentException("imageModel == null"));
                return;
            }
            return;
        }
        if (CollectionUtils.isEmpty(imageModel.getUrls())) {
            if (aVar2 != null) {
                aVar2.a(imageModel, new IllegalArgumentException("CollectionUtils.isEmpty(imageModel.urls)"));
                return;
            }
            return;
        }
        if (!a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            if (aVar2 != null) {
                aVar2.a(imageModel, new IllegalArgumentException("!isActivityOK(view.getContext())"));
                return;
            }
            return;
        }
        com.bytedance.android.live.core.utils.fresco.a a2 = com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(a(imageModel)).a(imageModel).a(ImageView.ScaleType.CENTER_CROP);
        if (i > 0 && i2 > 0) {
            a2.a(i, i2);
        }
        if (i3 > 0) {
            a2.b(i3);
        }
        if (z) {
            a2.a(true);
        }
        a2.a(new x.b(imageModel, aVar2));
        a2.a(imageView);
    }

    public static void a(ImageView imageView, Integer num) {
        if (a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(num.intValue()).a(ImageView.ScaleType.CENTER_CROP).a(new x.b(null, null)).a(imageView);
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

    public static String a(ImageModel imageModel) {
        return (imageModel == null || Lists.isEmpty(imageModel.getUrls())) ? "" : (String) ZeusTransformUtils.preCheckCast(imageModel.getUrls().get(0), String.class, "com.byted.broadcast.lite");
    }

    public static void a(ImageView imageView, String str, int i) {
        if (TextUtils.isEmpty(str) || !a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        com.bytedance.android.live.core.utils.fresco.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(imageView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(str).a(ImageView.ScaleType.CENTER_CROP).b(i).a(true).a(new x.b(null, null)).a(imageView);
    }
}
