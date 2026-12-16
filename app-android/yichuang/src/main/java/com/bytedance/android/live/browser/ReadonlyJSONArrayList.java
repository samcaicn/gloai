package com.bytedance.android.live.browser;

import kotlin.Metadata;
import org.json.JSONArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/browser/ReadonlyJSONArrayList;", "Lkotlin/collections/AbstractList;", "", "delegate", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "size", "", "getSize", "()I", "get", "index", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.y, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReadonlyJSONArrayList extends kotlin.collections.c<Object> {

    /* renamed from: b, reason: collision with root package name */
    private final int f3266b;

    /* renamed from: c, reason: collision with root package name */
    private final JSONArray f3267c;

    public ReadonlyJSONArrayList(JSONArray jSONArray) {
        kotlin.jvm.internal.l.d(jSONArray, "delegate");
        this.f3267c = jSONArray;
        this.f3266b = jSONArray.length();
    }

    /* renamed from: a, reason: from getter */
    public int getF3266b() {
        return this.f3266b;
    }

    public Object get(int index) {
        Object b2;
        Object opt = this.f3267c.opt(index);
        if (opt == null) {
            return null;
        }
        b2 = aa.b(opt);
        return b2;
    }
}
