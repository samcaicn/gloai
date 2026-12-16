package com.lynx.component.svg.a;

import com.lynx.component.svg.a.i;

/* compiled from: CSSParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a {

    /* compiled from: CSSParser.java */
    /* renamed from: com.lynx.component.svg.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class C0139a extends i.d {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C0139a(String str) {
            super(str.replaceAll("(?s)/\\*.*?\\*/", ""));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String a() {
            int p = p();
            if (p == this.b) {
                return null;
            }
            String substring = this.a.substring(this.b, p);
            this.b = p;
            return substring;
        }

        private int p() {
            if (c()) {
                return this.b;
            }
            int i = this.b;
            int i2 = this.b;
            int charAt = this.a.charAt(this.b);
            if (charAt == 45) {
                charAt = k();
            }
            if ((charAt >= 65 && charAt <= 90) || ((charAt >= 97 && charAt <= 122) || charAt == 95)) {
                int k = k();
                while (true) {
                    if ((k < 65 || k > 90) && ((k < 97 || k > 122) && !((k >= 48 && k <= 57) || k == 45 || k == 95))) {
                        break;
                    }
                    k = k();
                }
                i2 = this.b;
            }
            this.b = i;
            return i2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String b() {
            if (c()) {
                return null;
            }
            int i = this.b;
            int i2 = this.b;
            int charAt = this.a.charAt(this.b);
            while (charAt != -1 && charAt != 59 && charAt != 125 && charAt != 33 && !b(charAt)) {
                if (!a(charAt)) {
                    i2 = this.b + 1;
                }
                charAt = k();
            }
            if (this.b > i) {
                return this.a.substring(i, i2);
            }
            this.b = i;
            return null;
        }
    }
}
