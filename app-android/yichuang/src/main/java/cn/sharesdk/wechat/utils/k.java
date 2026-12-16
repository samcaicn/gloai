package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* compiled from: WechatHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k {
    private Platform a;
    private Platform.ShareParams b;

    /* renamed from: c, reason: collision with root package name */
    private PlatformActionListener f185c;

    /* renamed from: d, reason: collision with root package name */
    private AuthorizeListener f186d;

    /* renamed from: e, reason: collision with root package name */
    private h f187e;

    public k(Platform platform) {
        this.a = platform;
    }

    public void a(AuthorizeListener authorizeListener) {
        this.f186d = authorizeListener;
    }

    public Platform b() {
        return this.a;
    }

    public PlatformActionListener c() {
        return this.f185c;
    }

    public void a(Platform.ShareParams shareParams, PlatformActionListener platformActionListener) {
        this.b = shareParams;
        this.f185c = platformActionListener;
    }

    public void a(h hVar) {
        this.f187e = hVar;
    }

    public void a(WechatResp wechatResp) {
        AuthorizeListener authorizeListener;
        PlatformActionListener platformActionListener;
        PlatformActionListener platformActionListener2;
        int i = wechatResp.g;
        if (i == -4) {
            HashMap hashMap = new HashMap();
            hashMap.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap.put("errStr", wechatResp.h);
            hashMap.put("transaction", wechatResp.i);
            Throwable th = new Throwable(new Hashon().fromHashMap(hashMap));
            if (wechatResp.a() == 1 && (authorizeListener = this.f186d) != null) {
                authorizeListener.onError(th);
                return;
            }
            return;
        }
        if (i == -3) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap2.put("errStr", wechatResp.h);
            hashMap2.put("transaction", wechatResp.i);
            Throwable th2 = new Throwable(new Hashon().fromHashMap(hashMap2));
            int a = wechatResp.a();
            if (a != 1) {
                if (a == 2 && (platformActionListener = this.f185c) != null) {
                    platformActionListener.onError(this.a, 9, th2);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener2 = this.f186d;
            if (authorizeListener2 != null) {
                authorizeListener2.onError(th2);
                return;
            }
            return;
        }
        if (i == -2) {
            int a2 = wechatResp.a();
            if (a2 != 1) {
                if (a2 == 2 && (platformActionListener2 = this.f185c) != null) {
                    platformActionListener2.onCancel(this.a, 9);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener3 = this.f186d;
            if (authorizeListener3 != null) {
                authorizeListener3.onCancel();
                return;
            }
            return;
        }
        if (i != 0) {
            HashMap hashMap3 = new HashMap();
            hashMap3.put("req", wechatResp.getClass().getSimpleName());
            hashMap3.put("errCode", Integer.valueOf(wechatResp.g));
            hashMap3.put("errStr", wechatResp.h);
            hashMap3.put("transaction", wechatResp.i);
            Throwable th3 = new Throwable(new Hashon().fromHashMap(hashMap3));
            PlatformActionListener platformActionListener3 = this.f185c;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this.a, 9, th3);
            }
            AuthorizeListener authorizeListener4 = this.f186d;
            if (authorizeListener4 != null) {
                authorizeListener4.onError(th3);
                return;
            }
            return;
        }
        int a3 = wechatResp.a();
        if (a3 != 1) {
            if (a3 == 2 && this.f185c != null) {
                HashMap<String, Object> hashMap4 = new HashMap<>();
                hashMap4.put("ShareParams", this.b);
                this.f185c.onComplete(this.a, 9, hashMap4);
                return;
            }
            return;
        }
        if (this.f186d != null) {
            Bundle bundle = new Bundle();
            wechatResp.b(bundle);
            this.f187e.a(bundle, this.f186d);
        }
    }

    public Platform.ShareParams a() {
        return this.b;
    }
}
