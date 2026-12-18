package com.bytedance.android.livesdk.ap.core;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.utils.ImageParamUtils;
import com.bytedance.android.livesdk.ap.utils.RenderMonitor;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.message.PieceType;
import com.bytedance.android.livesdkapi.message.TextPieceImage;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;

/* compiled from: ImageTextPiecesLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0004\u001c\u001d\u001e\u001fB\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u001a\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader;", "Lio/reactivex/disposables/Disposable;", "asyncInfos", "", "Lcom/bytedance/android/livesdk/textrender/core/AsyncPieceInfo;", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "(Ljava/util/List;Lcom/bytedance/android/livesdk/textrender/core/RendConfig;)V", "getAsyncInfos", "()Ljava/util/List;", "getContext", "()Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "isDisposed", "", "listener", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$ImageLoadListener;", "loadedImagePieces", "Ljava/util/PriorityQueue;", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImages;", "dispose", "", "loadImg", "onAllImgLoaded", "onImgLoaded", "key", "", "drawable", "Landroid/graphics/drawable/Drawable;", "Companion", "ImageLoadListener", "LoadedImageComparator", "LoadedImages", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ImageTextPiecesLoader implements Disposable {
    public static final a a = new a(null);
    private static final int g = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), CompatibleTextPieceHelper.a.a());
    private final PriorityQueue<LoadedImages> b;
    private b c;
    private boolean d;
    private final List<AsyncPieceInfo> e;
    private final RendConfig f;

    /* compiled from: ImageTextPiecesLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$ImageLoadListener;", "", "onLoadFail", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onLoadFinished", "img", "Ljava/util/Queue;", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImages;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(ImageModel imageModel);

        void a(Queue<LoadedImages> queue);
    }

    public ImageTextPiecesLoader(List<AsyncPieceInfo> list, RendConfig rendConfig) {
        List<AsyncPieceInfo> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        l.d(list2, "asyncInfos");
        this.e = list2;
        this.f = rendConfig2;
        this.b = new PriorityQueue<>(10, (Comparator) ZeusTransformUtils.preCheckCast(new c(), Comparator.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: getContext, reason: from getter */
    public final RendConfig getF() {
        return this.f;
    }

    /* compiled from: ImageTextPiecesLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$Companion;", "", "()V", "size", "", "getSize", "()I", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final int a() {
            return ImageTextPiecesLoader.g;
        }
    }

    public final void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (this.e.isEmpty()) {
            return;
        }
        this.c = bVar2;
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.e, Collection.class, "com.byted.broadcast.lite")).size();
        for (int i = 0; i < size; i++) {
            AsyncPieceInfo asyncPieceInfo = (AsyncPieceInfo) ZeusTransformUtils.preCheckCast(this.e.get(i), AsyncPieceInfo.class, "com.byted.broadcast.lite");
            RenderPiece tar = asyncPieceInfo.getTar();
            w.d dVar = new w.d();
            w.a aVar = new w.a();
            if (tar.getType() == PieceType.GIFT.getPieceType()) {
                aVar.a = true;
                if (tar.getGiftValue() != null && asyncPieceInfo.getToloadImg() != null) {
                    dVar.a = asyncPieceInfo.getToloadImg();
                } else {
                    a(i, null);
                }
            } else {
                aVar.a = false;
                TextPieceImage imageValue = tar.getImageValue();
                if (imageValue == null || imageValue.getImageModel() == null) {
                    a(i, null);
                } else {
                    ImageModel imageModel = imageValue.getImageModel();
                    l.b(imageModel, "imgPiece.imageModel");
                    dVar.a = imageModel;
                    ImageModel imageModel2 = imageValue.getImageModel();
                    l.b(imageModel2, "imgPiece.imageModel");
                    if (imageModel2.isAnimated()) {
                        try {
                            Drawable a2 = com.bytedance.android.livesdk.chatroom.utils.l.a((ImageModel) ZeusTransformUtils.preCheckCast(dVar.a, ImageModel.class, "com.byted.broadcast.lite"), true);
                            if (a2 != null && imageValue.getWidth() > 0 && imageValue.getHeight() > 0) {
                                a2.setBounds(0, 0, imageValue.getWidth(), imageValue.getHeight());
                            }
                            a(i, a2);
                        } catch (Exception e2) {
                            a(i, null);
                            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                            map.put("event_name", "message gif badge load error");
                            map.put("error_msg", e2.getMessage());
                            j.b().b("ttlive_msg", map);
                        }
                    }
                }
            }
            ((IHostFrescoHelper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostFrescoHelper.class), IHostFrescoHelper.class, "com.byted.broadcast.lite")).loadFirstAvailableImageBitmap((ImageModel) ZeusTransformUtils.preCheckCast(dVar.a, ImageModel.class, "com.byted.broadcast.lite"), (IHostFrescoHelper.GetBitmapCallBack) ZeusTransformUtils.preCheckCast(new e(i, tar, aVar, dVar), IHostFrescoHelper.GetBitmapCallBack.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: ImageTextPiecesLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$loadImg$1", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$GetBitmapCallBack;", "fail", "", "failObject", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$BitmapDataSource;", "onNewResultImpl", "bitmap", "Landroid/graphics/Bitmap;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IHostFrescoHelper.GetBitmapCallBack {
        final /* synthetic */ int b;
        final /* synthetic */ RenderPiece c;
        final /* synthetic */ w.a d;
        final /* synthetic */ w.d e;

        e(int i, RenderPiece renderPiece, w.a aVar, w.d dVar) {
            this.b = i;
            this.c = renderPiece;
            this.d = aVar;
            this.e = dVar;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void onNewResultImpl(Bitmap bitmap) {
            int a;
            int b;
            if (ImageTextPiecesLoader.this.getD()) {
                return;
            }
            if (bitmap == null) {
                ImageTextPiecesLoader.this.a(this.b, null);
                return;
            }
            Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
            l.b(copy, "bitmap.copy(Bitmap.Config.ARGB_8888, true)");
            TextPieceImage imageValue = this.c.getImageValue();
            if (RenderMonitor.a.a()) {
                Log.d("ttlive_render_engine", "on bitmap ret : " + imageValue + ",  " + this.d.a);
            }
            if (!this.d.a && imageValue == null) {
                ImageTextPiecesLoader.this.a(this.b, null);
                return;
            }
            if (this.d.a) {
                a = ImageTextPiecesLoader.a.a();
            } else {
                l.b(imageValue, "imgPiece");
                if (imageValue.getWidth() != 0) {
                    a = imageValue.getWidth();
                } else if (imageValue.getScaleX() != 0.0f) {
                    a = (int) (bitmap.getWidth() * imageValue.getScaleX());
                } else {
                    a = ImageParamUtils.a.a(bitmap);
                }
            }
            if (this.d.a) {
                b = ImageTextPiecesLoader.a.a();
            } else {
                l.b(imageValue, "imgPiece");
                if (imageValue.getHeight() != 0) {
                    b = imageValue.getHeight();
                } else if (imageValue.getScaleY() != 0.0f) {
                    b = (int) (bitmap.getHeight() * imageValue.getScaleY());
                } else {
                    b = ImageParamUtils.a.b(bitmap);
                }
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(an.getResources(), copy);
            bitmapDrawable.setBounds(0, 0, a, b);
            ImageTextPiecesLoader.this.a(this.b, (Drawable) ZeusTransformUtils.preCheckCast(bitmapDrawable, Drawable.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.GetBitmapCallBack
        public void fail(IHostFrescoHelper.BitmapDataSource failObject) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_name", "message badges load error");
            map.put("error_msg", (failObject != null ? failObject.error : null) != null ? failObject.error.getMessage() : "");
            j.b().c("ttlive_msg", map);
            if (RenderMonitor.a.b()) {
                com.bytedance.android.live.core.b_.a.c("ttlive_render_engine", "rend async failed for : " + ((ImageModel) ZeusTransformUtils.preCheckCast(this.e.a, ImageModel.class, "com.byted.broadcast.lite")));
            }
            ImageTextPiecesLoader.this.a(this.b, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i, Drawable drawable) {
        b bVar;
        if (this.d) {
            return;
        }
        if (drawable == null && (bVar = this.c) != null) {
            bVar.a(((AsyncPieceInfo) ZeusTransformUtils.preCheckCast(this.e.get(i), AsyncPieceInfo.class, "com.byted.broadcast.lite")).getToloadImg());
        }
        this.b.add(new LoadedImages(drawable, i));
        if (this.b.size() == this.e.size()) {
            b();
        }
    }

    private final void b() {
        b bVar;
        if (this.d || (bVar = this.c) == null) {
            return;
        }
        bVar.a((Queue<LoadedImages>) ZeusTransformUtils.preCheckCast(this.b, Queue.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ImageTextPiecesLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImages;", "", "drawable", "Landroid/graphics/drawable/Drawable;", "index", "", "(Landroid/graphics/drawable/Drawable;I)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.g$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class LoadedImages {

        /* renamed from: a, reason: from toString */
        private final Drawable drawable;

        /* renamed from: b, reason: from toString */
        private final int index;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, LoadedImages.class)) {
                return false;
            }
            LoadedImages loadedImages = (LoadedImages) ZeusTransformUtils.preCheckCast(other, LoadedImages.class, "com.byted.broadcast.lite");
            return l.a(this.drawable, loadedImages.drawable) && this.index == loadedImages.index;
        }

        public int hashCode() {
            Drawable drawable = this.drawable;
            return ((drawable != null ? drawable.hashCode() : 0) * 31) + this.index;
        }

        public String toString() {
            return "LoadedImages(drawable=" + this.drawable + ", index=" + this.index + ")";
        }

        public LoadedImages(Drawable drawable, int i) {
            this.drawable = drawable;
            this.index = i;
        }

        /* renamed from: a, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        /* renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }
    }

    /* compiled from: ImageTextPiecesLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImageComparator;", "Ljava/util/Comparator;", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImages;", "()V", "compare", "", "o1", "o2", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class c implements Comparator<LoadedImages> {
        @Override // java.util.Comparator
        public /* synthetic */ int compare(LoadedImages loadedImages, LoadedImages loadedImages2) {
            return a((LoadedImages) ZeusTransformUtils.preCheckCast(loadedImages, LoadedImages.class, "com.byted.broadcast.lite"), (LoadedImages) ZeusTransformUtils.preCheckCast(loadedImages2, LoadedImages.class, "com.byted.broadcast.lite"));
        }

        public int a(LoadedImages loadedImages, LoadedImages loadedImages2) {
            if (loadedImages == null || loadedImages2 == null) {
                return 0;
            }
            return loadedImages.getIndex() - loadedImages2.getIndex();
        }
    }

    /* renamed from: isDisposed, reason: from getter */
    public boolean getD() {
        return this.d;
    }

    public void dispose() {
        this.d = true;
    }
}
