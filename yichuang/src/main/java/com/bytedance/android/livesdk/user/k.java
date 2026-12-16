package com.bytedance.android.livesdk.user;

import com.bytedance.android.livesdk.user.j;

/* compiled from: UnFollowWithVerifyParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k extends j {
    String h;
    String i;

    private k(a aVar) {
        super(aVar);
        this.h = aVar.h;
        this.i = aVar.i;
    }

    /* compiled from: UnFollowWithVerifyParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a<T extends a<T>> extends j.a<T> {
        String h;
        String i;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.j.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public abstract T a();

        public T d(String str) {
            this.h = str;
            return a();
        }

        public T e(String str) {
            this.i = str;
            return a();
        }
    }

    /* compiled from: UnFollowWithVerifyParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T extends b<T>> extends a<T> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.k.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public T a() {
            return this;
        }

        public k e() {
            return new k(this);
        }
    }
}
