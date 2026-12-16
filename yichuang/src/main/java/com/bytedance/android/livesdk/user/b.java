package com.bytedance.android.livesdk.user;

import com.bytedance.android.livesdk.user.a;

/* compiled from: FollowParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends com.bytedance.android.livesdk.user.a {
    String c;
    String d;
    String e;
    long f;
    boolean g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        super(aVar);
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
    }

    /* compiled from: FollowParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class a<T extends a<T>> extends a.AbstractC0011a<a<T>> {
        String c = "";
        String d = "";
        String e = "";
        long f;
        boolean g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.a.AbstractC0011a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract T a();

        public abstract b c();

        public T c(String str) {
            this.c = str;
            return a();
        }

        public T d(String str) {
            this.d = str;
            return a();
        }

        public T e(String str) {
            this.e = str;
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

    /* compiled from: FollowParams.java */
    /* renamed from: com.bytedance.android.livesdk.user.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0012b<T extends a<T>> extends a<T> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.b.a, com.bytedance.android.livesdk.user.a.AbstractC0011a
        /* renamed from: b */
        public T a() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.b.a
        public b c() {
            return new b(this);
        }
    }

    /* compiled from: FollowParams.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends a<c> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.bytedance.android.livesdk.user.b.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public c a() {
            return this;
        }

        @Override // com.bytedance.android.livesdk.user.b.a
        public b c() {
            return new b(this);
        }
    }
}
