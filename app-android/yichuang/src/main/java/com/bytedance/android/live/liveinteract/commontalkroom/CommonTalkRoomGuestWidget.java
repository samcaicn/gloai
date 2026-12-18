package com.bytedance.android.live.liveinteract.commontalkroom;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.c_.f;
import com.bytedance.android.live.liveinteract.api.data.a_.a_.a;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.widgt.BaseAdminLinkWidget;
import com.bytedance.android.livesdk.chatroom.event.bc;
import com.bytedance.android.livesdk.chatroom.g_.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.ss.avframework.livestreamv2.c_.b_.e_.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CommonTalkRoomGuestWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001fH\u0016J)\u0010 \u001a\u00020\u00192\u0010\u0010!\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0019J\u0012\u0010'\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010)H\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/liveinteract/commontalkroom/CommonTalkRoomGuestWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/widgt/BaseAdminLinkWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "()V", "mLinkUserCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "mRvLinkUserWindow", "Landroidx/recyclerview/widget/RecyclerView;", "mSeiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "createLiveClient", "Lcom/bytedance/android/livesdk/chatroom/interact/LiveVideoClientFactory;", "liveCoreSettings", "", "getCurrentSilenceState", "", "getLayoutId", "getLinkUserCenter", "getSceneLayout", "getSpm", "isVersionSupported", "", "ver", "markVideoTalkRoomState", "", "onCreate", "onDestroy", "onSei", "sei", "onSeiUpdated", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "onTalkStateUpdated", "var1", "", "var2", "", "([Ljava/lang/String;[Z)V", "removeVideoTalkRoomState", "updateConfig", "config", "Lcom/ss/avframework/livestreamv2/core/interact/model/InteractConfig;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonTalkRoomGuestWidget extends BaseAdminLinkWidget<d> implements a.InterfaceC0110a {

    /* renamed from: a, reason: collision with root package name */
    private RecyclerView f5347a;

    /* renamed from: b, reason: collision with root package name */
    private h<d> f5348b;

    /* renamed from: c, reason: collision with root package name */
    private f f5349c;

    public e createLiveClient(String str) {
        return null;
    }

    public int getCurrentSilenceState() {
        return 0;
    }

    public int getSceneLayout() {
        return 0;
    }

    public String getSpm() {
        return "a100.a100.a178";
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a
    public boolean isVersionSupported(int ver) {
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a
    public void onSeiUpdated(SeiAppData sei) {
    }

    public void updateConfig(b bVar) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CommonTalkRoomGuestWidget() {
        /*
            r3 = this;
            com.bytedance.android.live.linkpk.d r0 = com.bytedance.android.live.linkpk.d.h()
            java.lang.String r1 = "LinkInRoomDataHolder.inst()"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<com.bytedance.android.live.linkpk.a> r1 = com.bytedance.android.live.linkpk.a.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.linkpk.a r0 = (com.bytedance.android.live.linkpk.a) r0
            r3.<init>(r0)
            com.bytedance.android.live.liveinteract.api.c_.f r0 = new com.bytedance.android.live.liveinteract.api.c_.f
            java.lang.Class<com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a> r1 = com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r1, r2)
            com.bytedance.android.live.liveinteract.api.data.a_.a_.a$a r1 = (com.bytedance.android.live.liveinteract.api.data.a_.a_.a.InterfaceC0110a) r1
            r0.<init>(r1)
            r3.f5349c = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.commontalkroom.CommonTalkRoomGuestWidget.<init>():void");
    }

    public void onCreate() {
        super.onCreate();
        View view = this.contentView;
        l.b(view, "contentView");
        this.f5347a = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rv_dynamic_window, "id", "rv_dynamic_window")), RecyclerView.class, "com.byted.broadcast.lite");
        View view2 = this.contentView;
        l.b(view2, "contentView");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_top_bg, "id", "iv_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey settingKey = LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL;
        l.b(settingKey, "LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        View view3 = this.contentView;
        l.b(view3, "contentView");
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.iv_bottom_bg, "id", "iv_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey settingKey2 = LiveSettingKeys.LIVE_EQUALROOM_BOTTOM_BG_URL;
        l.b(settingKey2, "LiveSettingKeys.LIVE_EQUALROOM_BOTTOM_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView2, (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite"));
        View view4 = this.contentView;
        l.b(view4, "contentView");
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.iv_left_bg, "id", "iv_left_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey settingKey3 = LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL;
        l.b(settingKey3, "LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView3, (String) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), String.class, "com.byted.broadcast.lite"));
        View view5 = this.contentView;
        l.b(view5, "contentView");
        HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.iv_right_bg, "id", "iv_right_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey settingKey4 = LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL;
        l.b(settingKey4, "LiveSettingKeys.LIVE_EQUALROOM_TOP_BG_URL");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, (String) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), String.class, "com.byted.broadcast.lite"));
    }

    public final void a() {
        this.dataCenter.a("cmd_video_talkroom_state_change", new bc(2));
    }

    public final void b() {
        this.dataCenter.a("cmd_video_talkroom_state_change", new bc(1));
    }

    public h<d> getLinkUserCenter() {
        if (this.f5348b == null) {
            Room room = getRoom();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            this.f5348b = (h) ZeusTransformUtils.preCheckCast(new v(room, aVar, 8), h.class, "com.byted.broadcast.lite");
        }
        h<d> hVar = this.f5348b;
        if (hVar != null) {
            return hVar;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo>");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_interact_common_guest_room, "layout", "ttlive_layout_interact_common_guest_room");
    }

    public final void a(String str) {
        if (this.isViewValid) {
            this.f5349c.a(str);
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
