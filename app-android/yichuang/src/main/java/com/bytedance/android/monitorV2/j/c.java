package com.bytedance.android.monitorV2.j;

import android.content.Context;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidRegex;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultHybridSettingManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements g {
    private static volatile c a;
    private com.bytedance.android.monitorV2.hybridSetting.entity.a b;
    private com.bytedance.android.monitorV2.hybridSetting.entity.e c;
    private Map<String, Integer> d;
    private long e = 0;
    private int f = 0;
    private long g = 0;

    @Override // com.bytedance.android.monitorV2.j.g
    public void a(Context context) {
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.c f() {
        return null;
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.a b() {
        if (this.b == null) {
            this.b = new com.bytedance.android.monitorV2.hybridSetting.entity.a();
        }
        return this.b;
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.e c() {
        if (this.c == null) {
            this.c = new com.bytedance.android.monitorV2.hybridSetting.entity.e();
        }
        return this.c;
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public List<BidRegex> d() {
        return new ArrayList();
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public Map<String, Integer> e() {
        if (this.d == null) {
            this.d = new HashMap();
        }
        return this.d;
    }
}
