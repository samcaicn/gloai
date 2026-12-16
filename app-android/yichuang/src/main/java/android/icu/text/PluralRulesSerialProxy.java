package android.icu.text;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class PluralRulesSerialProxy implements Serializable {
    private static final long serialVersionUID = 42;
    private final String data;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PluralRulesSerialProxy(String rules) {
        this.data = rules;
    }

    private Object readResolve() throws ObjectStreamException {
        return PluralRules.createRules(this.data);
    }
}
