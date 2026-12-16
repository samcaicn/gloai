package com.tencent.live2.impl;

import android.content.Context;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.sdk.common.LicenseChecker;
import com.tencent.live2.V2TXLiveDef;
import com.tencent.live2.V2TXLivePremier;
import com.tencent.rtmp.TXLiveBase;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a {
    public static final C0026a a = new C0026a();
    private static V2TXLivePremier.V2TXLivePremierObserver b;

    /* renamed from: com.tencent.live2.impl.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LiteavLog.b.values().length];
            a = iArr;
            try {
                iArr[LiteavLog.b.kInfo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LiteavLog.b.kWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LiteavLog.b.kError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LiteavLog.b.kFatal.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.tencent.live2.impl.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class C0026a implements LiteavLog.a {
        public V2TXLivePremier.V2TXLivePremierObserver a;

        @Override // com.tencent.liteav.base.util.LiteavLog.a
        public final void a(LiteavLog.b bVar, String str, String str2) {
            int i = AnonymousClass2.a[bVar.ordinal()];
            int i2 = 4;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = 3;
            } else if (i != 3) {
                i2 = i != 4 ? 0 : 5;
            }
            V2TXLivePremier.V2TXLivePremierObserver v2TXLivePremierObserver = this.a;
            if (v2TXLivePremierObserver != null) {
                v2TXLivePremierObserver.onLog(i2, str2);
            }
        }
    }

    public static String a() {
        return CommonUtil.getSDKVersionStr();
    }

    public static void a(V2TXLivePremier.V2TXLivePremierObserver v2TXLivePremierObserver) {
        b = v2TXLivePremierObserver;
        a.a = v2TXLivePremierObserver;
    }

    public static void a(V2TXLiveDef.V2TXLiveLogConfig v2TXLiveLogConfig) {
        LiteavLog.b bVar;
        if (v2TXLiveLogConfig != null) {
            LiteavLog.nativeSetConsoleLogEnabled(v2TXLiveLogConfig.enableConsole);
            LiteavLog.nativeSetLogToFileEnabled(v2TXLiveLogConfig.enableLogFile);
            String str = v2TXLiveLogConfig.logPath;
            if (str != null) {
                LiteavLog.nativeSetLogFilePath(str);
            }
            int i = v2TXLiveLogConfig.logLevel;
            if (i == 2) {
                bVar = LiteavLog.b.kInfo;
            } else if (i == 3) {
                bVar = LiteavLog.b.kWarning;
            } else if (i == 4) {
                bVar = LiteavLog.b.kError;
            } else if (i == 5) {
                bVar = LiteavLog.b.kFatal;
            } else if (i != 6) {
                bVar = LiteavLog.b.kAll;
            } else {
                bVar = LiteavLog.b.kNone;
            }
            LiteavLog.nativeSetLogLevel(bVar.mNativeValue);
            C0026a c0026a = a;
            boolean z = v2TXLiveLogConfig.enableObserver;
            if (!z) {
                c0026a = null;
            }
            LiteavLog.setCallback(c0026a);
            LiteavLog.nativeSetLogCallbackEnabled(z);
        }
    }

    public static void a(String str) {
        TXLiveBase.setGlobalEnv(str);
    }

    public static void a(Context context, String str, String str2) {
        ContextUtils.initApplicationContext(context.getApplicationContext());
        ContextUtils.setDataDirectorySuffix("liteav");
        LicenseChecker.getInstance().setListener(new LicenseChecker.b() { // from class: com.tencent.live2.impl.a.1
            @Override // com.tencent.liteav.sdk.common.LicenseChecker.b
            public final void a(int i, String str3) {
                V2TXLivePremier.V2TXLivePremierObserver v2TXLivePremierObserver = a.b;
                if (v2TXLivePremierObserver != null) {
                    v2TXLivePremierObserver.onLicenceLoaded(i, str3);
                }
            }
        });
        LicenseChecker.getInstance().setLicense(LicenseChecker.c.LIVE, str, str2);
    }

    public static void a(String str, int i, String str2, String str3) {
        CommonUtil.setSocks5Proxy(str, i, str2, str3);
    }
}
