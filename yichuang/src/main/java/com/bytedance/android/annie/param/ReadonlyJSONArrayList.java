package com.bytedance.android.annie.param;

import kotlin.Metadata;
import kotlin.collections.c;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u0007H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/param/ReadonlyJSONArrayList;", "Lkotlin/collections/AbstractList;", "", "delegate", "Lorg/json/JSONArray;", "(Lorg/json/JSONArray;)V", "size", "", "getSize", "()I", "get", "index", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.p, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ReadonlyJSONArrayList extends c<Object> {

    /* renamed from: b, reason: collision with root package name */
    private final int f1485b;

    /* renamed from: c, reason: collision with root package name */
    private final JSONArray f1486c;

    public ReadonlyJSONArrayList(JSONArray jSONArray) {
        l.d(jSONArray, "delegate");
        this.f1486c = jSONArray;
        this.f1485b = jSONArray.length();
    }

    /* renamed from: a, reason: from getter */
    public int getF1485b() {
        return this.f1485b;
    }

    public Object get(int index) {
        Object b2;
        Object opt = this.f1486c.opt(index);
        if (opt == null) {
            return null;
        }
        b2 = r.b(opt);
        return b2;
    }
}
