package com.bytedance.android.livesdk.user;

import android.app.Activity;
import com.bytedance.android.livesdk.user.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UnFollowParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends com.bytedance.android.livesdk.user.a {
    int c;
    String d;
    Activity e;
    long f;
    boolean g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(a aVar) {
        super(aVar);
        this.d = aVar.d;
        this.c = aVar.c;
        this.e = ZeusTransformUtils.wrapperContext2Activity(aVar.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = aVar.f;
        this.g = aVar.g;
    }

    /* compiled from: UnFollowParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a<T extends a<T>> extends a.AbstractC0011a<T> {
        int c;
        String d = "";
        Activity e;
        long f;
        boolean g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.a.AbstractC0011a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract T a();

        public T c(String str) {
            this.d = str;
            return a();
        }

        public T a(int i) {
            this.c = i;
            return a();
        }

        public T a(Activity activity) {
            this.e = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return a();
        }

        public T a(long j) {
            this.f = j;
            return a();
        }

        public T a(boolean z) {
            this.g = z;
            return a();
        }
    }

    /* compiled from: UnFollowParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T extends b<T>> extends a<T> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.j.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public T a() {
            return this;
        }

        public j d() {
            return new j(this);
        }
    }
}
