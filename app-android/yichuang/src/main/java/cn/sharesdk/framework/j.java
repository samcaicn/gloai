package cn.sharesdk.framework;

import android.app.Activity;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import com.mob.MobSDK;
import com.mob.commons.eventrecoder.EventRecorder;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: ShareSDKCoreThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j extends cn.sharesdk.framework.utils.f {
    private a b;
    private boolean k;
    private boolean j = true;

    /* renamed from: c, reason: collision with root package name */
    private HashMap<String, HashMap<String, String>> f138c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private ArrayList<Platform> f139d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    private HashMap<String, Integer> f140e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private HashMap<Integer, String> f141f = new HashMap<>();
    private HashMap<Integer, CustomPlatform> g = new HashMap<>();
    private HashMap<Integer, HashMap<String, Object>> h = new HashMap<>();
    private HashMap<Integer, Service> i = new HashMap<>();

    /* compiled from: ShareSDKCoreThread.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public enum a {
        INITIALIZING,
        READY
    }

    private void h() {
        synchronized (this.f138c) {
            this.f138c.clear();
            try {
                XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
                newInstance.setNamespaceAware(true);
                XmlPullParser newPullParser = newInstance.newPullParser();
                InputStream inputStream = null;
                try {
                    inputStream = MobSDK.getContext().getAssets().open("ShareSDK.xml");
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
                newPullParser.setInput(inputStream, "utf-8");
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.next()) {
                    if (eventType == 2) {
                        String name = newPullParser.getName();
                        HashMap<String, String> hashMap = new HashMap<>();
                        int attributeCount = newPullParser.getAttributeCount();
                        for (int i = 0; i < attributeCount; i++) {
                            hashMap.put(newPullParser.getAttributeName(i), newPullParser.getAttributeValue(i).trim());
                        }
                        this.f138c.put(name, hashMap);
                    }
                }
                inputStream.close();
            } catch (Throwable th2) {
                SSDKLog.b().a(th2);
            }
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    public void b(Message message) {
    }

    public boolean b() {
        return i.c();
    }

    @Override // cn.sharesdk.framework.utils.f
    public void c() {
        this.b = a.INITIALIZING;
        SSDKLog.a();
        EventRecorder.prepare();
        h();
        super.c();
    }

    public void d(Class<? extends CustomPlatform> cls) {
        synchronized (this.g) {
            if (this.g.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            try {
                CustomPlatform newInstance = cls.newInstance();
                this.g.put(Integer.valueOf(cls.hashCode()), newInstance);
                if (newInstance != null && newInstance.b()) {
                    this.f141f.put(Integer.valueOf(newInstance.getPlatformId()), newInstance.getName());
                    this.f140e.put(newInstance.getName(), Integer.valueOf(newInstance.getPlatformId()));
                }
            } catch (Throwable th) {
                SSDKLog.b().b(th);
            }
        }
    }

    public void e(Class<? extends CustomPlatform> cls) {
        int hashCode = cls.hashCode();
        synchronized (this.g) {
            this.g.remove(Integer.valueOf(hashCode));
        }
    }

    public boolean f() {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> hashMap = this.h;
            return hashMap != null && hashMap.size() > 0;
        }
    }

    public void g() {
        try {
            ResHelper.clearCache(MobSDK.getContext());
        } catch (Throwable th) {
            SSDKLog.b().b(th);
        }
    }

    public void b(Class<? extends Service> cls) {
        synchronized (this.i) {
            int hashCode = cls.hashCode();
            if (this.i.containsKey(Integer.valueOf(hashCode))) {
                this.i.get(Integer.valueOf(hashCode)).onUnbind();
                this.i.remove(Integer.valueOf(hashCode));
            }
        }
    }

    public void a(Activity activity) {
        i.a(activity);
    }

    public Activity a() {
        return i.b();
    }

    public boolean e() {
        return this.k;
    }

    public void a(boolean z) {
        i.a(z);
    }

    public <T extends Service> T c(Class<T> cls) {
        T cast;
        synchronized (this.i) {
            if (this.b == a.INITIALIZING) {
                try {
                    this.i.wait();
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
            }
            try {
                cast = cls.cast(this.i.get(Integer.valueOf(cls.hashCode())));
            } catch (Throwable th2) {
                SSDKLog.b().b(th2);
                return null;
            }
        }
        return cast;
    }

    @Override // cn.sharesdk.framework.utils.f
    public void a(Message message) {
        HashMap<Integer, Service> hashMap;
        synchronized (this.i) {
            synchronized (this.f139d) {
                try {
                    try {
                        String checkRecord = EventRecorder.checkRecord(ShareSDK.SDK_TAG);
                        if (!TextUtils.isEmpty(checkRecord)) {
                            cn.sharesdk.framework.a.a.a().a((HashMap<String, Object>) null);
                            SSDKLog.b().a("EventRecorder checkRecord result ==" + checkRecord);
                            g();
                        }
                        EventRecorder.clear();
                    } catch (Throwable th) {
                        SSDKLog.b().b(th);
                    }
                    this.f139d.clear();
                    ArrayList<Platform> a2 = i.a();
                    if (a2 != null) {
                        this.f139d.addAll(a2);
                    }
                    Iterator<Platform> it = this.f139d.iterator();
                    while (it.hasNext()) {
                        Platform next = it.next();
                        this.f141f.put(Integer.valueOf(next.getPlatformId()), next.getName());
                        this.f140e.put(next.getName(), Integer.valueOf(next.getPlatformId()));
                    }
                    i.a(this.a);
                    a aVar = a.READY;
                    this.b = aVar;
                    new Thread() { // from class: cn.sharesdk.framework.j.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            j.this.a((ShareSDKCallback<Boolean>) null);
                        }
                    }.start();
                    this.b = aVar;
                    this.f139d.notify();
                    hashMap = this.i;
                } catch (Throwable th2) {
                    try {
                        SSDKLog.b().b(th2);
                        this.b = a.READY;
                        this.f139d.notify();
                        hashMap = this.i;
                    } catch (Throwable th3) {
                        this.b = a.READY;
                        this.f139d.notify();
                        this.i.notify();
                        throw th3;
                    }
                }
                hashMap.notify();
            }
        }
    }

    public void b(int i) {
        NetworkHelper.readTimout = i;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public int b(String str) {
        synchronized (this.f139d) {
            synchronized (this.g) {
                if (!this.f140e.containsKey(str)) {
                    return 0;
                }
                return this.f140e.get(str).intValue();
            }
        }
    }

    public Platform[] d() {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (this.f139d) {
            if (this.b == a.INITIALIZING) {
                try {
                    this.f139d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Platform> it = this.f139d.iterator();
        while (it.hasNext()) {
            Platform next = it.next();
            if (next != null && next.b()) {
                next.a();
                arrayList.add(next);
            }
        }
        i.a((ArrayList<Platform>) arrayList);
        Iterator<Map.Entry<Integer, CustomPlatform>> it2 = this.g.entrySet().iterator();
        while (it2.hasNext()) {
            CustomPlatform value = it2.next().getValue();
            if (value != null && value.b()) {
                arrayList.add(value);
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        Platform[] platformArr = new Platform[size];
        for (int i = 0; i < size; i++) {
            platformArr[i] = (Platform) arrayList.get(i);
        }
        SSDKLog.b().c("sort list use time: %s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return platformArr;
    }

    public String c(int i) {
        String str;
        synchronized (this.f139d) {
            synchronized (this.g) {
                str = this.f141f.get(Integer.valueOf(i));
            }
        }
        return str;
    }

    public String b(String str, String str2) {
        synchronized (this.f138c) {
            HashMap<String, String> hashMap = this.f138c.get(str);
            if (hashMap == null) {
                return null;
            }
            return hashMap.get(str2);
        }
    }

    public void a(Class<? extends Service> cls) {
        synchronized (this.i) {
            if (this.i.containsKey(Integer.valueOf(cls.hashCode()))) {
                return;
            }
            try {
                Service newInstance = cls.newInstance();
                this.i.put(Integer.valueOf(cls.hashCode()), newInstance);
                newInstance.onBind();
            } catch (Throwable th) {
                SSDKLog.b().b(th);
            }
        }
    }

    public Platform a(String str) {
        Platform[] d2;
        if (str == null || (d2 = d()) == null) {
            return null;
        }
        for (Platform platform : d2) {
            if (str.equals(platform.getName())) {
                return platform;
            }
        }
        return null;
    }

    public void a(int i) {
        NetworkHelper.connectionTimeout = i;
    }

    public void a(int i, Platform platform) {
        i.a(i, platform);
    }

    public void a(String str, int i) {
        i.a(str, i);
    }

    public void a(String str, HashMap<String, Object> hashMap) {
        synchronized (this.f138c) {
            HashMap<String, String> hashMap2 = this.f138c.get(str);
            if (hashMap2 == null) {
                hashMap2 = new HashMap<>();
            }
            synchronized (hashMap2) {
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        hashMap2.put(key, String.valueOf(value));
                    }
                }
            }
            this.f138c.put(str, hashMap2);
        }
        synchronized (this.f139d) {
            if (this.b == a.INITIALIZING) {
                try {
                    this.f139d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
            }
        }
        Iterator<Platform> it = this.f139d.iterator();
        while (it.hasNext()) {
            Platform next = it.next();
            if (next != null && next.getName().equals(str)) {
                next.a();
                return;
            }
        }
    }

    public void a(List<HashMap<String, Object>> list) {
        synchronized (this.f138c) {
            for (HashMap<String, Object> hashMap : list) {
                String str = null;
                HashMap<String, String> hashMap2 = new HashMap<>();
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (key.equals("platformName")) {
                        str = String.valueOf(entry.getValue());
                    }
                    if (value != null) {
                        hashMap2.put(key, String.valueOf(value));
                    }
                }
                this.f138c.put(str, hashMap2);
            }
        }
        synchronized (this.f139d) {
            if (this.b == a.INITIALIZING) {
                try {
                    this.f139d.wait();
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
            }
        }
    }

    public void a(String str, String str2) {
        synchronized (this.f138c) {
            this.f138c.put(str2, this.f138c.get(str));
        }
    }

    public void a(int i, int i2) {
        synchronized (this.h) {
            this.h.put(Integer.valueOf(i2), this.h.get(Integer.valueOf(i)));
        }
    }

    public String a(int i, String str) {
        synchronized (this.h) {
            HashMap<String, Object> hashMap = this.h.get(Integer.valueOf(i));
            String str2 = null;
            if (hashMap == null) {
                return null;
            }
            Object obj = hashMap.get(str);
            if (obj != null) {
                str2 = String.valueOf(obj);
            }
            return str2;
        }
    }

    public void a(final ShareSDKCallback<Boolean> shareSDKCallback) {
        Boolean bool = Boolean.FALSE;
        try {
            if (a.READY != this.b) {
                SSDKLog.b().a("Statistics module unopened", new Object[0]);
                if (shareSDKCallback != null) {
                    shareSDKCallback.onCallback(bool);
                    return;
                }
                return;
            }
            DH.requester(MobSDK.getContext()).getDeviceKey().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.j.2
                public void onResponse(DH.DHResponse dHResponse) {
                    Boolean bool2 = Boolean.FALSE;
                    try {
                        final String deviceKey = dHResponse.getDeviceKey();
                        boolean z = false;
                        if (TextUtils.isEmpty(deviceKey)) {
                            SSDKLog.b().a("dk null", new Object[0]);
                            ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                            if (shareSDKCallback2 != null) {
                                shareSDKCallback2.onCallback(bool2);
                                return;
                            }
                            return;
                        }
                        final cn.sharesdk.framework.a.a a2 = cn.sharesdk.framework.a.a.a();
                        HashMap a3 = j.this.a(a2, a2.c(), deviceKey);
                        if (a3 != null && a3.size() > 0) {
                            z = j.this.a((HashMap<String, Object>) a3);
                        }
                        if (!z) {
                            j.this.a(a2, (ShareSDKCallback<Boolean>) shareSDKCallback, deviceKey);
                        } else {
                            k.a(new k.a() { // from class: cn.sharesdk.framework.j.2.1
                                @Override // cn.sharesdk.framework.utils.k.a
                                public void a() {
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    j.this.a(a2, (ShareSDKCallback<Boolean>) shareSDKCallback, deviceKey);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        SSDKLog.b().a(th);
                        ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                        if (shareSDKCallback3 != null) {
                            shareSDKCallback3.onCallback(bool2);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(bool);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cn.sharesdk.framework.a.a aVar, ShareSDKCallback<Boolean> shareSDKCallback, String str) {
        Boolean bool = Boolean.FALSE;
        try {
            HashMap<String, Object> b = aVar.b(str);
            HashMap<String, Object> a2 = a(aVar, b, str);
            if (a2 != null && a2.size() > 0) {
                if (a(a2)) {
                    aVar.a(b);
                    if (shareSDKCallback != null) {
                        shareSDKCallback.onCallback(Boolean.TRUE);
                    }
                }
            } else {
                SSDKLog.b().a("d i n");
                if (shareSDKCallback != null) {
                    shareSDKCallback.onCallback(bool);
                }
            }
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(bool);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, Object> a(cn.sharesdk.framework.a.a aVar, HashMap<String, Object> hashMap, String str) {
        try {
            if (hashMap.containsKey("error")) {
                SSDKLog.b().c("ShareSDK parse sns config ==>>", new Hashon().fromHashMap(hashMap));
                return null;
            }
            if (!hashMap.containsKey("res")) {
                SSDKLog.b().a("ShareSDK platform config result ==>>", "SNS configuration is empty");
                return null;
            }
            String str2 = (String) hashMap.get("res");
            if (str2 == null) {
                return null;
            }
            return aVar.a(str2, str);
        } catch (Throwable th) {
            SSDKLog.b().b(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(HashMap<String, Object> hashMap) {
        synchronized (this.h) {
            HashMap<Integer, HashMap<String, Object>> a2 = i.a(hashMap);
            if (a2 == null || a2.size() <= 0) {
                return false;
            }
            this.h.clear();
            this.h = a2;
            return true;
        }
    }

    public void a(String str, boolean z, int i, String str2, ShareSDKCallback<String> shareSDKCallback) {
        if (a.READY == this.b) {
            cn.sharesdk.framework.a.a.a().a(str, i, z, str2, shareSDKCallback);
        } else if (shareSDKCallback != null) {
            shareSDKCallback.onCallback(str);
        }
    }
}
