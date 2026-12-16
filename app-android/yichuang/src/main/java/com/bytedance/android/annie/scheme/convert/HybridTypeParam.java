package com.bytedance.android.annie.scheme.convert;

import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ParamsContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/scheme/convert/HybridTypeParam;", "", "hybridType", "Lcom/bytedance/android/annie/scheme/convert/HybridType;", "hybridUiType", "Lcom/bytedance/android/annie/scheme/convert/HybridUiType;", "popupGraType", "Lcom/bytedance/android/annie/scheme/convert/PopupGraType;", "(Lcom/bytedance/android/annie/scheme/convert/HybridType;Lcom/bytedance/android/annie/scheme/convert/HybridUiType;Lcom/bytedance/android/annie/scheme/convert/PopupGraType;)V", "getHybridType", "()Lcom/bytedance/android/annie/scheme/convert/HybridType;", "setHybridType", "(Lcom/bytedance/android/annie/scheme/convert/HybridType;)V", "getHybridUiType", "()Lcom/bytedance/android/annie/scheme/convert/HybridUiType;", "setHybridUiType", "(Lcom/bytedance/android/annie/scheme/convert/HybridUiType;)V", "getPopupGraType", "()Lcom/bytedance/android/annie/scheme/convert/PopupGraType;", "setPopupGraType", "(Lcom/bytedance/android/annie/scheme/convert/PopupGraType;)V", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridTypeParam {

    /* renamed from: a, reason: collision with root package name */
    private HybridType f1535a;

    /* renamed from: b, reason: collision with root package name */
    private HybridUiType f1536b;

    /* renamed from: c, reason: collision with root package name */
    private PopupGraType f1537c;

    public HybridTypeParam() {
        this(null, null, null, 7, null);
    }

    public HybridTypeParam(HybridType hybridType, HybridUiType hybridUiType, PopupGraType popupGraType) {
        l.d(hybridType, "hybridType");
        l.d(hybridUiType, "hybridUiType");
        l.d(popupGraType, "popupGraType");
        this.f1535a = hybridType;
        this.f1536b = hybridUiType;
        this.f1537c = popupGraType;
    }

    public /* synthetic */ HybridTypeParam(HybridType hybridType, HybridUiType hybridUiType, PopupGraType popupGraType, int i, g gVar) {
        this((i & 1) != 0 ? HybridType.H5 : hybridType, (i & 2) != 0 ? HybridUiType.FULLSCREEN : hybridUiType, (i & 4) != 0 ? PopupGraType.OTHER : popupGraType);
    }

    /* renamed from: a, reason: from getter */
    public final HybridType getF1535a() {
        return this.f1535a;
    }

    /* renamed from: b, reason: from getter */
    public final HybridUiType getF1536b() {
        return this.f1536b;
    }

    /* renamed from: c, reason: from getter */
    public final PopupGraType getF1537c() {
        return this.f1537c;
    }
}
