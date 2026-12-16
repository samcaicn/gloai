package com.bytedance.android.livesdk.feed.drawercategory.vm;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.feed.q.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveDrawerTabViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0004J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0011R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "currentTabId", "", "getCurrentTabId", "()J", "setCurrentTabId", "(J)V", "tabStatus", "Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel$TabStatus;", "getTabStatus", "()Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel$TabStatus;", "setTabStatus", "(Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel$TabStatus;)V", "viewModelStore", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/feed/viewmodel/FragmentFeedViewModel;", "Lkotlin/collections/HashMap;", "getTabViewModel", "tabId", "putTabViewModel", "", "viewModel", "TabStatus", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerTabViewModel extends ViewModel {
    private final HashMap<Long, e> a = new HashMap<>();
    private long b = -1;
    private a c = new a();

    /* renamed from: a, reason: from getter */
    public final long getB() {
        return this.b;
    }

    public final void a(long j) {
        this.b = j;
    }

    public final void a(a aVar) {
        l.d(aVar, "<set-?>");
        this.c = aVar;
    }

    /* renamed from: b, reason: from getter */
    public final a getC() {
        return this.c;
    }

    public final e b(long j) {
        return (e) ZeusTransformUtils.preCheckCast(this.a.get(Long.valueOf(j)), e.class, "com.byted.broadcast.lite");
    }

    public final void a(long j, e eVar) {
        l.d(eVar, "viewModel");
        ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(j), eVar);
    }

    /* compiled from: LiveDrawerTabViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/vm/LiveDrawerTabViewModel$TabStatus;", "", "()V", "exitOffset", "", "getExitOffset", "()I", "setExitOffset", "(I)V", "exitPositon", "getExitPositon", "setExitPositon", "exitTabId", "", "getExitTabId", "()J", "setExitTabId", "(J)V", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private long a = -1;
        private int b;
        private int c;

        /* renamed from: a, reason: from getter */
        public final long getA() {
            return this.a;
        }

        public final void a(long j) {
            this.a = j;
        }

        public final void a(int i) {
            this.b = i;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void b(int i) {
            this.c = i;
        }

        /* renamed from: c, reason: from getter */
        public final int getC() {
            return this.c;
        }
    }
}
