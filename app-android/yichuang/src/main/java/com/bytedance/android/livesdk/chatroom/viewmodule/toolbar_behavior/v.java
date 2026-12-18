package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.impl.utils.f;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.b;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveRecordWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.record.a;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* compiled from: ToolbarLiveRecordBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class v implements a.b, n.b {
    private final Context a;
    private final Room b;
    private final View c;
    private LiveRecordWidget d;
    private b e;
    private boolean f;
    private View g;
    private boolean h;
    private Disposable i;
    private boolean j;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public v(Context context, b bVar, LiveRecordWidget liveRecordWidget, Room room, View view) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.e = bVar2;
        this.d = liveRecordWidget;
        this.b = room;
        this.f = bVar2 == null;
        this.c = view;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        this.h = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.g = view;
        HashMap hashMap = new HashMap();
        boolean z = this.h;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (d()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("room_orientation", str);
        h.a().a("livesdk_live_record_button_show", hashMap, new Object[]{Room.class, new s()});
        a(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.j && !glide.a().c()) {
            if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                this.i = TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("record").build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$v$sig0qHVA9ThbCLunqAwaaWKn9N4
                    public final void accept(Object obj) {
                        v.this.a((com.bytedance.android.live.base.model.user.h) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$v$t_GtDE_KyI-jpnWw_JmB2ZD2g9g
                    public final void accept(Object obj) {
                        v.a((Throwable) obj);
                    }
                });
            } else {
                c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.base.model.user.h hVar) throws Exception {
        c();
    }

    private void c() {
        if (this.e == null) {
            ((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
            this.e = ((IPushStreamService) ZeusTransformUtils.preCheckCast(e.a(IPushStreamService.class), IPushStreamService.class, "com.byted.broadcast.lite")).getRecordLiveStream(this.a);
        }
        this.d.a(this.e);
        this.d.a(this.c);
        this.d.a(this);
        this.d.c();
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.b.author().getId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.b.getId()));
        boolean z = this.h;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (d()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("room_orientation", str);
        hashMap.put("enter_way", d() ? "more_function" : "button");
        h.a().a("livesdk_pm_live_record_screen_click", hashMap, new Object[]{new s(), Room.class});
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        if (!ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.a.class) || this.g == null) {
            return;
        }
        a(((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.a.class, "com.byted.broadcast.lite")).a());
    }

    @Override // com.bytedance.android.livesdk.ai.a.b
    public void a() {
        b bVar = this.e;
        if (bVar == null || !this.f) {
            return;
        }
        bVar.c();
    }

    @Override // com.bytedance.android.livesdk.ai.a.b
    public void b() {
        a(false);
    }

    @Override // com.bytedance.android.livesdk.ai.a.b
    public void a(String str) {
        b bVar = this.e;
        if (bVar != null && this.f) {
            bVar.d();
        }
        a(true);
    }

    @Override // com.bytedance.android.livesdk.ai.a.b
    public void a(int i, Exception exc) {
        b bVar = this.e;
        if (bVar == null || !this.f) {
            return;
        }
        bVar.d();
    }

    private boolean d() {
        Context context = this.a;
        return context != null && ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getConfiguration().orientation == 1;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private void a(boolean z) {
        this.j = z;
    }
}
