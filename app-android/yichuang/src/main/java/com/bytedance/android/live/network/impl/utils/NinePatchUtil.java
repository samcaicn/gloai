package com.bytedance.android.live.network.impl.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: NinePatchUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/network/impl/utils/NinePatchUtil;", "", "()V", "TAG", "", "getPaddingFromNinePatchChunk", "Landroid/graphics/Rect;", "data", "", "loadNinePatchDrawable", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "view", "Landroid/view/View;", "autoRTL", "", "callback", "Ljava/lang/Runnable;", "livecore_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.network.impl.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NinePatchUtil {
    public static final NinePatchUtil a = new NinePatchUtil();

    /* compiled from: NinePatchUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "it", "", "apply", "(Ljava/lang/Integer;)Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.impl.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final Bitmap a(Integer num) {
            l.d(num, "it");
            try {
                HttpResponse httpResponse = (HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).downloadFile(false, Integer.MAX_VALUE, this.a, (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite"), null).execute(), HttpResponse.class, "com.byted.broadcast.lite");
                l.b(httpResponse, "response");
                return BitmapFactory.decodeStream((InputStream) ZeusTransformUtils.preCheckCast(new ByteArrayInputStream(httpResponse.getBody()), InputStream.class, "com.byted.broadcast.lite"));
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.a(6, "NinePatchUtil", e.getStackTrace());
                Logger.e("NinePatchUtil", e.getMessage());
                return null;
            }
        }
    }

    /* compiled from: NinePatchUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.impl.c.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Bitmap> {
        final /* synthetic */ boolean a;
        final /* synthetic */ View b;
        final /* synthetic */ Runnable c;

        b(boolean z, View view, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            this.a = z;
            this.b = view;
            this.c = runnable2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
        }

        public final void a(Bitmap bitmap) {
            Rect a = NinePatchUtil.a.a(bitmap != null ? bitmap.getNinePatchChunk() : null);
            if (bitmap == null || bitmap.getNinePatchChunk() == null || a == null) {
                if (bitmap != null) {
                    com.bytedance.android.live.core.b_.a.e("NinePatchUtil", "downloaded bitmap is null.");
                    return;
                } else {
                    com.bytedance.android.live.core.b_.a.e("NinePatchUtil", "no ninepatch chunk found in bitmap.");
                    return;
                }
            }
            NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(an.getResources(), bitmap, bitmap.getNinePatchChunk(), a, null);
            if (Build.VERSION.SDK_INT >= 19) {
                ninePatchDrawable.setAutoMirrored(this.a);
            }
            this.b.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(ninePatchDrawable, Drawable.class, "com.byted.broadcast.lite"));
            if (this.a && com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                this.b.setPadding(a.right, a.top, a.left, a.bottom);
            } else {
                this.b.setPadding(a.left, a.top, a.right, a.bottom);
            }
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: NinePatchUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.network.impl.c.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            l.b(th, "throwable");
            com.bytedance.android.live.core.b_.a.a(6, "NinePatchUtil", th.getStackTrace());
        }
    }

    private NinePatchUtil() {
    }

    public final void a(ImageModel imageModel, View view, boolean z, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(imageModel, "imageModel");
        l.d(view, "view");
        if (Lists.isEmpty(imageModel.getUrls())) {
            return;
        }
        List urls = imageModel.getUrls();
        Observable.just(0).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(new a(urls != null ? (String) ZeusTransformUtils.preCheckCast(urls.get(0), String.class, "com.byted.broadcast.lite") : null), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(z, view, runnable2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (order.get() == 0) {
            return null;
        }
        order.get();
        order.get();
        order.get();
        l.b(order, "byteBuffer");
        order.getInt();
        order.getInt();
        Rect rect = new Rect();
        rect.left = order.getInt();
        rect.right = order.getInt();
        rect.top = order.getInt();
        rect.bottom = order.getInt();
        return rect;
    }
}
