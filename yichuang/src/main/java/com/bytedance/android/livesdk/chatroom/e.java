package com.bytedance.android.livesdk.chatroom;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.ILiveOntologyInfoManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LiveOntologyInfoManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements ILiveOntologyInfoManager {
    private static e a;
    private static int b;
    private a d;
    private a e;
    private String f;
    private String h;
    private long i;
    private int j;
    private GenericLifecycleObserver k;
    private boolean c = false;
    private int g = -1;

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                if (a == null) {
                    a = new e();
                }
            }
        }
        return a;
    }

    private e() {
    }

    public void a(Room room) {
        if (room != null && b(room) && LiveConfigSettingKeys.NEARBY_ROOM_DRAWER_URL.getValue() != null) {
            com.bytedance.android.livesdk.live.model.a aVar = (com.bytedance.android.livesdk.live.model.a) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.NEARBY_ROOM_DRAWER_URL.getValue(), com.bytedance.android.livesdk.live.model.a.class, "com.byted.broadcast.lite");
            String uri = TextUtils.isEmpty(aVar.b()) ? null : Uri.parse(aVar.b()).buildUpon().appendQueryParameter("city_code", TTLiveSDK.hostService().appContext().getNearbyCityCode()).build().toString();
            aVar.b(TextUtils.isEmpty(aVar.c()) ? null : Uri.parse(aVar.b()).buildUpon().appendQueryParameter("city_code", TTLiveSDK.hostService().appContext().getNearbyCityCode()).build().toString());
            aVar.a(uri);
            this.d = new a(aVar);
            return;
        }
        this.d = this.e;
    }

    private boolean b(Room room) {
        return TextUtils.equals("homepage_fresh", a().getEnterFromMerge());
    }

    public void a(FragmentActivity fragmentActivity, Bundle bundle) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (this.c || fragmentActivity2 == null) {
            return;
        }
        this.c = true;
        b++;
        a a2 = a(bundle);
        this.e = a2;
        this.d = a2;
        this.j = fragmentActivity2.hashCode();
        this.k = new GenericLifecycleObserver() { // from class: com.bytedance.android.livesdk.chatroom.-$$Lambda$e$MJtiEWNUs2UKQhujvK5OJX0XDlw
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                e.this.a(lifecycleOwner, event);
            }
        };
        fragmentActivity2.getLifecycle().addObserver(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(lifecycleOwner2, FragmentActivity.class) && ((FragmentActivity) ZeusTransformUtils.preCheckCast(lifecycleOwner2, FragmentActivity.class, "com.byted.broadcast.lite")).isFinishing() && Lifecycle.Event.ON_DESTROY.equals(event) && lifecycleOwner2.hashCode() == this.j) {
            this.c = false;
            this.d = null;
            lifecycleOwner2.getLifecycle().removeObserver(this.k);
        }
    }

    public a a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Bundle a2 = h.a(bundle);
        String string = bundle.getString("enter_from_merge");
        this.f = string;
        if (TextUtils.isEmpty(string) && a2 != null) {
            this.f = a2.getString("enter_from_merge");
        }
        int i = bundle.getInt("live_popup_reward_auth", -1);
        this.g = i;
        if (i == -1 && a2 != null) {
            this.g = a2.getInt("live_popup_reward_auth", -1);
        }
        String string2 = bundle.getString("enter_method");
        this.h = string2;
        if (TextUtils.isEmpty(string2) && a2 != null) {
            this.h = a2.getString("enter_method");
        }
        this.i = bundle.getLong("live.intent.extra.ROOM_ID");
        return new a();
    }

    public void a(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2 != null && fragmentActivity2.hashCode() == this.j && fragmentActivity2.isFinishing()) {
            this.c = false;
            this.d = null;
            this.e = null;
            this.h = null;
            this.f = null;
            this.g = -1;
        }
    }

    public String getEnterFromMerge() {
        if (!this.c || this.d == null) {
            return null;
        }
        return this.f;
    }

    public String getEnterMethod() {
        if (!this.c || this.d == null) {
            return null;
        }
        return this.h;
    }

    public String getReqFrom() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return null;
        }
        return aVar.c();
    }

    public String getTitle() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return null;
        }
        return aVar.d();
    }

    public String getInnerUrl() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return null;
        }
        return aVar.a();
    }

    public String getDrawerUrl() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return null;
        }
        return aVar.b();
    }

    public boolean isEnableMultiTab() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return false;
        }
        return aVar.e();
    }

    public boolean isEnableReplaceRecommend() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return false;
        }
        return aVar.f();
    }

    public long getFirstRoomId() {
        return this.i;
    }

    public boolean isFirstRoom(long j) {
        long j2 = this.i;
        return j2 > 0 && j2 == j;
    }

    public int b() {
        return this.j;
    }

    public static int c() {
        return b;
    }

    public void a(long j, int i) {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return;
        }
        aVar.a(j, i);
    }

    public String d() {
        a aVar;
        if (!this.c || (aVar = this.d) == null) {
            return null;
        }
        return aVar.g();
    }

    public boolean e() {
        return this.g == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveOntologyInfoManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a {
        String a;
        com.bytedance.android.livesdk.live.model.a b;
        Map<Long, Integer> c;

        a(com.bytedance.android.livesdk.live.model.a aVar) {
            if (!TextUtils.isEmpty(e.this.f) && !TextUtils.isEmpty(e.this.h)) {
                this.a = e.this.f + "_" + e.this.h;
            }
            this.c = new HashMap();
            this.b = aVar;
        }

        a() {
            if (!TextUtils.isEmpty(e.this.f) && !TextUtils.isEmpty(e.this.h)) {
                this.a = e.this.f + "_" + e.this.h;
            }
            this.c = new HashMap();
            this.b = a(this.a);
        }

        private com.bytedance.android.livesdk.live.model.a a(String str) {
            List list = (List) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_DRAWER_URL.getValue(), List.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.live.model.a aVar = null;
            if (list != null && !TextUtils.isEmpty(str)) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    com.bytedance.android.livesdk.live.model.a aVar2 = (com.bytedance.android.livesdk.live.model.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.live.model.a.class, "com.byted.broadcast.lite");
                    if (aVar2 != null && aVar2.a() != null) {
                        if (TextUtils.equals(aVar2.a(), str)) {
                            return aVar2;
                        }
                        if ((aVar2.a().startsWith("*") && str.endsWith(aVar2.a().replace("*", ""))) || (aVar2.a().endsWith("*") && str.startsWith(aVar2.a().replace("*", "")))) {
                            aVar = aVar2;
                        }
                    }
                }
            }
            return aVar;
        }

        void a(long j, int i) {
            this.c.put(Long.valueOf(j), Integer.valueOf(i));
        }

        public String a() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }

        public String b() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            if (aVar != null) {
                return aVar.b();
            }
            return null;
        }

        public String c() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            if (aVar != null) {
                return aVar.d();
            }
            return null;
        }

        public String d() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            if (aVar != null) {
                return aVar.e();
            }
            return null;
        }

        public boolean e() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            return aVar != null && aVar.g();
        }

        public boolean f() {
            com.bytedance.android.livesdk.live.model.a aVar = this.b;
            return aVar != null && aVar.f();
        }

        public String g() {
            return this.a;
        }
    }
}
