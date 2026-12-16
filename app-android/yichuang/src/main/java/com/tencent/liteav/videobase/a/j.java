package com.tencent.liteav.videobase.a;

import android.opengl.GLES20;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class j extends b {
    private final Map<String, Integer> a;
    private final Map<String, Integer> b;

    public j(String str, String str2) {
        super(str, str2);
        this.a = new HashMap();
        this.b = new HashMap();
    }

    public final void a(String str, int i) {
        this.a.put(str, Integer.valueOf(i));
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void afterDrawArrays() {
        super.afterDrawArrays();
        Iterator<Map.Entry<String, Integer>> it = this.a.entrySet().iterator();
        int i = 33985;
        while (it.hasNext()) {
            it.next();
            GLES20.glActiveTexture(i);
            OpenGlUtils.bindTexture(getTarget(), 0);
            i++;
        }
        this.a.clear();
    }

    @Override // com.tencent.liteav.videobase.a.b
    public void beforeDrawArrays(int i) {
        super.beforeDrawArrays(i);
        int i2 = 33985;
        for (Map.Entry<String, Integer> entry : this.a.entrySet()) {
            Integer num = this.b.get(entry.getKey());
            if (num == null) {
                num = Integer.valueOf(GLES20.glGetUniformLocation(getProgramId(), entry.getKey()));
                this.b.put(entry.getKey(), num);
            }
            GLES20.glActiveTexture(i2);
            OpenGlUtils.bindTexture(getTarget(), entry.getValue().intValue());
            GLES20.glUniform1i(num.intValue(), i2 - 33984);
            i2++;
        }
    }
}
