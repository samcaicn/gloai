package com.bytedance.android.livesdk.commerce;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.commerce.param.ConfigObserver;
import com.bytedance.android.livesdkapi.commerce.param.ICommerceLiveRoomProvider;
import com.bytedance.android.livesdkapi.commerce.param.IECEventParams;
import com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener;
import com.bytedance.android.livesdkapi.commerce.param.IToggle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import java.lang.ref.WeakReference;

/* compiled from: ECCommerceLiveRoomProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements ICommerceLiveRoomProvider {
    private IToggle a;
    private Room b;
    private String c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private IECEventParams i;
    private WeakReference<com.bytedance.ies.sdk.widgets.a> j;
    private ILivePromotionActionListener k;
    private boolean l;
    private boolean m;

    public ViewGroup getLeftAnchorLayout() {
        return null;
    }

    public b(boolean z, boolean z2, com.bytedance.ies.sdk.widgets.a aVar, Room room, IECEventParams iECEventParams, ILivePromotionActionListener iLivePromotionActionListener) {
        IECEventParams iECEventParams2 = (IECEventParams) ZeusTransformUtils.wrapperContextForParams(iECEventParams, IECEventParams.class, "com.byted.broadcast.lite");
        ILivePromotionActionListener iLivePromotionActionListener2 = (ILivePromotionActionListener) ZeusTransformUtils.wrapperContextForParams(iLivePromotionActionListener, ILivePromotionActionListener.class, "com.byted.broadcast.lite");
        this.j = new WeakReference<>(aVar);
        this.a = new IToggle() { // from class: com.bytedance.android.livesdk.commerce.b_.1
            public void hide() {
                com.bytedance.ies.sdk.widgets.a a = b.this.a();
                if (a != null) {
                    a.a("cmd_hide_in_douyin_commerce", true);
                }
            }

            public void show() {
                com.bytedance.ies.sdk.widgets.a a = b.this.a();
                if (a != null) {
                    a.a("cmd_hide_in_douyin_commerce", false);
                }
            }
        };
        this.l = z2;
        if (room != null) {
            this.b = room;
            this.d = room.hasCommerceGoods();
            if (this.b.getOwner() != null) {
                this.c = this.b.getOwner().getId();
                this.e = this.b.getOwner().isWithCommercePermission();
            }
            RoomCart roomCart = this.b.roomCart;
        }
        this.i = iECEventParams2;
        this.m = z;
        a(iLivePromotionActionListener2);
    }

    public com.bytedance.ies.sdk.widgets.a a() {
        WeakReference<com.bytedance.ies.sdk.widgets.a> weakReference = this.j;
        if (weakReference != null) {
            return (com.bytedance.ies.sdk.widgets.a) ZeusTransformUtils.preCheckCast(weakReference.get(), com.bytedance.ies.sdk.widgets.a.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void a(ILivePromotionActionListener iLivePromotionActionListener) {
        this.k = (ILivePromotionActionListener) ZeusTransformUtils.wrapperContextForParams(iLivePromotionActionListener, ILivePromotionActionListener.class, "com.byted.broadcast.lite");
    }

    public String getSecAuthorId() {
        return this.c;
    }

    public IToggle getToggle() {
        return this.a;
    }

    public boolean isRoomHasCommerceGoods() {
        return this.d;
    }

    public boolean isAnchorWithCommercePermission() {
        return this.e;
    }

    public boolean roomHasInitGoods() {
        return this.f;
    }

    public int total() {
        return this.g;
    }

    public int flashTotal() {
        return this.h;
    }

    public boolean isFollowedBroadcast() {
        Room room = this.b;
        if (room == null || room.getOwner() == null) {
            return false;
        }
        return this.b.getOwner().isFollowing();
    }

    public IECEventParams getEventParams() {
        return this.i;
    }

    public ILivePromotionActionListener getLivePromotionActionListener() {
        return this.k;
    }

    public boolean isRoomPortraitMode() {
        return this.l;
    }

    public boolean isAnchor() {
        return this.m;
    }

    public void takeLiveRoomScreenshot(ConfigObserver<String, String> configObserver) {
        ConfigObserver configObserver2 = (ConfigObserver) ZeusTransformUtils.wrapperContextForParams(configObserver, ConfigObserver.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a a = a();
        if (a != null) {
            a.a("cmd_screenshot_live_room", configObserver2);
        }
    }

    public boolean insertLegalMessage(long j, String str) {
        com.ss.ugc.live.b.a.c_.d dVar;
        com.bytedance.ies.sdk.widgets.a a = a();
        if (a == null || (dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(a.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        try {
            dVar.a(a(j, str), true);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isLogin() {
        return TTLiveSDKContext.getHostService().g().d();
    }

    public void login(Context context, LoginParams loginParams, Observer<h> observer) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (loginParams.b() == null && k.a()) {
            throw new IllegalArgumentException("params.getSource should not be null");
        }
        TTLiveSDKContext.getHostService().g().a(context2, loginParams).subscribe(observer2);
    }

    public boolean isDLiveRoom() {
        return c.b(this.b);
    }

    private static dy a(long j, String str) {
        dy dyVar = new dy();
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.roomId = j;
        commonMessageData.showMsg = true;
        dyVar.setBaseMessage(commonMessageData);
        dyVar.a(str);
        return dyVar;
    }
}
