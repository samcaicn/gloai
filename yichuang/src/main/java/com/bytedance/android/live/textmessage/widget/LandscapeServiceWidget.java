package com.bytedance.android.live.textmessage.widget;

import com.bytedance.android.live.textmessage.api.IModelLifeCircle;
import com.bytedance.android.live.textmessage.i.d;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeServiceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0005\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00062\u0010\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/textmessage/widget/LandscapeServiceWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "textMessagePresenter", "Lcom/bytedance/android/live/textmessage/api/IModelLifeCircle;", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "livetextmessage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeServiceWidget extends LiveRecyclableWidget {
    private IModelLifeCircle a;

    public void a(Object[] objArr) {
    }

    public void a_() {
        IModelLifeCircle iModelLifeCircle = this.a;
        if (iModelLifeCircle != null) {
            iModelLifeCircle.a();
        }
    }

    public void b(Object[] objArr) {
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            IModelLifeCircle iModelLifeCircle = (IModelLifeCircle) ZeusTransformUtils.preCheckCast(aVar.e("data_room_text_message_presenter"), IModelLifeCircle.class, "com.byted.broadcast.lite");
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite");
            if (l != null) {
                l.b(l, "dataCenter.get<Long>(Wid…t.DATA_ROOM_ID) ?: return");
                long longValue = l.longValue();
                if (iModelLifeCircle == null) {
                    IModelLifeCircle iModelLifeCircle2 = (IModelLifeCircle) ZeusTransformUtils.preCheckCast(new d(longValue), IModelLifeCircle.class, "com.byted.broadcast.lite");
                    this.a = iModelLifeCircle2;
                    aVar.a("data_room_text_message_presenter", iModelLifeCircle2);
                } else {
                    this.a = iModelLifeCircle;
                }
                IModelLifeCircle iModelLifeCircle3 = this.a;
                if (iModelLifeCircle3 != null) {
                    iModelLifeCircle3.a(aVar);
                }
            }
        }
    }
}
