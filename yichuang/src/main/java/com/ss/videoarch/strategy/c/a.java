package com.ss.videoarch.strategy.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.bytedance.pitaya.api.PTYCustomURLHost;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYPackageFilterCallback;
import com.bytedance.pitaya.api.PTYPyBinderCallback;
import com.bytedance.pitaya.api.PTYSettingsCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: PitayaWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private String f1346e;

    /* renamed from: f, reason: collision with root package name */
    private JSONObject f1347f;

    /* renamed from: g, reason: collision with root package name */
    private String f1348g;
    private String h;
    private String i;
    public Handler a = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private final String f1345d = "PitayaWrapper";
    public long b = 180000;
    public int c = -1;

    public a(JSONObject jSONObject, String str) {
        this.f1346e = "330361";
        this.f1347f = null;
        this.f1348g = "";
        this.h = "";
        this.i = "";
        this.f1347f = jSONObject;
        this.f1346e = str;
        if (jSONObject != null) {
            if (jSONObject.has(MonitorConstants.EXTRA_DEVICE_ID)) {
                this.f1348g = this.f1347f.optString(MonitorConstants.EXTRA_DEVICE_ID);
            }
            if (this.f1347f.has("user_id")) {
                this.h = this.f1347f.optString("user_id");
            }
            if (this.f1347f.has("channel")) {
                this.i = this.f1347f.optString("channel");
            }
        }
    }

    public void a(Handler handler) {
        this.a = handler;
    }

    public void a(Context context, com.ss.videoarch.strategy.a aVar) {
        Handler handler;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.ss.videoarch.strategy.a aVar2 = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
        if (HostSetupWatcher.INSTANCE.isHostSetup()) {
            b(context2, aVar2);
            return;
        }
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener(this, context2, aVar2) { // from class: com.ss.videoarch.strategy.c.a.1
            final /* synthetic */ Context a;
            final /* synthetic */ com.ss.videoarch.strategy.a b;
            final /* synthetic */ a c;

            {
                Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                com.ss.videoarch.strategy.a aVar3 = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                this.b = aVar3;
            }
        });
        if (this.c != 1 || (handler = this.a) == null) {
            return;
        }
        handler.sendEmptyMessageDelayed(1026, this.b);
    }

    public boolean a() {
        return PitayaCoreFactory.getCore(this.f1346e).isReady();
    }

    private void b(Context context, com.ss.videoarch.strategy.a aVar) {
        PitayaCoreFactory.getCore(this.f1346e).setup((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), new PTYSetupInfo(this.f1346e, "1.4.46.3", this.i, new PTYDIDCallback() { // from class: com.ss.videoarch.strategy.c.a.2
        }, new PTYUIDCallback() { // from class: com.ss.videoarch.strategy.c.a.3
        }, (PTYPackageFilterCallback) null, new PTYSettingsCallback(this, (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite")) { // from class: com.ss.videoarch.strategy.c.a.4
            final /* synthetic */ com.ss.videoarch.strategy.a a;
            final /* synthetic */ a b;

            {
                com.ss.videoarch.strategy.a aVar2 = (com.ss.videoarch.strategy.a) ZeusTransformUtils.wrapperContextForParams(r4, com.ss.videoarch.strategy.a_.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = aVar2;
            }
        }, 2, true, (String) null, 2, (PTYPyBinderCallback) null, false, false, (PTYCustomURLHost) null), new PTYSetupCallback() { // from class: com.ss.videoarch.strategy.c.a.5
        });
    }

    public void a(String str, JSONObject jSONObject, PTYTaskResultCallback pTYTaskResultCallback) {
        PTYTaskResultCallback pTYTaskResultCallback2 = (PTYTaskResultCallback) ZeusTransformUtils.wrapperContextForParams(pTYTaskResultCallback, PTYTaskResultCallback.class, "com.byted.broadcast.lite");
        if (a()) {
            PitayaCoreFactory.getCore(this.f1346e).runTask(str, new PTYTaskData(jSONObject), new PTYTaskConfig(true, (String) null, -1.0f), pTYTaskResultCallback2);
        } else {
            Log.e("PitayaWrapper", "pty not initialized");
        }
    }
}
