package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserHonor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m implements com.bytedance.android.live.base.model.user.a_.b {

    /* renamed from: a, reason: collision with root package name */
    long f2292a;

    /* renamed from: b, reason: collision with root package name */
    long f2293b;

    /* renamed from: c, reason: collision with root package name */
    long f2294c;

    @SerializedName("icon_with_level")
    ImageModel d;

    @SerializedName("level")
    int e;

    @SerializedName("grade_describe")
    String f;

    @SerializedName("this_grade_max_diamond")
    long g;

    @SerializedName("this_grade_min_diamond")
    long h;
    ImageModel i;
    ImageModel j;

    @SerializedName("score")
    long k;
    ImageModel l;
    ImageModel m;

    public long a() {
        return this.k;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public long b() {
        return this.f2292a;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public long c() {
        return this.f2293b;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public long d() {
        return this.f2294c;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public ImageModel e() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public int f() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public String g() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public long h() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public long i() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public ImageModel j() {
        return this.i;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.b
    public ImageModel k() {
        return this.j;
    }

    public ImageModel l() {
        ImageModel imageModel = this.l;
        return imageModel != null ? imageModel : this.m;
    }

    private void b(com.bytedance.android.live.base.model.user.a_.b bVar) {
        com.bytedance.android.live.base.model.user.a_.b bVar2 = (com.bytedance.android.live.base.model.user.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.base.model.user.a_.b.class, "com.byted.broadcast.lite");
        this.f2292a = bVar2.b();
        this.f2293b = bVar2.c();
        this.f2294c = bVar2.d();
        this.d = bVar2.e();
        this.e = bVar2.f();
        this.f = bVar2.g();
        this.g = bVar2.h();
        this.h = bVar2.i();
        this.i = bVar2.j();
        this.j = bVar2.k();
    }

    public static m a(com.bytedance.android.live.base.model.user.a_.b bVar) {
        com.bytedance.android.live.base.model.user.a_.b bVar2 = (com.bytedance.android.live.base.model.user.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.base.model.user.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, m.class)) {
            Gson gson = GsonHelper.get();
            return (m) ZeusTransformUtils.preCheckCast(gson.fromJson(gson.toJson(bVar2), m.class), m.class, "com.byted.broadcast.lite");
        }
        m mVar = new m();
        mVar.b(bVar2);
        return mVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m mVar = (m) ZeusTransformUtils.preCheckCast(obj, m.class, "com.byted.broadcast.lite");
        if (this.f2292a != mVar.f2292a || this.f2293b != mVar.f2293b || this.f2294c != mVar.f2294c || this.e != mVar.e) {
            return false;
        }
        ImageModel imageModel = this.d;
        if (imageModel == null ? mVar.d != null : !imageModel.equals(mVar.d)) {
            return false;
        }
        if (this.h != mVar.h || this.g != mVar.g) {
            return false;
        }
        ImageModel imageModel2 = this.i;
        if (imageModel2 == null ? mVar.i != null : !imageModel2.equals(mVar.i)) {
            return false;
        }
        ImageModel imageModel3 = this.j;
        if (imageModel3 == null ? mVar.j != null : !imageModel3.equals(mVar.j)) {
            return false;
        }
        String str = this.f;
        String str2 = mVar.f;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        long j = this.f2292a;
        long j2 = this.f2293b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f2294c;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        ImageModel imageModel = this.d;
        int hashCode = (((i2 + (imageModel != null ? imageModel.hashCode() : 0)) * 31) + this.e) * 31;
        String str = this.f;
        int hashCode2 = str != null ? str.hashCode() : 0;
        long j4 = this.g;
        int i3 = (((hashCode + hashCode2) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.h;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        ImageModel imageModel2 = this.i;
        int hashCode3 = (i4 + (imageModel2 != null ? imageModel2.hashCode() : 0)) * 31;
        ImageModel imageModel3 = this.j;
        return hashCode3 + (imageModel3 != null ? imageModel3.hashCode() : 0);
    }
}
