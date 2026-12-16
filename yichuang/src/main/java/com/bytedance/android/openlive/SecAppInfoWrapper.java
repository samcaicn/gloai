package com.bytedance.android.openlive;

import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SecAppInfoWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\r\u001a\u00020\tH\u0096\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u0010\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u0011\u001a\u00020\tH\u0096\u0001J\t\u0010\u0012\u001a\u00020\tH\u0096\u0001J\b\u0010\u0013\u001a\u00020\tH\u0016J\t\u0010\u0014\u001a\u00020\tH\u0096\u0001J\t\u0010\u0015\u001a\u00020\tH\u0096\u0001J\t\u0010\u0016\u001a\u00020\tH\u0096\u0001J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\t\u0010\u0019\u001a\u00020\u0007H\u0096\u0001J\t\u0010\u001a\u001a\u00020\tH\u0096\u0001J\t\u0010\u001b\u001a\u00020\u0007H\u0096\u0001J\t\u0010\u001c\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u001d\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u001e\u001a\u00020\u000fH\u0096\u0001J\t\u0010\u001f\u001a\u00020\tH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u0012\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006 "}, d2 = {"Lcom/bytedance/android/openlive/SecAppInfoWrapper;", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "appInfo", "context", "Landroid/content/Context;", "(Lcom/bytedance/android/live/saas/middleware/IAppInfo;Landroid/content/Context;)V", "debugValueByPass", "", "propChannel", "", "propIsBoe", "Ljava/lang/Boolean;", "propIsDebug", "apiHost", "appIcon", "", "appId", "appName", "boeLane", Api.KEY_CHANNEL, "clientKey", "devicesId", "hostAppId", "isBoe", "isDebug", "isPPE", "ppeLane", "runInLiveProcess", "sdkVersion", "updateVersionCode", "versionCode", "versionName", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SecAppInfoWrapper implements IAppInfo {
    private final IAppInfo appInfo;
    private boolean debugValueByPass;
    private String propChannel;
    private Boolean propIsBoe;
    private Boolean propIsDebug;

    public String apiHost() {
        return this.appInfo.apiHost();
    }

    public int appIcon() {
        return this.appInfo.appIcon();
    }

    public int appId() {
        return this.appInfo.appId();
    }

    public String appName() {
        return this.appInfo.appName();
    }

    public String boeLane() {
        return this.appInfo.boeLane();
    }

    public String clientKey() {
        return this.appInfo.clientKey();
    }

    public String devicesId() {
        return this.appInfo.devicesId();
    }

    public String hostAppId() {
        return this.appInfo.hostAppId();
    }

    public boolean isPPE() {
        return this.appInfo.isPPE();
    }

    public String ppeLane() {
        return this.appInfo.ppeLane();
    }

    public boolean runInLiveProcess() {
        return this.appInfo.runInLiveProcess();
    }

    public int sdkVersion() {
        return this.appInfo.sdkVersion();
    }

    public int updateVersionCode() {
        return this.appInfo.updateVersionCode();
    }

    public int versionCode() {
        return this.appInfo.versionCode();
    }

    public String versionName() {
        return this.appInfo.versionName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SecAppInfoWrapper(com.bytedance.android.live.saas.middleware.IAppInfo r5, android.content.Context r6) {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.live.saas.middleware.IAppInfo> r0 = com.bytedance.android.live.saas.middleware.IAppInfo.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.saas.middleware.IAppInfo r5 = (com.bytedance.android.live.saas.middleware.IAppInfo) r5
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r0 = "appInfo"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            r4.<init>()
            r4.appInfo = r5
            java.lang.String r5 = "com.example.livesaasdemo"
            java.lang.String r0 = "com.example.live.zeus.demo"
            java.lang.String r2 = "com.example.live.mira.demo"
            java.lang.String r3 = "com.bytedance.dpdemo"
            java.lang.String[] r5 = new java.lang.String[]{r5, r0, r2, r3}
            java.util.Set r5 = kotlin.collections.SetsKt.setOf(r5)
            java.lang.String r6 = r6.getPackageName()
            boolean r5 = r5.contains(r6)
            r4.debugValueByPass = r5
            java.lang.String r5 = "debug.ttlive.debug.enable"
            java.lang.String r5 = com.bytedance.android.live.core.utils.ar.a(r5)
            r6 = 1
            r0 = 0
            r2 = 0
            if (r5 == 0) goto L6d
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r3 = r5.length()
            if (r3 != 0) goto L56
            r3 = 1
            goto L57
        L56:
            r3 = 0
        L57:
            if (r3 == 0) goto L5a
            r5 = r2
        L5a:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L6d
            boolean r5 = java.lang.Boolean.parseBoolean(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L6e
        L6d:
            r5 = r2
        L6e:
            r4.propIsDebug = r5
            java.lang.String r5 = "debug.ttlive.boe.enable"
            java.lang.String r5 = com.bytedance.android.live.core.utils.ar.a(r5)
            if (r5 == 0) goto L9f
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r3 = r5.length()
            if (r3 != 0) goto L88
            r3 = 1
            goto L89
        L88:
            r3 = 0
        L89:
            if (r3 == 0) goto L8c
            r5 = r2
        L8c:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L9f
            boolean r5 = java.lang.Boolean.parseBoolean(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto La0
        L9f:
            r5 = r2
        La0:
            r4.propIsBoe = r5
            java.lang.String r5 = "debug.ttlive.channel"
            java.lang.String r5 = com.bytedance.android.live.core.utils.ar.a(r5)
            if (r5 == 0) goto Lc7
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r3 = r5.length()
            if (r3 != 0) goto Lb9
            goto Lba
        Lb9:
            r6 = 0
        Lba:
            if (r6 == 0) goto Lbd
            goto Lbe
        Lbd:
            r2 = r5
        Lbe:
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r5, r1)
            r2 = r5
            java.lang.String r2 = (java.lang.String) r2
        Lc7:
            r4.propChannel = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openlive.SecAppInfoWrapper.<init>(com.bytedance.android.live.saas.middleware.IAppInfo, android.content.Context):void");
    }

    public boolean isDebug() {
        Boolean bool = this.propIsDebug;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.debugValueByPass) {
            return this.appInfo.isDebug();
        }
        return false;
    }

    public boolean isBoe() {
        Boolean bool = this.propIsBoe;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.debugValueByPass) {
            return this.appInfo.isBoe();
        }
        return false;
    }

    public String channel() {
        String str = this.propChannel;
        if (str != null) {
            return str;
        }
        if (this.debugValueByPass) {
            return this.appInfo.channel();
        }
        String channel = this.appInfo.channel();
        return l.a(channel, "local_host") ? "host" : channel;
    }
}
