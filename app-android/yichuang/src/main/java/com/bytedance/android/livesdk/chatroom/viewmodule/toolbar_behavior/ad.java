package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.view.View;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.ap;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ToolbarReportBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ad implements n.b {
    private a a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        n.b.CC.$default$a(this, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(View view, a aVar) {
        n.b.CC.$default$b(this, view, aVar);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.a = aVar;
        a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.a;
        if (aVar == null || aVar.e("data_room") == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.a.e("data_room"), Room.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ak.a.a().a(new ap(room.getOwner() != null ? room.getOwner().getId() : "", room.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId()));
        b();
    }

    private void a() {
        HashMap hashMap = new HashMap();
        a aVar = this.a;
        if (aVar == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        h a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (room == null || room.getOwner() == null || a == null) {
            return;
        }
        hashMap.put("report_type", "report_anchor");
        hashMap.put("show_type", "more");
        hashMap.put("to_user_id", room.getOwner().getId());
        boolean isVcdContentAuthorized = a.isVcdContentAuthorized();
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_reporting_user_authorized", isVcdContentAuthorized ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (!room.getOwner().isVcdContentAuthorized()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_reported_user_authorized", str);
        hashMap.put("room_layout", ((long) room.getRoomLayout()) == 1 ? "media" : "normal");
        int i = AnonymousClass1.a[room.getStreamType().ordinal()];
        hashMap.put("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_report_icon_show", hashMap, new Object[]{Room.class, new s()});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarReportBehavior.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.ad$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LiveMode.values().length];
            a = iArr;
            try {
                iArr[LiveMode.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LiveMode.THIRD_PARTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void b() {
        HashMap hashMap = new HashMap();
        a aVar = this.a;
        if (aVar == null) {
            return;
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        h a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (room == null || room.getOwner() == null || a == null) {
            return;
        }
        hashMap.put("report_type", "report_anchor");
        hashMap.put("show_type", "more");
        hashMap.put("to_user_id", room.getOwner().getId());
        boolean isVcdContentAuthorized = a.isVcdContentAuthorized();
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_reporting_user_authorized", isVcdContentAuthorized ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (!room.getOwner().isVcdContentAuthorized()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_reported_user_authorized", str);
        hashMap.put("room_layout", ((long) room.getRoomLayout()) == 1 ? "media" : "normal");
        int i = AnonymousClass1.a[room.getStreamType().ordinal()];
        hashMap.put("live_type", i != 1 ? i != 2 ? "video_live" : "third_party" : "voice_live");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_user_report", hashMap, new Object[]{s.class, Room.class, j.a()});
    }
}
