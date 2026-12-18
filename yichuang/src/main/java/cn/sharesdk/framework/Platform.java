package cn.sharesdk.framework;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.a_.b_.j;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import cn.sharesdk.onekeyshare.BuildConfig;
import cn.sharesdk.wechat.friends.Wechat;
import com.mob.MobSDK;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.UIHandler;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class Platform {
    public static final int ACTION_AUTHORIZING = 1;
    public static final int ACTION_CUSTOMER = 655360;
    public static final int ACTION_FOLLOWING_USER = 6;
    public static final int ACTION_GETTING_BILATERAL_LIST = 10;
    public static final int ACTION_GETTING_FOLLOWER_LIST = 11;
    public static final int ACTION_GETTING_FRIEND_LIST = 2;
    public static final int ACTION_SENDING_DIRECT_MESSAGE = 5;
    public static final int ACTION_SHARE = 9;
    public static final int ACTION_TIMELINE = 7;
    public static final int ACTION_USER_INFOR = 8;
    public static final int CUSTOMER_ACTION_MASK = 65535;
    public static final int DY_MIXFILE = 23;
    public static final int GGP_REFUSE = 21;
    public static final int INSTAGRAM_FRIEND = 13;
    public static final int KAKAO_COMMERCE_TEMPLATE = 18;
    public static final int KAKAO_CUSTOM_TEMPLATE = 20;
    public static final int KAKAO_FEED_TEMPLATE = 16;
    public static final int KAKAO_TEXT_TEMPLATE = 19;
    public static final int KAKAO_URL_TEMPLATE = 17;
    public static final int OPEN_QQMINIPROGRAM = 22;
    public static final int OPEN_WXMINIPROGRAM = 12;
    public static final int QQ_MINI_PROGRAM = 15;
    public static final int SHARE_APPS = 7;
    public static final int SHARE_DYIM_IMG = 24;
    public static final int SHARE_DYIM_WEBPAGE = 25;
    public static final int SHARE_EMOJI = 9;
    public static final int SHARE_FILE = 8;
    public static final int SHARE_IMAGE = 2;
    public static final int SHARE_LINKCARD = 14;
    public static final int SHARE_MUSIC = 5;
    public static final int SHARE_TEXT = 1;
    public static final int SHARE_VIDEO = 6;
    public static final int SHARE_WEBPAGE = 4;
    public static final int SHARE_WXMINIPROGRAM = 11;
    public static final int SHARE_ZHIFUBAO = 10;

    /* renamed from: c, reason: collision with root package name */
    private static Platform f67c;
    private g a;
    private final Object b = new Object();
    public final PlatformDb db;
    public volatile boolean isClientValid;
    public PlatformActionListener listener;
    public boolean needAuthCode;
    public String pkgName;
    public final PlatformActionListener uIListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class ShareParams extends InnerShareParams {
        public ShareParams() {
        }

        public ShareParams(HashMap<String, Object> hashMap) {
            super(hashMap);
        }

        public ShareParams(String str) {
            super(str);
        }
    }

    public Platform() {
        g gVar = new g(this);
        this.a = gVar;
        this.db = gVar.g();
        this.listener = this.a.i();
        this.uIListener = new PlatformActionListener() { // from class: cn.sharesdk.framework.Platform.1
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(final Platform platform, final int i) {
                if (Platform.this.listener == null) {
                    return;
                }
                try {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        Platform.this.listener.onCancel(platform, i);
                    } else {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.sharesdk.framework.Platform.1.3
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                Platform.this.listener.onCancel(platform, i);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(final Platform platform, final int i, final HashMap<String, Object> hashMap) {
                if (Platform.this.listener == null) {
                    return;
                }
                try {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        Platform.this.listener.onComplete(platform, i, hashMap);
                    } else {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.sharesdk.framework.Platform.1.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                Platform.this.listener.onComplete(platform, i, hashMap);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(final Platform platform, final int i, final Throwable th) {
                if (Platform.this.listener == null) {
                    return;
                }
                try {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        Platform.this.listener.onError(platform, i, th);
                    } else {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.sharesdk.framework.Platform.1.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                Platform.this.listener.onError(platform, i, th);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().a(th2);
                }
            }
        };
    }

    public static Platform getDefaultPlatform() {
        if (f67c == null) {
            f67c = new Platform() { // from class: cn.sharesdk.framework.Platform.9
                public final Throwable a = new Throwable("Privacy policy is not accepted Use default platform");

                @Override // cn.sharesdk.framework.Platform
                public boolean checkAuthorize(int i, Object obj) {
                    return true;
                }

                @Override // cn.sharesdk.framework.Platform
                public void doAuthorize(String[] strArr) {
                    PlatformActionListener platformActionListener = this.listener;
                    if (platformActionListener != null) {
                        platformActionListener.onError(this, 1, this.a);
                    }
                }

                @Override // cn.sharesdk.framework.Platform
                public void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) {
                }

                @Override // cn.sharesdk.framework.Platform
                public void doShare(ShareParams shareParams) {
                    PlatformActionListener platformActionListener = this.listener;
                    if (platformActionListener != null) {
                        platformActionListener.onError(this, 9, this.a);
                    }
                }

                @Override // cn.sharesdk.framework.Platform
                public HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> hashMap) {
                    return null;
                }

                @Override // cn.sharesdk.framework.Platform
                public j.a filterShareContent(ShareParams shareParams, HashMap<String, Object> hashMap) {
                    return null;
                }

                @Override // cn.sharesdk.framework.Platform
                public void follow(String str) {
                }

                @Override // cn.sharesdk.framework.Platform
                public HashMap<String, Object> getBilaterals(int i, int i2, String str) {
                    return null;
                }

                @Override // cn.sharesdk.framework.Platform
                public HashMap<String, Object> getFollowers(int i, int i2, String str) {
                    return null;
                }

                @Override // cn.sharesdk.framework.Platform
                public HashMap<String, Object> getFollowings(int i, int i2, String str) {
                    return null;
                }

                @Override // cn.sharesdk.framework.Platform
                public void getFriendList(int i, int i2, String str) {
                }

                @Override // cn.sharesdk.framework.Platform
                public String getName() {
                    return "default";
                }

                @Override // cn.sharesdk.framework.Platform
                public int getPlatformId() {
                    return -1;
                }

                @Override // cn.sharesdk.framework.Platform
                public int getVersion() {
                    return -1;
                }

                @Override // cn.sharesdk.framework.Platform
                public boolean hasShareCallback() {
                    return false;
                }

                @Override // cn.sharesdk.framework.Platform
                public void initDevInfo(String str) {
                }

                @Override // cn.sharesdk.framework.Platform
                public void setNetworkDevinfo() {
                }

                @Override // cn.sharesdk.framework.Platform
                public void timeline(int i, int i2, String str) {
                }

                @Override // cn.sharesdk.framework.Platform
                public void userInfor(String str) {
                    PlatformActionListener platformActionListener = this.listener;
                    if (platformActionListener != null) {
                        platformActionListener.onError(this, 8, this.a);
                    }
                }
            };
        }
        return f67c;
    }

    public void SSOSetting(boolean z) {
        this.a.a(z);
    }

    public void afterRegister(int i, Object obj) {
        this.a.b(i, obj);
    }

    public void authorize() {
        authorize(null);
    }

    public abstract boolean checkAuthorize(int i, Object obj);

    public void copyDevinfo(String str, String str2) {
        ShareSDK.a(str, str2);
    }

    public void copyNetworkDevinfo(int i, int i2) {
        ShareSDK.a(i, i2);
    }

    public void customerProtocol(String str, String str2, short s, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) {
        this.a.a(str, str2, s, hashMap, hashMap2);
    }

    public abstract void doAuthorize(String[] strArr);

    public abstract void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2);

    public abstract void doShare(ShareParams shareParams);

    public abstract HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> hashMap);

    public abstract j.a filterShareContent(ShareParams shareParams, HashMap<String, Object> hashMap);

    public String filterShareContent(ShareParams shareParams) {
        return null;
    }

    public abstract void follow(String str);

    public void followFriend(String str) {
        this.a.b(str);
    }

    public abstract HashMap<String, Object> getBilaterals(int i, int i2, String str);

    public PlatformDb getDb() {
        return this.db;
    }

    public String getDevinfo(String str) {
        return getDevinfo(getName(), str);
    }

    public abstract HashMap<String, Object> getFollowers(int i, int i2, String str);

    public abstract HashMap<String, Object> getFollowings(int i, int i2, String str);

    public abstract void getFriendList(int i, int i2, String str);

    public int getId() {
        return this.a.a();
    }

    public abstract String getName();

    public String getNetworkDevinfo(String str, String str2) {
        return getNetworkDevinfo(getPlatformId(), str, str2);
    }

    public PlatformActionListener getPlatformActionListener() {
        return this.a.c();
    }

    public abstract int getPlatformId();

    public void getShortLintk(String str, boolean z, ShareSDKCallback<String> shareSDKCallback) {
        this.a.a(str, z, shareSDKCallback);
    }

    public int getSortId() {
        return this.a.b();
    }

    public void getTimeLine(String str, int i, int i2) {
        this.a.a(str, i, i2);
    }

    public abstract int getVersion();

    public abstract boolean hasShareCallback();

    public abstract void initDevInfo(String str);

    public void innerAuthorize(int i, Object obj) {
        this.a.a(i, obj);
    }

    public void innerShowUser(final String str) {
        isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.8
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(Boolean bool) {
                Platform.this.isClientValid = bool.booleanValue();
                Platform.this.a.c(str);
            }
        });
    }

    public boolean isAuthValid() {
        return this.a.d();
    }

    @Deprecated
    public boolean isClientValid() {
        k.a(new k.a() { // from class: cn.sharesdk.framework.Platform.2
            @Override // cn.sharesdk.framework.utils.k.a
            public void a() {
                Platform.this.isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.2.1
                    @Override // cn.sharesdk.framework.ShareSDKCallback
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onCallback(Boolean bool) {
                        synchronized (Platform.this.b) {
                            Platform.this.isClientValid = bool != null && bool.booleanValue();
                            Platform.this.b.notifyAll();
                        }
                    }
                });
            }
        });
        synchronized (this.b) {
            try {
                this.b.wait(1000L);
            } finally {
                return this.isClientValid;
            }
        }
        return this.isClientValid;
    }

    public boolean isSSODisable() {
        return this.a.e();
    }

    public void listFriend(int i, int i2, String str) {
        this.a.a(i, i2, str);
    }

    public void needAuthCode(boolean z) {
        this.needAuthCode = z;
    }

    public void removeAccount(boolean z) {
        this.a.h();
        ShareSDK.removeCookieOnAuthorize(z);
    }

    public abstract void setNetworkDevinfo();

    public void setPlatformActionListener(PlatformActionListener platformActionListener) {
        this.a.a(platformActionListener);
    }

    public void share(final ShareParams shareParams) {
        cn.sharesdk.framework.utils.i.a();
        isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.6
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(Boolean bool) {
                Platform.this.isClientValid = bool.booleanValue();
                Platform.this.a.b(shareParams);
            }
        });
    }

    public void showUser(final String str) {
        isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.7
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(Boolean bool) {
                Platform.this.isClientValid = bool.booleanValue();
                if (Wechat.NAME.equals(Platform.this.getName())) {
                    Platform platform = Platform.this;
                    if (platform.needAuthCode) {
                        platform.getDb().putAuthCode(BuildConfig.FLAVOR);
                    }
                }
                Platform.this.a.c(str);
            }
        });
    }

    public void subscribeAuth(final ShareParams shareParams) {
        isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.5
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(Boolean bool) {
                Platform.this.isClientValid = bool.booleanValue();
                Platform.this.a.a(shareParams);
            }
        });
    }

    public abstract void timeline(int i, int i2, String str);

    public String uploadImageToFileServer(String str) {
        return this.a.d(str);
    }

    public abstract void userInfor(String str);

    public void a() {
        this.a.a(false);
        this.a.a(getName());
    }

    public void authorize(final String[] strArr) {
        cn.sharesdk.framework.utils.i.a();
        isClientValid(new ShareSDKCallback<Boolean>() { // from class: cn.sharesdk.framework.Platform.4
            @Override // cn.sharesdk.framework.ShareSDKCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onCallback(Boolean bool) {
                Platform.this.isClientValid = bool.booleanValue();
                Platform.this.a.a(strArr);
            }
        });
    }

    public boolean b() {
        return this.a.f();
    }

    public String getDevinfo(String str, String str2) {
        return ShareSDK.getDevinfo(str, str2);
    }

    public String getNetworkDevinfo(int i, String str, String str2) {
        return this.a.a(i, str, str2);
    }

    public String getShortLintk(String str, boolean z, HashMap<String, String> hashMap) {
        return this.a.a(str, z, hashMap);
    }

    public String uploadImageToFileServer(Bitmap bitmap) {
        return this.a.a(bitmap);
    }

    public void isClientValid(final ShareSDKCallback<Boolean> shareSDKCallback) {
        Boolean bool = Boolean.FALSE;
        if (shareSDKCallback == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(this.pkgName)) {
                shareSDKCallback.onCallback(bool);
            } else {
                DH.requester(MobSDK.getContext()).getPInfoForce(true, this.pkgName, 0).request(new DH.DHResponder() { // from class: cn.sharesdk.framework.Platform.3
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            if (dHResponse.getPInfoForce(new int[0]) == null) {
                                shareSDKCallback.onCallback(Boolean.valueOf(cn.sharesdk.framework.utils.i.a(Platform.this.pkgName, 0) != null));
                            } else {
                                shareSDKCallback.onCallback(Boolean.TRUE);
                            }
                        } catch (Throwable th) {
                            SSDKLog.b().a("isClientValid" + th, new Object[0]);
                            shareSDKCallback.onCallback(Boolean.FALSE);
                        }
                    }
                });
            }
        } catch (Throwable unused) {
            shareSDKCallback.onCallback(bool);
        }
    }
}
