package com.bytedance.android.livesdk.j_.a;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.dy;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.business.ILiveRoomProvider;
import com.bytedance.android.livesdkapi.commerce.param.ConfigObserver;
import com.bytedance.android.livesdkapi.commerce.param.IECEventParams;
import com.bytedance.android.livesdkapi.commerce.param.ILivePromotionActionListener;
import com.bytedance.android.livesdkapi.commerce.param.IToggle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.reactivex.Observer;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;

/* compiled from: SSLiveRoomProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements ILiveRoomProvider {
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

    public a(boolean z, boolean z2, com.bytedance.ies.sdk.widgets.a aVar, Room room, IECEventParams iECEventParams, ILivePromotionActionListener iLivePromotionActionListener) {
        IECEventParams iECEventParams2 = (IECEventParams) ZeusTransformUtils.wrapperContextForParams(iECEventParams, IECEventParams.class, "com.byted.broadcast.lite");
        ILivePromotionActionListener iLivePromotionActionListener2 = (ILivePromotionActionListener) ZeusTransformUtils.wrapperContextForParams(iLivePromotionActionListener, ILivePromotionActionListener.class, "com.byted.broadcast.lite");
        this.j = new WeakReference<>(aVar);
        this.a = new IToggle() { // from class: com.bytedance.android.livesdk.j_.a.a.1
            public void hide() {
                com.bytedance.ies.sdk.widgets.a a = a.this.a();
                if (a != null) {
                    a.a("cmd_hide_in_douyin_commerce", true);
                }
            }

            public void show() {
                com.bytedance.ies.sdk.widgets.a a = a.this.a();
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
        d dVar;
        com.bytedance.ies.sdk.widgets.a a = a();
        if (a == null || (dVar = (d) ZeusTransformUtils.preCheckCast(a.b("data_message_manager", (Object) null), d.class, "com.byted.broadcast.lite")) == null) {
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
        TTLiveSDKContext.getHostService().g().a(context2, loginParams).subscribe(new io.reactivex.Observer<h>(this, observer2) { // from class: com.bytedance.android.livesdk.j_.a.a.2
            final /* synthetic */ Observer a;
            final /* synthetic */ a b;

            {
                Observer observer3 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer2, Observer.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = observer3;
            }

            public /* synthetic */ void onNext(Object obj) {
                a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                Observer observer3 = this.a;
                if (observer3 != null) {
                    observer3.onSubscribe(disposable2);
                }
            }

            public void a(h hVar) {
                h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
                Observer observer3 = this.a;
                if (observer3 != null) {
                    observer3.onNext(hVar2);
                }
            }

            public void onError(Throwable th) {
                Observer observer3 = this.a;
                if (observer3 != null) {
                    observer3.onError(th);
                }
            }

            public void onComplete() {
                Observer observer3 = this.a;
                if (observer3 != null) {
                    observer3.onComplete();
                }
            }
        });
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
