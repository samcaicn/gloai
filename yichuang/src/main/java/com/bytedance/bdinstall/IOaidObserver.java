package com.bytedance.bdinstall;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IOaidObserver {
    void onOaidLoaded(Oaid oaid);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Oaid {
        public final String id;
        public final boolean maySupport;

        public Oaid(String str, boolean z) {
            this.id = str;
            this.maySupport = z;
        }

        public String toString() {
            return "Oaid{id='" + this.id + "', maySupport=" + this.maySupport + '}';
        }
    }
}
