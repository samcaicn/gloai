package com.bytedance.android.live.liveinteract.plantform.camera;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SwitchCameraManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003H&J8\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCameraManager;", "", "canOpenCamera", "", "isOpenCamera", "interactId", "", "replyCamera", "", "targetUid", "replyType", "", "switchOtherCamera", "openCamera", "switchSelfCamera", "switchCamera", "skipServer", "skipFrequncy", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCallback;", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ISwitchCameraManager {
    public static final a a = a.a;

    void a(String str, boolean z);

    void a(boolean z, boolean z2, boolean z3, boolean z4, ISwitchCallback iSwitchCallback);

    boolean a();

    boolean a(String str);

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCameraManager$Companion;", "", "()V", "TAG", "", "getService", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCameraManager;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }

        public final ISwitchCameraManager a() {
            r<ISwitchCameraManager> a2;
            g a3 = j.a("ISwitchCameraManager");
            if (!ZeusTransformUtils.instanceOf(a3, SwitchCameraContext.class)) {
                a3 = null;
            }
            SwitchCameraContext switchCameraContext = (SwitchCameraContext) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast((SwitchCameraContext) ZeusTransformUtils.preCheckCast(a3, SwitchCameraContext.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite"), SwitchCameraContext.class, "com.byted.broadcast.lite");
            if (switchCameraContext == null || (a2 = switchCameraContext.a()) == null) {
                return null;
            }
            return (ISwitchCameraManager) ZeusTransformUtils.preCheckCast(a2.c(), ISwitchCameraManager.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        public static /* synthetic */ void a(ISwitchCameraManager iSwitchCameraManager, boolean z, boolean z2, boolean z3, boolean z4, ISwitchCallback iSwitchCallback, int i, Object obj) {
            ISwitchCameraManager iSwitchCameraManager2 = (ISwitchCameraManager) ZeusTransformUtils.wrapperContextForParams(iSwitchCameraManager, ISwitchCameraManager.class, "com.byted.broadcast.lite");
            ISwitchCallback iSwitchCallback2 = (ISwitchCallback) ZeusTransformUtils.wrapperContextForParams(iSwitchCallback, ISwitchCallback.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchSelfCamera");
            }
            boolean z5 = (i & 4) != 0 ? false : z3;
            boolean z6 = (i & 8) != 0 ? false : z4;
            if ((i & 16) != 0) {
                iSwitchCallback2 = (ISwitchCallback) ZeusTransformUtils.preCheckCast((Object) null, ISwitchCallback.class, "com.byted.broadcast.lite");
            }
            iSwitchCameraManager2.a(z, z2, z5, z6, iSwitchCallback2);
        }
    }
}
