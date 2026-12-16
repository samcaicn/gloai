package com.airbnb.lottie.parser;

import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.animation.keyframe.PathKeyframe;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.value.Keyframe;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class KeyframesParser {
    private KeyframesParser() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> List<Keyframe<T>> parse(JsonReader jsonReader, LottieComposition lottieComposition, float f, ValueParser<T> valueParser) throws IOException {
        ValueParser valueParser2 = (ValueParser) ZeusTransformUtils.wrapperContextForParams(valueParser, ValueParser.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            lottieComposition.addWarning("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("k")) {
                if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                    jsonReader.beginArray();
                    if (jsonReader.peek() == JsonToken.NUMBER) {
                        arrayList.add(KeyframeParser.parse(jsonReader, lottieComposition, f, valueParser2, false));
                    } else {
                        while (jsonReader.hasNext()) {
                            arrayList.add(KeyframeParser.parse(jsonReader, lottieComposition, f, valueParser2, true));
                        }
                    }
                    jsonReader.endArray();
                } else {
                    arrayList.add(KeyframeParser.parse(jsonReader, lottieComposition, f, valueParser2, false));
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        setEndFrames(arrayList);
        return arrayList;
    }

    public static <T> void setEndFrames(List<? extends Keyframe<T>> list) {
        int i;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            if (OptConfig.AB.optBugFix) {
                Keyframe keyframe = (Keyframe) ZeusTransformUtils.preCheckCast(list2.get(i2), Keyframe.class, "com.byted.broadcast.lite");
                Keyframe keyframe2 = (Keyframe) ZeusTransformUtils.preCheckCast(list2.get(i2 + 1), Keyframe.class, "com.byted.broadcast.lite");
                keyframe.endFrame = Float.valueOf(keyframe2.startFrame);
                if (keyframe.endValue == null && keyframe2.startValue != null) {
                    keyframe.endValue = keyframe2.startValue;
                    if (ZeusTransformUtils.instanceOf(keyframe, PathKeyframe.class)) {
                        ((PathKeyframe) ZeusTransformUtils.preCheckCast(keyframe, PathKeyframe.class, "com.byted.broadcast.lite")).createPath();
                    }
                }
            } else {
                ((Keyframe) ZeusTransformUtils.preCheckCast(list2.get(i2), Keyframe.class, "com.byted.broadcast.lite")).endFrame = Float.valueOf(((Keyframe) ZeusTransformUtils.preCheckCast(list2.get(i2 + 1), Keyframe.class, "com.byted.broadcast.lite")).startFrame);
            }
            i2++;
        }
        Keyframe keyframe3 = (Keyframe) ZeusTransformUtils.preCheckCast(list2.get(i), Keyframe.class, "com.byted.broadcast.lite");
        if (OptConfig.AB.optBugFix) {
            if ((keyframe3.startValue == null || keyframe3.endValue == null) && list2.size() > 1) {
                list2.remove(keyframe3);
                return;
            }
            return;
        }
        if (keyframe3.startValue == null) {
            list2.remove(keyframe3);
        }
    }
}
