package com.bytedance.android.live.effect.composer;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveComposerTagNode.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerTagNode;", "", "tag", "", "(Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "value", "", "getValue", "()Ljava/lang/Float;", "setValue", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "toString", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerTagNode {

    /* renamed from: a, reason: collision with root package name and from toString */
    private Float value;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final String tag;

    public LiveComposerTagNode(String str) {
        l.d(str, "tag");
        this.tag = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* renamed from: a, reason: from getter */
    public final Float getValue() {
        return this.value;
    }

    public final void a(Float f) {
        this.value = f;
    }

    public String toString() {
        return "LiveComposerTagNode(tag='" + this.tag + "', value=" + this.value;
    }
}
