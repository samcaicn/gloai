package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class MqttUnsubscribePayload {
    private final List<String> topics;

    public MqttUnsubscribePayload(List<String> list) {
        this.topics = Collections.unmodifiableList(list);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(StringUtil.simpleClassName(this));
        sb.append('[');
        for (int i2 = 0; i2 < this.topics.size() - 1; i2++) {
            sb.append("topicName = ");
            sb.append(this.topics.get(i2));
            sb.append(", ");
        }
        sb.append("topicName = ");
        sb.append(this.topics.get(r1.size() - 1));
        sb.append(']');
        return sb.toString();
    }

    public List<String> topics() {
        return this.topics;
    }
}
