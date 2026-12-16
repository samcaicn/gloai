package com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.sti.framework.AbsIconModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: IconModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0004\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/indicator/shortterm/framework/IconModel;", "STATE", "", "Lcom/bytedance/android/livesdkapi/sti/framework/AbsIconModel;", "initialState", "typeId", "", "(Ljava/lang/Object;I)V", "dataContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "getDataContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "iconHeight", "getIconHeight", "()I", "iconWidth", "getIconWidth", "getInitialState", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTypeId", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.indicator.shortterm.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class IconModel<STATE> extends AbsIconModel<STATE> {
    private final int a;
    private final int b;
    private final STATE c;
    private final int d;

    public /* synthetic */ ViewModel getDataContext() {
        return (ViewModel) ZeusTransformUtils.preCheckCast(a(), ViewModel.class, "com.byted.broadcast.lite");
    }

    public STATE getInitialState() {
        return this.c;
    }

    /* renamed from: getTypeId, reason: from getter */
    public int getD() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconModel(STATE state, int i) {
        super(state, i);
        l.d(state, "initialState");
        this.c = state;
        this.d = i;
        this.a = ay.b(36);
        this.b = ay.b(36);
    }

    public RoomContext a() {
        ViewModel dataContext = getProxy().getDataContext();
        if (dataContext != null) {
            return (RoomContext) ZeusTransformUtils.preCheckCast(dataContext, RoomContext.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.RoomContext");
    }

    /* renamed from: getIconWidth, reason: from getter */
    public int getA() {
        return this.a;
    }

    /* renamed from: getIconHeight, reason: from getter */
    public int getB() {
        return this.b;
    }
}
