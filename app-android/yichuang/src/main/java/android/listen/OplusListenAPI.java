package android.listen;

import com.qualcomm.listen.ListenSoundModel;
import com.qualcomm.listen.ListenTypes;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusListenAPI {
    public static ListenTypes.SoundModelInfo query(ByteBuffer soundModel) {
        return ListenSoundModel.query(soundModel);
    }
}
