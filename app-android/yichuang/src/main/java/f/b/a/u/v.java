package f.b.a.u;

import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* compiled from: MergePathsParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class v {
    public static final JsonReader.a a = JsonReader.a.a(new String[]{"nm", "mm", "hd"});

    public static MergePaths a(JsonReader jsonReader) {
        String str = null;
        MergePaths.MergePathsMode mergePathsMode = null;
        boolean z = false;
        while (jsonReader.N()) {
            int W = jsonReader.W(a);
            if (W == 0) {
                str = jsonReader.S();
            } else if (W == 1) {
                mergePathsMode = MergePaths.MergePathsMode.forId(jsonReader.Q());
            } else if (W != 2) {
                jsonReader.X();
                jsonReader.Y();
            } else {
                z = jsonReader.O();
            }
        }
        return new MergePaths(str, mergePathsMode, z);
    }
}
