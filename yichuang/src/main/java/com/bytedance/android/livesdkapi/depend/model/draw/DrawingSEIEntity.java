package com.bytedance.android.livesdkapi.depend.model.draw;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: DrawingSEIEntity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIEntity;", "", "()V", "data", "", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "is_full", "", "()Z", "set_full", "(Z)V", "is_zip", "set_zip", "ver", "getVer", "setVer", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DrawingSEIEntity {

    @SerializedName("is_full")
    private boolean is_full;

    @SerializedName("is_zip")
    private boolean is_zip;
    private String ver = "1";
    private String data = "";

    public final String getVer() {
        return this.ver;
    }

    public final void setVer(String str) {
        this.ver = str;
    }

    /* renamed from: is_full, reason: from getter */
    public final boolean getIs_full() {
        return this.is_full;
    }

    public final void set_full(boolean z) {
        this.is_full = z;
    }

    /* renamed from: is_zip, reason: from getter */
    public final boolean getIs_zip() {
        return this.is_zip;
    }

    public final void set_zip(boolean z) {
        this.is_zip = z;
    }

    public final String getData() {
        return this.data;
    }

    public final void setData(String str) {
        this.data = str;
    }
}
