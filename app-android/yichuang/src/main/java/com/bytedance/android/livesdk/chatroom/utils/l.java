package com.bytedance.android.livesdk.chatroom.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.facebook.b.c;
import com.facebook.b.f;
import com.facebook.common.b.i;
import com.facebook.common.f.h_;
import com.facebook.common.f.j_;
import com.facebook.drawee.backends.pipeline.e;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.d.b;
import com.facebook.imagepipeline.k.b;
import com.facebook.imagepipeline.k.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: LiveImageUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l {

    /* compiled from: LiveImageUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(Bitmap bitmap);

        void a(Exception exc);
    }

    public static void a(ImageView imageView, ImageModel imageModel) {
        a(imageView, imageModel, 0);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2) {
        z.a(imageView, imageModel, i, i2, (z.a) null);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, int i3) {
        z.b(imageView, imageModel, i, i2, i3, (z.a) null);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i) {
        z.a(imageView, imageModel, i);
    }

    public static void a(ImageView imageView, ImageModel imageModel, z.a aVar) {
        z.a(imageView, imageModel, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"));
    }

    public static void b(ImageView imageView, ImageModel imageModel) {
        z.a(imageView, imageModel);
    }

    public static void b(ImageView imageView, ImageModel imageModel, int i) {
        z.a(imageView, imageModel, 0, 0, i, (z.a) null);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, z.a aVar) {
        z.a(imageView, imageModel, 0, 0, i, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"));
    }

    public static void a(ImageView imageView, int i) {
        z.a(imageView, i, -1, -1);
    }

    public static void a(ImageView imageView, int i, int i2, int i3) {
        z.a(imageView, i, i2, i3);
    }

    public static void b(ImageView imageView, ImageModel imageModel, int i, int i2, int i3) {
        z.a(imageView, imageModel, i, i2, i3, (z.a) null);
    }

    public static void a(ImageView imageView, ImageModel imageModel, int i, int i2, float f, z.a aVar) {
        z.a(imageView, imageModel, 0, 0, i, i2, f, (z.a) ZeusTransformUtils.wrapperContextForParams(aVar, z.a.class, "com.byted.broadcast.lite"));
    }

    public static void a(HSImageView hSImageView, int i) {
        x.a(hSImageView, i);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel) {
        x.b(hSImageView, imageModel);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, int i) {
        x.a(hSImageView, imageModel, i);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2) {
        x.b(hSImageView, imageModel, i, i2);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2, int i3) {
        x.a(hSImageView, imageModel, i3, i, i2, (z.a) null);
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, d dVar) {
        x.a(hSImageView, imageModel, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public static void a(HSImageView hSImageView, ImageModel imageModel, int i, int i2, d dVar) {
        x.a(hSImageView, imageModel, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public static void a(HSImageView hSImageView, String str) {
        x.a(hSImageView, str);
    }

    public static void a(SimpleDraweeView simpleDraweeView, String str) {
        x.a(simpleDraweeView, str);
    }

    public static void a(HSImageView hSImageView, String str, d dVar) {
        x.a(hSImageView, str, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    public static Observable<Bitmap> a(final ImageModel imageModel) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.n.-$$Lambda$l$M-GG19D7LE0ptniUXJiGBuaWjAQ
            public final void subscribe(ObservableEmitter observableEmitter) {
                l.a(imageModel, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ImageModel imageModel, ObservableEmitter observableEmitter) throws Exception {
        ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
        c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> b = b(imageModel);
        if (b == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot build requests from imageModel: ");
            sb.append(imageModel != null ? imageModel.toString() : "");
            observableEmitter2.onError(new IllegalArgumentException(sb.toString()));
            return;
        }
        b.a(new b(observableEmitter2, imageModel) { // from class: com.bytedance.android.livesdk.chatroom.utils.l.1
            final /* synthetic */ ObservableEmitter a;
            final /* synthetic */ ImageModel b;

            {
                this.a = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter2, ObservableEmitter.class, "com.byted.broadcast.lite");
                this.b = imageModel;
            }

            public void onNewResultImpl(Bitmap bitmap) {
                if (this.a.isDisposed()) {
                    return;
                }
                if (bitmap == null) {
                    this.a.onError(new IllegalStateException("No bitmap loaded for imageModel: " + this.b.toString()));
                    return;
                }
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                try {
                    this.a.onNext(bitmap.copy(config, false));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                this.a.onComplete();
            }

            public void onFailureImpl(c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar) {
                c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
                if (this.a.isDisposed()) {
                    return;
                }
                this.a.onError(cVar2.f());
            }
        }, TTExecutors.getNormalExecutor());
    }

    public static c<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> b(ImageModel imageModel) {
        com.facebook.imagepipeline.k.b[] c = c(imageModel);
        if (c == null || c.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (com.facebook.imagepipeline.k.b bVar : c) {
            if (bVar != null) {
                arrayList.add(com.facebook.drawee.backends.pipeline.c.c().a(bVar, (Object) null, b.b.a));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return glide.a(arrayList).a();
    }

    public static com.facebook.imagepipeline.k.b[] c(ImageModel imageModel) {
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.bytedance.android.live.core.utils.fresco.c cVar = new com.bytedance.android.live.core.utils.fresco.c();
        Iterator it = imageModel.getUrls().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str)) {
                com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(Uri.parse(str));
                cVar.a(a2);
                arrayList.add(a2.s());
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (com.facebook.imagepipeline.k.b[]) arrayList.toArray(new com.facebook.imagepipeline.k.b[arrayList.size()]);
    }

    public static void a(HSImageView hSImageView, String str, int i) {
        if (hSImageView == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.android.live.core.utils.fresco.c cVar = new com.bytedance.android.live.core.utils.fresco.c();
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(Uri.parse(str));
        cVar.a(a2);
        com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().b(hSImageView.getController()), e.class, "com.byted.broadcast.lite")).a(new com.facebook.imagepipeline.k.b[]{a2.s()}), e.class, "com.byted.broadcast.lite")).j();
        if (i != 0) {
            ((com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")).b(i);
        }
        hSImageView.setController(j);
    }

    public static Drawable a(ImageModel imageModel, boolean z) {
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return null;
        }
        com.facebook.drawee.b.a j = ((e) ZeusTransformUtils.preCheckCast(((e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(c(imageModel)), e.class, "com.byted.broadcast.lite")).c(true), e.class, "com.byted.broadcast.lite")).j();
        com.facebook.drawee.e.a r = new com.facebook.drawee.e.b(an.getResources()).r();
        if (z) {
            r.a(0);
        }
        com.facebook.drawee.view.b a2 = com.facebook.drawee.view.b.a(r, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a2.a(j);
        return a2.h();
    }

    public static void a(View view, ImageModel imageModel, boolean z, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (imageModel == null || imageModel.getUrls() == null || imageModel.getUrls().size() == 0) {
            return;
        }
        Uri parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(imageModel.getUrls().get(0), String.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.utils.fresco.c cVar = new com.bytedance.android.live.core.utils.fresco.c();
        com.facebook.imagepipeline.k.c a2 = com.facebook.imagepipeline.k.c.a(parse);
        cVar.a(a2);
        com.facebook.drawee.backends.pipeline.c.c().b(a2.s(), (Object) null).a(new com.facebook.b.b<com.facebook.common.g.a<h>>(view, z, aVar2) { // from class: com.bytedance.android.livesdk.chatroom.utils.l.2
            final /* synthetic */ View a;
            final /* synthetic */ boolean b;
            final /* synthetic */ a c;

            {
                this.c = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
            }

            public void onNewResultImpl(c<com.facebook.common.g.a<h>> cVar2) {
                c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, "com.byted.broadcast.lite");
                if (cVar3 == null || !cVar3.b() || cVar3.d() == null || ((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(cVar3.d(), com.facebook.common.g.a.class, "com.byted.broadcast.lite")).a() == null) {
                    return;
                }
                Observable.just(((com.facebook.common.g.a) ZeusTransformUtils.preCheckCast(cVar3.d(), com.facebook.common.g.a.class, "com.byted.broadcast.lite")).a()).subscribeOn(Schedulers.io()).map(new Function<h, Bitmap>() { // from class: com.bytedance.android.livesdk.chatroom.utils.l.2.2
                    public /* synthetic */ Object apply(Object obj) throws Exception {
                        return a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
                    }

                    public Bitmap a(h hVar) throws Exception {
                        return BitmapFactory.decodeStream(new j((h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite")));
                    }
                }).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer<Bitmap>() { // from class: com.bytedance.android.livesdk.chatroom.utils.l.2.1
                    public /* synthetic */ void accept(Object obj) throws Exception {
                        a((Bitmap) ZeusTransformUtils.preCheckCast(obj, Bitmap.class, "com.byted.broadcast.lite"));
                    }

                    public void a(Bitmap bitmap) throws Exception {
                        if (bitmap != null) {
                            if (bitmap.getNinePatchChunk() != null) {
                                Rect a3 = l.a(bitmap.getNinePatchChunk());
                                NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(ZeusTransformUtils.getResources(AnonymousClass2.this.a, "com.byted.broadcast.lite"), bitmap, bitmap.getNinePatchChunk(), a3, null);
                                if (Build.VERSION.SDK_INT >= 19) {
                                    ninePatchDrawable.setAutoMirrored(AnonymousClass2.this.b);
                                }
                                AnonymousClass2.this.a.setBackground(ninePatchDrawable);
                                if (AnonymousClass2.this.b) {
                                    AnonymousClass2.this.a.setPadding(a3.right, a3.top, a3.left, a3.bottom);
                                } else {
                                    AnonymousClass2.this.a.setPadding(a3.left, a3.top, a3.right, a3.bottom);
                                }
                            }
                            if (AnonymousClass2.this.c != null) {
                                AnonymousClass2.this.c.a(bitmap);
                            }
                        }
                    }
                }, com.bytedance.android.live.core.rxutils.j.b());
            }

            public void onFailureImpl(c<com.facebook.common.g.a<h>> cVar2) {
                a aVar3 = this.c;
                if (aVar3 != null) {
                    aVar3.a(new RuntimeException());
                }
            }
        }, i.b());
    }

    public static Rect a(byte[] bArr) {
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
        order.getInt();
        order.getInt();
        Rect rect = new Rect();
        rect.left = order.getInt();
        rect.right = order.getInt();
        rect.top = order.getInt();
        rect.bottom = order.getInt();
        return rect;
    }

    public static byte[] a(byte[] bArr, float f) {
        if (bArr == null) {
            return null;
        }
        ByteBuffer order = ByteBuffer.allocate(bArr.length).order(ByteOrder.nativeOrder());
        ByteBuffer order2 = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (order2.get() == 0) {
            return null;
        }
        order.put((byte) 1);
        int i = order2.get();
        int[] iArr = new int[i];
        int i2 = order2.get();
        int[] iArr2 = new int[i2];
        int i3 = order2.get();
        int[] iArr3 = new int[i3];
        order.put((byte) i);
        order.put((byte) i2);
        order.put((byte) i3);
        order.putInt(order2.getInt());
        order.putInt(order2.getInt());
        order.putInt((int) (order2.getInt() * f));
        order.putInt((int) (order2.getInt() * f));
        order.putInt((int) (order2.getInt() * f));
        order.putInt((int) (order2.getInt() * f));
        order.putInt(order2.getInt());
        iArr[0] = order2.getInt();
        iArr[1] = order2.getInt();
        order.putInt((int) (iArr[0] * f));
        order.putInt((int) (iArr[1] * f));
        iArr2[0] = order2.getInt();
        iArr2[1] = order2.getInt();
        order.putInt((int) (iArr2[0] * f));
        order.putInt((int) (iArr2[1] * f));
        for (int i4 = 0; i4 < i3; i4++) {
            order.putInt(order2.getInt());
        }
        return order.array();
    }

    public static NinePatchDrawable a(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmap.getNinePatchChunk() == null) {
            return null;
        }
        byte[] a2 = a(bitmap.getNinePatchChunk(), f);
        return new NinePatchDrawable(an.getResources(), createBitmap, a2, a(a2), null);
    }

    public static boolean d(ImageModel imageModel) {
        return imageModel != null && imageModel.isValid();
    }
}
