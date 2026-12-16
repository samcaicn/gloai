package com.bytedance.android.livesdk.widget.recyclerview;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BatchingListUpdateCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements l {
    final l a;
    int b;
    int c;
    int d;
    Object e;

    public c(l lVar) {
        l lVar2 = (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0;
        this.c = -1;
        this.d = -1;
        this.e = null;
        this.a = lVar2;
    }

    public void a() {
        int i = this.b;
        if (i == 0) {
            return;
        }
        if (i == 1) {
            this.a.a(this.c, this.d);
        } else if (i == 2) {
            this.a.b(this.c, this.d);
        } else if (i == 3) {
            this.a.a(this.c, this.d, this.e);
        }
        this.e = null;
        this.b = 0;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void a(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = 1;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void b(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = 2;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void c(int i, int i2) {
        a();
        this.a.c(i, i2);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.l
    public void a(int i, int i2, Object obj) {
        int i3;
        if (this.b == 3) {
            int i4 = this.c;
            int i5 = this.d;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.e == obj) {
                this.c = Math.min(i, i4);
                this.d = Math.max(i5 + i4, i3) - this.c;
                return;
            }
        }
        a();
        this.c = i;
        this.d = i2;
        this.e = obj;
        this.b = 3;
    }
}
