package com.bytedance.android.live.effect.api;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LiveComposerConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {
    private static final List<com.bytedance.android.live.effect.api.a> g;
    private static final List<String> h;

    /* renamed from: a, reason: collision with root package name */
    public final List<com.bytedance.android.live.effect.api.a> f3801a;

    /* renamed from: b, reason: collision with root package name */
    public final List<String> f3802b;

    /* renamed from: c, reason: collision with root package name */
    public final b f3803c;
    public final List<String> d;
    public final List<String> e;
    public final boolean f;

    /* compiled from: LiveComposerConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        List<com.bytedance.android.live.effect.api.a> f3804a;

        /* renamed from: b, reason: collision with root package name */
        List<String> f3805b;

        /* renamed from: c, reason: collision with root package name */
        List<String> f3806c;
        b d;
        private boolean e = false;

        public j a() {
            return new j(this);
        }

        public a a(List<String> list) {
            this.f3805b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            return this;
        }

        public a b(List<String> list) {
            this.f3806c = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(b bVar) {
            this.d = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(boolean z) {
            this.e = z;
            return this;
        }
    }

    static {
        LinkedList linkedList = new LinkedList();
        g = linkedList;
        LinkedList linkedList2 = new LinkedList();
        h = linkedList2;
        linkedList.add(new com.bytedance.android.live.effect.api.a("beauty", Arrays.asList(1, 2, 3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a(StickerPanel.e, Arrays.asList(1, 2, 3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a(StickerPanel.f, Arrays.asList(1, 2, 3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a("effect_gift", Arrays.asList(1, 3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a("livegame", Collections.singletonList(3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a("livemoneygame", Collections.singletonList(3)));
        linkedList.add(new com.bytedance.android.live.effect.api.a(StickerPanel.f3815b, Collections.singletonList(2)));
        linkedList.add(new com.bytedance.android.live.effect.api.a(StickerPanel.f3816c, Collections.singletonList(2)));
        linkedList.add(new com.bytedance.android.live.effect.api.a(StickerPanel.d, Collections.singletonList(2)));
        linkedList2.add(StickerPanel.e);
        linkedList2.add(StickerPanel.f);
    }

    public j(a aVar) {
        this.f3803c = aVar.d;
        this.f3802b = aVar.f3805b == null ? Collections.emptyList() : aVar.f3805b;
        this.d = aVar.f3806c == null ? Collections.emptyList() : aVar.f3806c;
        this.f3801a = (aVar.f3804a == null || aVar.f3804a.isEmpty()) ? g : aVar.f3804a;
        this.e = h;
        this.f = aVar.e;
    }
}
