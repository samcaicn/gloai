package com.bytedance.android.live.effect.api;

import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: StickerPanel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/effect/api/StickerPanel;", "", "()V", "BEAUTY", "", "EFFECT_GAME", "EFFECT_GIFT", "EFFECT_MONEY_GAME", "FILTER", "GESTURE_PANEL", "MAGIC_GESTURE_ACTIVITY", "MAKEUPS", "MONITOR_MAPPING", "", "SMALL_ITEM_BEAUTY", "SOUND_EFFECT", "STICKER", "STICKER_INTERACT", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.b.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StickerPanel {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3814a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f3815b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f3816c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final Map<String, String> g;
    public static final StickerPanel h = new StickerPanel();

    static {
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_new_sticker_panel_guest, "string", "ttlive_effect_live_effect_new_sticker_panel_guest"));
        l.b(a2, "ResUtil.getString(R.stri…_new_sticker_panel_guest)");
        f3815b = a2;
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_sticker_panel, "string", "ttlive_effect_live_effect_sticker_panel"));
        l.b(a3, "ResUtil.getString(R.stri…ive_effect_sticker_panel)");
        f3816c = a3;
        String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_sticker_panel_interact, "string", "ttlive_effect_live_effect_sticker_panel_interact"));
        l.b(a4, "ResUtil.getString(R.stri…t_sticker_panel_interact)");
        d = a4;
        String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_beauty_small_item_panel, "string", "ttlive_effect_live_effect_beauty_small_item_panel"));
        l.b(a5, "ResUtil.getString(R.stri…_beauty_small_item_panel)");
        e = a5;
        String a6 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_effect_make_up_forever_panel, "string", "ttlive_effect_live_effect_make_up_forever_panel"));
        l.b(a6, "ResUtil.getString(R.stri…ct_make_up_forever_panel)");
        f = a6;
        f3814a = "filter";
        g = ak.a(new n[]{t.a(a5, "beauty"), t.a(a6, "makeups"), t.a("livesoundeffect", "sound")});
    }

    private StickerPanel() {
    }
}
