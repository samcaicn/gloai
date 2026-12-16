package com.bytedance.android.live.effect.template;

import com.bytedance.android.live.effect.LiveBeautyFilterDialogFragment;
import com.bytedance.android.live.effect.base.EffectEnterContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: BeautyFilterDialogTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/effect/template/BeautyFilterDialogTemplate;", "", "types", "", "Lcom/bytedance/android/live/effect/LiveBeautyFilterDialogFragment$BeautyFilterContentType;", "(Ljava/util/List;)V", "enterContext", "Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "getEnterContext", "()Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "setEnterContext", "(Lcom/bytedance/android/live/effect/base/EffectEnterContext;)V", "getTypes", "()Ljava/util/List;", "equals", "", "other", "hashCode", "", "setEnterSourceContext", "toString", "", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.i.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BeautyFilterDialogTemplate {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4006a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private EffectEnterContext f4007b;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final List<LiveBeautyFilterDialogFragment.a> types;

    public BeautyFilterDialogTemplate(List<? extends LiveBeautyFilterDialogFragment.a> list) {
        List<LiveBeautyFilterDialogFragment.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "types");
        this.types = list2;
    }

    public final List<LiveBeautyFilterDialogFragment.a> b() {
        return this.types;
    }

    /* compiled from: BeautyFilterDialogTemplate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/template/BeautyFilterDialogTemplate$Companion;", "", "()V", "default", "Lcom/bytedance/android/live/effect/template/BeautyFilterDialogTemplate;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.i.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public boolean equals(Object other) {
        if (((BeautyFilterDialogTemplate) ZeusTransformUtils.preCheckCast(this, BeautyFilterDialogTemplate.class, "com.byted.broadcast.lite")) == other) {
            return true;
        }
        Object obj = null;
        if (!l.a(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            if (((BeautyFilterDialogTemplate) ZeusTransformUtils.preCheckCast(other, BeautyFilterDialogTemplate.class, "com.byted.broadcast.lite")).types.size() != this.types.size()) {
                return false;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(((BeautyFilterDialogTemplate) ZeusTransformUtils.preCheckCast(other, BeautyFilterDialogTemplate.class, "com.byted.broadcast.lite")).types, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!this.types.contains((LiveBeautyFilterDialogFragment.a) ZeusTransformUtils.preCheckCast(next, LiveBeautyFilterDialogFragment.a.class, "com.byted.broadcast.lite"))) {
                    obj = next;
                    break;
                }
            }
            return obj == null;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.live.effect.template.BeautyFilterDialogTemplate");
    }

    public int hashCode() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.types, Iterable.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((LiveBeautyFilterDialogFragment.a) ZeusTransformUtils.preCheckCast(it.next(), LiveBeautyFilterDialogFragment.a.class, "com.byted.broadcast.lite")).hashCode();
        }
        return i;
    }

    public String toString() {
        return "BeautyFilterDialogTemplate(types=" + this.types + ')';
    }

    /* renamed from: a, reason: from getter */
    public final EffectEnterContext getF4007b() {
        return this.f4007b;
    }
}
