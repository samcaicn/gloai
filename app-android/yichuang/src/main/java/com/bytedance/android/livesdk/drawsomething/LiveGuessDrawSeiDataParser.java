package com.bytedance.android.livesdk.drawsomething;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.z;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingSEIData;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingSEIEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveGuessDrawSeiDataParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J(\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawSeiDataParser;", "", "()V", "base64Decode", "", "data", "", "parseDataInternal", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "message", "isZip", "", "parseSeiData", "", "targetHeight", "", "targetWidth", "listener", "Lcom/bytedance/android/livesdk/drawsomething/IDrawingSeiDataParserListener;", "protoDecode", "zipDecode", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.drawsomething.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGuessDrawSeiDataParser {
    public static final LiveGuessDrawSeiDataParser a = new LiveGuessDrawSeiDataParser();

    /* compiled from: LiveGuessDrawSeiDataParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "data", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.drawsomething.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        final /* synthetic */ int a;
        final /* synthetic */ int b;

        a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final DrawingSEIData a(String str) {
            l.d(str, "data");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                return new DrawingSEIData();
            }
            DrawingSEIEntity drawingSEIEntity = (DrawingSEIEntity) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(new JSONObject(str).optString("draw_something", ""), DrawingSEIEntity.class), DrawingSEIEntity.class, "com.byted.broadcast.lite");
            if (drawingSEIEntity != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(drawingSEIEntity.getData(), CharSequence.class, "com.byted.broadcast.lite"))) {
                DrawingSEIData a = LiveGuessDrawSeiDataParser.a.a(drawingSEIEntity.getData(), drawingSEIEntity.is_zip());
                LiveGuessDrawUtil.a.a(a, this.a, this.b);
                a.setFull(drawingSEIEntity.is_full());
                return a;
            }
            return new DrawingSEIData();
        }
    }

    /* compiled from: LiveGuessDrawSeiDataParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.drawsomething.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<DrawingSEIData> {
        final /* synthetic */ IDrawingSeiDataParserListener a;

        b(IDrawingSeiDataParserListener iDrawingSeiDataParserListener) {
            this.a = (IDrawingSeiDataParserListener) ZeusTransformUtils.wrapperContextForParams(iDrawingSeiDataParserListener, IDrawingSeiDataParserListener.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((DrawingSEIData) ZeusTransformUtils.preCheckCast(obj, DrawingSEIData.class, "com.byted.broadcast.lite"));
        }

        public final void a(DrawingSEIData drawingSEIData) {
            this.a.a(drawingSEIData);
        }
    }

    /* compiled from: LiveGuessDrawSeiDataParser.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.drawsomething.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ IDrawingSeiDataParserListener a;

        c(IDrawingSeiDataParserListener iDrawingSeiDataParserListener) {
            this.a = (IDrawingSeiDataParserListener) ZeusTransformUtils.wrapperContextForParams(iDrawingSeiDataParserListener, IDrawingSeiDataParserListener.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            IDrawingSeiDataParserListener iDrawingSeiDataParserListener = this.a;
            l.b(th, "it");
            iDrawingSeiDataParserListener.a(th);
        }
    }

    private LiveGuessDrawSeiDataParser() {
    }

    public final void a(String str, int i, int i2, IDrawingSeiDataParserListener iDrawingSeiDataParserListener) {
        IDrawingSeiDataParserListener iDrawingSeiDataParserListener2 = (IDrawingSeiDataParserListener) ZeusTransformUtils.wrapperContextForParams(iDrawingSeiDataParserListener, IDrawingSeiDataParserListener.class, "com.byted.broadcast.lite");
        l.d(str, "message");
        l.d(iDrawingSeiDataParserListener2, "listener");
        Observable.just(str).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new a(i, i2), Function.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(iDrawingSeiDataParserListener2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(iDrawingSeiDataParserListener2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrawingSEIData a(String str, boolean z) throws Exception {
        if (z) {
            return b(a(a(str)));
        }
        return b(a(str));
    }

    private final byte[] a(String str) {
        byte[] decode = Base64.decode(str, 0);
        l.b(decode, "Base64.decode(data, Base64.DEFAULT)");
        return decode;
    }

    private final byte[] a(byte[] bArr) throws Exception {
        byte[] a2 = z.a(bArr);
        l.b(a2, "GzipUtils.decompress(data)");
        return a2;
    }

    private final DrawingSEIData b(byte[] bArr) throws IOException {
        DrawingDataConverter drawingDataConverter = DrawingDataConverter.a;
        Object a2 = com.bytedance.android.livesdk.drawsomething.a.d.a_.a(bArr);
        l.b(a2, "com.bytedance.android.li…Data.ADAPTER.decode(data)");
        return drawingDataConverter.a((com.bytedance.android.livesdk.drawsomething.a.d) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.livesdk.drawsomething.a.d.class, "com.byted.broadcast.lite"));
    }
}
