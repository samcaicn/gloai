package com.bytedance.android.live.setting;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveSettingConfigBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB \b\u0012\u0012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0007R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/setting/LiveSettingConfigBuilder;", "", "init", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "()V", "liveSettingDepend", "Lcom/bytedance/android/live/setting/ILiveSettingDepend;", "getLiveSettingDepend", "()Lcom/bytedance/android/live/setting/ILiveSettingDepend;", "setLiveSettingDepend", "(Lcom/bytedance/android/live/setting/ILiveSettingDepend;)V", "Companion", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.k.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSettingConfigBuilder {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4303a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private ILiveSettingDepend f4304b;

    private LiveSettingConfigBuilder() {
    }

    public /* synthetic */ LiveSettingConfigBuilder(Function1 function1, g gVar) {
        this((Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final ILiveSettingDepend getF4304b() {
        return this.f4304b;
    }

    public final void a(ILiveSettingDepend iLiveSettingDepend) {
        this.f4304b = (ILiveSettingDepend) ZeusTransformUtils.wrapperContextForParams(iLiveSettingDepend, ILiveSettingDepend.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private LiveSettingConfigBuilder(Function1<? super LiveSettingConfigBuilder, ab> function1) {
        this();
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        function12.invoke(this);
    }

    /* compiled from: LiveSettingConfigBuilder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/setting/LiveSettingConfigBuilder$Companion;", "", "()V", "build", "Lcom/bytedance/android/live/setting/LiveSettingConfigBuilder;", "init", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "live-setting_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.k.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final LiveSettingConfigBuilder a(Function1<? super LiveSettingConfigBuilder, ab> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(function12, "init");
            return new LiveSettingConfigBuilder(function12, null);
        }
    }
}
