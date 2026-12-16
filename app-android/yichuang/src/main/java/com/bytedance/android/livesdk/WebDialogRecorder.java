package com.bytedance.android.livesdk;

import android.text.TextUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.aa;

/* compiled from: WebDialogRecorder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/WebDialogRecorder;", "", "()V", "urlSet", "Ljava/util/HashSet;", "", "urlStack", "Ljava/util/Stack;", "canUseAndroidBug5497Workaround", "", IHostAction.BUNDLE_URL, "isWebDialogOnTop", "onTopWebDialogDismiss", "", "onWebDialogShow", "removeCanUseAndroidBug5497WorkaroundUrl", "setCanUseAndroidBug5497WorkaroundUrl", "Companion", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.r, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class WebDialogRecorder {
    public static final a a = new a(null);
    private static final kotlin.g d = kotlin.h.a(kotlin.k.a, (Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private final Stack<String> b;
    private final HashSet<String> c;

    private WebDialogRecorder() {
        this.b = new Stack<>();
        this.c = new HashSet<>();
    }

    public /* synthetic */ WebDialogRecorder(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: WebDialogRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/WebDialogRecorder$Companion;", "", "()V", "INSTANCE", "Lcom/bytedance/android/livesdk/WebDialogRecorder;", "getINSTANCE", "()Lcom/bytedance/android/livesdk/WebDialogRecorder;", "INSTANCE$delegate", "Lkotlin/Lazy;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.r$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final WebDialogRecorder a() {
            kotlin.g gVar = WebDialogRecorder.d;
            a aVar = WebDialogRecorder.a;
            return (WebDialogRecorder) ZeusTransformUtils.preCheckCast(gVar.a(), WebDialogRecorder.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: WebDialogRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/WebDialogRecorder;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.r$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<WebDialogRecorder> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WebDialogRecorder invoke() {
            return new WebDialogRecorder(null);
        }
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, IHostAction.BUNDLE_URL);
        this.b.push(str);
    }

    public final void a() {
        if (this.b.isEmpty()) {
            return;
        }
        this.b.pop();
    }

    public final boolean b(String str) {
        kotlin.jvm.internal.l.d(str, IHostAction.BUNDLE_URL);
        if (this.b.isEmpty()) {
            return false;
        }
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(this.b.peek(), CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void c(String str) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && s.a((Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite"), str)) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.c, Collection.class, "com.byted.broadcast.lite");
            Objects.requireNonNull(collection, "null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            aa.a(collection).remove(str);
        }
    }
}
