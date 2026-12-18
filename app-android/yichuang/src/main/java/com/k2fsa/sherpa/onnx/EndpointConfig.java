package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: OnlineRecognizer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class EndpointConfig {
    private EndpointRule rule1;
    private EndpointRule rule2;
    private EndpointRule rule3;

    public EndpointConfig() {
        this(null, null, null, 7, null);
    }

    public EndpointConfig(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3) {
        glide.e(endpointRule, "rule1");
        glide.e(endpointRule2, "rule2");
        glide.e(endpointRule3, "rule3");
        this.rule1 = endpointRule;
        this.rule2 = endpointRule2;
        this.rule3 = endpointRule3;
    }

    public /* synthetic */ EndpointConfig(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3, int i2, d dVar) {
        this((i2 & 1) != 0 ? new EndpointRule(false, 2.4f, 0.0f) : endpointRule, (i2 & 2) != 0 ? new EndpointRule(true, 1.4f, 0.0f) : endpointRule2, (i2 & 4) != 0 ? new EndpointRule(false, 0.0f, 20.0f) : endpointRule3);
    }

    public static /* synthetic */ EndpointConfig copy$default(EndpointConfig endpointConfig, EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            endpointRule = endpointConfig.rule1;
        }
        if ((i2 & 2) != 0) {
            endpointRule2 = endpointConfig.rule2;
        }
        if ((i2 & 4) != 0) {
            endpointRule3 = endpointConfig.rule3;
        }
        return endpointConfig.copy(endpointRule, endpointRule2, endpointRule3);
    }

    public final EndpointRule component1() {
        return this.rule1;
    }

    public final EndpointRule component2() {
        return this.rule2;
    }

    public final EndpointRule component3() {
        return this.rule3;
    }

    public final EndpointConfig copy(EndpointRule endpointRule, EndpointRule endpointRule2, EndpointRule endpointRule3) {
        glide.e(endpointRule, "rule1");
        glide.e(endpointRule2, "rule2");
        glide.e(endpointRule3, "rule3");
        return new EndpointConfig(endpointRule, endpointRule2, endpointRule3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndpointConfig)) {
            return false;
        }
        EndpointConfig endpointConfig = (EndpointConfig) obj;
        return glide.a(this.rule1, endpointConfig.rule1) && glide.a(this.rule2, endpointConfig.rule2) && glide.a(this.rule3, endpointConfig.rule3);
    }

    public final EndpointRule getRule1() {
        return this.rule1;
    }

    public final EndpointRule getRule2() {
        return this.rule2;
    }

    public final EndpointRule getRule3() {
        return this.rule3;
    }

    public int hashCode() {
        return (((this.rule1.hashCode() * 31) + this.rule2.hashCode()) * 31) + this.rule3.hashCode();
    }

    public final void setRule1(EndpointRule endpointRule) {
        glide.e(endpointRule, "<set-?>");
        this.rule1 = endpointRule;
    }

    public final void setRule2(EndpointRule endpointRule) {
        glide.e(endpointRule, "<set-?>");
        this.rule2 = endpointRule;
    }

    public final void setRule3(EndpointRule endpointRule) {
        glide.e(endpointRule, "<set-?>");
        this.rule3 = endpointRule;
    }

    public String toString() {
        return "EndpointConfig(rule1=" + ((Object) this.rule1) + ", rule2=" + ((Object) this.rule2) + ", rule3=" + ((Object) this.rule3) + ')';
    }
}
