package com.bdcaijing.tfccsmsdk;

/* compiled from: TfccSoLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static b f930a = new C0051a();

    /* compiled from: TfccSoLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str) {
        f930a.a(str);
    }

    /* compiled from: TfccSoLoader.java */
    /* renamed from: com.bdcaijing.tfccsmsdk.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class C0051a implements b {
        private C0051a() {
        }

        @Override // com.bdcaijing.tfccsmsdk.a.b
        public void a(String str) {
            try {
                System.loadLibrary(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
