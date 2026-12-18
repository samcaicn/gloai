package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import com.bytedance.android.live.base.model.f_;
import com.bytedance.android.livesdk.chatroom.viewmodule.hybird.IActivityHybridComponent;
import com.bytedance.android.livesdk.chatroom.viewmodule.jsb.LoadShortTouchMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplate;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DynamicCommonIconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/DynamicCommonIconModel;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "info", "Lcom/bytedance/android/live/base/model/ShortTouchArea;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "initState", "", "(Lcom/bytedance/android/live/base/model/ShortTouchArea;Lcom/bytedance/ies/sdk/widgets/DataCenter;I)V", "hasShow", "", "getHasShow", "()Z", "setHasShow", "(Z)V", "getViewForState", "Lcom/bytedance/android/livesdkapi/sti/framework/IconTemplate;", "state", "onCreatedHybridSuccess", "", "show", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DynamicCommonIconModel extends CommonIconModel {
    private boolean b;

    /* compiled from: DynamicCommonIconModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/LoadShortTouchMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements e.b {
        a() {
        }

        public /* synthetic */ e provideMethod() {
            return (e) ZeusTransformUtils.preCheckCast(a(), e.class, "com.byted.broadcast.lite");
        }

        public final LoadShortTouchMethod a() {
            return new LoadShortTouchMethod(DynamicCommonIconModel.this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicCommonIconModel(f fVar, com.bytedance.ies.sdk.widgets.a aVar, int i) {
        super(fVar, aVar, i);
        l.d(fVar, "info");
        l.d(aVar, "dataCenter");
    }

    public /* synthetic */ DynamicCommonIconModel(f fVar, com.bytedance.ies.sdk.widgets.a aVar, int i, int i2, g gVar) {
        this(fVar, aVar, (i2 & 4) != 0 ? 1 : i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel
    public /* synthetic */ IconTemplate getViewForState(Object obj) {
        return b(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel
    public IconTemplate b(int i) {
        if (getD() == null) {
            a(d());
        }
        if (i == 0) {
            return (IconTemplate) ZeusTransformUtils.preCheckCast(getD(), IconTemplate.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel
    public void e() {
        super.e();
        IActivityHybridComponent b = getB();
        if (b != null) {
            b.a("loadShortTouch", (e.b) ZeusTransformUtils.preCheckCast(new a(), e.b.class, "com.byted.broadcast.lite"));
        }
    }

    public final void k() {
        if (this.b) {
            return;
        }
        this.b = true;
        moveToState(0);
    }
}
