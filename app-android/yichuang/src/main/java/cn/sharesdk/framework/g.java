package cn.sharesdk.framework;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import cn.sharesdk.framework.AgreementDialog;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ProvicyCanContinue;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.mob.MobSDK;
import com.mob.commons.ForbThrowable;
import com.mob.commons.dialog.PolicyThrowable;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.ResHelper;
import java.util.HashMap;

/* compiled from: PlatformImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {
    private Platform a;
    private PlatformDb b;

    /* renamed from: c, reason: collision with root package name */
    private e f133c;

    /* renamed from: d, reason: collision with root package name */
    private int f134d;

    /* renamed from: e, reason: collision with root package name */
    private int f135e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f136f;
    private boolean g = true;
    private boolean h;

    public g(Platform platform) {
        this.a = platform;
        String name = platform.getName();
        this.b = new PlatformDb(name, platform.getVersion());
        a(name);
        this.f133c = new e();
        c.a();
    }

    private String b(int i) {
        if (i == 1) {
            return "ACTION_AUTHORIZING";
        }
        if (i == 2) {
            return "ACTION_GETTING_FRIEND_LIST";
        }
        switch (i) {
            case 5:
                return "ACTION_SENDING_DIRECT_MESSAGE";
            case 6:
                return "ACTION_FOLLOWING_USER";
            case 7:
                return "ACTION_TIMELINE";
            case 8:
                return "ACTION_USER_INFOR";
            case 9:
                return "ACTION_SHARE";
            case 10:
                return "ACTION_GETTING_BILATERAL_LIST";
            case 11:
                return "ACTION_GETTING_FOLLOWER_LIST";
            default:
                return "ACTION_CUSTOMER";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        if (ShareSDK.b()) {
            String a = a(this.a.getPlatformId(), "covert_url", (String) null);
            if (a != null) {
                a.trim();
            }
            this.g = !"false".equals(a);
            this.a.setNetworkDevinfo();
            return true;
        }
        try {
            ShareSDK.a(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.g.1
                @Override // cn.sharesdk.framework.ShareSDKCallback
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onCallback(Boolean bool) {
                    if (bool.booleanValue()) {
                        g gVar = g.this;
                        String a2 = gVar.a(gVar.a.getPlatformId(), "covert_url", (String) null);
                        if (a2 != null) {
                            a2 = a2.trim();
                        }
                        g.this.g = !"false".equals(a2);
                        g.this.a.setNetworkDevinfo();
                    }
                }
            });
            return false;
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            return false;
        }
    }

    private String k() {
        StringBuilder sb = new StringBuilder();
        try {
            if ("TencentWeibo".equals(this.a.getName())) {
                SSDKLog.b().c("user id %s ==>>", g().getUserName());
                sb.append(Data.urlEncode(g().getUserName(), "utf-8"));
            } else {
                sb.append(Data.urlEncode(g().getUserId(), "utf-8"));
            }
            sb.append("|");
            sb.append(Data.urlEncode(g().get("secretType"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("gender"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("birthday"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("educationJSONArrayStr"), "utf-8"));
            sb.append("|");
            sb.append(Data.urlEncode(g().get("workJSONArrayStr"), "utf-8"));
        } catch (Throwable th) {
            SSDKLog.b().b(th);
        }
        return sb.toString();
    }

    public boolean d() {
        return this.b.isValid();
    }

    public boolean e() {
        return this.f136f;
    }

    public boolean f() {
        return this.h;
    }

    public PlatformDb g() {
        return this.b;
    }

    public void h() {
        this.b.removeAccount();
    }

    public PlatformActionListener i() {
        return this.f133c;
    }

    public PlatformActionListener c() {
        return this.f133c.a();
    }

    public String d(String str) {
        return ShareSDK.a(str);
    }

    public int b() {
        return this.f135e;
    }

    public void c(final int i, final Object obj) {
        new Thread(a(i)) { // from class: cn.sharesdk.framework.g.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (!MobSDK.isForb() && a.a()) {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth == 1 || isAuth == 2) {
                                g.this.j();
                                SSDKLog.b().a("The user is using the privacy version without a popup newThreadJob 001");
                            }
                        } catch (Throwable th) {
                            g.this.j();
                            SSDKLog.b().a("The user is using the version before going to the second pop-up box newThreadJob 001 " + th);
                        }
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a("newThreadJob  " + th2);
                }
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.g.6
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        g gVar = g.this;
                        gVar.a(gVar.f133c, i);
                        return;
                    }
                    try {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth != 1 && isAuth != 2) {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, i, new PolicyThrowable());
                                }
                            } else if (a.a()) {
                                if (g.this.a.checkAuthorize(i, obj)) {
                                    g.this.b(i, obj);
                                    SSDKLog.b().a("The user is using the privacy version without a popup newThreadJob 002");
                                }
                            } else {
                                g gVar2 = g.this;
                                gVar2.b(gVar2.f133c, i);
                            }
                        } catch (Throwable th) {
                            if (a.a()) {
                                if (g.this.a.checkAuthorize(i, obj)) {
                                    g.this.b(i, obj);
                                }
                            } else {
                                g gVar3 = g.this;
                                gVar3.b(gVar3.f133c, i);
                            }
                            SSDKLog.b().a("The user is using the non-privacy version newThreadJob 002 " + th);
                        }
                    } catch (Throwable unused) {
                        ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.g.6.1
                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onContinue() {
                                if (a.a()) {
                                    Platform platform = g.this.a;
                                    AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                    if (platform.checkAuthorize(i, obj)) {
                                        AnonymousClass6 anonymousClass62 = AnonymousClass6.this;
                                        g.this.b(i, obj);
                                    }
                                } else {
                                    g gVar4 = g.this;
                                    gVar4.b(gVar4.f133c, i);
                                }
                                SSDKLog.b().a("The user is using the framed privacy version newThreadJob 002");
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onError(Throwable th2) {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, i, th2);
                                }
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onStop() {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, i, new PolicyThrowable());
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a("new Thread(getThreadName(action)) " + th2, new Object[0]);
                }
            }
        }.start();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00bd -> B:22:0x012d). Please report as a decompilation issue!!! */
    public void b(int i, Object obj) {
        if (i == 1) {
            e eVar = this.f133c;
            if (eVar != null) {
                eVar.onComplete(this.a, 1, null);
                return;
            }
            return;
        }
        if (i != 2) {
            switch (i) {
                case 6:
                    this.a.follow((String) obj);
                    return;
                case 7:
                    Object[] objArr = (Object[]) obj;
                    this.a.timeline(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), (String) objArr[2]);
                    return;
                case 8:
                    this.a.userInfor(obj != null ? (String) obj : null);
                    return;
                case 9:
                    final Platform.ShareParams shareParams = (Platform.ShareParams) obj;
                    e eVar2 = this.f133c;
                    if (eVar2 instanceof e) {
                        eVar2.a(this.a, shareParams);
                    }
                    try {
                        if (shareParams.getLoopshareCustomParams().size() > 0 && shareParams.getLoopshareCustomParams() != null) {
                            if (this.a.getName().equals("QQ")) {
                                if (!TextUtils.isEmpty(shareParams.getTitleUrl())) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.g.3
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th) {
                                            if (g.this.f133c != null) {
                                                g.this.f133c.onError(g.this.a, 9, th);
                                            }
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj2) {
                                            if (!TextUtils.isEmpty(Uri.parse(shareParams.getTitleUrl()).getEncodedQuery())) {
                                                shareParams.setTitleUrl(shareParams.getTitleUrl() + "&mobid=" + obj2);
                                            } else {
                                                shareParams.setTitleUrl(shareParams.getTitleUrl() + "?mobid=" + obj2);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.g.3.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    g.this.a.doShare(shareParams);
                                                }
                                            }.start();
                                        }
                                    });
                                } else if (this.f133c != null) {
                                    this.f133c.onError(this.a, 9, new Throwable("TitleUrl cannot be empty if setLoopshareCustomParams is used in QQ"));
                                }
                            } else if (!TextUtils.isEmpty(shareParams.getUrl())) {
                                if (this.f133c != null) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.g.4
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th) {
                                            if (g.this.f133c != null) {
                                                g.this.f133c.onError(g.this.a, 9, th);
                                            }
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj2) {
                                            if (!TextUtils.isEmpty(Uri.parse(shareParams.getUrl()).getEncodedQuery())) {
                                                shareParams.setUrl(shareParams.getUrl() + "&mobid=" + obj2);
                                            } else {
                                                shareParams.setUrl(shareParams.getUrl() + "?mobid=" + obj2);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.g.4.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    g.this.a.doShare(shareParams);
                                                }
                                            }.start();
                                        }
                                    });
                                }
                            } else if (this.f133c != null) {
                                this.f133c.onError(this.a, 9, new Throwable("SetUrl cannot be empty if setLoopshareCustomParams is used"));
                            }
                        } else {
                            this.a.doShare(shareParams);
                        }
                    } catch (Throwable th) {
                        SSDKLog.b().a("PlatformImpl platform.doshare() " + th, new Object[0]);
                    }
                    return;
                default:
                    Object[] objArr2 = (Object[]) obj;
                    this.a.doCustomerProtocol(String.valueOf(objArr2[0]), String.valueOf(objArr2[1]), i, (HashMap) objArr2[2], (HashMap) objArr2[3]);
                    return;
            }
        }
        Object[] objArr3 = (Object[]) obj;
        this.a.getFriendList(((Integer) objArr3[0]).intValue(), ((Integer) objArr3[1]).intValue(), (String) objArr3[2]);
    }

    public void a(String str) {
        try {
            this.f134d = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "Id")).trim());
        } catch (Throwable unused) {
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog.b().a(this.a.getName() + " failed to parse Id, this will cause method getId() always returens 0", new Object[0]);
            }
        }
        try {
            this.f135e = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "SortId")).trim());
        } catch (Throwable unused2) {
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog.b().a(this.a.getName() + " failed to parse SortId, this won't cause any problem, don't worry", new Object[0]);
            }
        }
        String devinfo = ShareSDK.getDevinfo(str, "Enable");
        if (devinfo == null) {
            this.h = true;
            if (!(this.a instanceof CustomPlatform)) {
                SSDKLog.b().a(this.a.getName() + " failed to parse Enable, this will cause platform always be enable", new Object[0]);
            }
        } else {
            this.h = "true".equals(devinfo.trim());
        }
        this.a.initDevInfo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Platform.ShareParams shareParams) {
        try {
            if (shareParams == null) {
                e eVar = this.f133c;
                if (eVar != null) {
                    eVar.onError(this.a, 9, new NullPointerException());
                    return;
                }
                return;
            }
            try {
                if (!shareParams.getOpenCustomEven()) {
                    ShareSDK.logDemoEvent(3, this.a);
                }
            } catch (Throwable unused) {
            }
            c(9, shareParams);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    public void c(String str) {
        c(8, str);
    }

    public int a() {
        return this.f134d;
    }

    public void a(PlatformActionListener platformActionListener) {
        this.f133c.a(platformActionListener);
    }

    public void a(boolean z) {
        this.f136f = z;
    }

    private String a(int i) {
        return "ShareSDK_" + this.a.getName() + "_" + b(i);
    }

    public String a(int i, String str, String str2) {
        String a = ShareSDK.a(i, str);
        if (!TextUtils.isEmpty(a) && !"null".equals(a)) {
            return a;
        }
        Platform platform = this.a;
        return platform.getDevinfo(platform.getName(), str2);
    }

    public void a(int i, Object obj) {
        this.f133c.a(this.a, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, int i) {
        if (eVar != null) {
            eVar.onError(this.a, i, new ForbThrowable());
        }
    }

    public void a(final Platform.ShareParams shareParams) {
        if (shareParams == null) {
            e eVar = this.f133c;
            if (eVar != null) {
                eVar.onError(this.a, 9, new NullPointerException());
                return;
            }
            return;
        }
        new Thread(a(1)) { // from class: cn.sharesdk.framework.g.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    g.this.a.subscribeAuth(shareParams);
                    SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, "subscribeAuth start on PlatformImpl");
                } catch (Throwable th) {
                    SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, " subscribeAuth catch " + th);
                }
            }
        }.start();
    }

    public void a(final String[] strArr) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.a.a.e.a().i("no_use_gpp")) {
                if (!cn.sharesdk.framework.a.a.e.a().i("gpp_ver_sent")) {
                    AgreementDialog agreementDialog = new AgreementDialog();
                    agreementDialog.setShareParam(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.g.8
                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void consent() {
                            cn.sharesdk.framework.a.a.e.a().a(true);
                            g.this.b(strArr);
                        }

                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void refuse() {
                            if (g.this.f133c != null) {
                                g.this.f133c.onError(g.this.a, 21, null);
                            }
                        }
                    });
                    agreementDialog.show(MobSDK.getContext(), (Intent) null);
                } else {
                    b(strArr);
                }
            } else {
                b(strArr);
            }
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            b(strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(e eVar, int i) {
        if (eVar != null) {
            eVar.onError(this.a, i, new Throwable("'appkey' is illegal"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String[] strArr) {
        new Thread(a(1)) { // from class: cn.sharesdk.framework.g.9
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (!MobSDK.isForb() && a.a()) {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth == 1 || isAuth == 2) {
                                g.this.j();
                                SSDKLog.b().a("The user is using the privacy version without a popup authorize 001");
                            }
                        } catch (Throwable th) {
                            g.this.j();
                            SSDKLog.b().a("The user is using the version before going to the second pop-up box authorize 001 " + th);
                        }
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a("authorize(final String[] permissions) " + th2, new Object[0]);
                }
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.g.10
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        g gVar = g.this;
                        gVar.a(gVar.f133c, 1);
                        return;
                    }
                    try {
                        try {
                            int isAuth = MobSDK.isAuth();
                            if (isAuth != 1 && isAuth != 2) {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, 1, new PolicyThrowable());
                                }
                            } else if (a.a()) {
                                g.this.a.doAuthorize(strArr);
                            } else {
                                g gVar2 = g.this;
                                gVar2.b(gVar2.f133c, 1);
                            }
                        } catch (Throwable th) {
                            if (a.a()) {
                                g.this.a.doAuthorize(strArr);
                            } else {
                                g gVar3 = g.this;
                                gVar3.b(gVar3.f133c, 1);
                            }
                            SSDKLog.b().a("The user is using the non-privacy version authorize 002 " + th);
                        }
                    } catch (Throwable unused) {
                        ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.g.10.1
                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onContinue() {
                                if (a.a()) {
                                    g.this.a.doAuthorize(strArr);
                                } else {
                                    g gVar4 = g.this;
                                    gVar4.b(gVar4.f133c, 1);
                                }
                                SSDKLog.b().a("The user is using the privacy version with a pop-up box authorize 002");
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onError(Throwable th2) {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, 1, new PolicyThrowable());
                                }
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onStop() {
                                if (g.this.f133c != null) {
                                    g.this.f133c.onError(g.this.a, 1, new PolicyThrowable());
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a("new Thread Platform.ACTION_AUTHORIZING " + th2, new Object[0]);
                }
            }
        }.start();
    }

    public void b(final Platform.ShareParams shareParams) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.a.a.e.a().i("no_use_gpp")) {
                if (!cn.sharesdk.framework.a.a.e.a().i("gpp_ver_sent")) {
                    AgreementDialog agreementDialog = new AgreementDialog();
                    agreementDialog.setShareParam(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.g.2
                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void consent() {
                            cn.sharesdk.framework.a.a.e.a().a(true);
                            g.this.c(shareParams);
                        }

                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void refuse() {
                            if (g.this.f133c != null) {
                                g.this.f133c.onError(g.this.a, 21, new Throwable("The user rejected the request to read the applist"));
                            }
                        }
                    });
                    agreementDialog.show(MobSDK.getContext(), (Intent) null);
                    return;
                }
                c(shareParams);
                return;
            }
            c(shareParams);
        } catch (Throwable unused) {
            c(shareParams);
        }
    }

    public void a(String str, int i, int i2) {
        c(7, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    public void a(int i, int i2, String str) {
        c(2, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    public void a(String str, String str2, short s, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) {
        c(s | Platform.ACTION_CUSTOMER, new Object[]{str, str2, hashMap, hashMap2});
    }

    public void a(String str, boolean z, ShareSDKCallback<String> shareSDKCallback) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(str);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(str);
                return;
            }
            return;
        }
        ShareSDK.a(str, z, this.a.getPlatformId(), k(), shareSDKCallback);
        SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
    }

    public void b(String str) {
        c(6, str);
    }

    public String a(Bitmap bitmap) {
        return ShareSDK.a(bitmap);
    }

    public String a(String str, boolean z, HashMap<String, String> hashMap) {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
            return str;
        }
        String a = cn.sharesdk.framework.a.a.a().a(str, this.a.getPlatformId(), z, k(), hashMap);
        SSDKLog.b().b("getShortLintk use time: " + (System.currentTimeMillis() - currentTimeMillis));
        return a;
    }
}
