package com.bytedance.android.livesdk.gift.effect.entry.c;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.gift.f;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.util.MessageStyleFormatter;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.effect.entry.d.c;
import com.bytedance.android.livesdk.gift.effect.entry.view.EnterAnimationView;
import com.bytedance.android.livesdk.gift.effect.entry.view.UserEnterLevelView;
import com.bytedance.android.livesdk.gift.effect.entry.view.UserSpecialEntryView;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.message.model.ex;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.utils.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.Nullable;

/* compiled from: DefaultEntryController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements View.OnClickListener, b {
    public static final int a = an.a(157.0f);
    boolean b;
    private com.bytedance.ies.sdk.widgets.a c;
    private Context d;
    private LinkedList<com.bytedance.android.livesdk.gift.effect.entry.e.a> e;
    private EnterAnimationView f;
    private f g;
    private com.bytedance.android.livesdk.gift.effect.entry.e.a h;
    private int i;
    private Animator j;
    private int k;
    private int l;
    private boolean m;
    private com.bytedance.android.livesdk.gift.effect.entry.d.a n;
    private List<com.bytedance.android.livesdk.gift.effect.entry.d.b> o;
    private c p;

    static /* synthetic */ int b(a aVar) {
        int i = aVar.k;
        aVar.k = i - 1;
        return i;
    }

    public a(Context context, EnterAnimationView enterAnimationView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.k = 0;
        this.l = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_MESSAGE_QUEUE_MAX_LENGTH.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.m = false;
        this.b = false;
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.f = enterAnimationView;
        this.e = new LinkedList<>();
        d();
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
    }

    private void d() {
        this.o = new ArrayList();
        c cVar = new c();
        this.p = cVar;
        this.o.add(cVar);
        this.n = new com.bytedance.android.livesdk.gift.effect.entry.d.a(0, this.o, this);
    }

    public void a(f fVar) {
        this.g = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.c.class)) {
        }
        if (aVar.k() != null && (aVar.k().getType() == 5 || aVar.k().getType() == 7)) {
            e(aVar);
            return;
        }
        if (aVar.k() != null && aVar.k().getType() == 8 && e(aVar)) {
            return;
        }
        if (d(aVar)) {
            com.bytedance.android.live.core.b_.a.b("DefaultEntryController", "start intercept enter message.");
        } else {
            b(aVar);
        }
    }

    private boolean d(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        return this.n.a(aVar);
    }

    @Override // com.bytedance.android.livesdk.gift.effect.entry.c.b
    public void b(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.c.class)) {
        } else if (aVar.m()) {
            f(aVar);
        } else if (aVar.o()) {
            g(aVar);
        } else {
            h(aVar);
        }
        if (this.e.size() > this.l) {
            e();
        }
        b();
    }

    private boolean e(final com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        final long f;
        ex.a k = aVar.k();
        if (k.g() != 0) {
            f = k.g();
        } else {
            f = k.f();
        }
        if (e.a(IGiftService.class) == null || ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager() == null) {
            return true;
        }
        com.bytedance.android.livesdk.gift.platform.business.effect.assets.f assetsManager = ((IGiftService) ZeusTransformUtils.preCheckCast(e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager();
        if (assetsManager.c(f) == null || assetsManager.c(f).getResourceType() != 6) {
            return false;
        }
        g gVar = new g() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.1
            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(long j, String str) {
                aVar.a(com.bytedance.android.livesdk.utils.e.a(str));
                a.this.b(aVar);
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
            public void a(Throwable th) {
                a.this.a("下载进场特效资源失败", String.valueOf(aVar.a()), String.valueOf(f));
            }
        };
        if (assetsManager != null) {
            AssetsModel c = assetsManager.c(f);
            if (c == null) {
                a("资源列表中找不到这个进场特效", String.valueOf(aVar.a()), String.valueOf(f));
                return true;
            }
            if (c.getResourceType() != 6) {
                a("获取到的特效资源不是进场webp特效", String.valueOf(aVar.a()), String.valueOf(f));
                return true;
            }
            assetsManager.a(f, gVar, 4);
        }
        return true;
    }

    public void a(int i) {
        this.i = i;
    }

    private void e() {
        ListIterator<com.bytedance.android.livesdk.gift.effect.entry.e.a> listIterator = this.e.listIterator();
        while (listIterator.hasNext()) {
            if (!((com.bytedance.android.livesdk.gift.effect.entry.e.a) ZeusTransformUtils.preCheckCast(listIterator.next(), com.bytedance.android.livesdk.gift.effect.entry.e.a.class, "com.byted.broadcast.lite")).m()) {
                listIterator.previous();
                listIterator.remove();
                return;
            }
        }
        this.e.remove();
    }

    private void f(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        ListIterator<com.bytedance.android.livesdk.gift.effect.entry.e.a> listIterator = this.e.listIterator();
        while (listIterator.hasNext()) {
            if (!((com.bytedance.android.livesdk.gift.effect.entry.e.a) ZeusTransformUtils.preCheckCast(listIterator.next(), com.bytedance.android.livesdk.gift.effect.entry.e.a.class, "com.byted.broadcast.lite")).m()) {
                listIterator.previous();
                listIterator.add(aVar);
                return;
            }
        }
        listIterator.add(aVar);
    }

    private void g(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (this.e.isEmpty()) {
            this.e.add(aVar);
            return;
        }
        com.bytedance.android.livesdk.gift.effect.entry.e.a aVar2 = (com.bytedance.android.livesdk.gift.effect.entry.e.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.bytedance.android.livesdk.gift.effect.entry.e.a.class, "com.byted.broadcast.lite");
        if (!aVar2.o()) {
            this.e.add(aVar);
        } else if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.b.class) && ZeusTransformUtils.instanceOf(aVar2, com.bytedance.android.livesdk.gift.effect.entry.e.b.class)) {
            aVar2.b(aVar.b());
            ((com.bytedance.android.livesdk.gift.effect.entry.e.b) ZeusTransformUtils.preCheckCast(aVar2, com.bytedance.android.livesdk.gift.effect.entry.e.b.class, "com.byted.broadcast.lite")).b(((com.bytedance.android.livesdk.gift.effect.entry.e.b) ZeusTransformUtils.preCheckCast(aVar2, com.bytedance.android.livesdk.gift.effect.entry.e.b.class, "com.byted.broadcast.lite")).p() + ((com.bytedance.android.livesdk.gift.effect.entry.e.b) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.b.class, "com.byted.broadcast.lite")).p());
        }
    }

    private void h(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (this.e.isEmpty()) {
            this.e.add(aVar);
            return;
        }
        if (!((com.bytedance.android.livesdk.gift.effect.entry.e.a) ZeusTransformUtils.preCheckCast(this.e.getLast(), com.bytedance.android.livesdk.gift.effect.entry.e.a.class, "com.byted.broadcast.lite")).o()) {
            this.e.add(aVar);
        } else if (this.e.size() > 0) {
            this.e.add(r0.size() - 1, aVar);
        }
    }

    private ViewGroup f() {
        UserSpecialEntryView userSpecialEntryView = (UserSpecialEntryView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_special_entry, "layout", "ttlive_view_user_special_entry"), this.f, false, "com.byted.broadcast.lite"), UserSpecialEntryView.class, "com.byted.broadcast.lite");
        userSpecialEntryView.a(this.h, i());
        return userSpecialEntryView;
    }

    public void a() {
        this.m = true;
        b();
    }

    private boolean g() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        return this.m || !l.b(aVar != null ? ((Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue() : 0, 4);
    }

    public void b() {
        int i;
        if (!g()) {
            com.bytedance.android.live.core.b_.a.c("DefaultEntryController", "intercept play animation in pk mode");
            return;
        }
        if (!this.e.isEmpty() && (i = this.k) < 1) {
            this.k = i + 1;
            com.bytedance.android.livesdk.gift.effect.entry.e.a aVar = (com.bytedance.android.livesdk.gift.effect.entry.e.a) ZeusTransformUtils.preCheckCast(this.e.poll(), com.bytedance.android.livesdk.gift.effect.entry.e.a.class, "com.byted.broadcast.lite");
            this.h = aVar;
            if (aVar == null) {
                return;
            }
            ex.a k = aVar.k();
            if (this.h.o()) {
                k(this.h);
                return;
            }
            if (k != null) {
                if (k.getType() == 4) {
                    j(this.h);
                    return;
                }
                if (k.getType() == 5) {
                    i(this.h);
                    return;
                }
                if (k.getType() == 3) {
                    a(k);
                    return;
                }
                if (k.getType() == 2) {
                    b(k);
                    return;
                }
                if (k.getType() == 1) {
                    c(k);
                    return;
                }
                if (k.getType() == 6) {
                    l(this.h);
                    return;
                }
                if (k.getType() == 7) {
                    m(this.h);
                    return;
                } else if (k.getType() == 8) {
                    c(this.h);
                    return;
                } else {
                    this.k--;
                    return;
                }
            }
            this.k--;
            h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.livesdk.gift.effect.entry.view.a, android.view.View] */
    private void i(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (aVar.k() == null) {
            return;
        }
        final var aVar2 = new com.bytedance.android.livesdk.gift.effect.entry.view.a(this.d);
        aVar2.a(aVar, i());
        aVar2.setOnClickListener(this);
        aVar2.setX(750.0f);
        aVar2.setY(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        this.f.addView((View) aVar2, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(aVar2.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = an.a(175.0f);
        aVar2.setLayoutParams(marginLayoutParams);
        final View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_webp, "layout", "ttlive_view_user_enter_webp"), this.f, false, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        this.f.addView(inflate, layoutParams2);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(inflate.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams2.bottomMargin = an.a(79.0f);
        inflate.setLayoutParams(marginLayoutParams2);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.webp_iv, "id", "webp_iv")), HSImageView.class, "com.byted.broadcast.lite");
        e.b f = aVar.f();
        String a2 = f != null ? glide.a(this.d) : null;
        if (!TextUtils.isEmpty(a2)) {
            hSImageView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(new Uri.Builder().scheme("file").path(a2).build()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        }
        com.bytedance.android.livesdk.gift.effect.entry.f.a_.b(aVar2, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.8
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                aVar2.a();
                aVar2.b();
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(aVar2);
                a.this.f.removeView(inflate);
                a.b(a.this);
                a.this.h();
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.livesdk.gift.effect.entry.view.a, android.view.View] */
    private void j(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (aVar.k() == null) {
            return;
        }
        final var aVar2 = new com.bytedance.android.livesdk.gift.effect.entry.view.a(this.d);
        aVar2.a(aVar, i());
        aVar2.setOnClickListener(this);
        aVar2.setX(750.0f);
        aVar2.setY(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        this.f.addView((View) aVar2, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(aVar2.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = an.a(175.0f);
        aVar2.setLayoutParams(marginLayoutParams);
        com.bytedance.android.livesdk.gift.effect.entry.f.a_.b(aVar2, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.9
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                aVar2.c();
                aVar2.a();
                aVar2.b();
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(aVar2);
                a.b(a.this);
                a.this.h();
            }
        }).start();
    }

    private void k(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        EnterAnimationView enterAnimationView = this.f;
        if (enterAnimationView == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(enterAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (!ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.b.class)) {
            int i = this.k;
            if (i == 1) {
                this.k = i - 1;
                return;
            }
            return;
        }
        if (!com.bytedance.android.livesdk.commerce.c.a()) {
            this.k--;
            h();
            return;
        }
        final com.bytedance.android.livesdk.gift.effect.entry.view.c cVar = new com.bytedance.android.livesdk.gift.effect.entry.view.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        cVar.a((com.bytedance.android.livesdk.gift.effect.entry.e.b) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.gift.effect.entry.e.b.class, "com.byted.broadcast.lite"));
        cVar.setX(this.f.getWidth());
        cVar.setY(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        this.f.addView(cVar, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(cVar.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        cVar.setLayoutParams(marginLayoutParams);
        AnimatorSet a2 = com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(cVar, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.10
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(cVar);
                a.b(a.this);
                a.this.h();
            }
        });
        this.j = a2;
        a2.start();
        h.a().a("buying_comment_show", new Object[]{Room.class});
    }

    private void a(ex.a aVar) {
        final ViewGroup f = f();
        View findViewById = glide.findViewById(ZeusTransformUtils.mapRes(R.id.clickable_area, "id", "clickable_area"));
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(glide.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        glide.setLayoutParams(marginLayoutParams);
        glide.setX(this.f.getWidth());
        glide.setY(0.0f);
        this.f.addView(f);
        com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(f, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.11
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                UserSpecialEntryView userSpecialEntryView = (UserSpecialEntryView) ZeusTransformUtils.preCheckCast(glide.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_special_entry, "id", "view_user_special_entry")), UserSpecialEntryView.class, "com.byted.broadcast.lite");
                if (userSpecialEntryView != null) {
                    userSpecialEntryView.a();
                }
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(f);
                a.b(a.this);
                a.this.h();
            }
        }, aVar.a()).start();
    }

    private void b(ex.a aVar) {
        if (aVar == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_server_enable, "layout", "ttlive_view_user_enter_server_enable"), this.f, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.ll_user_entry_server_enable_big, "id", "ll_user_entry_server_enable_big")), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.fr_user_entry_server_enable_small, "id", "fr_user_entry_server_enable_small")), ViewGroup.class, "com.byted.broadcast.lite");
        viewGroup.setX(this.f.getWidth());
        viewGroup.setY(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f.addView(viewGroup, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        viewGroup.setLayoutParams(marginLayoutParams);
        viewGroup2.setVisibility(0);
        viewGroup3.setVisibility(8);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.iv_center_avatar, "id", "iv_center_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, "com.byted.broadcast.lite");
        final TextView textView = (TextView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.tv_center_text, "id", "tv_center_text")), TextView.class, "com.byted.broadcast.lite");
        if (aVar.b() == 1) {
            hSImageView.setVisibility(0);
            x.a(hSImageView, this.h.c());
        } else {
            hSImageView.setVisibility(8);
        }
        if (aVar.c() != null && !Lists.isEmpty(aVar.c().getUrls())) {
            hSImageView2.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse((String) ZeusTransformUtils.preCheckCast(aVar.c().getUrls().get(0), String.class, "com.byted.broadcast.lite"))).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        }
        a(textView, aVar);
        textView.post(new Runnable() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.12
            @Override // java.lang.Runnable
            public void run() {
                textView.setSelected(true);
            }
        });
        com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(viewGroup, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.13
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(viewGroup);
                a.b(a.this);
                a.this.h();
            }
        }, 40.0f, -40.0f).start();
    }

    private void c(ex.a aVar) {
        if (aVar == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_server_enable, "layout", "ttlive_view_user_enter_server_enable"), this.f, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.ll_user_entry_server_enable_big, "id", "ll_user_entry_server_enable_big")), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.fr_user_entry_server_enable_small, "id", "fr_user_entry_server_enable_small")), ViewGroup.class, "com.byted.broadcast.lite");
        viewGroup.setX(this.f.getWidth());
        viewGroup.setY(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f.addView(viewGroup, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        viewGroup.setLayoutParams(marginLayoutParams);
        viewGroup2.setVisibility(8);
        viewGroup3.setVisibility(0);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.iv_small_enter, "id", "iv_small_enter")), HSImageView.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.tv_small_text, "id", "tv_small_text")), TextView.class, "com.byted.broadcast.lite");
        if (aVar.e() != null && !Lists.isEmpty(aVar.e().getUrls())) {
            hSImageView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(Uri.parse((String) ZeusTransformUtils.preCheckCast(aVar.e().getUrls().get(0), String.class, "com.byted.broadcast.lite"))).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        }
        a(textView, aVar);
        textView.setSelected(true);
        com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(viewGroup, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.14
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(viewGroup);
                a.b(a.this);
                a.this.h();
            }
        }).start();
    }

    private void l(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        final ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_drive_enter, "layout", "ttlive_view_user_drive_enter"), this.f, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        viewGroup.setLayoutParams(marginLayoutParams);
        UserEnterLevelView userEnterLevelView = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
        userEnterLevelView.a(this.h, an.a(22.0f), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_drive_enter, "drawable", "ttlive_bg_drive_enter"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_mid, "string", "ttlive_entry_description_level_mid")), ZeusTransformUtils.mapRes(R.color.ttlive_drive_enter_text_color, "color", "ttlive_drive_enter_text_color"), ZeusTransformUtils.mapRes(R.color.ttlive_drive_enter_text_color, "color", "ttlive_drive_enter_text_color"));
        userEnterLevelView.setOnClickListener(this);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.anim_icon, "id", "anim_icon")), HSImageView.class, "com.byted.broadcast.lite");
        if (aVar.k().c() != null) {
            hSImageView.setVisibility(0);
            x.b(hSImageView, aVar.k().c());
        }
        viewGroup.setX(this.f.getWidth());
        viewGroup.setY(0.0f);
        this.f.addView(viewGroup);
        AnimatorSet a2 = com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(viewGroup, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.2
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
                if (userEnterLevelView2 != null) {
                    userEnterLevelView2.a();
                }
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(viewGroup);
                a.b(a.this);
                a.this.h();
            }
        });
        this.j = a2;
        a2.start();
    }

    private void m(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        if (aVar.k() == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_drive_enter, "layout", "ttlive_view_user_drive_enter"), this.f, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        viewGroup.setLayoutParams(marginLayoutParams);
        UserEnterLevelView userEnterLevelView = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
        userEnterLevelView.a(this.h, an.a(22.0f), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_drive_enter, "drawable", "ttlive_bg_drive_enter"), an.a(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_mid, "string", "ttlive_entry_description_level_mid")), ZeusTransformUtils.mapRes(R.color.ttlive_drive_enter_text_color, "color", "ttlive_drive_enter_text_color"), ZeusTransformUtils.mapRes(R.color.ttlive_drive_enter_text_color, "color", "ttlive_drive_enter_text_color"));
        userEnterLevelView.setOnClickListener(this);
        viewGroup.setX(this.f.getWidth());
        viewGroup.setY(0.0f);
        this.f.addView(viewGroup);
        final View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_webp, "layout", "ttlive_view_user_enter_webp"), this.f, false, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        this.f.addView(inflate, layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(inflate.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams2.bottomMargin = this.i - (an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_portrait_enter_animate_container_bottom_margin, "dimen", "ttlive_portrait_enter_animate_container_bottom_margin")) - an.a(78.0f));
        inflate.setLayoutParams(marginLayoutParams2);
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.webp_iv, "id", "webp_iv")), HSImageView.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(hSImageView.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.height = an.a(255.0f);
        hSImageView.setLayoutParams(layoutParams2);
        e.b f = aVar.f();
        String a2 = f != null ? glide.a(this.d) : null;
        if (!TextUtils.isEmpty(a2)) {
            hSImageView.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(new Uri.Builder().scheme("file").path(a2).build()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
        }
        AnimatorSet b = com.bytedance.android.livesdk.gift.effect.entry.f.a_.b(viewGroup, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.3
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
                if (userEnterLevelView2 != null) {
                    userEnterLevelView2.a();
                }
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(viewGroup);
                a.this.f.removeView(inflate);
                a.b(a.this);
                a.this.h();
            }
        });
        this.j = b;
        b.start();
    }

    public void c(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        String str;
        if (aVar == null || aVar.k() == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_custom, "layout", "ttlive_view_user_enter_custom"), this.f, false, "com.byted.broadcast.lite"), ViewGroup.class, "com.byted.broadcast.lite");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(viewGroup.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
        marginLayoutParams.bottomMargin = this.i;
        viewGroup.setLayoutParams(marginLayoutParams);
        ex.a k = aVar.k();
        Spannable a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(k.d(), i()).a();
        final UserEnterLevelView userEnterLevelView = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
        final HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry_overlay, "id", "view_user_entry_overlay")), HSImageView.class, "com.byted.broadcast.lite");
        if (k.h() != null && !Lists.isEmpty(k.h().getUrls())) {
            hSImageView.setVisibility(0);
            z.a(hSImageView, k.h(), -1, -1, true, 0, new z.a() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.4
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                    int height = hSImageView.getHeight();
                    layoutParams.height = height;
                    layoutParams.width = (i * height) / i2;
                    hSImageView.setLayoutParams(layoutParams);
                }
            });
        }
        final HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry_webp, "id", "view_user_entry_webp")), HSImageView.class, "com.byted.broadcast.lite");
        if (k.j() != null && !Lists.isEmpty(k.j().getUrls())) {
            hSImageView2.setVisibility(0);
            z.a(hSImageView2, k.j(), -1, -1, true, 0, new z.a() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.5
                public void a(ImageModel imageModel) {
                }

                public void a(ImageModel imageModel, Exception exc) {
                }

                public void a(ImageModel imageModel, int i, int i2, boolean z) {
                    ViewGroup.LayoutParams layoutParams = hSImageView2.getLayoutParams();
                    layoutParams.height = i2;
                    layoutParams.width = i;
                    hSImageView2.setLayoutParams(layoutParams);
                }
            });
        }
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.anim_icon, "id", "anim_icon")), HSImageView.class, "com.byted.broadcast.lite");
        if (k.c() != null && !Lists.isEmpty(k.c().getUrls())) {
            hSImageView3.setVisibility(0);
            x.a(hSImageView3, k.c());
        } else {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = -2;
                viewGroup.setLayoutParams(layoutParams);
            }
        }
        ImageModel i = k.i();
        if ((i != null && i.isAnimated()) || k.e() != null) {
            userEnterLevelView.setEnableBitmap(false);
        }
        userEnterLevelView.a(a2, i, k.e());
        userEnterLevelView.setOnClickListener(this);
        userEnterLevelView.setEnableShader(false);
        viewGroup.setX(this.f.getWidth());
        viewGroup.setY(0.0f);
        this.f.addView(viewGroup);
        e.b f = aVar.f();
        final View view = null;
        if (f != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(glide.a);
            sb.append(ZeusTransformUtils.getResources(this.d, "com.byted.broadcast.lite").getConfiguration().orientation == 1 ? glide.b : glide.c);
            str = sb.toString();
        } else {
            str = null;
        }
        Uri build = new Uri.Builder().scheme("file").path(str).build();
        if (!TextUtils.isEmpty(str)) {
            if (k.g() != 0) {
                final View hSImageView4 = new HSImageView(this.d);
                final FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 80);
                this.f.addView(hSImageView4, layoutParams2);
                hSImageView4.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(build).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a(new com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f>() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.6
                    public /* synthetic */ void onFinalImageSet(String str2, @Nullable Object obj, @Nullable Animatable animatable) {
                        a(str2, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
                    }

                    public void a(String str2, @Nullable com.facebook.imagepipeline.g.f fVar, @Nullable Animatable animatable) {
                        com.facebook.imagepipeline.g.f fVar2 = (com.facebook.imagepipeline.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite");
                        if (fVar2 != null) {
                            int round = Math.round(hSImageView4.getWidth() / (fVar2.a() / fVar2.b()));
                            int[] iArr = new int[2];
                            viewGroup.getLocationOnScreen(iArr);
                            int i2 = iArr[1];
                            userEnterLevelView.getLocationOnScreen(iArr);
                            int i3 = iArr[1] - i2;
                            int height = userEnterLevelView.getHeight();
                            int height2 = a.this.i - ((viewGroup.getHeight() - height) - i3);
                            layoutParams2.height = round;
                            layoutParams2.bottomMargin = height2 - ((round - height) / 2);
                            hSImageView4.setLayoutParams(layoutParams2);
                        }
                    }
                }), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
                view = hSImageView4;
            } else {
                view = ZeusTransformUtils.inflate(LayoutInflater.from(this.d), ZeusTransformUtils.mapRes(R.layout.ttlive_view_user_enter_webp, "layout", "ttlive_view_user_enter_webp"), this.f, false, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams3.gravity = 8388691;
                boolean z = ZeusTransformUtils.getResources(this.d, "com.byted.broadcast.lite").getConfiguration().orientation == 1;
                if (!z) {
                    layoutParams3.width = bs.a(this.d);
                }
                this.f.addView(view, layoutParams3);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(view.getLayoutParams(), ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite");
                marginLayoutParams2.bottomMargin = z ? this.i - a : 0;
                view.setLayoutParams(marginLayoutParams2);
                HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.webp_iv, "id", "webp_iv")), HSImageView.class, "com.byted.broadcast.lite");
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(hSImageView5.getLayoutParams(), FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                layoutParams4.height = an.a(255.0f);
                hSImageView5.setLayoutParams(layoutParams4);
                hSImageView5.setController(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(build).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j());
            }
        }
        AnimatorSet a3 = com.bytedance.android.livesdk.gift.effect.entry.f.a_.a(viewGroup, new com.bytedance.android.livesdk.gift.effect.entry.a.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.c.a.7
            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b
            public void a(Animator animator) {
                UserEnterLevelView userEnterLevelView2 = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
                if (userEnterLevelView2 != null) {
                    userEnterLevelView2.a();
                }
            }

            @Override // com.bytedance.android.livesdk.gift.effect.entry.a.b, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f.removeView(viewGroup);
                a.this.f.removeView(view);
                a.b(a.this);
                a.this.h();
            }
        }, 80.0f, 40.0f, k.a());
        this.j = a3;
        a3.start();
    }

    private void a(TextView textView, ex.a aVar) {
        if (aVar == null || textView == null) {
            return;
        }
        Text d = aVar.d();
        String defaultPattern = d != null ? d.getDefaultPattern() : null;
        if (defaultPattern != null) {
            textView.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(defaultPattern, d, i()).a());
        } else {
            Logger.e("I18N_MESSAGE", "pattern is null");
        }
    }

    public void c() {
        this.e.clear();
        while (this.f.getChildCount() > 0) {
            View childAt = this.f.getChildAt(0);
            UserEnterLevelView userEnterLevelView = (UserEnterLevelView) ZeusTransformUtils.preCheckCast(childAt.findViewById(ZeusTransformUtils.mapRes(R.id.view_user_entry, "id", "view_user_entry")), UserEnterLevelView.class, "com.byted.broadcast.lite");
            if (userEnterLevelView != null) {
                userEnterLevelView.b();
            }
            this.f.removeView(childAt);
        }
        Animator animator = this.j;
        if (animator != null) {
            animator.cancel();
            this.j = null;
        }
        this.k = 0;
        this.m = false;
        this.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.k < 0) {
            this.k = 0;
        }
        b();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar;
        com.bytedance.android.livesdk.gift.effect.entry.e.a aVar = this.h;
        if (aVar == null || (fVar = this.g) == null) {
            return;
        }
        fVar.a(aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("msg_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("asset_id", str3);
        }
        j.b().c("ttlive_msg", hashMap);
    }

    private e.a i() {
        e.a a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a();
        if (MessageStyleFormatter.e()) {
            MessageStyleFormatter.c cVar = MessageStyleFormatter.c.ENTER;
            com.bytedance.ies.sdk.widgets.a aVar = this.c;
            MessageStyleFormatter.b a3 = MessageStyleFormatter.a(cVar, aVar != null ? ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false);
            a2.a(a3.getA());
            a2.d(a3.getB());
            a2.c(a3.getB());
            a2.b(a3.getB());
            a2.e(a3.getB());
        } else {
            a2.a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_normal, "color", "ttlive_user_enter_text_color_normal")));
        }
        return a2;
    }
}
