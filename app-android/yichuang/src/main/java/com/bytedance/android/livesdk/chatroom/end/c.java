package com.bytedance.android.livesdk.chatroom.end;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: LiveEndFollowHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c {
    private final CompositeDisposable a = new CompositeDisposable();

    /* compiled from: LiveEndFollowHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(FollowPair followPair);

        void a(Throwable th);
    }

    public void a(Context context, final String str, final Room room, String str2, a aVar) {
        String str3 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (room == null) {
            return;
        }
        IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, "com.byted.broadcast.lite");
        iInternalFollowTool.makeFollowByRoom(context2, room, new Function1() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$c$1aIxCKR2cu0IYs_NOsa6b_d4QYA
            public final Object invoke(Object obj) {
                com.bytedance.android.livesdk.user.b a2;
                a2 = c.a(str, room, (Boolean) obj);
                return a2;
            }
        }).subscribe(new Observer<FollowPair>(this, iInternalFollowTool, context2, room, aVar2) { // from class: com.bytedance.android.livesdk.chatroom.end.c.1
            final /* synthetic */ IInternalFollowTool a;
            final /* synthetic */ Context b;
            final /* synthetic */ Room c;
            final /* synthetic */ a d;
            final /* synthetic */ c e;

            public void onComplete() {
            }

            {
                IInternalFollowTool iInternalFollowTool2 = (IInternalFollowTool) ZeusTransformUtils.wrapperContextForParams(iInternalFollowTool, IInternalFollowTool.class, "com.byted.broadcast.lite");
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, "com.byted.broadcast.lite");
                this.e = this;
                this.a = iInternalFollowTool2;
                this.b = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                this.c = room;
                this.d = aVar3;
            }

            public /* synthetic */ void onNext(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                this.e.a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(FollowPair followPair) {
                this.a.showToastWithFollowStateSyncCheck(this.b, this.c, followPair);
                a aVar3 = this.d;
                if (aVar3 != null) {
                    aVar3.a(followPair);
                }
            }

            public void onError(Throwable th) {
                a aVar3 = this.d;
                if (aVar3 != null) {
                    aVar3.a(th);
                }
            }
        });
        boolean z = room.getOwner() != null && TextUtils.equals(room.getOwner().getId(), str);
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("growth_deepevent", String.valueOf(1));
            hashMap.put("is_live_end", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            hashMap.put("live_type", ar.a.a(room.getStreamType()));
            hashMap.putAll(ar.a.a(room));
            if (!((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_gaming", str3);
            h a2 = h.a();
            Object[] objArr = new Object[6];
            objArr[0] = p.class;
            objArr[1] = new com.bytedance.android.livesdk.u.c.e(z ? "live_over" : "live_anchor_c_audience", str);
            objArr[2] = new s().b("live_interact").f("core").a("live_detail");
            objArr[3] = Room.class;
            objArr[4] = u.class;
            objArr[5] = j.a();
            a2.a("livesdk_follow", hashMap, objArr);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.bytedance.android.livesdk.user.b a(String str, Room room, Boolean bool) {
        return ((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.b) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(f.-CC.n().a(str), b.a.class, "com.byted.broadcast.lite")).c(room.getRequestId()), b.b.class, "com.byted.broadcast.lite")).d("live_detail"), b.b.class, "com.byted.broadcast.lite")).e("live_over"), b.b.class, "com.byted.broadcast.lite")).a(bool.booleanValue()), b.b.class, "com.byted.broadcast.lite")).a(0L), b.b.class, "com.byted.broadcast.lite")).c();
    }

    public void a() {
        this.a.clear();
    }
}
