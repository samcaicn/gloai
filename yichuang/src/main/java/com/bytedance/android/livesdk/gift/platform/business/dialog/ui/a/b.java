package com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.model.GiftBuffInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbsPanel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b<T> {
    public final int a;
    private boolean d;
    private boolean e;
    private T g;
    private boolean f = false;
    public int b = -1;
    private a h = a.IDLE;
    private GiftBuffInfo i = null;
    public int c = -1;

    public abstract String m();

    public int n() {
        return -1;
    }

    public abstract String o();

    public int p() {
        return -1711276033;
    }

    public ImageModel q() {
        return null;
    }

    public abstract ImageModel r();

    public abstract long s();

    public ImageModel t() {
        return null;
    }

    public boolean u() {
        return false;
    }

    public String v() {
        return "";
    }

    /* compiled from: AbsPanel.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        IDLE,
        NORMAL_SELECTED,
        LOCATED,
        DEFAULT_SELECTED,
        JUST_SELECTED;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public b(int i, T t) {
        this.a = i;
        this.g = t;
    }

    public boolean w() {
        return this.h != a.IDLE;
    }

    public boolean x() {
        return this.d;
    }

    public T y() {
        return this.g;
    }

    public boolean z() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void b(boolean z) {
        this.e = z;
    }

    public boolean A() {
        return this.e || this.h == a.LOCATED;
    }

    public void B() {
        this.h = a.JUST_SELECTED;
    }

    public void a(a aVar) {
        this.h = aVar;
    }

    public a C() {
        return this.h;
    }

    public int D() {
        GiftBuffInfo giftBuffInfo = this.i;
        if (giftBuffInfo == null) {
            return 0;
        }
        return giftBuffInfo.g;
    }
}
