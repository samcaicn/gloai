package com.bytedance.android.livesdk.customize;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.customize.api.UserSetting;
import com.bytedance.android.livesdk.customize.api.UserSettingApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.customize.IFollowTool;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: FollowTool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0016R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/customize/FollowTool;", "Lcom/bytedance/android/livesdkapi/customize/IFollowTool;", "()V", "userSettingApi", "Lcom/bytedance/android/livesdk/customize/api/UserSettingApi;", "kotlin.jvm.PlatformType", "changeUserAllowFollowStateSync", "", "userAllow", "", "callback", "Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "isUserAllowFollowStateSync", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FollowTool implements IFollowTool {
    private final UserSettingApi userSettingApi;

    /* compiled from: FollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        final /* synthetic */ ILiveCallback a;

        a(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            if (dVar.statusCode == 0) {
                ILiveCallback iLiveCallback = this.a;
                if (iLiveCallback != null) {
                    iLiveCallback.onSuccess(true);
                    return;
                }
                return;
            }
            ILiveCallback iLiveCallback2 = this.a;
            if (iLiveCallback2 != null) {
                iLiveCallback2.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("error code:" + dVar.statusCode + " logId:" + dVar.logId), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: FollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveCallback a;

        b(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ILiveCallback iLiveCallback = this.a;
            if (iLiveCallback != null) {
                l.b(th, "it");
                iLiveCallback.onFailed(th);
            }
        }
    }

    /* compiled from: FollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004 \u0005*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/customize/api/UserSetting;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<UserSetting>> {
        final /* synthetic */ ILiveCallback a;

        c(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<UserSetting> dVar) {
            UserSetting userSetting = (UserSetting) ZeusTransformUtils.preCheckCast(dVar.data, UserSetting.class, "com.byted.broadcast.lite");
            if (dVar.statusCode == 0 && userSetting != null) {
                ILiveCallback iLiveCallback = this.a;
                if (iLiveCallback != null) {
                    iLiveCallback.onSuccess(Boolean.valueOf(userSetting.allowFollowSyncToHost == 1));
                    return;
                }
                return;
            }
            ILiveCallback iLiveCallback2 = this.a;
            if (iLiveCallback2 != null) {
                iLiveCallback2.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("error code:" + dVar.statusCode + " logId:" + dVar.logId), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: FollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ ILiveCallback a;

        d(ILiveCallback iLiveCallback) {
            this.a = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ILiveCallback iLiveCallback = this.a;
            if (iLiveCallback != null) {
                l.b(th, "it");
                iLiveCallback.onFailed(th);
            }
        }
    }

    public FollowTool() {
        e.a((Class<IService>) IFollowTool.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
        this.userSettingApi = (UserSettingApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(UserSettingApi.class), UserSettingApi.class, "com.byted.broadcast.lite");
    }

    public void isUserAllowFollowStateSync(ILiveCallback<Boolean> callback) {
        ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveCallback.class, "com.byted.broadcast.lite");
        UserSettingApi.a.a(this.userSettingApi, null, 1, null).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(iLiveCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(iLiveCallback), Consumer.class, "com.byted.broadcast.lite"));
    }

    public void changeUserAllowFollowStateSync(boolean userAllow, ILiveCallback<Boolean> callback) {
        ILiveCallback iLiveCallback = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(callback, ILiveCallback.class, "com.byted.broadcast.lite");
        UserSetting userSetting = new UserSetting();
        userSetting.allowFollowSyncToHost = userAllow ? 1L : 2L;
        this.userSettingApi.updateUserSetting(ak.a(t.a("relation_sync_to_host", String.valueOf(userSetting.allowFollowSyncToHost)))).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(iLiveCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(iLiveCallback), Consumer.class, "com.byted.broadcast.lite"));
    }
}
