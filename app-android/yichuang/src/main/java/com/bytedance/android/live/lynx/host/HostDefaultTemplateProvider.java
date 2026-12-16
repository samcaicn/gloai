package com.bytedance.android.live.lynx.host;

import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.provider.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HostDefaultTemplateProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/lynx/host/HostDefaultTemplateProvider;", "Lcom/lynx/tasm/provider/AbsTemplateProvider;", "()V", "loadTemplate", "", IHostAction.BUNDLE_URL, "", "callback", "Lcom/lynx/tasm/provider/AbsTemplateProvider$Callback;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HostDefaultTemplateProvider extends com.lynx.tasm.provider.a {
    public static final HostDefaultTemplateProvider a = new HostDefaultTemplateProvider();

    private HostDefaultTemplateProvider() {
    }

    /* compiled from: HostDefaultTemplateProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/lynx/host/HostDefaultTemplateProvider$loadTemplate$1", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$TemplateCallback;", "onFailed", "", "msg", "", "onSuccess", "template", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.lynx.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostBusiness.TemplateCallback {
        final /* synthetic */ a.a a;

        a(a.a aVar) {
            this.a = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.TemplateCallback
        public void onSuccess(byte[] template) {
            a.a aVar = this.a;
            if (aVar != null) {
                aVar.a(template);
            }
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.TemplateCallback
        public void onFailed(String msg) {
            a.a aVar = this.a;
            if (aVar != null) {
                aVar.a(msg);
            }
        }
    }

    public void loadTemplate(String str, a.a aVar) {
        a.a aVar2 = (a.a) ZeusTransformUtils.wrapperContextForParams(aVar, a.a.class, "com.byted.broadcast.lite");
        l.d(str, IHostAction.BUNDLE_URL);
        ((IHostBusiness) ZeusTransformUtils.preCheckCast(e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).loadTemplate(str, (IHostBusiness.TemplateCallback) ZeusTransformUtils.preCheckCast(new a(aVar2), IHostBusiness.TemplateCallback.class, "com.byted.broadcast.lite"));
    }
}
