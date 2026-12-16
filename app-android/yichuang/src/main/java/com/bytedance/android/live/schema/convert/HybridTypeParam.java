package com.bytedance.android.live.schema.convert;

import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ParamsContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/schema/convert/HybridTypeParam;", "", "hybridType", "Lcom/bytedance/android/live/schema/convert/HybridType;", "hybridUiType", "Lcom/bytedance/android/live/schema/convert/HybridUiType;", "popupGraType", "Lcom/bytedance/android/live/schema/convert/PopupGraType;", "(Lcom/bytedance/android/live/schema/convert/HybridType;Lcom/bytedance/android/live/schema/convert/HybridUiType;Lcom/bytedance/android/live/schema/convert/PopupGraType;)V", "getHybridType", "()Lcom/bytedance/android/live/schema/convert/HybridType;", "setHybridType", "(Lcom/bytedance/android/live/schema/convert/HybridType;)V", "getHybridUiType", "()Lcom/bytedance/android/live/schema/convert/HybridUiType;", "setHybridUiType", "(Lcom/bytedance/android/live/schema/convert/HybridUiType;)V", "getPopupGraType", "()Lcom/bytedance/android/live/schema/convert/PopupGraType;", "setPopupGraType", "(Lcom/bytedance/android/live/schema/convert/PopupGraType;)V", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridTypeParam {

    /* renamed from: a, reason: collision with root package name */
    private HybridType f4267a;

    /* renamed from: b, reason: collision with root package name */
    private HybridUiType f4268b;

    /* renamed from: c, reason: collision with root package name */
    private PopupGraType f4269c;

    public HybridTypeParam() {
        this(null, null, null, 7, null);
    }

    public HybridTypeParam(HybridType hybridType, HybridUiType hybridUiType, PopupGraType popupGraType) {
        l.d(hybridType, "hybridType");
        l.d(hybridUiType, "hybridUiType");
        l.d(popupGraType, "popupGraType");
        this.f4267a = hybridType;
        this.f4268b = hybridUiType;
        this.f4269c = popupGraType;
    }

    public /* synthetic */ HybridTypeParam(HybridType hybridType, HybridUiType hybridUiType, PopupGraType popupGraType, int i, g gVar) {
        this((i & 1) != 0 ? HybridType.H5 : hybridType, (i & 2) != 0 ? HybridUiType.FULLSCREEN : hybridUiType, (i & 4) != 0 ? PopupGraType.OTHER : popupGraType);
    }

    /* renamed from: a, reason: from getter */
    public final HybridType getF4267a() {
        return this.f4267a;
    }

    /* renamed from: b, reason: from getter */
    public final HybridUiType getF4268b() {
        return this.f4268b;
    }

    /* renamed from: c, reason: from getter */
    public final PopupGraType getF4269c() {
        return this.f4269c;
    }
}
