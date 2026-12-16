package com.bytedance.android.live.effect;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.live.effect.utils.EffectLogHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LiveFilterHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g implements h.b {
    private static boolean d = false;
    private static boolean e = false;

    /* renamed from: a, reason: collision with root package name */
    private List<FilterModel> f3978a = h.a().b();

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Double> f3979b;

    /* renamed from: c, reason: collision with root package name */
    private ValueAnimator f3980c;

    public g() {
        h.a().c();
        h.a().a(this);
        m();
    }

    public static boolean a() {
        return d;
    }

    public static void a(boolean z) {
        d = z;
    }

    public static void b(boolean z) {
        e = z;
    }

    private void m() {
        Double d2;
        this.f3979b = (Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3845b.getValue(), Map.class, "com.byted.broadcast.lite");
        for (int i = 0; i < this.f3978a.size(); i++) {
            FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
            if (this.f3979b.containsKey(filterModel.getEffectId()) && (d2 = (Double) ZeusTransformUtils.preCheckCast(this.f3979b.get(filterModel.getEffectId()), Double.class, "com.byted.broadcast.lite")) != null) {
                filterModel.setCurrentLevel(LiveComposerUtils.a(filterModel.getMaxLevel(), filterModel.getMinLevel(), d2.floatValue()));
            }
        }
        com.bytedance.android.live.effect.base.a.a.r.setValue(Integer.valueOf(g()));
    }

    public String b() {
        return this.f3978a.isEmpty() ? "" : ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite")).getFilterPath();
    }

    public int c() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (intValue >= this.f3978a.size() || intValue < 0) {
            return 0;
        }
        return intValue;
    }

    private void a(boolean z, final int i, final int i2, final int i3) {
        if (i >= this.f3978a.size() || i2 >= this.f3978a.size()) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = this.f3980c;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f3980c.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f3980c = ofFloat;
            ofFloat.setDuration(600L);
            this.f3980c.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f3980c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.live.effect.-$$Lambda$g$jpkFwV4odJW82DjBdaxNuP9at0o
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    g.this.a(i, i2, i3, valueAnimator2);
                }
            });
            this.f3980c.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.effect.g.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    com.bytedance.android.live.core.b.a.b("LiveFilterHelper", "FilterEffect update file:" + ((FilterModel) ZeusTransformUtils.preCheckCast(g.this.f3978a.get(i2), FilterModel.class, "com.byted.broadcast.lite")).getFilterPath());
                    g gVar = g.this;
                    gVar.a(((FilterModel) ZeusTransformUtils.preCheckCast(gVar.f3978a.get(i2), FilterModel.class, "com.byted.broadcast.lite")).getFilterPath());
                }
            });
            com.bytedance.android.live.effect.base.a.a.f3846c.setValue(Long.valueOf(System.currentTimeMillis()));
            com.bytedance.android.live.effect.base.a.a.f3844a.setValue(Integer.valueOf(i2));
            com.bytedance.android.live.effect.base.a.a.q.setValue(Integer.valueOf(h()));
            com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.effect.event.d(i2));
            this.f3980c.start();
            return;
        }
        com.bytedance.android.live.effect.base.a.a.f3846c.setValue(Long.valueOf(System.currentTimeMillis()));
        com.bytedance.android.live.effect.base.a.a.f3844a.setValue(Integer.valueOf(i2));
        com.bytedance.android.live.effect.base.a.a.q.setValue(Integer.valueOf(h()));
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.live.effect.event.d(i2));
        String b2 = b();
        com.bytedance.android.live.core.b.a.b("LiveFilterHelper", "FilterEffect update file:" + b2);
        a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2, int i3, ValueAnimator valueAnimator) {
        String filterPath;
        String filterPath2;
        Float valueOf;
        Float b2;
        Float b3;
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
        FilterModel filterModel2 = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i2), FilterModel.class, "com.byted.broadcast.lite");
        if (i3 == 0) {
            filterPath = filterModel2.getFilterPath();
            filterPath2 = filterModel.getFilterPath();
            valueOf = (Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite");
            b2 = b(i2);
            b3 = b(i);
        } else {
            filterPath = filterModel.getFilterPath();
            filterPath2 = filterModel2.getFilterPath();
            valueOf = Float.valueOf(1.0f - ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue());
            b2 = b(i);
            b3 = b(i2);
        }
        com.bytedance.android.live.core.b.a.b("LiveFilterHelper", "FilterEffect update left file:" + filterModel2.getFilterPath() + " left intensity:" + b2 + " current index:" + i2 + " right file:" + filterModel.getFilterPath() + " right intensity:" + b3 + " old index:" + i + " pos:" + ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")));
        LiveEffectContext.f().b().c().update(filterPath, filterPath2, valueOf.floatValue(), b2.floatValue(), b3.floatValue(), true);
    }

    public String d() {
        return this.f3978a.isEmpty() ? "0" : ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite")).getFilterId();
    }

    public String e() {
        return this.f3978a.isEmpty() ? "" : ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite")).getName();
    }

    public boolean f() {
        return ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite")).isFilterConfig();
    }

    public void a(int i, int i2, boolean z) {
        if (i == 0 || this.f3978a.isEmpty()) {
            return;
        }
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
        if (z) {
            this.f3979b.put(filterModel.getEffectId(), Double.valueOf(LiveComposerUtils.a(filterModel.getMaxLevel(), filterModel.getMinLevel(), i2)));
        }
        filterModel.setCurrentLevel(i2);
        com.bytedance.android.live.effect.base.a.a.q.setValue(Integer.valueOf(i2));
        j();
    }

    public int g() {
        if (this.f3978a.isEmpty()) {
            return 0;
        }
        return ((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite")).getDefaultLevel();
    }

    public int h() {
        if (this.f3978a.isEmpty()) {
            return 0;
        }
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(c()), FilterModel.class, "com.byted.broadcast.lite");
        Double d2 = (Double) ZeusTransformUtils.preCheckCast(this.f3979b.get(filterModel.getEffectId()), Double.class, "com.byted.broadcast.lite");
        if (d2 != null) {
            return LiveComposerUtils.a(filterModel.getMaxLevel(), filterModel.getMinLevel(), d2.floatValue());
        }
        return filterModel.getDefaultLevel();
    }

    public void a(int i) {
        int c2 = c();
        if (i < 0 || i >= this.f3978a.size()) {
            return;
        }
        if (i != 0) {
            LiveEffectContext.h().c().a(StickerPanel.f3814a, (Sticker) null);
        }
        if (!h.a().b((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite"))) {
            if (h.a().c((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite"))) {
                return;
            }
            h.a().a((FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite"));
            return;
        }
        a(c2 != i, c2, i, i <= c2 ? 0 : 1);
    }

    public void a(String str, HashMap<String, String> hashMap) {
        if (this.f3978a.isEmpty()) {
            return;
        }
        int c2 = c();
        int i = c2 + 1;
        if (i >= this.f3978a.size()) {
            i = 0;
        }
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
        if (!h.a().b(filterModel)) {
            if (h.a().c(filterModel)) {
                return;
            }
            h.a().a(filterModel);
            return;
        }
        if (!StringUtils.isEmpty(filterModel.getFilterId()) && !filterModel.getFilterId().equals("0")) {
            EffectLogHelper.a("live_take_page", "draw", Integer.valueOf(i));
            hashMap.put("filter_id", filterModel.getFilterId());
            hashMap.put("event_belong", "live_take");
            hashMap.put("event_page", str);
            hashMap.put("event_type", "click");
            hashMap.put("action_type", "draw");
            LiveEffectContext.f().b().a("live_take_filter_select", hashMap);
        }
        a(true, c2, i, 1);
    }

    public Float b(int i) {
        int size = this.f3978a.size();
        Float valueOf = Float.valueOf(1.0f);
        if (i >= size || this.f3978a.isEmpty()) {
            return valueOf;
        }
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
        Double d2 = (Double) ZeusTransformUtils.preCheckCast(this.f3979b.get(filterModel.getEffectId()), Double.class, "com.byted.broadcast.lite");
        if (d2 != null) {
            return Float.valueOf(d2.floatValue());
        }
        return filterModel.getMaxLevel() == 0 ? valueOf : Float.valueOf(LiveComposerUtils.a(filterModel.getMaxLevel(), filterModel.getMinLevel(), filterModel.getCurrentLevel()));
    }

    public void b(String str, HashMap<String, String> hashMap) {
        if (this.f3978a.isEmpty()) {
            return;
        }
        int c2 = c();
        int i = c2 - 1;
        if (i < 0) {
            i = this.f3978a.size() - 1;
        }
        FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(this.f3978a.get(i), FilterModel.class, "com.byted.broadcast.lite");
        if (!h.a().b(filterModel)) {
            if (h.a().c(filterModel)) {
                return;
            }
            h.a().a(filterModel);
            return;
        }
        hashMap.put("filter_id", filterModel.getFilterId());
        if (!StringUtils.isEmpty(filterModel.getFilterId()) && !filterModel.getFilterId().equals("0")) {
            EffectLogHelper.a("live_take_page", "draw", Integer.valueOf(i));
            hashMap.put("event_belong", "live_take");
            hashMap.put("event_page", str);
            hashMap.put("event_type", "click");
            hashMap.put("action_type", "draw");
            LiveEffectContext.f().b().a("live_take_filter_select", hashMap);
        }
        a(true, c2, i, 0);
    }

    public void i() {
        a(b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f3978a.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.bytedance.android.live.core.b.a.b("LiveFilterHelper", "FilterEffect unset");
            LiveEffectContext.f().b().c().a();
            return;
        }
        Float b2 = b(c());
        com.bytedance.android.live.core.b.a.b("LiveFilterHelper", "FilterEffect update file:" + str + " intensity: " + b2);
        LiveEffectContext.f().b().c().update(str, b2.floatValue(), true);
        LiveEffectContext.h().c().a(StickerPanel.f3814a, (Sticker) null);
    }

    public void j() {
        com.bytedance.android.live.effect.base.a.a.f3845b.setValue(this.f3979b);
    }

    public void k() {
        h.a().b(this);
    }

    @Override // com.bytedance.android.live.effect.h.b
    public void c(boolean z) {
        if (z) {
            this.f3978a = h.a().b();
            m();
            if (CollectionUtils.isEmpty(this.f3978a) || ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0 || ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() >= this.f3978a.size()) {
                return;
            }
            i();
        }
    }

    public static void l() {
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.effect.base.a.a.f3844a.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() >= h.a().b().size()) {
            return;
        }
        LiveEffectContext.f().b().a(true);
    }
}
