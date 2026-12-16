package com.bytedance.android.livesdk.ap.core;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ImageSpan;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.ap.core.ImageTextPiecesLoader;
import com.bytedance.android.livesdk.ap.core.RenderCallback;
import com.bytedance.android.livesdk.ap.data.RenderPiece;
import com.bytedance.android.livesdk.ap.data.RenderText;
import com.bytedance.android.livesdk.ap.spanfactory.DefaultRenderTextClickSpansFactory;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RenderEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J*\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0005H\u0016J\u001a\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006+"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/RenderEngine;", "Lcom/bytedance/android/livesdk/textrender/core/ITextRenderEngine;", "()V", "extraSpansFactories", "", "Lcom/bytedance/android/livesdk/textrender/core/ExtraSpansFactory;", "getExtraSpansFactories", "()Ljava/util/Set;", "mContext", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "getMContext", "()Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "setMContext", "(Lcom/bytedance/android/livesdk/textrender/core/RendConfig;)V", "decodeTextMsg", "Lcom/bytedance/android/livesdk/textrender/data/RenderText;", "text", "Lcom/bytedance/android/livesdkapi/message/Text;", "config", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "getDefaultConfig", "loadRenderText", "", "renderText", "rendConfig", "callBack", "Lcom/bytedance/android/livesdk/textrender/core/RenderCallback;", "loadText", "parseConfig", "loadTextImages", "Lio/reactivex/disposables/Disposable;", "toLoadSpan", "Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "listener", "Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;", "context", "registerExtraSpan", "extraSpansFactory", "rendStaticText", "target", "rendText", "Lcom/bytedance/android/livesdk/textrender/core/RendResult;", "AsyncSpannableUpdater", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RenderEngine implements ITextRenderEngine {
    public static final RenderEngine b = new RenderEngine();
    private static final Set<ExtraSpansFactory> c;

    static {
        Set<ExtraSpansFactory> set = (Set) ZeusTransformUtils.preCheckCast(new HashSet(), Set.class, "com.byted.broadcast.lite");
        c = set;
        set.add(new DefaultRenderTextClickSpansFactory());
    }

    private RenderEngine() {
    }

    public final Set<ExtraSpansFactory> a() {
        return c;
    }

    private final RendConfig b() {
        return (RendConfig) ZeusTransformUtils.preCheckCast(new AsyncDecodeContext(), RendConfig.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.ap.core.ITextRenderEngine
    public void a(Text text, com.bytedance.android.livesdk.ap.e.a aVar, RendConfig rendConfig, RenderCallback renderCallback) {
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        RenderCallback renderCallback2 = (RenderCallback) ZeusTransformUtils.wrapperContextForParams(renderCallback, RenderCallback.class, "com.byted.broadcast.lite");
        l.d(text, "text");
        l.d(rendConfig2, "rendConfig");
        l.d(renderCallback2, "callBack");
        a(TextDecoder.a.a(text, aVar), rendConfig2, renderCallback2);
    }

    public void a(RenderText renderText, RendConfig rendConfig, RenderCallback renderCallback) {
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        RenderCallback renderCallback2 = (RenderCallback) ZeusTransformUtils.wrapperContextForParams(renderCallback, RenderCallback.class, "com.byted.broadcast.lite");
        l.d(renderText, "renderText");
        l.d(rendConfig2, "rendConfig");
        l.d(renderCallback2, "callBack");
        ToLoadSpan a2 = a(renderText, rendConfig2);
        if (a2.b().isEmpty()) {
            Spannable spannable = (Spannable) ZeusTransformUtils.preCheckCast(a2.getA(), Spannable.class, "com.byted.broadcast.lite");
            RenderCallback.a aVar = new RenderCallback.a();
            boolean z = false;
            aVar.a(false);
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(renderText.a(), Iterable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((RenderPiece) ZeusTransformUtils.preCheckCast(it.next(), RenderPiece.class, "com.byted.broadcast.lite")).getImageValue() != null) {
                        z = true;
                        break;
                    }
                }
            }
            aVar.b(z);
            renderCallback2.a(spannable, aVar);
            return;
        }
        a(a2, (ITextSpanUpdater) ZeusTransformUtils.preCheckCast(new b(renderCallback2), ITextSpanUpdater.class, "com.byted.broadcast.lite"), rendConfig2);
    }

    /* compiled from: RenderEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/textrender/core/RenderEngine$loadRenderText$2", "Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;", "onImageLoadFail", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onSpanUpdated", "updated", "Landroid/text/Spannable;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ITextSpanUpdater {
        final /* synthetic */ RenderCallback a;

        b(RenderCallback renderCallback) {
            this.a = (RenderCallback) ZeusTransformUtils.wrapperContextForParams(renderCallback, RenderCallback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livesdk.ap.core.ITextSpanUpdater
        public void a(Spannable spannable) {
            Spannable spannable2 = (Spannable) ZeusTransformUtils.wrapperContextForParams(spannable, Spannable.class, "com.byted.broadcast.lite");
            l.d(spannable2, "updated");
            RenderCallback renderCallback = this.a;
            RenderCallback.a aVar = new RenderCallback.a();
            aVar.a(true);
            aVar.b(true);
            renderCallback.a(spannable2, aVar);
        }

        @Override // com.bytedance.android.livesdk.ap.core.ITextSpanUpdater
        public void a(ImageModel imageModel) {
            if (imageModel != null) {
                this.a.a(imageModel);
            }
        }
    }

    public ToLoadSpan a(RenderText renderText, RendConfig rendConfig) {
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        l.d(renderText, "target");
        return SpannableCreator.a.a(renderText, rendConfig2);
    }

    public Disposable a(ToLoadSpan toLoadSpan, ITextSpanUpdater iTextSpanUpdater, RendConfig rendConfig) {
        ITextSpanUpdater iTextSpanUpdater2 = (ITextSpanUpdater) ZeusTransformUtils.wrapperContextForParams(iTextSpanUpdater, ITextSpanUpdater.class, "com.byted.broadcast.lite");
        RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
        l.d(toLoadSpan, "toLoadSpan");
        if (rendConfig2 == null) {
            rendConfig2 = b();
        }
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(toLoadSpan.b(), Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            return null;
        }
        a aVar = new a(toLoadSpan, iTextSpanUpdater2, rendConfig2);
        ImageTextPiecesLoader imageTextPiecesLoader = new ImageTextPiecesLoader(toLoadSpan.b(), rendConfig2);
        imageTextPiecesLoader.a((ImageTextPiecesLoader.b) ZeusTransformUtils.preCheckCast(aVar, ImageTextPiecesLoader.b.class, "com.byted.broadcast.lite"));
        return (Disposable) ZeusTransformUtils.preCheckCast(imageTextPiecesLoader, Disposable.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RenderEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/RenderEngine$AsyncSpannableUpdater;", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$ImageLoadListener;", "toLoadSpan", "Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "textUpdater", "Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;", "context", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "(Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;Lcom/bytedance/android/livesdk/textrender/core/RendConfig;)V", "getContext", "()Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "getTextUpdater", "()Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;", "getToLoadSpan", "()Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "onLoadFail", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "onLoadFinished", "img", "Ljava/util/Queue;", "Lcom/bytedance/android/livesdk/textrender/core/ImageTextPiecesLoader$LoadedImages;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ImageTextPiecesLoader.b {
        private final ToLoadSpan a;
        private final ITextSpanUpdater b;
        private final RendConfig c;

        public a(ToLoadSpan toLoadSpan, ITextSpanUpdater iTextSpanUpdater, RendConfig rendConfig) {
            ITextSpanUpdater iTextSpanUpdater2 = (ITextSpanUpdater) ZeusTransformUtils.wrapperContextForParams(iTextSpanUpdater, ITextSpanUpdater.class, "com.byted.broadcast.lite");
            RendConfig rendConfig2 = (RendConfig) ZeusTransformUtils.wrapperContextForParams(rendConfig, RendConfig.class, "com.byted.broadcast.lite");
            l.d(toLoadSpan, "toLoadSpan");
            this.a = toLoadSpan;
            this.b = iTextSpanUpdater2;
            this.c = rendConfig2;
        }

        /* renamed from: getContext, reason: from getter */
        public final RendConfig getC() {
            return this.c;
        }

        @Override // com.bytedance.android.livesdk.ap.core.ImageTextPiecesLoader.b
        public void a(Queue<ImageTextPiecesLoader.LoadedImages> queue) {
            SpannableString a;
            Queue queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, "com.byted.broadcast.lite");
            l.d(queue2, "img");
            if (this.b == null) {
                return;
            }
            RendConfig rendConfig = this.c;
            if (rendConfig != null && rendConfig.b()) {
                a = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getA(), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                a = this.a.getA();
            }
            List<AsyncPieceInfo> b = this.a.b();
            if (b.size() != queue2.size()) {
                return;
            }
            while (queue2.size() > 0) {
                ImageTextPiecesLoader.LoadedImages loadedImages = (ImageTextPiecesLoader.LoadedImages) ZeusTransformUtils.preCheckCast(queue2.poll(), ImageTextPiecesLoader.LoadedImages.class, "com.byted.broadcast.lite");
                if (loadedImages != null && loadedImages.getIndex() < b.size()) {
                    AsyncPieceInfo asyncPieceInfo = (AsyncPieceInfo) ZeusTransformUtils.preCheckCast(b.get(loadedImages.getIndex()), AsyncPieceInfo.class, "com.byted.broadcast.lite");
                    ImageSpan imageSpan = (ImageSpan) ZeusTransformUtils.preCheckCast((Object) null, ImageSpan.class, "com.byted.broadcast.lite");
                    if (loadedImages.getDrawable() != null) {
                        boolean z = false;
                        Iterator<ExtraSpansFactory> it = RenderEngine.b.a().iterator();
                        while (it.hasNext()) {
                            List<CharacterStyle> a2 = ((ExtraSpansFactory) ZeusTransformUtils.preCheckCast(it.next(), ExtraSpansFactory.class, "com.byted.broadcast.lite")).a(asyncPieceInfo.getTar(), loadedImages.getDrawable());
                            if (a2 != null) {
                                Iterator<CharacterStyle> it2 = a2.iterator();
                                while (it2.hasNext()) {
                                    a.setSpan((CharacterStyle) ZeusTransformUtils.preCheckCast(it2.next(), CharacterStyle.class, "com.byted.broadcast.lite"), asyncPieceInfo.getStartIndex(), asyncPieceInfo.getEndIndex(), 33);
                                }
                                z = true;
                            }
                        }
                        a.removeSpan(asyncPieceInfo.getPlaceHolderSpan());
                        if (!z) {
                            imageSpan = (ImageSpan) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.widget.b(loadedImages.getDrawable()), ImageSpan.class, "com.byted.broadcast.lite");
                        }
                    }
                    if (imageSpan != null) {
                        a.setSpan(imageSpan, asyncPieceInfo.getStartIndex(), asyncPieceInfo.getEndIndex(), 33);
                    }
                }
            }
            this.b.a((Spannable) ZeusTransformUtils.preCheckCast(a, Spannable.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.livesdk.ap.core.ImageTextPiecesLoader.b
        public void a(ImageModel imageModel) {
            ITextSpanUpdater iTextSpanUpdater = this.b;
            if (iTextSpanUpdater != null) {
                iTextSpanUpdater.a(imageModel);
            }
        }
    }
}
