package com.bytedance.android.live.liveinteract.plantform.permission.checker_;

import android.content.Context;
import com.bytedance.android.live.liveinteract.api.c_.c;
import com.bytedance.android.live.liveinteract.plantform.permission.Checker;
import com.bytedance.android.live.liveinteract.plantform.permission.Consumer;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckPermissionParams;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: InteractPluginChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0010B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0005J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/InteractPluginChecker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckResult;", "Lcom/bytedance/android/live/liveinteract/plantform/permission/Consumer;", "inputChecker", "(Lcom/bytedance/android/live/liveinteract/plantform/permission/Checker;)V", "consumer", "check", "", "params", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/LinkCheckPermissionParams;", "onFailure", "exception", "Lcom/bytedance/android/live/liveinteract/plantform/permission/model/BaseCheckException;", "onResult", "result", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractPluginChecker implements Checker<LinkCheckResult>, Consumer<LinkCheckResult> {
    public static final a a = new a(null);
    private Consumer<LinkCheckResult> b;
    private final Checker<LinkCheckResult> c;

    /* compiled from: InteractPluginChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/permission/checker/InteractPluginChecker$Companion;", "", "()V", "INTERACT_PLUGIN", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public InteractPluginChecker(Checker<LinkCheckResult> checker) {
        Checker<LinkCheckResult> checker2 = (Checker) ZeusTransformUtils.wrapperContextForParams(checker, Checker.class, "com.byted.broadcast.lite");
        l.d(checker2, "inputChecker");
        this.c = checker2;
    }

    public static final /* synthetic */ Consumer a(InteractPluginChecker interactPluginChecker) {
        Consumer<LinkCheckResult> consumer = interactPluginChecker.b;
        if (consumer == null) {
            l.c("consumer");
        }
        return consumer;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public /* synthetic */ void onResult(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        a(linkCheckPermissionParams, (LinkCheckResult) ZeusTransformUtils.preCheckCast(linkCheckResult, LinkCheckResult.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Checker
    public void a(LinkCheckPermissionParams linkCheckPermissionParams, Consumer<LinkCheckResult> consumer) {
        Consumer<LinkCheckResult> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        l.d(linkCheckPermissionParams, "params");
        l.d(consumer2, "consumer");
        this.b = consumer2;
        this.c.a(linkCheckPermissionParams, (Consumer) ZeusTransformUtils.preCheckCast(this, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: InteractPluginChecker.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/permission/checker/InteractPluginChecker$onResult$1", "Lcom/bytedance/android/livehostapi/foundation/IHostPlugin$Callback;", "onCancel", "", "packageName", "", "onSuccess", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.f.a_.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IHostPlugin.Callback {
        final /* synthetic */ LinkCheckPermissionParams b;
        final /* synthetic */ LinkCheckResult c;

        b(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
            this.b = linkCheckPermissionParams;
            this.c = linkCheckResult;
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin.Callback
        public void onSuccess(String packageName) {
            c.d();
            InteractPluginChecker.a(InteractPluginChecker.this).onResult(this.b, this.c);
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostPlugin.Callback
        public void onCancel(String packageName) {
            InteractPluginChecker.a(InteractPluginChecker.this).onFailure(new BaseCheckException(this.b.getD(), this.b.getC(), BaseCheckException.a.InteractPlugin, "check interact plugin installed be cancel."));
        }
    }

    public void a(LinkCheckPermissionParams linkCheckPermissionParams, LinkCheckResult linkCheckResult) {
        l.d(linkCheckPermissionParams, "params");
        c.c();
        PluginType.LiveResource.checkInstall((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(linkCheckPermissionParams.getA(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), IHostPlugin.ENTER_FROM_LINKMIC_TYPE, (IHostPlugin.Callback) ZeusTransformUtils.preCheckCast(new b(linkCheckPermissionParams, linkCheckResult), IHostPlugin.Callback.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.permission.Consumer
    public void onFailure(BaseCheckException baseCheckException) {
        l.d(baseCheckException, "exception");
        Consumer<LinkCheckResult> consumer = this.b;
        if (consumer == null) {
            l.c("consumer");
        }
        consumer.onFailure(baseCheckException);
    }
}
