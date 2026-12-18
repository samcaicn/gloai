package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorLevel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements com.bytedance.android.live.base.model.user.a_.a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("level")
    int f2269a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("experience")
    long f2270b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("lowest_experience_this_level")
    long f2271c;

    @SerializedName("highest_experience_this_level")
    long d;

    @SerializedName("task_start_experience")
    long e;

    @SerializedName("task_start_time")
    long f;

    @SerializedName("task_decrease_experience")
    long g;

    @SerializedName("task_target_experience")
    long h;

    @SerializedName("task_end_time")
    long i;

    @SerializedName("profile_dialog_bg")
    ImageModel j;

    @SerializedName("profile_dialog_bg_back")
    ImageModel k;

    @SerializedName("stage_level")
    ImageModel l;

    @SerializedName("small_icon")
    ImageModel m;

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public int a() {
        return this.f2269a;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long b() {
        return this.f2270b;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long c() {
        return this.f2271c;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long d() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long e() {
        return this.e;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long f() {
        return this.f;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long g() {
        return this.g;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long h() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public long i() {
        return this.i;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public ImageModel j() {
        return this.j;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public ImageModel k() {
        return this.k;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public ImageModel l() {
        return this.l;
    }

    @Override // com.bytedance.android.live.base.model.user.a_.a
    public ImageModel m() {
        return this.m;
    }

    private void b(com.bytedance.android.live.base.model.user.a_.a aVar) {
        com.bytedance.android.live.base.model.user.a_.a aVar2 = (com.bytedance.android.live.base.model.user.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.base.model.user.a_.a.class, "com.byted.broadcast.lite");
        this.f2269a = aVar2.a();
        this.f2270b = aVar2.b();
        this.f2271c = aVar2.c();
        this.d = aVar2.d();
        this.e = aVar2.e();
        this.f = aVar2.f();
        this.g = aVar2.g();
        this.h = aVar2.h();
        this.i = aVar2.i();
        this.j = aVar2.j();
        this.k = aVar2.k();
        this.l = aVar2.l();
        this.m = aVar2.m();
    }

    public static b a(com.bytedance.android.live.base.model.user.a_.a aVar) {
        com.bytedance.android.live.base.model.user.a_.a aVar2 = (com.bytedance.android.live.base.model.user.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.base.model.user.a_.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(aVar2, b.class)) {
            return (b) ZeusTransformUtils.preCheckCast(aVar2, b.class, "com.byted.broadcast.lite");
        }
        b bVar = new b();
        bVar.b(aVar2);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        if (this.f2269a != bVar.f2269a || this.f2270b != bVar.f2270b || this.f2271c != bVar.f2271c || this.d != bVar.d || this.e != bVar.e || this.f != bVar.f || this.g != bVar.g || this.h != bVar.h || this.i != bVar.i) {
            return false;
        }
        ImageModel imageModel = this.j;
        if (imageModel == null ? bVar.j != null : !imageModel.equals(bVar.j)) {
            return false;
        }
        ImageModel imageModel2 = this.k;
        if (imageModel2 == null ? bVar.k != null : !imageModel2.equals(bVar.k)) {
            return false;
        }
        ImageModel imageModel3 = this.l;
        if (imageModel3 == null ? bVar.l != null : !imageModel3.equals(bVar.l)) {
            return false;
        }
        ImageModel imageModel4 = this.m;
        ImageModel imageModel5 = bVar.m;
        return imageModel4 != null ? imageModel4.equals(imageModel5) : imageModel5 == null;
    }

    public int hashCode() {
        ImageModel imageModel = this.m;
        int hashCode = (((imageModel != null ? imageModel.hashCode() : 0) * 31) + this.f2269a) * 31;
        long j = this.f2270b;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f2271c;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.d;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.e;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.g;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.h;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.i;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        ImageModel imageModel2 = this.j;
        int hashCode2 = (i8 + (imageModel2 != null ? imageModel2.hashCode() : 0)) * 31;
        ImageModel imageModel3 = this.k;
        int hashCode3 = (hashCode2 + (imageModel3 != null ? imageModel3.hashCode() : 0)) * 31;
        ImageModel imageModel4 = this.l;
        int hashCode4 = (hashCode3 + (imageModel4 != null ? imageModel4.hashCode() : 0)) * 31;
        ImageModel imageModel5 = this.m;
        return hashCode4 + (imageModel5 != null ? imageModel5.hashCode() : 0);
    }
}
