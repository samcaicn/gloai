package com.bytedance.android.live.misc;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.a.a;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveAdService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livesdk.chatroom.livechecker.LiveStateService;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowOuterService;
import com.bytedance.android.livesdk.lifecycle.LifeCycleService;
import com.bytedance.android.livesdk.livead.LiveAdServiceImpl;
import com.bytedance.android.livesdk.livead.LiveMiniAppService;
import com.bytedance.android.livesdk.microom.MicRoomService;
import com.bytedance.android.livesdk.module.LinkPkService;
import com.bytedance.android.livesdk.module.RoomService;
import com.bytedance.android.livesdk.module.UserService;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdk.provideservices.RoomUserInfoService;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.android.livesdk.schema.interfaces.b;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveService$$livesdk {
    public static void registerService() {
        if (LiveSdkInitHelper.isEnableServiceOpt()) {
            lazyRegisterService();
        } else {
            innerRegisterService();
        }
        oldRegisterService();
        a.a();
    }

    public static void innerRegisterService() {
        e.a((Class<VideoFloatWindowOuterService>) ILiveVideoFloatWindowService.class, new VideoFloatWindowOuterService());
        e.a((Class<RoomUserInfoService>) IRoomUserInfoService.class, new RoomUserInfoService());
        e.a((Class<LiveStateService>) ILiveStateService.class, new LiveStateService());
        e.a((Class<UserService>) IUserService.class, new UserService());
        LifeCycleService lifeCycleService = new LifeCycleService();
        e.a((Class<LifeCycleService>) ILiveLifecycle.class, lifeCycleService);
        e.a((Class<LifeCycleService>) com.bytedance.android.livesdk.lifecycle.a.class, lifeCycleService);
        e.a((Class<LiveAdServiceImpl>) ILiveAdService.class, new LiveAdServiceImpl());
        e.a((Class<LiveMiniAppService>) ILiveMiniAppService.class, new LiveMiniAppService());
        e.a((Class<LiveActionHandlerImpl>) b.class, new LiveActionHandlerImpl());
        e.a((Class<MicRoomService>) IMicRoomService.class, new MicRoomService());
        e.a((Class<LinkPkService>) com.bytedance.android.live.linkpk.b.class, new LinkPkService());
    }

    public static void lazyRegisterService() {
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.1
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new VideoFloatWindowOuterService());
            }
        }, ILiveVideoFloatWindowService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.3
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new RoomUserInfoService());
            }
        }, IRoomUserInfoService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.4
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LiveStateService());
            }
        }, ILiveStateService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.5
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new UserService());
            }
        }, IUserService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.6
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LifeCycleService());
            }
        }, ILiveLifecycle.class, com.bytedance.android.livesdk.lifecycle.a.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.7
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LiveAdServiceImpl());
            }
        }, ILiveAdService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.8
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LiveMiniAppService());
            }
        }, ILiveMiniAppService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.9
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LiveActionHandlerImpl());
            }
        }, b.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.10
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new MicRoomService());
            }
        }, IMicRoomService.class);
        com.bytedance.android.live.m.a.a.a(new a.InterfaceC0015a<IService>() { // from class: com.bytedance.android.live.misc.LiveService$$livesdk.2
            @Override // com.bytedance.android.live.m.a.a.InterfaceC0015a
            public a.InterfaceC0015a.C0016a<IService> setup(a.InterfaceC0015a.C0016a<IService> c0016a) {
                return c0016a.a(new LinkPkService());
            }
        }, com.bytedance.android.live.linkpk.b.class);
    }

    public static void oldRegisterService() {
        e.a((Class<RoomService>) m.class, new RoomService());
        e.a((Class<RoomService>) ILiveRoomService.class, new RoomService());
    }
}
