package com.bytedance.android.annie.service.setting;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: GeckoMemCacheConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/service/setting/GeckoMemCacheConfig;", "", "()V", "lynxUseMem", "", "getLynxUseMem", "()Z", "setLynxUseMem", "(Z)V", "memorySize", "", "getMemorySize", "()I", "setMemorySize", "(I)V", "webUseMem", "getWebUseMem", "setWebUseMem", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.r.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GeckoMemCacheConfig {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("web_use_memory")
    private boolean f1896a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("lynx_use_memory")
    private boolean f1897b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("memory_size_mb")
    private int f1898c;

    /* renamed from: a, reason: from getter */
    public final boolean getF1896a() {
        return this.f1896a;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getF1897b() {
        return this.f1897b;
    }

    /* renamed from: c, reason: from getter */
    public final int getF1898c() {
        return this.f1898c;
    }
}
