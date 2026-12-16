package cn.sharesdk.framework.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.e;
import cn.sharesdk.framework.a.b.g;
import cn.sharesdk.framework.a.b.j;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.f;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.SHARESDK;
import com.mob.commons.authorize.DeviceAuthorizer;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.FileLocker;
import java.io.File;
import java.util.Calendar;

/* compiled from: StatisticsLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d extends f {
    private static d b;

    /* renamed from: d, reason: collision with root package name */
    private Handler f116d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f117e;

    /* renamed from: f, reason: collision with root package name */
    private long f118f;
    private File g;

    /* renamed from: c, reason: collision with root package name */
    private a f115c = a.a();
    private FileLocker h = new FileLocker();

    private d() {
        File file = new File(MobSDK.getContext().getFilesDir(), ".statistics");
        this.g = file;
        if (file.exists()) {
            return;
        }
        try {
            this.g.createNewFile();
        } catch (Exception e2) {
            SSDKLog.b().a(e2);
        }
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            if (b == null) {
                b = new d();
            }
            dVar = b;
        }
        return dVar;
    }

    public void b(e eVar) {
        try {
            if (MobSDK.isMob() && this.f117e) {
                a(eVar, new ShareSDKCallback<e>() { // from class: cn.sharesdk.framework.a.d.4
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onCallback(e eVar2) {
                        if (eVar2.g()) {
                            Message message = new Message();
                            message.what = 3;
                            message.obj = eVar2;
                            try {
                                d.this.a.sendMessage(message);
                                return;
                            } catch (Throwable th) {
                                SSDKLog.b().a(th);
                                return;
                            }
                        }
                        SSDKLog.b().a("Drop event: " + eVar2.toString(), new Object[0]);
                    }
                });
            }
        } catch (Throwable th) {
            SSDKLog.b().a("logStart " + th, new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    public void c(Message message) {
        if (this.f117e) {
            long currentTimeMillis = System.currentTimeMillis() - this.f118f;
            g gVar = new g();
            gVar.a = currentTimeMillis;
            a(gVar);
            this.f117e = false;
            try {
                this.f116d.sendEmptyMessage(1);
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
            b = null;
            this.a.getLooper().quit();
        }
    }

    public void a(Handler handler) {
        this.f116d = handler;
    }

    @Override // cn.sharesdk.framework.utils.f
    public void a(Message message) {
        if (this.f117e) {
            return;
        }
        this.f117e = true;
        try {
            this.h.setLockFile(this.g.getAbsolutePath());
            if (this.h.lock(false)) {
                new Thread(new Runnable() { // from class: cn.sharesdk.framework.a.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.f115c.a(DeviceAuthorizer.authorize(new SHARESDK()));
                        } catch (Exception e2) {
                            SSDKLog.b().a(e2);
                        }
                    }
                }).start();
                this.f115c.a(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.a.d.2
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onCallback(Boolean bool) {
                        if (bool == null || !bool.booleanValue()) {
                            return;
                        }
                        d.this.f115c.a(d.this.a);
                    }
                });
            }
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    public void b(Message message) {
        int i = message.what;
        if (i == 2) {
            try {
                DH.requester(MobSDK.getContext()).getNetworkType().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.d.6
                    public void onResponse(DH.DHResponse dHResponse) {
                        String networkType = dHResponse.getNetworkType();
                        if ("none".equals(networkType) || TextUtils.isEmpty(networkType)) {
                            return;
                        }
                        d.this.f115c.b();
                    }
                });
                return;
            } catch (Throwable th) {
                SSDKLog.b().a(th);
                return;
            }
        }
        if (i == 3) {
            Object obj = message.obj;
            if (obj != null) {
                c((e) obj);
                this.a.removeMessages(2);
                this.a.sendEmptyMessageDelayed(2, 2000L);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        long longValue = cn.sharesdk.framework.a.a.e.a().h().longValue();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(longValue);
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        if (i2 == i5 && i3 == i6 && i4 == i7) {
            return;
        }
        this.f115c.a(this.a);
    }

    private void c(e eVar) {
        try {
            try {
                boolean b2 = b();
                if (((eVar instanceof j) || (eVar instanceof cn.sharesdk.framework.a.b.d)) && !b2) {
                    SSDKLog.b().b("SH AU LOG FALSE");
                    return;
                }
            } catch (Throwable th) {
                SSDKLog.b().a(th);
            }
            this.f115c.a(eVar);
            eVar.h();
        } catch (Throwable th2) {
            SSDKLog.b().a(th2);
            SSDKLog.b().a(eVar.toString(), new Object[0]);
        }
    }

    public void a(final e eVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: cn.sharesdk.framework.a.d.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    d.this.b(eVar);
                }
            }.start();
        } else {
            b(eVar);
        }
    }

    private void a(final e eVar, final ShareSDKCallback<e> shareSDKCallback) {
        DH.requester(MobSDK.getContext()).getDeviceData().getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.a.d.5
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    eVar.f98f = DeviceAuthorizer.authorize(new SHARESDK());
                    eVar.g = DH.SyncMtd.getPackageName();
                    eVar.h = DH.SyncMtd.getAppVersion();
                    eVar.i = String.valueOf(ShareSDK.SDK_VERSION_CODE);
                    eVar.j = DH.SyncMtd.getPlatformCode();
                    eVar.k = dHResponse.getDetailNetworkTypeForStatic();
                    if (TextUtils.isEmpty(MobSDK.getAppkey())) {
                        SSDKLog.b().b("ShareSDKCore", "Your appKey of ShareSDK is null , this will cause its data won't be count!");
                    } else if (!"cn.sharesdk.demo".equals(eVar.g) && ("api20".equals(MobSDK.getAppkey()) || "androidv1101".equals(MobSDK.getAppkey()))) {
                        SSDKLog.b().b("ShareSDKCore", "Your app is using the appkey of ShareSDK Demo, this will cause its data won't be count!");
                    }
                    eVar.l = dHResponse.getDeviceData();
                    shareSDKCallback.onCallback(eVar);
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }
        });
    }

    private boolean b() {
        try {
            boolean isSocietyPlatformDataEnable = CSCenter.getInstance().isSocietyPlatformDataEnable();
            SSDKLog.b().a("platformDataEnable:" + isSocietyPlatformDataEnable, new Object[0]);
            return isSocietyPlatformDataEnable;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return true;
        }
    }
}
