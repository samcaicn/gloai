package com.bytedance.ugc.blankcheck;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: UGCBlankViewCheck.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005%&'()B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010JR\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0007J>\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010#\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001cJH\u0010$\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006*"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck;", "", "()V", "MARK_DEFAULT", "", "MARK_INVALIDATE", "MARK_VALIDATE", "showFlagView", "", "getShowFlagView", "()Z", "setShowFlagView", "(Z)V", "addAdvancedChecker", "", "checker", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "asyncCheck", "view", "Landroid/view/View;", "type", "", "extraHandler", "extras", "Lorg/json/JSONObject;", "listener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "infoLoggedListener", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "delayMillis", "", "setDefaultHandler", "handler", "Landroid/os/Handler;", "setDefaultOnCheckListener", "setOnInfoLoggedListener", "syncCheck", "BaseViewChecker", "Checkable", "OnCheckListener", "OnInfoLoggedListener", "SimpleViewChecker", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UGCBlankViewCheck {
    public static final UGCBlankViewCheck a = new UGCBlankViewCheck();
    private static boolean b;

    /* compiled from: UGCBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$Checkable;", "", "onCheck", "", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        int a();
    }

    /* compiled from: UGCBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnCheckListener;", "", "()V", "onResult", "", "view", "Landroid/view/View;", "type", "", "total", "", "validate", "invalidate", "extras", "Lorg/json/JSONObject;", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class c {
        public abstract void a(View view, String str, int i, int i2, int i3, JSONObject jSONObject);
    }

    /* compiled from: UGCBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$OnInfoLoggedListener;", "", "()V", "onDataCalculateFinish", "", "type", "", "timeMillis", "", "onDataCollectFinish", "onFindUnknownView", "view", "Landroid/view/View;", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class d {
        public void a(View view) {
            l.d(view, "view");
        }

        public void a(String str, long j) {
            l.d(str, "type");
        }

        public void b(String str, long j) {
            l.d(str, "type");
        }
    }

    private UGCBlankViewCheck() {
    }

    public final boolean a() {
        return b;
    }

    public final void a(View view, String str, a aVar, JSONObject jSONObject, c cVar, d dVar) {
        l.d(view, "view");
        l.d(str, "type");
        InnerBlankViewCheck.a.a(view, str, aVar, jSONObject, cVar, dVar);
    }

    /* compiled from: UGCBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b&\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002JR\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000H&¨\u0006\u0012"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "", "()V", "onCheck", "", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "view", "Landroid/view/View;", "startX", "", "startY", "left", "top", "right", "bottom", "extraHandler", "Companion", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a {
        public static final C0110a b = new C0110a(null);

        public abstract boolean a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, a aVar);

        /* compiled from: UGCBlankViewCheck.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker$Companion;", "", "()V", "assertVisible", "", "view", "Landroid/view/View;", "checkDrawable", "", "drawable", "Landroid/graphics/drawable/Drawable;", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
        /* renamed from: com.bytedance.ugc.a.c$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class C0110a {
            private C0110a() {
            }

            public /* synthetic */ C0110a(g gVar) {
                this();
            }

            public final boolean a(View view) {
                l.d(view, "view");
                return UGCBlankViewUtils.a.a(view);
            }

            public final int a(Drawable drawable) {
                return UGCBlankViewUtils.a.a(drawable);
            }
        }
    }

    /* compiled from: UGCBlankViewCheck.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0002\u0010\u0007J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\rJR\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$SimpleViewChecker;", "T", "Landroid/view/View;", "Lcom/bytedance/ugc/blankcheck/UGCBlankViewCheck$BaseViewChecker;", "()V", "findMatchedView", "view", "(Landroid/view/View;)Landroid/view/View;", "ignoreBackground", "", "(Landroid/view/View;)Z", "onCheck", "", "(Landroid/view/View;)I", "mapInfo", "Lcom/bytedance/ugc/blankcheck/MapInfo;", "startX", "startY", "left", "top", "right", "bottom", "extraHandler", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ugc.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class e<T extends View> extends a {
        public abstract int a(T t);

        public abstract T b(View view);

        public boolean c(T t) {
            l.d(t, "view");
            return false;
        }

        @Override // com.bytedance.ugc.blankcheck.UGCBlankViewCheck.a
        public boolean a(MapInfo mapInfo, View view, int i, int i2, int i3, int i4, int i5, int i6, a aVar) {
            int i7;
            l.d(mapInfo, "mapInfo");
            l.d(view, "view");
            T b = b(view);
            if (b == null) {
                return false;
            }
            if (a.b.a(view)) {
                i7 = 0;
            } else {
                int a = a(b);
                if (a == 0 && !c(b)) {
                    a = a.b.a(view.getBackground());
                }
                i7 = a;
            }
            mapInfo.a(i3, i4, i5, i6, i7);
            return true;
        }
    }
}
