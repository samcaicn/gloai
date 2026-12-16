package com.bytedance.android.livesdk.ap.core;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ITextRenderEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fJ\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J*\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aH&J\u001c\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\fH&J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H'¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ITextRenderEngine;", "", "decodeTextMsg", "Lcom/bytedance/android/livesdk/textrender/data/RenderText;", "text", "Lcom/bytedance/android/livesdkapi/message/Text;", "config", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "loadRenderText", "", "renderText", "rendConfig", "Lcom/bytedance/android/livesdk/textrender/core/RendConfig;", "callBack", "Lcom/bytedance/android/livesdk/textrender/core/RenderCallback;", "loadText", "parseConfig", "loadTextImages", "Lio/reactivex/disposables/Disposable;", "toLoadSpan", "Lcom/bytedance/android/livesdk/textrender/core/ToLoadSpan;", "listener", "Lcom/bytedance/android/livesdk/textrender/core/ITextSpanUpdater;", "context", "registerExtraSpan", "extraSpansFactory", "Lcom/bytedance/android/livesdk/textrender/core/ExtraSpansFactory;", "rendStaticText", "target", "rendText", "Lcom/bytedance/android/livesdk/textrender/core/RendResult;", "Companion", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ITextRenderEngine {
    public static final a a = a.a;

    void a(Text text, com.bytedance.android.livesdk.ap.e.a aVar, RendConfig rendConfig, RenderCallback renderCallback);

    /* compiled from: ITextRenderEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/core/ITextRenderEngine$Companion;", "", "()V", "getInstance", "Lcom/bytedance/android/livesdk/textrender/core/ITextRenderEngine;", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.ap.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final ITextRenderEngine a() {
            return (ITextRenderEngine) ZeusTransformUtils.preCheckCast(RenderEngine.b, ITextRenderEngine.class, "com.byted.broadcast.lite");
        }
    }
}
