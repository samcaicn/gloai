package com.bytedance.android.livesdk.ap.data;

import com.bytedance.android.livesdk.ap.e.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RenderText.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\u0016\u001a\u00020\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\u001a\u001a\u00020\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/textrender/data/RenderText;", "", "()V", "config", "Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "getConfig", "()Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;", "setConfig", "(Lcom/bytedance/android/livesdk/textrender/style/ParseConfig;)V", "renderPieces", "", "Lcom/bytedance/android/livesdk/textrender/data/RenderPiece;", "getRenderPieces", "()Ljava/util/List;", "setRenderPieces", "(Ljava/util/List;)V", "textFormat", "Lcom/bytedance/android/livesdkapi/message/TextFormat;", "getTextFormat", "()Lcom/bytedance/android/livesdkapi/message/TextFormat;", "setTextFormat", "(Lcom/bytedance/android/livesdkapi/message/TextFormat;)V", "append", "piece", "pieces", "applyConfig", "insertBegin", "", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.ap.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RenderText {
    private List<RenderPiece> a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private a b;
    private TextFormat c;

    public final List<RenderPiece> a() {
        return this.a;
    }

    public final void a(List<RenderPiece> list) {
        List<RenderPiece> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.a = list2;
    }

    public final void a(a aVar) {
        this.b = aVar;
    }

    /* renamed from: b, reason: from getter */
    public final a getB() {
        return this.b;
    }

    public final void a(TextFormat textFormat) {
        this.c = textFormat;
    }

    /* renamed from: c, reason: from getter */
    public final TextFormat getC() {
        return this.c;
    }
}
