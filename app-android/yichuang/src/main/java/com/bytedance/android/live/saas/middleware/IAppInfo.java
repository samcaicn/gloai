package com.bytedance.android.live.saas.middleware;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IAppInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\b\u0010\u0010\u001a\u00020\u000eH&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u000eH&J\b\u0010\u0013\u001a\u00020\u0005H&J\b\u0010\u0014\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0005H&J\b\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "", "apiHost", "", "appIcon", "", "appId", "appName", "boeLane", "channel", "clientKey", "devicesId", "hostAppId", "isBoe", "", "isDebug", "isPPE", "ppeLane", "runInLiveProcess", "sdkVersion", "updateVersionCode", "versionCode", "versionName", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IAppInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String apiHost();

    int appIcon();

    int appId();

    String appName();

    String boeLane();

    String channel();

    String clientKey();

    String devicesId();

    String hostAppId();

    boolean isBoe();

    boolean isDebug();

    boolean isPPE();

    String ppeLane();

    boolean runInLiveProcess();

    int sdkVersion();

    int updateVersionCode();

    int versionCode();

    String versionName();

    /* compiled from: IAppInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/IAppInfo$Companion;", "", "()V", "STUB", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "getSTUB", "()Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final IAppInfo STUB = (IAppInfo) ZeusTransformUtils.preCheckCast(new IAppInfo() { // from class: com.bytedance.android.live.saas.middleware.IAppInfo$Companion$STUB$1
            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String apiHost() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public int appIcon() {
                return -1;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public int appId() {
                return 404404404;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String appName() {
                return "unknown";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String boeLane() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String channel() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String clientKey() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String devicesId() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String hostAppId() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public boolean isBoe() {
                return false;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public boolean isDebug() {
                return false;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public boolean isPPE() {
                return false;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String ppeLane() {
                return "";
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public boolean runInLiveProcess() {
                return false;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public int sdkVersion() {
                return -1;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public int updateVersionCode() {
                return -1;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public int versionCode() {
                return -1;
            }

            @Override // com.bytedance.android.live.saas.middleware.IAppInfo
            public String versionName() {
                return "unknown";
            }
        }, IAppInfo.class, "com.byted.broadcast.lite");

        private Companion() {
        }

        public final IAppInfo getSTUB() {
            return STUB;
        }
    }
}
