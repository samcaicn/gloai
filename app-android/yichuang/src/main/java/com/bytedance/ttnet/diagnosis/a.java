package com.bytedance.ttnet.diagnosis;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.cronet.diagnosis.ICronetDiagnosisRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a implements IDiagnosisRequest {
    private IDiagnosisCallback a;
    private int b;
    private List<String> c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private String h;
    private ICronetDiagnosisRequest.Callback i;
    private ICronetDiagnosisRequest j;

    /* renamed from: com.bytedance.ttnet.diagnosis.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class C0107a implements ICronetDiagnosisRequest.Callback {
        C0107a() {
        }

        @Override // com.bytedance.frameworks.baselib.network.http.cronet.diagnosis.ICronetDiagnosisRequest.Callback
        public void onNetDiagnosisRequestComplete(String str) {
            if (a.this.a != null) {
                a.this.a.onDiagnosisComplete(str);
            }
        }
    }

    public a(int i, List<String> list, int i2, int i3) throws Exception {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = new C0107a();
        this.f = false;
        this.g = false;
        this.b = i;
        this.c = list2;
        this.d = i2;
        this.e = i3;
        a();
    }

    private Class<?> a(String str) {
        try {
            return ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a() throws Exception {
        if (this.j == null) {
            Class<?> a = a("org.chromium.diagnosis.CronetDiagnosisRequestImpl");
            if (a == null) {
                throw new ClassNotFoundException("org.chromium.diagnosis.CronetDiagnosisRequestImpl class not found");
            }
            Class<?> cls = Integer.TYPE;
            Object newInstance = a.getDeclaredConstructor(ICronetDiagnosisRequest.Callback.class, cls, List.class, cls, cls).newInstance(this.i, Integer.valueOf(this.b), this.c, Integer.valueOf(this.d), Integer.valueOf(this.e));
            if (ZeusTransformUtils.instanceOf(newInstance, ICronetDiagnosisRequest.class)) {
                this.j = (ICronetDiagnosisRequest) ZeusTransformUtils.preCheckCast(newInstance, ICronetDiagnosisRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public void cancel() {
        synchronized (this) {
            if (this.f && !this.g) {
                this.j.cancel();
                this.g = true;
            }
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public void doExtraCommand(String str, String str2) {
        synchronized (this) {
            if (this.f) {
                this.j.doExtraCommand(str, str2);
            }
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public void setUserExtraInfo(String str) {
        synchronized (this) {
            this.h = str;
            doExtraCommand("extra_info", str);
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public void start(IDiagnosisCallback iDiagnosisCallback) {
        IDiagnosisCallback iDiagnosisCallback2 = (IDiagnosisCallback) ZeusTransformUtils.wrapperContextForParams(iDiagnosisCallback, IDiagnosisCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            if (this.f) {
                return;
            }
            this.a = iDiagnosisCallback2;
            this.j.start();
            this.f = true;
            String str = this.h;
            if (str != null && !str.isEmpty()) {
                doExtraCommand("extra_info", this.h);
            }
        }
    }
}
