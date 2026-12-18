package com.bytedance.android.livesdk.gift.platform.business.effect;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.performance.b;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.f;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.gift.platform.business.effect.c.e;
import com.bytedance.android.livesdk.gift.platform.business.effect.player.a;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.message.e;
import com.bytedance.android.livesdk.message.i;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.bd;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerActionListener;
import com.bytedance.android.livesdkapi.depend.live.gift.IResultMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VideoGiftWidget extends LiveRecyclableWidget implements Observer<d>, e {
    private static final int a = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    private Room c;
    private VideoGiftView d;
    private com.bytedance.android.livesdk.gift.effect.b.a i;
    private long k;
    private long l;
    private boolean g = false;
    private boolean m = true;
    private a.InterfaceC0136a n = new a.InterfaceC0136a() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.1
        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.player.a.InterfaceC0136a
        public boolean a() {
            return (VideoGiftWidget.this.e == null || VideoGiftWidget.this.e.isEmpty()) ? false : true;
        }
    };
    private bd.a o = new bd.a<com.bytedance.android.livesdk.gift.effect.b.a>() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.2
        public /* synthetic */ boolean a(Object obj, Object obj2) {
            return a((com.bytedance.android.livesdk.gift.effect.b.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.effect.b.a.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.gift.effect.b.a) ZeusTransformUtils.preCheckCast(obj2, com.bytedance.android.livesdk.gift.effect.b.a.class, "com.byted.broadcast.lite"));
        }

        public boolean a(com.bytedance.android.livesdk.gift.effect.b.a aVar, com.bytedance.android.livesdk.gift.effect.b.a aVar2) {
            return aVar.c() == aVar2.c() ? VideoGiftWidget.this.e.indexOf(aVar) > VideoGiftWidget.this.e.indexOf(aVar2) : aVar.c() < aVar2.c();
        }
    };
    private IPlayerActionListener p = new IPlayerActionListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.5
        public void updateTextEffectPosition(float f, float f2, float f3, float f4) {
            if (VideoGiftWidget.this.d != null) {
                VideoGiftWidget.this.d.a(f, f2, f3, f4);
            }
        }

        public void onStart() {
            if (VideoGiftWidget.this.d == null || VideoGiftWidget.this.dataCenter == null) {
                return;
            }
            VideoGiftWidget.this.dataCenter.a("cmd_video_gift_start", true);
            HashMap hashMap = new HashMap();
            if (VideoGiftWidget.this.i != null) {
                hashMap.put("id", String.valueOf(VideoGiftWidget.this.i.i()));
                c findGiftById = GiftManager.inst().findGiftById(VideoGiftWidget.this.i.i());
                hashMap.put("price", String.valueOf(findGiftById != null ? findGiftById.e() : 0));
            }
            if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStart("gift_mp4", hashMap);
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).monitorPerformance("show_video_gift");
                b.a().c(c.a.i.name() + "-" + VideoGiftWidget.this.j(), VideoGiftWidget.this.getLifecycle(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(VideoGiftWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
            VideoGiftWidget.this.d.setVisibility(0);
            VideoGiftWidget.this.d.b();
            VideoGiftWidget.this.d.a();
            a(true, false);
        }

        public void onStop() {
            if (VideoGiftWidget.this.d != null) {
                VideoGiftWidget.this.d.c();
            }
            VideoGiftWidget.this.dataCenter.a("cmd_video_gift_start", false);
            VideoGiftWidget.this.g = false;
            a(false, true);
            if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("gift_mp4");
            }
            b.a().b(c.a.i.name() + "-" + VideoGiftWidget.this.j());
        }

        public void onEnd() {
            if (VideoGiftWidget.this.d != null) {
                VideoGiftWidget.this.d.c();
            }
            VideoGiftWidget.this.dataCenter.a("cmd_video_gift_start", false);
            if (com.bytedance.android.live.m.e.a(IPerformanceManager.class) != null) {
                ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("gift_mp4");
            }
            VideoGiftWidget.this.g = false;
            a(false, true);
            if (!VideoGiftWidget.this.j) {
                VideoGiftWidget.this.f();
            } else {
                i.a().b();
            }
            VideoGiftWidget.this.a(c.a.i.name() + "-" + VideoGiftWidget.this.j(), VideoGiftWidget.this.i != null ? VideoGiftWidget.this.i.l() : "");
        }

        private void a(boolean z, boolean z2) {
            if (VideoGiftWidget.this.i == null || VideoGiftWidget.this.i.f() == null || !TextUtils.equals(VideoGiftWidget.this.i.f().getId(), ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                return;
            }
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a(z, z2, VideoGiftWidget.this.i);
        }
    };
    private IResultMonitor q = new IResultMonitor() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.6
        public void monitor(boolean z, String str, int i, int i2, String str2) {
            if (!z) {
                if (TextUtils.equals("ExoGiftPlayerImpl", str)) {
                    com.bytedance.android.livesdk.ao.b.cS.setValue(true);
                } else if (TextUtils.equals("DefaultSystemPlayer", str)) {
                    com.bytedance.android.livesdk.ao.b.cR.setValue(true);
                }
            }
            VideoGiftWidget.this.h.a(z, str, i, i2, str2);
        }
    };
    private final f b = com.bytedance.android.livesdk.gift.platform.business.effect.assets.d.a("effects");
    private a h = new a();
    private boolean j = true;
    private List<com.bytedance.android.livesdk.gift.effect.b.a> e = new ArrayList();
    private bd<com.bytedance.android.livesdk.gift.effect.b.a> f = new bd<>(a + 1, this.o);

    public void a(Object[] objArr) {
    }

    public void c() {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_special_gift, "layout", "ttlive_view_special_gift");
    }

    public void b(Object[] objArr) {
        this.c = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.dataCenter.b("data_keyboard_status_douyin", this).a("data_room_gift_status", this).a("data_hiboard_showing", this).a("cmd_gift_effect_is_open", this).a("data_media_introduction_showing", this);
        d();
        if (this.j) {
            i.a().a(this);
        }
        this.m = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void a_() {
        ((IPerformanceManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPerformanceManager.class), IPerformanceManager.class, "com.byted.broadcast.lite")).onModuleStop("gift_mp4");
        this.b.a();
        this.g = false;
        this.k = 0L;
        this.l = 0L;
        if (this.j) {
            i.a().b(this);
        }
    }

    private void d() {
        this.d = (VideoGiftView) ZeusTransformUtils.preCheckCast(this.contentView, VideoGiftView.class, "com.byted.broadcast.lite");
        this.d.setPortrait(((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        this.d.a(this.context, this, this.p, this.n, this.q);
        this.d.setUserEventListener(new com.bytedance.android.live.gift.f() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.3
            public void a(String str) {
                if (TextUtils.isEmpty(str) || VideoGiftWidget.this.dataCenter == null) {
                    return;
                }
                if (VideoGiftWidget.this.c == null || !VideoGiftWidget.this.c.isKoiRoom()) {
                    if (VideoGiftWidget.this.c != null && VideoGiftWidget.this.c.isStar()) {
                        Logger.d("VideoGiftWidget", "skip user profile event in star room.");
                    } else {
                        VideoGiftWidget.this.dataCenter.a("cmd_show_user_profile", new UserProfileEvent(str));
                    }
                }
            }
        });
        a(((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.linkpk.b.class), com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getCurrentPkState());
    }

    public void a(bb bbVar) {
        if (!isViewValid() || this.c == null) {
            return;
        }
        if (bbVar != null) {
            com.bytedance.android.livesdk.gift.platform.business.effect.c.e.a(e.a.receive_message, bbVar.getMessageId(), bbVar.g(), bbVar.s() != null ? bbVar.s().q() : -1L);
        }
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(bbVar.g());
        if (findGiftById == null) {
            return;
        }
        if ((findGiftById.getType() == 2 || findGiftById.getType() == 8) && bbVar.l() != 1) {
            if (this.j) {
                i.a().a(bbVar);
            } else {
                a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(bbVar, this.c.getOwner()));
            }
        }
    }

    public void a(com.bytedance.android.livesdk.message.model.c cVar) {
        if (isViewValid() && this.b.c(cVar.e()) != null) {
            if (this.j) {
                i.a().a(cVar);
            } else {
                a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(cVar));
            }
        }
    }

    public boolean a(final com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        if (aVar == null) {
            return false;
        }
        g gVar = new g() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.4
            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(long j, String str) {
                aVar.a(str);
                com.bytedance.android.livesdk.gift.platform.business.effect.c.e.a(e.a.load_resource_success, aVar.a(), aVar.i(), aVar.b());
                VideoGiftWidget.this.b(aVar);
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(long j) {
                i.a().d();
                VideoGiftWidget.this.a("特效资源下载任务被取消", String.valueOf(aVar.i()), String.valueOf(aVar.a()), String.valueOf(aVar.b()), aVar.l());
                if (VideoGiftWidget.this.j) {
                    i.a().b();
                }
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(Throwable th) {
                i.a().d();
                VideoGiftWidget.this.a("获取特效资源本地路径失败", String.valueOf(aVar.i()), String.valueOf(aVar.a()), String.valueOf(aVar.b()), aVar.l());
                aVar.a("");
                VideoGiftWidget.this.b(aVar);
            }
        };
        if (this.j && com.bytedance.android.livesdk.gift.platform.business.effect.c.c.a(this.b.c(aVar.b()), 4) == null) {
            return false;
        }
        this.b.a(aVar.b(), gVar, 4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        if (!isViewValid() || aVar == null) {
            return;
        }
        if (aVar.e()) {
            this.e.add(0, aVar);
        } else {
            this.e.add(aVar);
            this.f.a(aVar);
        }
        if (!this.j) {
            e();
        }
        f();
    }

    private void e() {
        com.bytedance.android.livesdk.gift.effect.b.a aVar;
        if (this.e.size() <= a || (aVar = (com.bytedance.android.livesdk.gift.effect.b.a) ZeusTransformUtils.preCheckCast(this.f.d(), com.bytedance.android.livesdk.gift.effect.b.a.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.e.remove(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        com.bytedance.android.livesdk.gift.effect.b.a aVar;
        if (this.e.isEmpty() || this.g || this.d == null || this.c == null || (aVar = (com.bytedance.android.livesdk.gift.effect.b.a) ZeusTransformUtils.preCheckCast(this.e.remove(0), com.bytedance.android.livesdk.gift.effect.b.a.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        com.bytedance.android.livesdk.gift.platform.business.effect.c.e.a(e.a.consume_effect_message, aVar.a(), aVar.i(), aVar.b());
        this.i = aVar;
        this.f.b(aVar);
        AssetsModel c = this.b.c(aVar.b());
        if (c == null) {
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.a());
            com.bytedance.android.livesdk.gift.effect.b.a aVar2 = this.i;
            a("特效列表找不到该Id", valueOf, valueOf2, "", aVar2 != null ? aVar2.l() : "");
            if (this.j) {
                i.a().b();
                return;
            }
            return;
        }
        if (c.getResourceType() == 4) {
            if (!TextUtils.isEmpty(aVar.d())) {
                com.bytedance.android.live.core.b_.a.b("VideoGiftWidget", "ConsumeEffectMessage(), giftId = " + aVar.i());
                this.g = true;
                this.h.a(aVar.b());
                if (!this.m && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    d(aVar);
                } else if (aVar.m()) {
                    d(aVar);
                } else {
                    this.d.a(aVar, this.c.getOwner());
                    c(aVar);
                }
                this.d.b(!((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_hiboard_showing", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
                a("播放视频礼物", String.valueOf(aVar.i()), String.valueOf(aVar.a()), "", aVar.l());
                return;
            }
            a("临时下载该特效失败", String.valueOf(aVar.i()), String.valueOf(aVar.a()), "", aVar.l());
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_video_gift_network_tips, "string", "ttlive_live_video_gift_network_tips"));
            if (this.j) {
                i.a().b();
                return;
            }
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("desc", "特效资源类型有误");
        hashMap.put("asset_type", Integer.valueOf(c.getResourceType()));
        hashMap.put("asset_id", Long.valueOf(aVar.b()));
        hashMap.put("gift_id", Long.valueOf(aVar.i()));
        hashMap.put("msg_id", Long.valueOf(aVar.a()));
        hashMap.put("log_id", aVar.l());
        j.b().c("ttlive_gift", hashMap);
        if (this.j) {
            i.a().b();
        }
    }

    private void c(com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        if (aVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.log.filter.i a2 = h.a().a(s.class);
        com.bytedance.android.livesdk.log.filter.i a3 = h.a().a(Room.class);
        if (a2 != null) {
            a2.a(hashMap);
        }
        if (a3 != null) {
            a3.a(hashMap);
        }
        Room room = this.c;
        if (room != null) {
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room.getId()));
            hashMap.put("anchor_id", this.c.getOwnerUserId());
        }
        hashMap.put("is_anchor", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        hashMap.put("gift_id", String.valueOf(aVar.i()));
        hashMap.put("effect_id", String.valueOf(aVar.b()));
        h.a().a("livesdk_gift_effect_show", hashMap, new Object[0]);
    }

    private void d(final com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        this.d.a(aVar, new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.effect.-$$Lambda$VideoGiftWidget$Rm34BDqqI5l213BvA5AzpK1TmUM
            @Override // java.lang.Runnable
            public final void run() {
                VideoGiftWidget.this.e(aVar);
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        VideoGiftView videoGiftView = this.d;
        if (videoGiftView != null) {
            videoGiftView.c();
        }
        this.g = false;
        if (this.j) {
            i.a().b();
        } else {
            f();
        }
        a(c.a.i.name(), aVar.l());
    }

    private void a(int i) {
        if (i == ZeusTransformUtils.mapRes(R.string.ttlive_live_video_gift_network_tips, "string", "ttlive_live_video_gift_network_tips")) {
            if (System.currentTimeMillis() - this.k > 30000) {
                this.k = System.currentTimeMillis();
                au.a(i);
                return;
            }
            return;
        }
        if (i != ZeusTransformUtils.mapRes(R.string.ttlive_live_gift_version_upgrade_tips, "string", "ttlive_live_gift_version_upgrade_tips") || System.currentTimeMillis() - this.l <= 30000) {
            return;
        }
        this.l = System.currentTimeMillis();
        au.a(i);
    }

    public void a(c.f fVar) {
        if (this.d == null) {
            return;
        }
        if (fVar == c.f.b || fVar == c.f.e) {
            this.d.a(true);
        } else {
            this.d.a(false);
        }
    }

    public void a(float f, int i) {
        VideoGiftView videoGiftView = this.d;
        if (videoGiftView != null) {
            videoGiftView.a(f, i);
        }
    }

    public void b() {
        VideoGiftView videoGiftView = this.d;
        if (videoGiftView != null) {
            videoGiftView.e();
        }
    }

    public void a(boolean z) {
        VideoGiftView videoGiftView = this.d;
        if (videoGiftView != null) {
            videoGiftView.b(z);
        }
    }

    @Override // com.bytedance.android.livesdk.message.e
    public boolean a(com.bytedance.android.livesdk.message.d dVar) {
        com.bytedance.android.livesdk.message.d dVar2 = (com.bytedance.android.livesdk.message.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.message.d.class, "com.byted.broadcast.lite");
        if (GiftEffectManager.a(dVar2, (Room) null)) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(dVar2, bb.class)) {
            bb bbVar = (bb) ZeusTransformUtils.preCheckCast(dVar2, bb.class, "com.byted.broadcast.lite");
            if (bbVar.s() != null) {
                com.bytedance.android.livesdk.gift.platform.business.effect.c.e.a(e.a.consume_message, bbVar.getMessageId(), bbVar.g(), bbVar.s().q());
            }
            Room room = this.c;
            return a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(bbVar, room != null ? room.getOwner() : null));
        }
        if (!ZeusTransformUtils.instanceOf(dVar2, com.bytedance.android.livesdk.message.model.c.class)) {
            return false;
        }
        com.bytedance.android.livesdk.message.model.c cVar = (com.bytedance.android.livesdk.message.model.c) ZeusTransformUtils.preCheckCast(dVar2, com.bytedance.android.livesdk.message.model.c.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.gift.platform.business.effect.c.e.a(e.a.consume_message, cVar.getMessageId(), -1L, cVar.e());
        return a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(cVar));
    }

    public void a(d dVar) {
        if (dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        char c = 65535;
        switch (a2.hashCode()) {
            case -1907464197:
                if (a2.equals("cmd_gift_effect_is_open")) {
                    c = 0;
                    break;
                }
                break;
            case -1349952138:
                if (a2.equals("data_hiboard_showing")) {
                    c = 1;
                    break;
                }
                break;
            case -1203988366:
                if (a2.equals("data_room_gift_status")) {
                    c = 2;
                    break;
                }
                break;
            case 294674590:
                if (a2.equals("data_keyboard_status_douyin")) {
                    c = 3;
                    break;
                }
                break;
            case 309908432:
                if (a2.equals("data_media_introduction_showing")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                VideoGiftView videoGiftView = this.d;
                if (videoGiftView != null) {
                    videoGiftView.b(booleanValue);
                    return;
                }
                return;
            case 1:
                if (this.d != null) {
                    boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                    this.d.b(!booleanValue2);
                    if (booleanValue2) {
                        return;
                    }
                    this.d.d();
                    IPlayerActionListener iPlayerActionListener = this.p;
                    if (iPlayerActionListener != null) {
                        iPlayerActionListener.onEnd();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Room room = this.c;
                if (room == null || room.getRoomAuthStatus() == null) {
                    return;
                }
                UIUtils.setViewVisibility(this.containerView, this.c.getRoomAuthStatus().enableGift ? 0 : 8);
                VideoGiftView videoGiftView2 = this.d;
                if (videoGiftView2 != null) {
                    videoGiftView2.b(this.c.getRoomAuthStatus().enableGift);
                    return;
                }
                return;
            case 3:
                boolean booleanValue3 = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                VideoGiftView videoGiftView3 = this.d;
                if (videoGiftView3 != null) {
                    videoGiftView3.a(booleanValue3 ? 8 : 0);
                    return;
                }
                return;
            case 4:
                Room room2 = this.c;
                if (room2 == null || !room2.isMediaRoom() || this.c.getRoomAuthStatus() == null || !this.c.getRoomAuthStatus().enableGift) {
                    return;
                }
                boolean booleanValue4 = ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                UIUtils.setViewVisibility(this.containerView, booleanValue4 ? 8 : 0);
                VideoGiftView videoGiftView4 = this.d;
                if (videoGiftView4 != null) {
                    videoGiftView4.b(!booleanValue4);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String j() {
        VideoGiftView videoGiftView = this.d;
        return videoGiftView != null ? videoGiftView.getPlayerType() : "unknown";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        AssetsModel a;

        private a() {
        }

        void a(long j) {
            this.a = ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssets("effects", j);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00db  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void a(boolean r15, java.lang.String r16, int r17, int r18, java.lang.String r19) {
            /*
                r14 = this;
                r0 = r14
                r6 = r19
                com.bytedance.android.live.core.resources.AssetsModel r1 = r0.a
                java.lang.String r2 = ""
                if (r1 == 0) goto L40
                long r3 = r1.getId()
                com.bytedance.android.live.core.resources.AssetsModel r1 = r0.a
                com.bytedance.android.live.core.resources.a r1 = r1.getResourceModel()
                if (r1 == 0) goto L42
                com.bytedance.android.live.core.resources.AssetsModel r1 = r0.a
                com.bytedance.android.live.core.resources.a r1 = r1.getResourceModel()
                java.util.List r1 = r1.a()
                boolean r1 = com.bytedance.android.live.core.utils.af.a(r1)
                if (r1 != 0) goto L42
                com.bytedance.android.live.core.resources.AssetsModel r1 = r0.a
                com.bytedance.android.live.core.resources.a r1 = r1.getResourceModel()
                java.util.List r1 = r1.a()
                r5 = 0
                java.lang.Object r1 = r1.get(r5)
                java.lang.Class<java.lang.String> r5 = java.lang.String.class
                java.lang.String r7 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r5, r7)
                java.lang.String r1 = (java.lang.String) r1
                r5 = r1
                goto L43
            L40:
                r3 = -1
            L42:
                r5 = r2
            L43:
                com.bytedance.android.livesdk.log.m r1 = new com.bytedance.android.livesdk.log.m
                r1.<init>()
                java.lang.Long r7 = java.lang.Long.valueOf(r3)
                java.lang.String r8 = "gift_id"
                com.bytedance.android.livesdk.log.m r1 = r1.a(r8, r7)
                java.lang.String r7 = "gift_resource"
                com.bytedance.android.livesdk.log.m r1 = r1.a(r7, r5)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r18)
                java.lang.String r10 = "extra"
                com.bytedance.android.livesdk.log.m r1 = r1.a(r10, r9)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r17)
                java.lang.String r11 = "code"
                com.bytedance.android.livesdk.log.m r1 = r1.a(r11, r9)
                java.lang.String r9 = "error_info"
                com.bytedance.android.livesdk.log.m r1 = r1.a(r9, r6)
                r12 = r15 ^ 1
                java.lang.String r13 = "hotsoon_live_video_gift_play_success_rate"
                r1.a(r13, r12)
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                java.lang.String r12 = "event_name"
                java.lang.String r13 = "VIDEO_GIFT_PLAY_SUCCESS_RATE"
                r1.put(r12, r13)
                java.lang.Long r12 = java.lang.Long.valueOf(r3)
                r1.put(r8, r12)
                r1.put(r7, r5)
                java.lang.Integer r7 = java.lang.Integer.valueOf(r18)
                r1.put(r10, r7)
                java.lang.Integer r7 = java.lang.Integer.valueOf(r17)
                r1.put(r11, r7)
                java.lang.String r7 = "player_type"
                r8 = r16
                r1.put(r7, r8)
                r1.put(r9, r6)
                com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget r7 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.this
                com.bytedance.android.livesdk.gift.effect.b.a r7 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.e(r7)
                if (r7 == 0) goto Lbe
                com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget r7 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.this
                com.bytedance.android.livesdk.gift.effect.b.a r7 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.e(r7)
                java.lang.String r7 = r7.l()
                java.lang.String r9 = "log_id"
                r1.put(r9, r7)
            Lbe:
                com.bytedance.android.livesdk.log.j r7 = com.bytedance.android.livesdk.log.j.b()
                java.lang.String r9 = "ttlive_gift"
                r7.a(r9, r1)
                com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget r1 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.this
                com.bytedance.android.livesdk.gift.effect.b.a r1 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.e(r1)
                if (r1 == 0) goto Ldb
                com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget r1 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.this
                com.bytedance.android.livesdk.gift.effect.b.a r1 = com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.e(r1)
                java.lang.String r1 = r1.l()
                r9 = r1
                goto Ldc
            Ldb:
                r9 = r2
            Ldc:
                r1 = r15
                r2 = r3
                r4 = r5
                r5 = r17
                r6 = r19
                r7 = r18
                r8 = r16
                com.bytedance.android.livesdk.gift.platform.core.h.a(r1, r2, r4, r5, r6, r7, r8, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.VideoGiftWidget.a.a(boolean, java.lang.String, int, int, java.lang.String):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3, String str4, String str5) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("gift_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("msg_id", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put("asset_id", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            hashMap.put("log_id", str5);
        }
        j.b().c("ttlive_gift", hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2) {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        HashMap hashMap = new HashMap();
        hashMap.put("isAnchor", String.valueOf(booleanValue));
        hashMap.put("log_id", str2);
        if (TextUtils.equals("TTGiftPlayerImpl", j()) || TextUtils.equals("TTEnginePlayerImpl", j())) {
            hashMap.put("ttplayer_hardcore_open", String.valueOf(LiveSettingKeys.LIVE_GIFT_TTPLAYER_USE_HARDCORE.getValue()));
        }
        b.a().a(str, hashMap);
    }
}
