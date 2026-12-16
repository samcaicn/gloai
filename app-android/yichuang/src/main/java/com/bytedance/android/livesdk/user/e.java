package com.bytedance.android.livesdk.user;

import android.app.Activity;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FollowWithVerifyParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends com.bytedance.android.livesdk.user.b {
    Activity h;
    String i;
    String j;

    private e(a aVar) {
        super(aVar);
        this.h = ZeusTransformUtils.wrapperContext2Activity(aVar.h, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.i = aVar.i;
        this.j = aVar.j;
    }

    /* compiled from: FollowWithVerifyParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a<T extends b.a<T>> extends b.a<T> {
        Activity h;
        String i;
        String j;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.b.a, com.bytedance.android.livesdk.user.a.AbstractC0011a
        /* renamed from: b */
        public abstract T a();

        @Override // com.bytedance.android.livesdk.user.b.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public abstract e c();

        public T a(Activity activity) {
            this.h = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return a();
        }

        public T f(String str) {
            this.i = str;
            return a();
        }

        public T g(String str) {
            this.j = str;
            return a();
        }
    }

    /* compiled from: FollowWithVerifyParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T extends a<T>> extends a<T> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.e.a, com.bytedance.android.livesdk.user.b.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public T a() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.e.a, com.bytedance.android.livesdk.user.b.a
        /* renamed from: d */
        public e c() {
            return new e(this);
        }
    }

    /* compiled from: FollowWithVerifyParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends a<c> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.e.a, com.bytedance.android.livesdk.user.b.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public c a() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.e.a, com.bytedance.android.livesdk.user.b.a
        /* renamed from: d */
        public e c() {
            return new e(this);
        }
    }
}
